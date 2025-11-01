package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.storage.cask.fbapps.FBCask;
import java.io.File;
import java.io.IOException;

/* renamed from: X.3JQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JQ {
    public final C273418w A00 = C273518x.A00(131131);
    public final C273418w A01 = C273518x.A00(65727);
    public final C273418w A02 = C273518x.A00(66011);

    public final String A00() throws IOException {
        FBCask fBCask = (FBCask) C273418w.A0D(this.A00);
        FbUserSession fbUserSessionA05 = C273418w.A05(this.A02);
        C2OQ c2oq = new C2OQ();
        c2oq.A01(C1S3.A07);
        File fileA03 = fBCask.A03(fbUserSessionA05, new C2OR(c2oq), 2042316681);
        String canonicalPath = null;
        try {
            canonicalPath = fileA03.getCanonicalPath();
        } catch (IOException e) {
            C273418w.A06(this.A01).softReport("FBMsysStorageUtil", "Unable to retrieve canonical path from Cask", e);
        }
        return (canonicalPath == null || canonicalPath.endsWith("/")) ? canonicalPath : AbstractC10760Rg.A0M(canonicalPath, '/');
    }
}
