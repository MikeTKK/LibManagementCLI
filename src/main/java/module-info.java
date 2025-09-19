// Definizione del modulo

module LibManagementCLI { 

    // Dipendenze del modulo
    
    exports com.msan.libmanagementcli.model;
    exports com.msan.libmanagementcli.service; // Se l'interfaccia SortStrategy è qui e usata esternamente
    exports com.msan.libmanagementcli.dao;     // Per l'interfaccia StorageService
    exports com.msan.libmanagementcli.exceptions;
    

    // Apre i package ai framework di test per l'accesso riflessivo 
    opens com.msan.libmanagementcli.model to org.junit.platform.commons, org.mockito;
    opens com.msan.libmanagementcli.factory to org.junit.platform.commons, org.mockito;
    opens com.msan.libmanagementcli.service to org.junit.platform.commons, org.mockito;
    opens com.msan.libmanagementcli.dao to org.junit.platform.commons, org.mockito;
    opens com.msan.libmanagementcli.utils to org.junit.platform.commons, org.mockito;
    opens com.msan.libmanagementcli.exceptions to org.junit.platform.commons, org.mockito;

}