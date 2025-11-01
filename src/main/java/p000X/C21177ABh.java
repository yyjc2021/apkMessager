package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ABh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21177ABh implements E7W {
    public final /* synthetic */ C197359Ri A00;

    public C21177ABh(C197359Ri c197359Ri) {
        this.A00 = c197359Ri;
    }

    @Override // p000X.E7W
    public final void CJj() {
        C197359Ri c197359Ri = this.A00;
        if (c197359Ri.A07.A0N) {
            FbUserSession fbUserSession = c197359Ri.A01;
            ((C8QA) AbstractC29061Hl.A04(c197359Ri.A00, fbUserSession, 67469)).A07 = false;
            C197359Ri.A00(fbUserSession, c197359Ri);
        }
    }
}
