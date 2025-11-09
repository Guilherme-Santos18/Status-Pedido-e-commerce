package entities.enums;

public enum StatusPedido {

	PENDENTE {
		@Override
		public boolean podeMudarPara(StatusPedido novoStatus) {

			switch (novoStatus) {
			case APROVADO: {

				return true;
			}
			case CANCELADO: {
				return true;
			}
			default:
				return false;
			}
		}
	},

	APROVADO {
		public boolean podeMudarPara(StatusPedido novoStatus) {

			switch (novoStatus) {
			case EM_TRANSPORTE: {
				return true;
			}
			case CANCELADO: {
				return true;
			}
			default:
				return false;
			}

		}
	},
	EM_TRANSPORTE {

		@Override
		public boolean podeMudarPara(StatusPedido novoStatus) {

			switch (novoStatus) {

			case ENTREGUE: {
				return true;
			}
			default:
				return false;
			}

		}
	},
	ENTREGUE {
		@Override
		public boolean podeMudarPara(StatusPedido novoStatus) {
			return false;
			}
		},
	CANCELADO {
		@Override
		public boolean podeMudarPara(StatusPedido novoStatus) {
			return false;
		}
	};

	public abstract boolean podeMudarPara(StatusPedido novoStatus);
}
