package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.0nL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC19000nL {
    public static boolean A00 = true;

    public static final void A00(Class cls, String str, Throwable th, Object... objArr) {
        C24750yX.A0G(str, 2);
        if (A00) {
            C18960nH.A09(cls, AbstractC10760Rg.A0Z("[AI] ", str), th, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @NeverInline
    public static final void A02(String str, String str2) {
        C24750yX.A0G(str2, 1);
        if (A00) {
            C18960nH.A0F(str, AbstractC10760Rg.A0Z("[AI] ", str2));
        }
    }

    @NeverInline
    public static final void A04(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        if (A00) {
            C18960nH.A0O(str, AbstractC10760Rg.A0Z("[AI] ", str2), Arrays.copyOf(objArr, objArr.length));
        }
    }

    @NeverInline
    public static final void A05(String str, Throwable th, String str2) {
        C24750yX.A0G(str2, 2);
        if (A00) {
            C18960nH.A0R(str, th, AbstractC10760Rg.A0Z("[AI] ", str2));
        }
    }

    public static final void A01(Class cls, String str, Object... objArr) {
        if (A00) {
            C18960nH.A0C(cls, AbstractC10760Rg.A0Z("[AI] ", str), Arrays.copyOf(objArr, 1));
        }
    }

    public static final void A03(String str, String str2, Throwable th, Object... objArr) {
        if (A00) {
            C18960nH.A0L(str, AbstractC10760Rg.A0Z("[AI] ", str2), th, Arrays.copyOf(objArr, 1));
        }
    }
}
