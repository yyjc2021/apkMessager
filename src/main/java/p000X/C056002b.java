package p000X;

import android.content.Context;
import android.util.Log;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: X.02b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C056002b {
    public static C056002b A2a;
    public static Field[] A2b;
    public static final Object A2c = new Object();
    public boolean A18 = false;
    public boolean A0z = false;
    public boolean A10 = false;
    public boolean A0y = false;
    public boolean A0v = false;
    public int A0E = 0;
    public double A01 = 0.0d;
    public boolean A0w = false;
    public int A0F = 0;
    public double A02 = 0.0d;
    public boolean A0x = false;
    public int A0G = 0;
    public double A03 = 0.0d;
    public boolean A2Z = false;
    public int A0n = 0;
    public double A09 = 0.0d;
    public boolean A26 = false;
    public int A0X = 0;
    public double A07 = 0.0d;
    public boolean A2D = false;
    public int A0b = 0;
    public double A08 = 0.0d;
    public boolean A1G = false;
    public int A0O = 0;
    public double A04 = 0.0d;
    public boolean A0u = false;
    public int A0D = 0;
    public double A00 = 0.0d;
    public boolean A2U = false;
    public boolean A2T = false;
    public boolean A17 = false;
    public boolean A16 = false;
    public boolean A2R = false;
    public boolean A2H = false;
    public boolean A2N = false;
    public int A0k = 0;
    public boolean A2Q = false;
    public int A0l = 0;
    public boolean A2I = false;
    public int A0f = 0;
    public boolean A2L = false;
    public int A0i = 0;
    public boolean A2K = false;
    public int A0h = 0;
    public boolean A2M = false;
    public int A0j = 0;
    public boolean A2J = false;
    public int A0g = 0;
    public boolean A2P = false;
    public boolean A2O = false;
    public boolean A2G = false;
    public boolean A1g = false;
    public boolean A19 = false;
    public boolean A1b = false;
    public boolean A1f = false;
    public boolean A2V = false;
    public boolean A1K = false;
    public boolean A1Z = false;
    public boolean A1j = false;
    public boolean A1W = false;
    public boolean A1X = false;
    public boolean A1O = false;
    public boolean A1V = false;
    public boolean A1h = false;
    public boolean A1I = false;
    public boolean A1c = false;
    public boolean A1l = false;
    public boolean A1Y = false;
    public boolean A1k = false;
    public boolean A1J = false;
    public boolean A1e = false;
    public boolean A1m = false;
    public double A05 = 0.0d;
    public boolean A1d = false;
    public int A0P = 9;
    public int A0Q = 1;
    public boolean A1U = false;
    public boolean A1M = false;
    public boolean A1L = false;
    public boolean A1P = false;
    public boolean A1S = false;
    public boolean A1a = false;
    public boolean A1R = false;
    public boolean A1Q = false;
    public boolean A1H = false;
    public boolean A1i = false;
    public boolean A1T = false;
    public boolean A1N = false;
    public boolean A2W = false;
    public double A06 = 0.0d;
    public boolean A1t = false;
    public int A0S = 0;
    public boolean A1r = false;
    public int A0R = 0;
    public boolean A1s = false;
    public long A0o = 0;
    public boolean A1q = false;
    public float A0A = 0.0f;
    public boolean A1x = false;
    public float A0C = 0.0f;
    public boolean A1w = false;
    public float A0B = 0.0f;
    public boolean A1v = false;
    public boolean A1u = false;
    public boolean A2C = false;
    public boolean A2A = false;
    public boolean A2B = false;
    public int A0a = 0;
    public boolean A29 = false;
    public int A0Z = 0;
    public boolean A28 = false;
    public int A0Y = 0;
    public boolean A0s = false;
    public boolean A27 = false;
    public boolean A11 = false;
    public int A0e = 0;
    public boolean A12 = false;
    public int A0m = 0;
    public boolean A2S = false;
    public boolean A0p = false;
    public boolean A0t = false;
    public boolean A14 = false;
    public boolean A0r = false;
    public boolean A0q = false;
    public boolean A2E = false;
    public int A0c = 0;
    public boolean A2F = false;
    public int A0d = 0;
    public boolean A15 = false;
    public boolean A2Y = false;
    public boolean A1F = false;
    public int A0N = 0;
    public int A0H = 0;
    public int A0M = 10;
    public int A0I = 0;
    public int A0J = 0;
    public int A0L = 0;
    public int A0K = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
    public boolean A1A = false;
    public boolean A1B = false;
    public boolean A13 = false;
    public boolean A20 = false;
    public boolean A1y = false;
    public boolean A22 = false;
    public boolean A24 = false;
    public int A0W = 0;
    public int A0U = 0;
    public boolean A1C = false;
    public boolean A21 = false;
    public boolean A1z = false;
    public boolean A23 = false;
    public boolean A25 = false;
    public int A0V = 0;
    public int A0T = 0;
    public boolean A1n = false;
    public boolean A1o = false;
    public boolean A2X = false;
    public boolean A1D = false;
    public boolean A1E = false;
    public boolean A1p = false;

    public static C056002b A00(Context context) {
        C056002b c056002b;
        DataInputStream dataInputStream;
        if (A2a == null) {
            synchronized (A2c) {
                if (A2a == null) {
                    if (!A01(context).exists()) {
                        try {
                            c056002b = new C056002b();
                            try {
                                try {
                                    try {
                                        dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(context.getFileStreamPath("risky_startup_config"))));
                                    } catch (EOFException e) {
                                        e.getMessage();
                                    }
                                } catch (FileNotFoundException unused) {
                                    Log.e("RiskyStartupConfig", "Config not found, using default values. This likely means that this is a fresh install, data was cleared, or that the prior startup attempt crashed.");
                                }
                            } catch (IOException e2) {
                                Log.e("RiskyStartupConfig", "Failed to read risky config, some values left unset", e2);
                            }
                            try {
                                c056002b.A18 = dataInputStream.readBoolean();
                                c056002b.A0z = dataInputStream.readBoolean();
                                c056002b.A10 = dataInputStream.readBoolean();
                                c056002b.A0y = dataInputStream.readBoolean();
                                c056002b.A0v = dataInputStream.readBoolean();
                                c056002b.A0E = dataInputStream.readInt();
                                c056002b.A0w = dataInputStream.readBoolean();
                                c056002b.A0F = dataInputStream.readInt();
                                c056002b.A0x = dataInputStream.readBoolean();
                                c056002b.A0G = dataInputStream.readInt();
                                c056002b.A2Z = dataInputStream.readBoolean();
                                c056002b.A0n = dataInputStream.readInt();
                                c056002b.A26 = dataInputStream.readBoolean();
                                c056002b.A0X = dataInputStream.readInt();
                                c056002b.A2D = dataInputStream.readBoolean();
                                c056002b.A0b = dataInputStream.readInt();
                                c056002b.A1G = dataInputStream.readBoolean();
                                c056002b.A0O = dataInputStream.readInt();
                                c056002b.A0u = dataInputStream.readBoolean();
                                c056002b.A0D = dataInputStream.readInt();
                                c056002b.A2U = dataInputStream.readBoolean();
                                c056002b.A2T = dataInputStream.readBoolean();
                                c056002b.A17 = dataInputStream.readBoolean();
                                c056002b.A16 = dataInputStream.readBoolean();
                                c056002b.A2R = dataInputStream.readBoolean();
                                c056002b.A2H = dataInputStream.readBoolean();
                                c056002b.A2N = dataInputStream.readBoolean();
                                c056002b.A0k = dataInputStream.readInt();
                                c056002b.A2Q = dataInputStream.readBoolean();
                                c056002b.A0l = dataInputStream.readInt();
                                c056002b.A2I = dataInputStream.readBoolean();
                                c056002b.A0f = dataInputStream.readInt();
                                c056002b.A2L = dataInputStream.readBoolean();
                                c056002b.A0i = dataInputStream.readInt();
                                c056002b.A2K = dataInputStream.readBoolean();
                                c056002b.A0h = dataInputStream.readInt();
                                c056002b.A2M = dataInputStream.readBoolean();
                                c056002b.A0j = dataInputStream.readInt();
                                c056002b.A2J = dataInputStream.readBoolean();
                                c056002b.A0g = dataInputStream.readInt();
                                c056002b.A2P = dataInputStream.readBoolean();
                                c056002b.A2O = dataInputStream.readBoolean();
                                c056002b.A2G = dataInputStream.readBoolean();
                                c056002b.A1g = dataInputStream.readBoolean();
                                c056002b.A01 = dataInputStream.readDouble();
                                c056002b.A02 = dataInputStream.readDouble();
                                c056002b.A03 = dataInputStream.readDouble();
                                c056002b.A09 = dataInputStream.readDouble();
                                c056002b.A07 = dataInputStream.readDouble();
                                c056002b.A08 = dataInputStream.readDouble();
                                c056002b.A04 = dataInputStream.readDouble();
                                c056002b.A00 = dataInputStream.readDouble();
                                c056002b.A19 = dataInputStream.readBoolean();
                                c056002b.A1b = dataInputStream.readBoolean();
                                c056002b.A1f = dataInputStream.readBoolean();
                                c056002b.A2V = dataInputStream.readBoolean();
                                c056002b.A1K = dataInputStream.readBoolean();
                                c056002b.A1Z = dataInputStream.readBoolean();
                                c056002b.A1j = dataInputStream.readBoolean();
                                c056002b.A1W = dataInputStream.readBoolean();
                                c056002b.A1X = dataInputStream.readBoolean();
                                c056002b.A1O = dataInputStream.readBoolean();
                                c056002b.A1V = dataInputStream.readBoolean();
                                c056002b.A1h = dataInputStream.readBoolean();
                                c056002b.A1I = dataInputStream.readBoolean();
                                c056002b.A1c = dataInputStream.readBoolean();
                                c056002b.A1l = dataInputStream.readBoolean();
                                c056002b.A1Y = dataInputStream.readBoolean();
                                c056002b.A1k = dataInputStream.readBoolean();
                                c056002b.A1J = dataInputStream.readBoolean();
                                c056002b.A1e = dataInputStream.readBoolean();
                                c056002b.A1m = dataInputStream.readBoolean();
                                c056002b.A05 = dataInputStream.readDouble();
                                c056002b.A1d = dataInputStream.readBoolean();
                                c056002b.A0P = dataInputStream.readInt();
                                c056002b.A0Q = dataInputStream.readInt();
                                c056002b.A1U = dataInputStream.readBoolean();
                                c056002b.A1M = dataInputStream.readBoolean();
                                c056002b.A1L = dataInputStream.readBoolean();
                                c056002b.A1P = dataInputStream.readBoolean();
                                c056002b.A1S = dataInputStream.readBoolean();
                                c056002b.A1a = dataInputStream.readBoolean();
                                c056002b.A1R = dataInputStream.readBoolean();
                                c056002b.A1Q = dataInputStream.readBoolean();
                                c056002b.A1H = dataInputStream.readBoolean();
                                c056002b.A1i = dataInputStream.readBoolean();
                                c056002b.A1T = dataInputStream.readBoolean();
                                c056002b.A1N = dataInputStream.readBoolean();
                                c056002b.A2W = dataInputStream.readBoolean();
                                c056002b.A06 = dataInputStream.readDouble();
                                c056002b.A1t = dataInputStream.readBoolean();
                                c056002b.A0S = dataInputStream.readInt();
                                c056002b.A1r = dataInputStream.readBoolean();
                                c056002b.A0R = dataInputStream.readInt();
                                c056002b.A1s = dataInputStream.readBoolean();
                                c056002b.A0o = dataInputStream.readLong();
                                c056002b.A1q = dataInputStream.readBoolean();
                                c056002b.A0A = dataInputStream.readFloat();
                                c056002b.A1x = dataInputStream.readBoolean();
                                c056002b.A0C = dataInputStream.readFloat();
                                c056002b.A1w = dataInputStream.readBoolean();
                                c056002b.A0B = dataInputStream.readFloat();
                                c056002b.A1v = dataInputStream.readBoolean();
                                c056002b.A1u = dataInputStream.readBoolean();
                                c056002b.A2C = dataInputStream.readBoolean();
                                c056002b.A2A = dataInputStream.readBoolean();
                                c056002b.A2B = dataInputStream.readBoolean();
                                c056002b.A0a = dataInputStream.readInt();
                                c056002b.A29 = dataInputStream.readBoolean();
                                c056002b.A0Z = dataInputStream.readInt();
                                c056002b.A28 = dataInputStream.readBoolean();
                                c056002b.A0Y = dataInputStream.readInt();
                                c056002b.A0s = dataInputStream.readBoolean();
                                c056002b.A27 = dataInputStream.readBoolean();
                                c056002b.A11 = dataInputStream.readBoolean();
                                c056002b.A0e = dataInputStream.readInt();
                                c056002b.A12 = dataInputStream.readBoolean();
                                c056002b.A0m = dataInputStream.readInt();
                                c056002b.A2S = dataInputStream.readBoolean();
                                c056002b.A0p = dataInputStream.readBoolean();
                                c056002b.A0t = dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                c056002b.A14 = dataInputStream.readBoolean();
                                c056002b.A0r = dataInputStream.readBoolean();
                                c056002b.A0q = dataInputStream.readBoolean();
                                c056002b.A2E = dataInputStream.readBoolean();
                                c056002b.A0c = dataInputStream.readInt();
                                c056002b.A2F = dataInputStream.readBoolean();
                                c056002b.A0d = dataInputStream.readInt();
                                c056002b.A15 = dataInputStream.readBoolean();
                                c056002b.A2Y = dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                c056002b.A1F = dataInputStream.readBoolean();
                                c056002b.A0N = dataInputStream.readInt();
                                c056002b.A0H = dataInputStream.readInt();
                                c056002b.A0M = dataInputStream.readInt();
                                c056002b.A0I = dataInputStream.readInt();
                                c056002b.A0J = dataInputStream.readInt();
                                c056002b.A0L = dataInputStream.readInt();
                                c056002b.A0K = dataInputStream.readInt();
                                c056002b.A1A = dataInputStream.readBoolean();
                                c056002b.A1B = dataInputStream.readBoolean();
                                dataInputStream.readInt();
                                dataInputStream.readBoolean();
                                dataInputStream.readInt();
                                dataInputStream.readInt();
                                dataInputStream.readInt();
                                dataInputStream.readBoolean();
                                dataInputStream.readInt();
                                dataInputStream.readBoolean();
                                c056002b.A13 = dataInputStream.readBoolean();
                                c056002b.A20 = dataInputStream.readBoolean();
                                c056002b.A1y = dataInputStream.readBoolean();
                                c056002b.A22 = dataInputStream.readBoolean();
                                c056002b.A24 = dataInputStream.readBoolean();
                                c056002b.A0W = dataInputStream.readInt();
                                c056002b.A0U = dataInputStream.readInt();
                                c056002b.A1C = dataInputStream.readBoolean();
                                c056002b.A21 = dataInputStream.readBoolean();
                                c056002b.A1z = dataInputStream.readBoolean();
                                c056002b.A23 = dataInputStream.readBoolean();
                                c056002b.A25 = dataInputStream.readBoolean();
                                c056002b.A0V = dataInputStream.readInt();
                                c056002b.A0T = dataInputStream.readInt();
                                c056002b.A1n = dataInputStream.readBoolean();
                                c056002b.A1o = dataInputStream.readBoolean();
                                c056002b.A2X = dataInputStream.readBoolean();
                                c056002b.A1D = dataInputStream.readBoolean();
                                c056002b.A1E = dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                dataInputStream.readBoolean();
                                dataInputStream.readInt();
                                c056002b.A1p = dataInputStream.readBoolean();
                                dataInputStream.close();
                                A02(context);
                            } catch (Throwable th) {
                                try {
                                    dataInputStream.close();
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            A02(context);
                            throw th3;
                        }
                    } else {
                        c056002b = new C056002b();
                    }
                    A2a = c056002b;
                }
            }
        }
        C056002b c056002b2 = A2a;
        if (c056002b2 != null) {
            return c056002b2;
        }
        C0OO.A00(c056002b2);
        throw C0RU.createAndThrow();
    }

    public static void A02(Context context) {
        File fileA01 = A01(context);
        if (fileA01.exists()) {
            return;
        }
        try {
            if (fileA01.createNewFile()) {
                return;
            }
            Log.w("RiskyStartupConfig", String.format("Could not create has read marker file for %s", fileA01.getName()));
        } catch (IOException e) {
            Log.e("RiskyStartupConfig", String.format("Error creating has read marker file for %s", fileA01.getName()), e);
        }
    }

    public static Field[] A04() throws SecurityException {
        Field[] fieldArr = A2b;
        if (fieldArr != null) {
            return fieldArr;
        }
        Field[] declaredFields = C056002b.class.getDeclaredFields();
        ArrayList arrayList = new ArrayList(declaredFields.length);
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 8) != 8) {
                Class<?> type = field.getType();
                if (type.isPrimitive() || String.class.isAssignableFrom(type)) {
                    field.setAccessible(true);
                    arrayList.add(field);
                } else {
                    type.isPrimitive();
                    String.class.isAssignableFrom(type);
                }
            }
        }
        Collections.sort(arrayList, new C270317m(2));
        Field[] fieldArr2 = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
        A2b = fieldArr2;
        return fieldArr2;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C056002b)) {
            return false;
        }
        return Arrays.deepEquals(A03(this), A03(obj));
    }

    public static File A01(Context context) {
        C17890lF c17890lFA00 = C17890lF.A00();
        return new File(AbstractC14970eT.A00(context, 1832390025), AbstractC10760Rg.A0Z("RSC_READ_", (c17890lFA00 == null || c17890lFA00.A05()) ? "#MAIN#" : c17890lFA00.A04()));
    }

    public static Object[] A03(Object obj) throws SecurityException {
        Field[] fieldArrA04 = A04();
        int length = fieldArrA04.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            try {
                objArr[i] = fieldArrA04[i].get(obj);
            } catch (IllegalAccessException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        return objArr;
    }

    public int hashCode() {
        return Arrays.deepHashCode(A03(this));
    }

    public String toString() throws SecurityException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        try {
            sbA0k.append('[');
            sbA0k.append('\n');
            for (Field field : A04()) {
                sbA0k.append('\t');
                sbA0k.append(field.getName());
                sbA0k.append(": ");
                sbA0k.append(field.get(this));
                sbA0k.append('\n');
            }
            sbA0k.append(']');
            return sbA0k.toString();
        } catch (IllegalAccessException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
