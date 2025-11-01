package p000X;

import android.content.Context;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.auth.credentials.DBLLocalAuthCredentials;
import com.facebook.inject.FbInjector;
import java.util.concurrent.Executor;

/* renamed from: X.4tL */
/* loaded from: classes4.dex */
public final class C103824tL {
    public final Context A00;
    public final C0M4 A03;
    public final C0M4 A05;
    public final C0M4 A06 = C273518x.A00(131090);
    public final C0M4 A01 = new C271918d(99738);
    public final C0M4 A04 = new C271818c(65663);
    public final C0M4 A02 = new C271918d(148160);

    public C103824tL() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = new C271918d(392);
        this.A03 = new C271818c(65727);
    }

    public static C57E A00(DBLFacebookCredentials dBLFacebookCredentials, DBLLocalAuthCredentials dBLLocalAuthCredentials) {
        String str;
        String str2;
        String str3;
        if (dBLLocalAuthCredentials.accessToken == null || (str = dBLLocalAuthCredentials.uid) == null || (str2 = dBLFacebookCredentials.mPicUrl) == null || (str3 = dBLFacebookCredentials.mFullName) == null) {
            return null;
        }
        return new C57E(dBLLocalAuthCredentials.accessToken, new C57I(str, str3, str2));
    }

    public void A01(DBLFacebookCredentials dBLFacebookCredentials, DBLLocalAuthCredentials dBLLocalAuthCredentials) {
        if (dBLFacebookCredentials == null || !C18N.A1X(C1CO.A08(), 36315211208140360L)) {
            return;
        }
        ((Executor) C272118f.A01(16437)).execute(new OGG(this, dBLFacebookCredentials, dBLLocalAuthCredentials));
    }
}
