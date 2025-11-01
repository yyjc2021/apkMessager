package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.3kU */
/* loaded from: classes3.dex */
public final class C78333kU {
    public static final C78333kU A00 = new C78333kU();

    public static final void A00(Integer num, String str, String str2, Throwable th) {
        int[] iArr = {0, 1};
        int i = 0;
        do {
            int i2 = iArr[i];
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                                }
                                AbstractC78403kc.A00(2, AbstractC10760Rg.A0b(str, str2, ' '));
                            } else {
                                C78353kW c78353kW = C78343kV.A03;
                                Object[] objArr = new Object[0];
                                if (th == null) {
                                    c78353kW.A09(str, str2, objArr);
                                } else {
                                    c78353kW.A04(str, str2, th, objArr);
                                }
                            }
                        } else if (i2 != 0) {
                            if (i2 != 1) {
                                throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                            }
                            AbstractC78403kc.A00(2, AbstractC10760Rg.A0b(str, str2, ' '));
                        } else {
                            C78353kW c78353kW2 = C78343kV.A03;
                            Object[] objArr2 = new Object[0];
                            if (th == null) {
                                c78353kW2.A06(str, str2, objArr2);
                            } else {
                                c78353kW2.A02(str, str2, th, objArr2);
                            }
                        }
                    } else if (i2 == 0) {
                        C78353kW c78353kW3 = C78343kV.A03;
                        Object[] objArr3 = new Object[0];
                        if (th == null) {
                            c78353kW3.A08(str, str2, objArr3);
                        } else {
                            c78353kW3.A03(str, str2, th, objArr3);
                        }
                    } else {
                        if (i2 != 1) {
                            throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                        }
                        AbstractC78403kc.A00(1, AbstractC10760Rg.A0b(str, str2, ' '));
                    }
                } else if (i2 != 0) {
                    if (i2 != 1) {
                        throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                    }
                    AbstractC78403kc.A00(0, AbstractC10760Rg.A0b(str, str2, ' '));
                } else {
                    C78353kW c78353kW4 = C78343kV.A03;
                    Object[] objArr4 = new Object[0];
                    if (th == null) {
                        c78353kW4.A05(str, str2, objArr4);
                    } else {
                        c78353kW4.A01(str, str2, th, objArr4);
                    }
                }
            } else if (i2 != 0) {
                if (i2 != 1) {
                    throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                }
                AbstractC78403kc.A00(0, AbstractC10760Rg.A0b(str, str2, ' '));
            } else if (th == null) {
                C78343kV.A03.A07(str, str2, new Object[0]);
            } else {
                Object[] objArr5 = new Object[0];
                Arrays.copyOf(objArr5, 0);
                C78343kV c78343kVA00 = C78353kW.A00();
                if (c78343kVA00 != null) {
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr5, 0));
                    C24750yX.A0C(strLocaleSafe);
                    c78343kVA00.A00("I", str, strLocaleSafe, th);
                }
            }
            i++;
        } while (i < 2);
    }

    @NeverInline
    public static final void A01(String str, String str2) {
        C24750yX.A0G(str2, 1);
        A00(C0RG.A00, str, str2, null);
    }

    @NeverInline
    public static final void A02(String str, String str2) {
        C24750yX.A0G(str2, 1);
        A00(C0RG.A0Y, str, str2, null);
    }

    public final void A03(String str, String str2) {
        A04(str, str2, null);
    }

    public final void A04(String str, String str2, Throwable th) {
        C24750yX.A0G(str2, 1);
        A00(C0RG.A01, str, str2, th);
    }

    @NeverInline
    public final void A05(String str, String str2, Throwable th) {
        C24750yX.A0G(str2, 1);
        A00(C0RG.A0N, str, str2, th);
    }

    @NeverInline
    public final void A06(String str, String str2, Throwable th) {
        C24750yX.A0G(str2, 1);
        A00(C0RG.A0C, str, str2, th);
    }
}
