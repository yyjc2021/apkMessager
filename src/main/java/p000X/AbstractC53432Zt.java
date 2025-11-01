package p000X;

import android.content.Context;
import android.graphics.Path;

/* renamed from: X.2Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53432Zt {
    public static Path A00(Context context, C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg) {
        int iOrdinal = enumC53302Zg.ordinal();
        if (iOrdinal == 0) {
            int i = c53292Zf.A09;
            int i2 = c53292Zf.A06;
            float fA01 = AbstractC53522a2.A01();
            C24750yX.A0G(context, 0);
            float f = i;
            int i3 = i2 - (i / 2);
            return AbstractC53542a4.A00(((float) Math.hypot(i3 - r1, r1 - i3)) / f, 3.0f / f, fA01, C0CS.A00(context, f));
        }
        if (iOrdinal != 1) {
            throw AnonymousClass002.A05(enumC53302Zg, "Unknown shape: ", AnonymousClass001.A0k());
        }
        int i4 = c53292Zf.A09;
        int i5 = c53292Zf.A06;
        float fA012 = AbstractC53522a2.A01();
        float f2 = c53292Zf.A02;
        C24750yX.A0G(context, 0);
        float f3 = i4;
        int i6 = i5 - (i4 / 2);
        return AbstractC53542a4.A01(((float) Math.hypot(i6 - r1, r1 - i6)) / f3, 3.0f / f3, fA012, C0CS.A00(context, f3), C0CS.A00(context, f2));
    }

    public static Path A01(Context context, C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg, EnumC53342Zk enumC53342Zk, EnumC53342Zk enumC53342Zk2, EnumC53392Zp enumC53392Zp, int i) {
        boolean z;
        float f;
        if (i != 0 || enumC53392Zp == EnumC53392Zp.A02 || enumC53392Zp == EnumC53392Zp.A03) {
            z = true;
            f = c53292Zf.A03;
        } else {
            z = false;
            f = c53292Zf.A06;
        }
        float f2 = enumC53302Zg == EnumC53302Zg.ROUND_RECT ? c53292Zf.A02 : 0.0f;
        boolean z2 = enumC53342Zk.showCutoutForBadge;
        if ((z2 || enumC53342Zk2.showCutoutForBadge) && enumC53342Zk2 != EnumC53342Zk.A0G) {
            return AbstractC53442Zu.A00(context, c53292Zf.A06, f, c53292Zf.A05, z ? c53292Zf.A01 : c53292Zf.A00);
        }
        return AbstractC53442Zu.A01(context, c53292Zf.A06, f, c53292Zf.A05, z ? c53292Zf.A01 : c53292Zf.A00, C0CS.A00(context, f2), z2);
    }
}
