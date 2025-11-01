package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.3kW */
/* loaded from: classes3.dex */
public final class C78353kW {
    public static final C78343kV A00() {
        C78343kV c78343kV = C78343kV.A02;
        if (c78343kV != null) {
            return c78343kV;
        }
        AbstractC056702i.A00();
        C78343kV c78343kV2 = (C78343kV) C272118f.A01(68453);
        C78343kV.A02 = c78343kV2;
        return c78343kV2;
    }

    @NeverInline
    public final void A01(String str, String str2, Throwable th, Object... objArr) {
        C24750yX.A0G(objArr, 3);
        int length = objArr.length;
        Arrays.copyOf(objArr, length);
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("D", str, strLocaleSafe, th);
        }
    }

    public final void A02(String str, String str2, Throwable th, Object... objArr) {
        C24750yX.A0G(th, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(objArr, 3);
        String strA0Z = AbstractC10760Rg.A0Z("[rtc]", str);
        int length = objArr.length;
        C18960nH.A0K(strA0Z, str2, th, Arrays.copyOf(objArr, length));
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("E", str, strLocaleSafe, th);
        }
    }

    public final void A03(String str, String str2, Throwable th, Object... objArr) {
        C24750yX.A0G(str2, 2);
        String strA0Z = AbstractC10760Rg.A0Z("[rtc]", str);
        int length = objArr.length;
        C18960nH.A0L(strA0Z, str2, th, Arrays.copyOf(objArr, length));
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("W", str, strLocaleSafe, th);
        }
    }

    @NeverInline
    public final void A04(String str, String str2, Throwable th, Object... objArr) {
        C18960nH.A0M(AbstractC10760Rg.A0Z("[rtc]", str), str2, th, Arrays.copyOf(objArr, 0));
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, 0));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("WTF", str, strLocaleSafe, th);
        }
    }

    public final void A05(String str, String str2, Object... objArr) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(objArr, 2);
        int length = objArr.length;
        Arrays.copyOf(objArr, length);
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("D", str, strLocaleSafe, null);
        }
    }

    public final void A06(String str, String str2, Object... objArr) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(objArr, 2);
        String strA0Z = AbstractC10760Rg.A0Z("[rtc]", str);
        int length = objArr.length;
        C18960nH.A0N(strA0Z, str2, Arrays.copyOf(objArr, length));
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("E", str, strLocaleSafe, null);
        }
    }

    public final void A07(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        int length = objArr.length;
        Arrays.copyOf(objArr, length);
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("I", str, strLocaleSafe, null);
        }
    }

    public final void A08(String str, String str2, Object... objArr) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(objArr, 2);
        String strA0Z = AbstractC10760Rg.A0Z("[rtc]", str);
        int length = objArr.length;
        C18960nH.A0O(strA0Z, str2, Arrays.copyOf(objArr, length));
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("W", str, strLocaleSafe, null);
        }
    }

    @NeverInline
    public final void A09(String str, String str2, Object... objArr) {
        String strA0Z = AbstractC10760Rg.A0Z("[rtc]", str);
        int length = objArr.length;
        C18960nH.A0P(strA0Z, str2, Arrays.copyOf(objArr, length));
        C78343kV c78343kVA00 = A00();
        if (c78343kVA00 != null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, length));
            C24750yX.A0C(strLocaleSafe);
            c78343kVA00.A00("WTF", str, strLocaleSafe, null);
        }
    }
}
