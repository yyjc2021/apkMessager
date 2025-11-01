package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class O1D implements U8a {
    public C47989Mre A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SOS) {
            C47989Mre c47989Mre = this.A00;
            C48065Msz c48065Msz = new C48065Msz(u8u, this, abstractC57240SjS);
            FbUserSession fbUserSessionA01 = C1BN.A01();
            MRW mrw = (MRW) c47989Mre.A00.get();
            C18N.A14(mrw.A00).execute(new OEK(fbUserSessionA01, new O1C(fbUserSessionA01, c48065Msz, c47989Mre), mrw));
        }
    }
}
