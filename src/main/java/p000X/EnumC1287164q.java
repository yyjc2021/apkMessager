package p000X;

import android.graphics.Bitmap;
import android.os.Build;
import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* renamed from: X.64q */
/* loaded from: classes4.dex */
public final class EnumC1287164q extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1287164q[] A01;
    public static final EnumC1287164q A02;
    public static final EnumC1287164q A03;
    public static final EnumC1287164q A04;

    static {
        EnumC1287164q enumC1287164q = new EnumC1287164q("ARGB_8888", 0);
        A02 = enumC1287164q;
        EnumC1287164q enumC1287164q2 = new EnumC1287164q("RGBA_1010102", 1);
        A04 = enumC1287164q2;
        EnumC1287164q enumC1287164q3 = new EnumC1287164q("HARDWARE", 2);
        A03 = enumC1287164q3;
        EnumC1287164q[] enumC1287164qArr = {enumC1287164q, enumC1287164q2, enumC1287164q3};
        A01 = enumC1287164qArr;
        A00 = AbstractC269016z.A00(enumC1287164qArr);
    }

    public EnumC1287164q(String str, int i) {
        super(str, i);
    }

    public static EnumC1287164q valueOf(String str) {
        return (EnumC1287164q) Enum.valueOf(EnumC1287164q.class, str);
    }

    public static EnumC1287164q[] values() {
        return (EnumC1287164q[]) A01.clone();
    }

    @NeverInline
    public final Bitmap.Config A00() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return Bitmap.Config.HARDWARE;
                }
                throw C18N.A16();
            }
            if (Build.VERSION.SDK_INT >= 33) {
                return Bitmap.Config.RGBA_1010102;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }
}
