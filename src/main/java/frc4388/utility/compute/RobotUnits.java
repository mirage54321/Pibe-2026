



package frc4388.utility.compute;




public class RobotUnits {
  

  
  public static double degreesToRadians(final double degrees) {return degrees * Math.PI / 180;}

  public static double radiansToDegrees(final double radians) {return radians / Math.PI * 180;}

  
  public static double falconTicksToRotations(final double ticks) {return ticks / 2048;}

  public static double falconRotationsToTicks(final double rotations) {return rotations * 2048;}

  
  public static double metersToFeet(final double meters) {return meters * 3.28084;}

  public static double feetToMeters(final double feet) {return feet / 3.28084;}
}