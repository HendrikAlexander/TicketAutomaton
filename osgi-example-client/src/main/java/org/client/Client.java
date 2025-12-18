package org.client;

import org.service.definition.ProductServiceI;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Client implements BundleActivator {

    @Override
    public void start(BundleContext context) throws Exception{
        ServiceReference<ProductServiceI> serviceReference =
                context.getServiceReference(ProductServiceI.class);

        if(serviceReference != null){
            ProductServiceI productServiceI = context.getService(serviceReference);

            boolean productExists = productServiceI.checkProductExists("Laptop");
            if(productExists) {
                System.out.println("Client bundle: 'Laptop' is available");
            } else{
                System.out.println("Client bundle: 'Laptop' is not available");
            }

            context.ungetService(serviceReference);
        } else {
            System.out.println("Client bundle: ProductService not found'");
        }
    }

    @Override
    public void stop(BundleContext context) throws Exception{

        System.out.println("Client bundle is stopping...");
    }

}
