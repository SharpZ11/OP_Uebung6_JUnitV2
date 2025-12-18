package writers;

public class ConcreteWriterCreator extends WriterCreator {

	@Override
	public WriterProduct factoryMethod(String typ) {
		if (typ == "txt") {
			return new ConcreteTxtWriterProduct();
		} else {
			return new ConcreteKonsoleWriterProduct();

		}

	}
}