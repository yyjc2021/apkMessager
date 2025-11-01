package p000X;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;

/* renamed from: X.6an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC136606an {
    public static final EnumC28021Bz A00(C2ON c2on) {
        if (c2on != null) {
            switch (c2on.ordinal()) {
                case 1:
                    return EnumC28021Bz.A2f;
                case 8:
                    return EnumC28021Bz.A2l;
                case 17:
                    return EnumC28021Bz.A2g;
                case 18:
                    return EnumC28021Bz.A0A;
                case 49:
                case 116:
                    return EnumC28021Bz.A2c;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                case 117:
                    return EnumC28021Bz.A2b;
                case 51:
                    return EnumC28021Bz.A2a;
                case 52:
                    return EnumC28021Bz.A2Z;
                case 62:
                    return EnumC28021Bz.A2h;
                case 74:
                    return EnumC28021Bz.A2j;
                case 115:
                case 118:
                case 119:
                    return EnumC28021Bz.A2d;
            }
        }
        return EnumC28021Bz.A2o;
    }

    public static final EnumC28021Bz A01(EnumC28021Bz enumC28021Bz, String str) {
        if (str == null) {
            return enumC28021Bz;
        }
        try {
            enumC28021Bz = EnumC28021Bz.valueOf(str);
            return enumC28021Bz;
        } catch (IllegalArgumentException unused) {
            return enumC28021Bz;
        }
    }
}
