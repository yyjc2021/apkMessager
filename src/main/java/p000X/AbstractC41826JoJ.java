package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JoJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41826JoJ {
    @NeverInline
    public static final C141626jv A00(Integer num) {
        C24750yX.A0G(num, 0);
        C141626jv c141626jv = new C141626jv();
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 0);
        c141626jv.A02 = num2;
        c141626jv.A00 = num2;
        c141626jv.A01 = num;
        c141626jv.A03 = num2;
        return c141626jv;
    }

    public static final C141626jv A01(Integer num, Integer num2, Throwable th) {
        String message;
        C24750yX.A0I(num, num2);
        C141626jv c141626jv = new C141626jv();
        Integer num3 = C0RG.A01;
        C24750yX.A0G(num3, 0);
        c141626jv.A02 = num3;
        Integer num4 = C0RG.A0Y;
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

    @NeverInline
    public static final C141626jv A02(Integer num, boolean z) {
        C24750yX.A0G(num, 0);
        C141626jv c141626jv = new C141626jv();
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 0);
        c141626jv.A02 = num2;
        Integer num3 = C0RG.A0u;
        C24750yX.A0G(num3, 0);
        c141626jv.A00 = num3;
        c141626jv.A01 = num;
        if (z) {
            num2 = C0RG.A0Y;
        }
        C24750yX.A0G(num2, 0);
        c141626jv.A03 = num2;
        return c141626jv;
    }
}
