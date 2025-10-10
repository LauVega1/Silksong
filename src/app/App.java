package app;

import decorator.*;
import entidades.Enemigo;
import entidades.Hornet;
import factoryMethod.*;
import strategy.*;

public class App {
	public static void main(String[] args) {
		System.out.println("=".repeat(60));
		System.out.println("🕷️  HORNET - SISTEMA DE COMBATE");
		System.out.println("=".repeat(60));

		// Crear a Hornet
		Hornet hornet = new Hornet("Hornet", 100, 15);
		System.out.println("\n✨ Hornet ha despertado en el reino en ruinas");
		System.out.println("❤️  Vida: " + hornet.getVidaActual() + "/" + hornet.getVidaMaxima());
		System.out.println("⚔️  Daño base: " + hornet.getDanoBase());

		// Equipar ítems de ataque (Strategy Pattern)
		System.out.println("\n" + "=".repeat(60));
		System.out.println("🎒 EQUIPANDO ÍTEMS");
		System.out.println("=".repeat(60));

		EstrategiaAtaque pedernal = new AtaquePedernal();
		hornet.equiparAtaque(pedernal);
		System.out.println("🔥 Hornet equipa: Pedernal (Ataque de fuego - x2 daño)");

		// Equipar ítems adicionales (Decorator Pattern)
		System.out.println("\n📿 Hornet equipa: Brazalete con púas (x2 daño dado/recibido)");
		hornet = new BrazaleteConPuas(hornet);

		System.out.println("🎲 Hornet equipa: Dados de magnetita (1/7 esquiva)");
		hornet = new DadosMagnetita(hornet);

		// Crear factory del bioma Cloaca
		System.out.println("\n" + "=".repeat(60));
		System.out.println("🏭 CREANDO ENEMIGOS - BIOMA: CLOACA");
		System.out.println("=".repeat(60));

		FactoryEnemigos factoryCloaca = new FactoryCloacas();

		Enemigo enemigo1 = factoryCloaca.crearEnemigo(TipoEnemigo.TRIVIAL);
		System.out.println("👾 Enemigo 1: " + enemigo1.getNombre() + " | Vida: " + enemigo1.getVidaMaxima()
				+ " | Daño: " + enemigo1.getDano());

		Enemigo enemigo2 = factoryCloaca.crearEnemigo(TipoEnemigo.TANQUE);
		System.out.println("👾 Enemigo 2: " + enemigo2.getNombre() + " | Vida: " + enemigo2.getVidaMaxima()
				+ " | Daño: " + enemigo2.getDano());

		// COMBATE 1: Hornet vs Enemigo Trivial
		System.out.println("\n" + "=".repeat(60));
		System.out.println("⚔️  COMBATE 1: Hornet vs " + enemigo1.getNombre());
		System.out.println("=".repeat(60));

		while (enemigo1.estaVivo() && hornet.getVidaActual() > 0) {
			;
			System.out.println("\n--- Turno de Hornet ---");
			hornet.atacar(enemigo1);

			if (!enemigo1.estaVivo())
				break;

			System.out.println("\n--- Turno de " + enemigo1.getNombre() + " ---");
			enemigo1.atacar(hornet);

			System.out.println("\n📊 Estado actual:");
			System.out.println("   Hornet: " + hornet.getVidaActual() + "/" + hornet.getVidaMaxima() + " HP");
			System.out.println("   " + enemigo1.getNombre() + ": " + enemigo1.getVidaActual() + "/"
					+ enemigo1.getVidaMaxima() + " HP");
		}

		if (!hornet.estaViva()) {
			System.out.println("\n💀 Hornet ha sido derrotada...");
			return;
		}

		System.out.println("\n🎉 ¡Victoria! Hornet derrota a " + enemigo1.getNombre());

		// Cambiar estrategia de ataque
		System.out.println("\n" + "=".repeat(60));
		System.out.println("🔄 CAMBIANDO ESTRATEGIA");
		System.out.println("=".repeat(60));

		EstrategiaAtaque ajoVampiro = new AtaqueAjoVampiro();
		hornet.equiparAtaque(ajoVampiro);
		System.out.println("🧛 Hornet equipa: Ajo Vampiro (Robo de vida)");

		// COMBATE 2: Hornet vs Enemigo Tanque
		System.out.println("\n" + "=".repeat(60));
		System.out.println("⚔️  COMBATE 2: Hornet vs " + enemigo2.getNombre());
		System.out.println("=".repeat(60));

		int turnos = 0;
		while (enemigo2.estaVivo() && hornet.getVidaActual() > 0 && turnos < 10) {
			turnos++;
			System.out.println("\n--- Turno " + turnos + " ---");

			System.out.println("Ataque de Hornet:");
			hornet.atacar(enemigo2);

			if (!enemigo2.estaVivo())
				break;

			System.out.println("\nAtaque de " + enemigo2.getNombre() + ":");
			enemigo2.atacar(hornet);

			System.out.println("\n📊 Estado actual:");
			System.out.println("   Hornet: " + hornet.getVidaActual() + "/" + hornet.getVidaMaxima() + " HP");
			System.out.println("   " + enemigo2.getNombre() + ": " + enemigo2.getVidaActual() + "/"
					+ enemigo2.getVidaMaxima() + " HP");
		}

		System.out.println("\n" + "=".repeat(60));
		if (enemigo2.estaVivo()) {
			System.out.println("⏱️  Combate finalizado (límite de turnos alcanzado)");
		} else {
			System.out.println("🎉 ¡VICTORIA TOTAL! Hornet ha derrotado a todos los enemigos");
		}
		System.out.println("=".repeat(60));

		System.out.println("\n📊 ESTADO FINAL DE HORNET:");
		System.out.println("   ❤️  Vida: " + hornet.getVidaActual() + "/" + hornet.getVidaMaxima());
		System.out.println("   ⚔️  Daño: " + hornet.getDanoBase());
	}
}
