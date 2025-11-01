package p000X;

import android.os.Build;
import java.util.Set;

/* renamed from: X.NdH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48915NdH implements ORC {
    public static final Set A02 = AnonymousClass001.A0x();
    public final String A00;
    public final String A01;

    public AbstractC48915NdH(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
        A02.add(this);
    }

    public boolean A00() {
        if (this instanceof LMT) {
            return false;
        }
        if (this instanceof LMW) {
            return true;
        }
        boolean z = this instanceof LMV;
        return true;
    }

    public boolean A01() {
        Set set = AbstractC47466Mib.A00;
        String str = this.A01;
        if (set.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        return ("eng".equals(str2) || "userdebug".equals(str2)) && set.contains(AbstractC10760Rg.A0Z(str, ":dev"));
    }
}
