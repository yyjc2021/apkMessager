package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class CX2 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Boolean A03;

    public final void A00(String str) {
        D92.A00((D92) C273418w.A0D(this.A01), str, 11);
        Boolean bool = this.A03;
        if (bool == null) {
            throw AnonymousClass001.A0O();
        }
        if (bool.booleanValue()) {
            AbstractC22357AkI.A0T(this.A02).A09(str);
        }
    }
}
