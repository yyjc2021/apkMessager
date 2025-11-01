package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G7r {
    public final C273418w A00 = C273518x.A00(66644);

    public SettableFuture A00(Uri uri, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82841);
        SettableFuture settableFutureA0f = C18N.A0f();
        String strA01 = AbstractC34251GEu.A01(C24750yX.A03(uri));
        if (strA01 == null) {
            F0Z f0z = new F0Z();
            f0z.A00 = "Missing link hash";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            settableFutureA0f.set(f0z);
            return settableFutureA0f;
        }
        List<String> pathSegments = uri.getPathSegments();
        boolean zAreEqual = C24750yX.areEqual(pathSegments != null ? AbstractC12100Xa.A0a(pathSegments, 0) : null, "channel");
        F87 f87 = (F87) C273418w.A0D(c273418wA02);
        C0M4 c0m4 = this.A00.A00;
        f87.A00(new GxG(c273418wA02, this, fbUserSession, settableFutureA0f, strA01, 1), Boolean.valueOf(zAreEqual), Integer.valueOf(((C5R1) c0m4.get()).A07()), Integer.valueOf(((C5R1) c0m4.get()).A07()), strA01);
        return settableFutureA0f;
    }
}
