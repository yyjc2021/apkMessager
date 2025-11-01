package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class ACR implements HN4 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C124005sf A01;

    public ACR(FbUserSession fbUserSession, C124005sf c124005sf) {
        this.A01 = c124005sf;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HN4
    public final void C63(boolean z) {
        C124005sf.A06(this.A00, this.A01, z);
    }
}
