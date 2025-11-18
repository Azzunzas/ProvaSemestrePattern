public class SistemaAntifraude {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║      SISTEMA ANTIFRAUDE - CHAIN OF RESPONSIBILITY         ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");

        // Criar verificadores
        VerificadorValorSuspeito verificadorValor = new VerificadorValorSuspeito(10, 10000);
        VerificadorGeolocalizacao verificadorGeo = new VerificadorGeolocalizacao();
        VerificadorHistoricoUsuario verificadorHistorico = new VerificadorHistoricoUsuario();
        VerificadorDispositivo verificadorDispositivo = new VerificadorDispositivo();

        // Criar cadeia básica
        CadeiaAntifraude cadeiaBasica = new CadeiaAntifraude("Verificação Padrão");
        cadeiaBasica.construirCadeia(
                verificadorValor,
                verificadorGeo,
                verificadorHistorico,
                verificadorDispositivo
        );

        System.out.println("\n═══ CENÁRIO 1: Transação Normal ═══");
        Transacao t1 = new Transacao("TX001", "USER123", 500, "Brasil - SP",
                "DEVICE-001", "COMPRA");
        cadeiaBasica.processar(t1);

        System.out.println("\n═══ CENÁRIO 2: Valor Suspeito (Falha na 1ª Verificação) ═══");
        Transacao t2 = new Transacao("TX002", "USER123", 15000, "Brasil - SP",
                "DEVICE-001", "COMPRA");
        cadeiaBasica.processar(t2);

        System.out.println("\n═══ CENÁRIO 3: Localização Restrita (Falha na 2ª Verificação) ═══");
        Transacao t3 = new Transacao("TX003", "USER123", 500, "País Restrito A",
                "DEVICE-001", "COMPRA");
        cadeiaBasica.processar(t3);

        System.out.println("\n═══ CENÁRIO 4: Usuário Novo + Alto Valor (Falha na 3ª Verificação) ═══");
        Transacao t4 = new Transacao("TX004", "USER_NOVO", 3000, "Brasil - RJ",
                "DEVICE-002", "COMPRA");
        cadeiaBasica.processar(t4);

        System.out.println("\n═══ CENÁRIO 5: Dispositivo Comprometido (Falha na 4ª Verificação) ═══");
        Transacao t5 = new Transacao("TX005", "USER123", 500, "Brasil - SP",
                "DEVICE-HACKED-001", "COMPRA");
        cadeiaBasica.processar(t5);

        // Demonstrar extensibilidade: adicionar novas verificações
        System.out.println("\n\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  DEMONSTRAÇÃO DE EXTENSIBILIDADE                          ║");
        System.out.println("║  Adicionando novas verificações sem modificar existentes  ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");

        // Criar cadeia estendida com novas verificações
        VerificadorHorarioSuspeito verificadorHorario = new VerificadorHorarioSuspeito();
        VerificadorTipoTransacao verificadorTipo = new VerificadorTipoTransacao();

        CadeiaAntifraude cadeiaEstendida = new CadeiaAntifraude("Verificação Estendida");
        cadeiaEstendida.construirCadeia(
                verificadorValor,
                verificadorGeo,
                verificadorHistorico,
                verificadorDispositivo,
                verificadorHorario,      // NOVA verificação
                verificadorTipo          // NOVA verificação
        );

        System.out.println("\n═══ CENÁRIO 6: Transação com Tipo Restrito ═══");
        Transacao t6 = new Transacao("TX006", "USER123", 6000, "Brasil - SP",
                "DEVICE-001", "CRIPTO");
        cadeiaEstendida.processar(t6);

        // Demonstrar reorganização da cadeia
        System.out.println("\n\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  REORGANIZAÇÃO DA CADEIA                                  ║");
        System.out.println("║  Verificações em ordem diferente                         ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");

        CadeiaAntifraude cadeiaReorganizada = new CadeiaAntifraude("Verificação Prioritária");
        cadeiaReorganizada.construirCadeia(
                verificadorDispositivo,  // Dispositivo primeiro (mais rápido)
                verificadorTipo,
                verificadorValor,
                verificadorGeo,
                verificadorHistorico
        );

        System.out.println("\n═══ CENÁRIO 7: Mesma transação, cadeia diferente ═══");
        Transacao t7 = new Transacao("TX007", "USER123", 500, "Brasil - SP",
                "DEVICE-HACKED-001", "COMPRA");
        cadeiaReorganizada.processar(t7);

        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  RESUMO DOS BENEFÍCIOS                                    ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  ✓ Novas verificações adicionadas sem modificar código   ║");
        System.out.println("║  ✓ Cadeia pode ser reorganizada dinamicamente            ║");
        System.out.println("║  ✓ Falha imediata ao detectar problema                   ║");
        System.out.println("║  ✓ Cada verificador é independente e testável            ║");
        System.out.println("║  ✓ Fácil manutenção e evolução do sistema                ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
    }
}


