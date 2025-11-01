package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.storage.cask.fbapps.FBCask;
import java.io.IOException;

/* renamed from: X.5sV */
/* loaded from: classes4.dex */
public final class C123955sV {
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public final C273418w A00 = C273518x.A00(131131);
    public final C273418w A02 = C273518x.A00(65574);
    public final C273418w A03 = C18N.A0L();
    public final C273418w A01 = C273318u.A00(99880);

    static {
        C28061Ce c28061CeA06 = C1DM.A6u.A06("mantle/");
        A05 = c28061CeA06;
        A04 = c28061CeA06.A06("mantle_dag_config_version");
    }

    public final String A00(FbUserSession fbUserSession) throws IOException {
        C273418w.A0G(this.A01);
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A08(), 36315563400308609L)) {
            return "";
        }
        String canonicalPath = ((FBCask) C273418w.A0D(this.A00)).A03(fbUserSession, null, 1611070953).getCanonicalPath();
        C24750yX.A0C(canonicalPath);
        return canonicalPath;
    }
}
