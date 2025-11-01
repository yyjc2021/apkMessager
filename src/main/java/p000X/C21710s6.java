package p000X;

import android.app.Application;
import java.util.List;

/* renamed from: X.0s6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21710s6 {
    public List A00 = AnonymousClass001.A0t();
    public final Application A01;

    public void A00(C20970qr c20970qr, Integer num) {
        String str;
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
                str = "STARTUP";
                break;
            case 1:
                str = "LIFECYCLE";
                break;
            case 2:
                str = "JAVA_DETECT";
                break;
            case 3:
                str = "JAVA_APP_DEATH";
                break;
            case 4:
                str = "NATIVE";
                break;
            case 5:
                str = "ANR_DETECT";
                break;
            case 6:
                str = "ANR_APP_DEATH";
                break;
            case 7:
                str = "JAVASCRIPT";
                break;
            case 8:
                str = "SOFT_ERRORS";
                break;
            case 9:
                str = "UNEXPLAINED";
                break;
            case 10:
                str = "LATE_STARTUP";
                break;
            case 11:
                str = "AFTER_STARTUP";
                break;
            case 12:
                str = "MEMORY_SNAPSHOT";
                break;
            case 13:
                str = "CRASH_LOOP";
                break;
            default:
                str = "BACKGROUND";
                break;
        }
        AbstractC11170Te.A02(AbstractC10760Rg.A0Z("MainAddOnConfig.processAddOns.", str), -734362632);
        try {
            for (InterfaceC21720s7 interfaceC21720s7 : this.A00) {
                try {
                    interfaceC21720s7.A7l(c20970qr, num);
                } catch (Throwable th) {
                    C18960nH.A0L("Lacrima", "Add on error: %s", th, AnonymousClass001.A0X(interfaceC21720s7));
                    AbstractC23000uN.A00().C3q("AddOnAddToDetectorConfig", th, null);
                }
            }
            AbstractC11170Te.A00(1711614192);
        } catch (Throwable th2) {
            AbstractC11170Te.A00(1600464635);
            throw th2;
        }
    }

    public C21710s6(Application application) {
        this.A01 = application;
    }
}
