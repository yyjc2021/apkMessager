package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8LJ */
/* loaded from: classes5.dex */
public final class C8LJ {
    public int A00;
    public long A01;
    public long A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C4BO A05;
    public final FbUserSession A06;

    public C8LJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A03 = C273518x.A00(65751);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A05 = new C188478uY(this, 21);
    }

    public final void A00(boolean z) {
        long jNow = ((C0Js) this.A03.A00.get()).now();
        long j = this.A01;
        if (j != 0) {
            this.A02 += jNow - j;
        }
        if (z) {
            this.A01 = jNow;
        } else {
            this.A01 = 0L;
        }
    }
}
