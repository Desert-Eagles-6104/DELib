package frc.DELib26.util.dashboard;

import org.wpilib.networktables.NetworkTableEntry;
import org.wpilib.networktables.NetworkTableInstance;
import org.wpilib.tunable.Selectable;
import org.wpilib.tunable.Tunables;
import org.wpilib.command2.Command;
import org.wpilib.command2.button.Trigger;
import frc.DELib26.booleanUtil.ChangeDetectorBoolean;

public class DashboardUtils {
    public static final String DEFAULT_DASHBOARD_TABLE = "SmartDashboard";

    private static NetworkTableEntry getEntry(String key) {
        return NetworkTableInstance.getDefault()
            .getTable(DEFAULT_DASHBOARD_TABLE)
            .getEntry(key);
    }

    private static void persist(String key, boolean persistent) {
        if (persistent) {
            getEntry(key).setPersistent();
        }
    }

    public static double getNumber(String key, double defaultValue) {
        return getEntry(key).getDouble(defaultValue);
    }

    public static Trigger registerTrigger(String key, boolean defaultValue) {
        getEntry(key).setDefaultBoolean(defaultValue);
        return new Trigger(() -> getEntry(key).getBoolean(defaultValue));
    }

    public static Trigger registerTriggerOnChange(String key, Double defaultValue) {
        getEntry(key).setDefaultDouble(defaultValue);

        ChangeDetectorBoolean<Double> detector =
            new ChangeDetectorBoolean<>(defaultValue);

        return new Trigger(() -> detector.hasChanged(getNumber(key, defaultValue)));
    }

    public static void setData(String key, Command value) {
        Tunables.publish(key, value);
    }

    public static <T> void setData(
            String key, Selectable<T> chooser, boolean isPersistent) {

        if (isPersistent) {
            throw new UnsupportedOperationException(
                "Persistent Selectable requires selection-topic persistence"
            );
        }

        Tunables.publish(key, chooser);
    }

    public static void setData(String key, double value, boolean isPersistent) {
        getEntry(key).setDouble(value);
        persist(key, isPersistent);
    }

    public static void setDefaultData(String key, double value, boolean isPersistent) {
        getEntry(key).setDefaultDouble(value);
        persist(key, isPersistent);
    }

    public static void setData(String key, double[] value, boolean isPersistent) {
        getEntry(key).setDoubleArray(value);
        persist(key, isPersistent);
    }

    public static void setDefaultData(String key, double[] value, boolean isPersistent) {
        getEntry(key).setDefaultDoubleArray(value);
        persist(key, isPersistent);
    }

    public static void setData(String key, boolean value, boolean isPersistent) {
        getEntry(key).setBoolean(value);
        persist(key, isPersistent);
    }

    public static void setDefaultData(String key, boolean value, boolean isPersistent) {
        getEntry(key).setDefaultBoolean(value);
        persist(key, isPersistent);
    }

    public static void setData(String key, String value, boolean isPersistent) {
        getEntry(key).setString(value);
        persist(key, isPersistent);
    }

    public static void setDefaultData(String key, String value, boolean isPersistent) {
        getEntry(key).setDefaultString(value);
        persist(key, isPersistent);
    }
}