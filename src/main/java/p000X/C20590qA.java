package p000X;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: X.0qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20590qA {
    public static C20590qA A03;
    public int A00;
    public C0v3 A01;
    public boolean A02;

    public static synchronized void A00(C0v3 c0v3) {
        if (A03 == null) {
            C20590qA c20590qA = new C20590qA();
            c20590qA.A00 = 0;
            c20590qA.A02 = false;
            c20590qA.A01 = c0v3;
            A03 = c20590qA;
        }
    }

    public int A01() {
        int i;
        File fileA03;
        if (this.A02) {
            return this.A00;
        }
        synchronized (this) {
            if (this.A02) {
                i = this.A00;
            } else {
                this.A02 = true;
                C0v3 c0v3 = this.A01;
                if (c0v3 != null && (fileA03 = c0v3.A03(c0v3.A07)) != null) {
                    File fileA0F = AnonymousClass001.A0F(fileA03, "critical_suppl_startup_prop.txt");
                    Properties properties = new Properties();
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA0F));
                        try {
                            properties.load(bufferedInputStream);
                            String property = properties.getProperty("pid");
                            i = property != null ? Integer.parseInt(property) : 0;
                            bufferedInputStream.close();
                        } catch (Throwable th) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    } catch (IOException | NumberFormatException e) {
                        AbstractC23000uN.A00().C3q("PrevSessPrevPID", e, null);
                        C18960nH.A0I("lacrima", "Error getting previous process id", e);
                    }
                }
                this.A00 = i;
            }
        }
        return i;
    }
}
