package p000X;

import java.util.regex.Pattern;

/* renamed from: X.O0r */
/* loaded from: classes9.dex */
public class C49839O0r implements InterfaceC50487OUz {
    public Pattern A00;

    public static C49839O0r A00(String str) {
        String strA0Z = AbstractC10760Rg.A0Z("^(https|http)://m.(.*\\.)?facebook.com/", str);
        C49839O0r c49839O0r = new C49839O0r();
        c49839O0r.A00 = Pattern.compile(strA0Z);
        return c49839O0r;
    }

    @Override // p000X.InterfaceC50487OUz
    public boolean BcH(String str) {
        return C18O.A1V(str, this.A00);
    }
}
