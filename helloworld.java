public class helloworld {
	public static void main(String[] args) {
		int year = java.time.Year.now().getValue();
		java.time.LocalDate date = java.time.LocalDate.of(year, 2, 11);
		java.time.format.TextStyle style = java.time.format.TextStyle.FULL;
		java.util.Locale locale = java.util.Locale.getDefault();

		System.out.println("Info for " + date.format(java.time.format.DateTimeFormatter.ofPattern("dd MMMM yyyy")));
		System.out.println("Day of week: " + date.getDayOfWeek().getDisplayName(style, locale));
		System.out.println("Day of year: " + date.getDayOfYear());
		System.out.println("Is leap year: " + date.isLeapYear());
		System.out.println("ISO week of year: " + date.get(java.time.temporal.IsoFields.WEEK_OF_WEEK_BASED_YEAR));
	}

}
