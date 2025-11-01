package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Ezp */
/* loaded from: classes7.dex */
public final class C32149Ezp extends C4C0 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C4GU A06;

    public static final void A00(C32149Ezp c32149Ezp) {
        C0CN c0cn = new C0CN();
        c0cn.element = ((C56Z) C273418w.A0D(c32149Ezp.A03)).A01();
        if (((C2AO) C273418w.A0D(c32149Ezp.A04)).A08()) {
            c0cn.element += ((C1080755n) C273418w.A0D(c32149Ezp.A05)).A02(c32149Ezp.A00);
        }
        C273418w.A07(c32149Ezp.A01).A06(new RunnableC36012HBg(c32149Ezp, c0cn));
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
        C28051Cd c28051Cd = C30721Ph.A0H;
        C4GU c4gu = this.A06;
        fbSharedPreferencesA0B.CmZ(c4gu, c28051Cd);
        FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(this.A02);
        C28051Cd c28051Cd2 = C23A.A0R;
        C24750yX.A0D(c28051Cd2);
        fbSharedPreferencesA0B2.CmZ(c4gu, c28051Cd2);
        C273418w.A0B(this.A02).CmZ(c4gu, C30721Ph.A0G);
        A00(this);
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
        C28051Cd c28051Cd = C30721Ph.A0H;
        C4GU c4gu = this.A06;
        fbSharedPreferencesA0B.DH3(c4gu, c28051Cd);
        FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(this.A02);
        C28051Cd c28051Cd2 = C23A.A0R;
        C24750yX.A0D(c28051Cd2);
        fbSharedPreferencesA0B2.DH3(c4gu, c28051Cd2);
        C273418w.A0B(this.A02).DH3(c4gu, C30721Ph.A0G);
    }
}
