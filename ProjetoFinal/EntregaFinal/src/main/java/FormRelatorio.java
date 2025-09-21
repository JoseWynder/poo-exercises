// Nome: José Wynder - RA: 2649780;

import javax.swing.table.DefaultTableModel;

public class FormRelatorio extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormRelatorio.class.getName());
    
    private BdVeiculos locadora = BdVeiculos.geraLocadora();
    
    private static FormRelatorio formRelatorio;
    
    private FormRelatorio() {
        initComponents();
    }
    
    public static FormRelatorio getFormRelatorio(){
        if(formRelatorio == null){
            formRelatorio = new FormRelatorio();
        }
        return formRelatorio;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblVeic = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblVeic.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Placa", "Marca", "Modelo", "Ano", "Quilometragem", "Orgao Emissor", "Chassi"
            }
        ));
        jScrollPane1.setViewportView(tblVeic);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 923, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 492, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    public void listarTab(){
        DefaultTableModel modelo = (DefaultTableModel) tblVeic.getModel();
        
        int posLin = 0;
        modelo.setRowCount(posLin);
        
        for(Veiculo veic : locadora.consultarVeiculos()){
            modelo.insertRow(posLin, new Object[]{veic.getPlaca(), veic.getMarca(), veic.getModelo(), veic.getAno(), veic.getQuilometragem(), veic.getDocumento().getOrgaoEmissor(), veic.getDocumento().getChassi()});
            posLin++;
        }
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblVeic;
    // End of variables declaration//GEN-END:variables
}
