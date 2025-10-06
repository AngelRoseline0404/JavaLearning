package Learning;

class File{
	int num;
	
	public void getFile() {
		System.out.println("File");
	}
	
	class ConfigFile{
		public void getConfigFile() {
			System.out.println("Config File");
		}
	}
}
public class InnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File f = new File();
		f.getFile();

		File.ConfigFile cf = f.new ConfigFile();
		cf.getConfigFile();
	}

}
