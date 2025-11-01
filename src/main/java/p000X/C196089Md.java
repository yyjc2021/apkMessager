package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196089Md extends C1H4 {
    public static final int A01 = EnumC45451zD.A07.A00();
    public C109485Br A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
        C109485Br c109485Br = this.A00;
        String str = c109485Br.A04;
        MigColorScheme migColorScheme = c109485Br.A02;
        C29T c29t = c109485Br.A01;
        int i = c109485Br.A00;
        Context contextA00 = AbstractC480329m.A00(c479229a);
        int i2 = (str == null || str.length() <= 1) ? A01 : 6;
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(contextA00);
        int iBOd = migColorScheme.BOd();
        float fA02 = C0CS.A02(contextA00, AbstractC165607oQ.A03(c29t));
        int iA00 = C0CS.A00(contextA00, 20.0f);
        int iA002 = C0CS.A00(contextA00, i2);
        C24750yX.A0G(str, 1);
        c49312FhA05.A2S(new C5G6(typefaceA00, str, fA02, iBOd, i, iA00, iA002, 0));
        c49312FhA05.A0g(20.0f);
        c49312FhA05.A0h(20.0f);
        c49312FhA05.A2L(c109485Br.A03);
        c49312FhA05.A1B(0);
        return c49312FhA05.A2N();
    }
}
