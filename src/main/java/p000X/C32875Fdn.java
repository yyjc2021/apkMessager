package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Fdn */
/* loaded from: classes7.dex */
public final class C32875Fdn {
    public FbUserSession A00;
    public C273418w A01;
    public volatile int A02;

    public final void A00(String str, int i) {
        if (this.A02 == str.hashCode()) {
            C273418w.A0C(this.A01).markerAnnotate(628360761, this.A02, "num_reels_received", i);
            C273418w.A0C(this.A01).markerPoint(628360761, this.A02, "reels_fetch_end");
            C273418w.A0C(this.A01).markerEnd(628360761, this.A02, (short) 2);
            this.A02 = -1;
        }
    }
}
