package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jls */
/* loaded from: classes8.dex */
public final class C41691Jls {
    public static final JV3 A06 = new JV3();
    public static final Integer A07 = C0RG.A1O;
    public AnonymousClass473 A00;
    public JPD A01;
    public InterfaceC44493Kxa A02;
    public InterfaceC44640Kzz A03;
    public AbstractC189058vW A04;
    public C41780JnQ A05;

    public static final C141626jv A00(Integer num, Integer num2, Throwable th) {
        String message;
        C24750yX.A0I(num, num2);
        C141626jv c141626jv = new C141626jv();
        Integer num3 = C0RG.A01;
        C24750yX.A0G(num3, 0);
        c141626jv.A02 = num3;
        Integer num4 = C0RG.A0j;
        C24750yX.A0G(num4, 0);
        c141626jv.A00 = num4;
        c141626jv.A01 = num;
        c141626jv.A03 = num2;
        EnumC40018Iyh enumC40018Iyh = EnumC40018Iyh.A03;
        if (th != null && (message = th.getMessage()) != null) {
            c141626jv.A04(enumC40018Iyh, message);
        }
        return c141626jv;
    }

    public C1GB A01(Context context, InterfaceC44494Kxb interfaceC44494Kxb, Function0 function0, int i, boolean z, boolean z2, boolean z3) throws Exception {
        C141626jv c141626jvA00;
        C43397Kej c43397Kej = new C43397Kej(context, this, interfaceC44494Kxb, function0, i, z2, z, z3);
        if (interfaceC44494Kxb instanceof C42859KOh) {
            return (C1GB) c43397Kej.invoke();
        }
        Integer num = A07;
        C141626jv c141626jvA002 = A00(num, C0RG.A01, null);
        String strAgR = interfaceC44494Kxb.AgR();
        AbstractC41143Jcs.A01(c141626jvA002, strAgR);
        JPD jpd = this.A01;
        c141626jvA002.A05(jpd);
        c141626jvA002.A03();
        try {
            C1GB c1gb = (C1GB) c43397Kej.invoke();
            if (c1gb != null) {
                c141626jvA00 = A00(num, C0RG.A0C, null);
                AbstractC41143Jcs.A01(c141626jvA00, strAgR);
            } else {
                c141626jvA00 = A00(num, C0RG.A0N, null);
                AbstractC41143Jcs.A01(c141626jvA00, strAgR);
            }
            c141626jvA00.A05(jpd);
            c141626jvA00.A03();
            return c1gb;
        } catch (Exception e) {
            C141626jv c141626jvA003 = A00(num, C0RG.A0N, e);
            AbstractC41143Jcs.A01(c141626jvA003, strAgR);
            c141626jvA003.A05(jpd);
            c141626jvA003.A03();
            throw e;
        }
    }
}
