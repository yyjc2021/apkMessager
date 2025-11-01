package p000X;

import com.facebook.common.mindeputils.IVerboseDebuggable;
import java.lang.reflect.Field;

/* renamed from: X.0fO */
/* loaded from: classes.dex */
public abstract class AbstractC15500fO implements IVerboseDebuggable {
    public static final C09990Nr A09 = C09990Nr.A00("ActivityLifecycleCode");
    public int A01;
    public final int A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public int A00 = -19842;
    public boolean A03 = false;
    public boolean A02 = false;

    public abstract Class A02(C15620fd c15620fd, C17140ji c17140ji);

    public abstract Field A03(C17140ji c17140ji, Class cls, String str);

    public static String A00(AbstractC15500fO abstractC15500fO) {
        String str;
        StringBuilder sbA0o = AnonymousClass001.A0o("Lifecycle ");
        sbA0o.append(AbstractC17840l7.A00(abstractC15500fO.A07));
        sbA0o.append(" Code: ");
        if (abstractC15500fO.A04()) {
            sbA0o.append(abstractC15500fO.A01());
            sbA0o.append(" ");
            if (!abstractC15500fO.A03 || abstractC15500fO.A00 == -19842) {
                if (abstractC15500fO.A02) {
                    str = abstractC15500fO.A01 != -19842 ? "sketchy" : "guessed";
                }
                sbA0o.append("<Needs Processing>");
            } else {
                str = "certain";
            }
            sbA0o.append(str);
        } else {
            if (abstractC15500fO.A02) {
                str = "Unknown";
                sbA0o.append(str);
            }
            sbA0o.append("<Needs Processing>");
        }
        return sbA0o.toString();
    }

    public final int A01() {
        int i = this.A00;
        if (i != -19842) {
            return i;
        }
        int i2 = this.A01;
        return i2 == -19842 ? this.A04 : i2;
    }

    public final boolean A04() {
        if (this.A01 == -19842) {
            return (this.A03 && this.A00 != -19842) || this.A04 != -19842;
        }
        return true;
    }

    public AbstractC15500fO(String str, int i, String str2, String str3, boolean z) {
        this.A07 = str;
        this.A04 = i;
        this.A06 = str2;
        this.A08 = z;
        this.A05 = str3;
        this.A01 = i;
    }

    public String toString() {
        return A00(this);
    }
}
