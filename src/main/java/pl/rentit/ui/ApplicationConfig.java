package pl.rentit.ui;

import pl.rentit.application.CustomerService;
import pl.rentit.application.EquipmentService;
import pl.rentit.application.RentalService;
import pl.rentit.infrastructure.CustomerRepositoryInMemory;
import pl.rentit.infrastructure.EquipmentRepositoryInMemory;
import pl.rentit.infrastructure.RentalRepositoryInMemory;

public class ApplicationConfig {

    private final CustomerService customerService;
    private final EquipmentService equipmentService;
    private final RentalService rentalService;

    public ApplicationConfig() {
        CustomerRepositoryInMemory customerRepository =
                new CustomerRepositoryInMemory();

        EquipmentRepositoryInMemory equipmentRepository =
                new EquipmentRepositoryInMemory();

        RentalRepositoryInMemory rentalRepository =
                new RentalRepositoryInMemory();

        this.customerService = new CustomerService(customerRepository);

        this.equipmentService =
                new EquipmentService(equipmentRepository);

        this.rentalService = new RentalService(
                customerRepository,
                equipmentRepository,
                rentalRepository
        );
    }

    public CustomerService getCustomerService() {
        return customerService;
    }

    public EquipmentService getEquipmentService() {
        return equipmentService;
    }

    public RentalService getRentalService() {
        return rentalService;
    }
}
