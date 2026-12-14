class VehicleService(
    var serviceId: Int = 0, var ownerName: String = "",var vehicleNumber: String = "",
    var vehicleType: String = "",var serviceType: String = "",var serviceCharge: Double = 0.0,
    var serviceStatus: String = ""
) {
    fun input() {
        print("Enter Service ID: ")
        serviceId = readln().toInt()

        print("Enter Owner Name: ")
        ownerName = readln()

        print("Enter Vehicle Number: ")
        vehicleNumber = readln()

        print("Enter Vehicle Type: ")
        vehicleType = readln()

        print("Enter Service Type: ")
        serviceType = readln()

        print("Enter Service Charge: ")
        serviceCharge = readln().toDouble()

        print("Enter Service Status: ")
        serviceStatus = readln()
    }

    fun show() {
        println("Service ID: $serviceId")
        println("Owner Name: $ownerName")
        println("Vehicle Number: $vehicleNumber")
        println("Vehicle Type: $vehicleType")
        println("Service Type: $serviceType")
        println("Service Charge: $serviceCharge")
        println("Service Status: $serviceStatus")
        println("----------------------------")
    }
}

fun main() {
    val services = mutableListOf<VehicleService>()
    var choice: Int

    do {
        println("\n===== VEHICLE SERVICE MANAGEMENT =====")
        println("1. Add Service")
        println("2. Display All Services")
        println("3. Search Service")
        println("4. Update Service")
        println("5. Delete Service")
        println("6. Exit")

        print("Enter your choice: ")
        choice = readln().toInt()

        when (choice) {
            1 -> {
                val service = VehicleService()
                service.input()
                services.add(service)
                println("Service added successfully!")
            }

            2 -> {
                if (services.isEmpty()) {
                    println("No services found.")
                } else {
                    for (service in services) {
                        service.show()
                    }
                }
            }

            3 -> {
                print("Enter Service ID to search: ")
                val id = readln().toInt()
                val service = services.find { it.serviceId == id }

                if (service != null) {
                    service.show()
                } else {
                    println("Service not found.")
                }
            }

            4 -> {
                print("Enter Service ID to update: ")
                val id = readln().toInt()
                val service = services.find { it.serviceId == id }

                if (service != null) {
                    println("Enter the new service details:")
                    service.input()
                    println("Service updated successfully!")
                } else {
                    println("Service not found.")
                }
            }

            5 -> {
                print("Enter Service ID to delete: ")
                val id = readln().toInt()
                val service = services.find { it.serviceId == id }

                if (service != null) {
                    services.remove(service)
                    println("Service deleted successfully!")
                } else {
                    println("Service not found.")
                }
            }

            6 -> println("Thank you!")

            else -> println("Invalid choice. Please try again.")
        }
    } while (choice != 6)
}