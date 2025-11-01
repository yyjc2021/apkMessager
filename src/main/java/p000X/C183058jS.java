package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8jS */
/* loaded from: classes5.dex */
public final class C183058jS {
    public static final Integer A00(C118275hO c118275hO) {
        EnumC183068jT enumC183068jTA0w;
        if (c118275hO != null) {
            int intValue = c118275hO.getIntValue(1208616083);
            C118285hP c118285hPA11 = c118275hO.A11();
            String strA0t = c118285hPA11 != null ? c118285hPA11.A0t(3575610) : null;
            if ((intValue == 2009 || intValue == 2001 || C24750yX.areEqual(strA0t, "xma_montage_share")) && ((enumC183068jTA0w = c118275hO.A0w()) == EnumC183068jT.OVERLAY_PREVIEW || enumC183068jTA0w == EnumC183068jT.BELOW_PREVIEW)) {
                return 195;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(FbUserSession fbUserSession, C118275hO c118275hO) {
        boolean z;
        C24750yX.A0G(fbUserSession, 2);
        if (c118275hO == null) {
            return false;
        }
        int intValue = c118275hO.getIntValue(1208616083);
        C118285hP c118285hPA11 = c118275hO.A11();
        String strA0t = c118285hPA11 != null ? c118285hPA11.A0t(3575610) : null;
        if (intValue == 2009 || intValue == 2001) {
            z = true;
        } else {
            z = false;
            if (C24750yX.areEqual(strA0t, "xma_montage_share")) {
            }
        }
        EnumC183068jT enumC183068jTA0w = c118275hO.A0w();
        return ((enumC183068jTA0w == EnumC183068jT.OVERLAY_PREVIEW || enumC183068jTA0w == EnumC183068jT.BELOW_PREVIEW) && z) || AnonymousClass831.A01(fbUserSession);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float A02(InterfaceC22305AjS interfaceC22305AjS, boolean z) {
        int length;
        int iMin;
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        HT4 ht4 = (HT4) interfaceC22305AjS;
        String strA0q = ht4.A0q();
        int i = 0;
        if (strA0q == null) {
            iMin = 0;
        } else {
            int i2 = 0;
            while (true) {
                length = strA0q.length();
                if (i >= length) {
                    break;
                }
                if (strA0q.charAt(i) == '\n') {
                    i2++;
                }
                i++;
            }
            if (i2 > 0) {
                iMin = Math.min(3, i2 + 1);
            } else {
                iMin = length / 26;
                if (iMin < 1) {
                    iMin = 1;
                } else if (iMin > 3) {
                    iMin = 3;
                }
            }
        }
        int i3 = 0;
        int i4 = ht4.A0t(-2060497896) != null ? 1 : 0;
        if (c118275hOAzx != null && c118275hOAzx.A0y() != null) {
            i3 = 55;
        }
        int i5 = iMin + i4 + (z ? 1 : 0);
        if (i5 + i3 == 0) {
            return 0.0f;
        }
        return 16.0f + (20.0f * i5) + i3;
    }
}
