package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2jb */
/* loaded from: classes2.dex */
public final class C58452jb {
    public final C273418w A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final FbUserSession A0A;

    public C58452jb(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0A = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 131496);
        this.A01 = AnonymousClass016.A01(new C2r6(this, 11));
        this.A07 = AnonymousClass016.A01(new C2r6(this, 17));
        this.A06 = AnonymousClass016.A01(new C2r6(this, 16));
        this.A03 = AnonymousClass016.A01(new C2r6(this, 13));
        this.A05 = AnonymousClass016.A01(new C2r6(this, 15));
        this.A09 = AnonymousClass016.A01(new C2r6(this, 19));
        this.A02 = AnonymousClass016.A01(new C2r6(this, 12));
        this.A04 = AnonymousClass016.A01(new C2r6(this, 14));
        this.A08 = AnonymousClass016.A01(new C2r6(this, 18));
    }

    public final C28051Cd A00(InterstitialTrigger interstitialTrigger) {
        C24750yX.A0G(interstitialTrigger, 0);
        C4JC c4jcA06 = ((C4JC) this.A09.getValue()).A06(Uri.encode(interstitialTrigger.toString()));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public final C28051Cd A01(String str) {
        C24750yX.A0G(str, 0);
        C4JC c4jcA06 = ((C4JC) this.A03.getValue()).A06(Uri.encode(str));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public final C28051Cd A02(String str) {
        C24750yX.A0G(str, 0);
        C4JC c4jcA06 = ((C4JC) this.A05.getValue()).A06(Uri.encode(str));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    @NeverInline
    public final C28051Cd A03(String str) {
        return C18O.A0K((C4JC) this.A06.getValue(), Uri.encode(str));
    }
}
