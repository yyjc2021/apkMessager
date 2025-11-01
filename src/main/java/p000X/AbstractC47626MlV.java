package p000X;

import com.google.android.gms.common.api.Scope;

/* renamed from: X.MlV */
/* loaded from: classes9.dex */
public abstract class AbstractC47626MlV {
    public static final L7I A00;
    public static final L7I A01;
    public static final C1c2 A02;
    public static final C1c2 A03;
    public static final C33511cA A04;
    public static final C33511cA A05;

    static {
        C1c2 c1c2 = new C1c2();
        A02 = c1c2;
        C1c2 c1c22 = new C1c2();
        A03 = c1c22;
        M7v m7v = new M7v();
        A00 = m7v;
        C46483M7w c46483M7w = new C46483M7w();
        A01 = c46483M7w;
        new Scope("profile");
        new Scope("email");
        A04 = new C33511cA(m7v, c1c2, "SignIn.API");
        A05 = new C33511cA(c46483M7w, c1c22, "SignIn.INTERNAL_API");
    }
}
