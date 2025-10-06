package parte1;

import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaqueContundente implements EstrategiaAtaque {

	@Override
	public double calcularAtaque(double danoBase) {
		return danoBase;
	}

	@Override
	public void realizarDano(double danoARealizar, Enemigo enemigo, Hornet hornet) {
		hornet.recibirDano(danoARealizar);
		hornet.cambiarEstado(TipoEstado.ATURDIDO);
	}

}
