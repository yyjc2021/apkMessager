package p000X;

import kotlin.Deprecated;

/* renamed from: X.Jrv */
/* loaded from: classes8.dex */
public abstract class AbstractC41930Jrv {
    public static final float A00(EnumC39791Iuy enumC39791Iuy, C41681s6 c41681s6) {
        EnumC40031Iyv enumC40031Iyv;
        C41922Jrn c41922JrnA04 = C41922Jrn.A05.A04(c41681s6);
        int iOrdinal = enumC39791Iuy.ordinal();
        if (iOrdinal == 0) {
            enumC40031Iyv = EnumC40031Iyv.A1e;
        } else if (iOrdinal == 1) {
            enumC40031Iyv = EnumC40031Iyv.A1f;
        } else if (iOrdinal == 2) {
            enumC40031Iyv = EnumC40031Iyv.A1g;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            enumC40031Iyv = EnumC40031Iyv.A1h;
        }
        return c41922JrnA04.A02(enumC40031Iyv);
    }

    public static final float A01(EnumC40031Iyv enumC40031Iyv, C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        return C41966Jsb.A02(c41681s6).A02(enumC40031Iyv);
    }

    @Deprecated(message = "Use getDips() or getDimen() instead")
    public static final float A02(EnumC40031Iyv enumC40031Iyv, C41681s6 c41681s6) {
        return C41922Jrn.A05.A04(c41681s6).A02(enumC40031Iyv);
    }

    public static final long A03(EnumC40031Iyv enumC40031Iyv, C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        return AbstractC22352AkD.A04(C41966Jsb.A02(c41681s6).A02(enumC40031Iyv));
    }
}
