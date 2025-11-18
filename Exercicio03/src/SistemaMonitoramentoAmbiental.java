public class SistemaMonitoramentoAmbiental {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE MONITORAMENTO AMBIENTAL - PADRÃO OBSERVER     ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        // Criar sensores em diferentes regiões
        SensorTemperatura tempNorte = new SensorTemperatura("Região Norte");
        SensorUmidade umidSul = new SensorUmidade("Região Sul");
        SensorPoluicao poluicaoLeste = new SensorPoluicao("Região Leste");

        // Criar módulos observadores
        PainelControle painel = new PainelControle("Principal");
        ModuloAlertas alertas = new ModuloAlertas();
        RegistroHistorico historico = new RegistroHistorico();
        ModuloEstatisticas estatisticas = new ModuloEstatisticas();

        System.out.println("═══ FASE 1: Registrando Observadores ═══\n");

        // Registrar observadores nos sensores
        tempNorte.registrarObservador(painel);
        tempNorte.registrarObservador(alertas);
        tempNorte.registrarObservador(historico);
        tempNorte.registrarObservador(estatisticas);

        umidSul.registrarObservador(painel);
        umidSul.registrarObservador(alertas);
        umidSul.registrarObservador(historico);

        poluicaoLeste.registrarObservador(painel);
        poluicaoLeste.registrarObservador(alertas);
        poluicaoLeste.registrarObservador(historico);
        poluicaoLeste.registrarObservador(estatisticas);

        System.out.println("\n═══ FASE 2: Simulando Leituras dos Sensores ═══");

        // Simular atualizações dos sensores
        tempNorte.atualizarValor(28.5);
        umidSul.atualizarValor(65.0);
        poluicaoLeste.atualizarValor(95.0);

        tempNorte.atualizarValor(32.0);
        tempNorte.atualizarValor(37.5); // Deve gerar alerta

        umidSul.atualizarValor(85.0); // Deve gerar alerta
        poluicaoLeste.atualizarValor(160.0); // Deve gerar alerta

        System.out.println("\n═══ FASE 3: Exibindo Relatórios ═══");

        painel.exibirResumo();
        historico.exibirHistorico(5);
        estatisticas.exibirEstatisticas();

        System.out.println("\n═══ FASE 4: Demonstrando Baixo Acoplamento ═══\n");
        System.out.println("Removendo módulo de alertas do sensor de temperatura...");
        tempNorte.removerObservador(alertas);

        tempNorte.atualizarValor(40.0); // Não gerará alerta

        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  DEMONSTRAÇÃO CONCLUÍDA                                    ║");
        System.out.println("║  ✓ Múltiplos observadores notificados automaticamente     ║");
        System.out.println("║  ✓ Baixo acoplamento entre sensores e módulos             ║");
        System.out.println("║  ✓ Novos módulos adicionados sem alterar código existente ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
    }
}
