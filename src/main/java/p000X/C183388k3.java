package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* renamed from: X.8k3 */
/* loaded from: classes5.dex */
public final class C183388k3 implements CallerContextable {
    public static final String __redex_internal_original_name = "ImagePipelineWrapper";
    public final C183398k4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A00 = new C271818c(16424);
    public final C0M4 A02 = new C271818c(16397);
    public final C0M4 A01 = new C271818c(32785);

    public C183388k3() {
        this.A05 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66532);
        this.A04 = new C271818c(65727);
        this.A03 = new C183398k4(this);
    }

    public static C2AH A00(FbUserSession fbUserSession, CallerContext callerContext, C2CD c2cd, C183388k3 c183388k3, String str, String str2) {
        ListenableFuture listenableFutureA09;
        Uri uri = c2cd.A05;
        C78303kQ c78303kQ = c2cd.A09;
        int iMax = c78303kQ == null ? 0 : Math.max(c78303kQ.A03, c78303kQ.A02);
        C177928Xo c177928Xo = (C177928Xo) c183388k3.A05.get();
        if (C0CP.A04(uri) && C0CU.A02(uri)) {
            Uri uriA00 = C0CU.A00(uri);
            Object objAsH = c177928Xo.A02.AsH(uriA00);
            if (objAsH != null) {
                listenableFutureA09 = new C1FJ(objAsH);
            } else {
                if (AbstractC29281Ij.A0D(str2)) {
                    throw AnonymousClass001.A0T("Image CDN Uri has expired and FbId is null");
                }
                C06D.A02(str2);
                listenableFutureA09 = C2AA.A01(new AOA(1, uri, uriA00, c177928Xo), c177928Xo.A00(fbUserSession, callerContext, str2, str, iMax));
            }
        } else {
            listenableFutureA09 = C1E6.A09(uri);
        }
        return C2AA.A02(new C190778yY(c2cd, c183388k3, 1), listenableFutureA09, C1E5.A01);
    }

    public static ListenableFuture A01(FbUserSession fbUserSession, CallerContext callerContext, C183388k3 c183388k3, String str, C2CD[] c2cdArr) {
        if (c2cdArr == null || (c2cdArr.length) == 0) {
            return C1FJ.A01;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (C2CD c2cd : c2cdArr) {
            if (c2cd != null) {
                try {
                    arrayListA0t.add(c183388k3.A03(fbUserSession, callerContext, c2cd, str));
                } catch (Throwable th) {
                    C18N.A0I(c183388k3.A04).softReport("Messenger:ImagePipelineWrapper:getMostUpdatedFirstAvailableImageRequests", th);
                    C18960nH.A0K(__redex_internal_original_name, "Fetching new decoded image failed for original Uri: %s", th, c2cd.A05.toString());
                }
            }
        }
        return new C31041Qx(ImmutableList.copyOf((Iterable) arrayListA0t), true).A01(new AnonymousClass958(arrayListA0t, c183388k3, 1), C1E5.A01);
    }

    public C2CD A02(FbUserSession fbUserSession, CallerContext callerContext, C2CD c2cd, String str, String str2) {
        if (c2cd != null) {
            C0M4 c0m4 = this.A01;
            if (!((C2DT) c0m4.get()).A0J(c2cd) && !((C2DT) c0m4.get()).A0K(c2cd)) {
                try {
                    return (C2CD) A00(fbUserSession, callerContext, c2cd, this, str2, str).get();
                } catch (Throwable th) {
                    C18N.A0I(this.A04).softReport("Messenger:ImagePipelineWrapper:getMostUpdatedImageRequest", th);
                    C18960nH.A0K(__redex_internal_original_name, "Updating expired image request failed for original Uri: %s", th, c2cd.A05.toString());
                    return null;
                }
            }
        }
        return c2cd;
    }

    public ListenableFuture A03(FbUserSession fbUserSession, CallerContext callerContext, C2CD c2cd, String str) {
        if (c2cd != null) {
            C0M4 c0m4 = this.A01;
            if (!((C2DT) c0m4.get()).A0J(c2cd) && !((C2DT) c0m4.get()).A0K(c2cd)) {
                try {
                    return A00(fbUserSession, callerContext, c2cd, this, "image/gif", str);
                } catch (Throwable th) {
                    C18N.A0I(this.A04).softReport("Messenger:ImagePipelineWrapper:getMostUpdatedImageRequestFuture", th);
                    C18960nH.A0Q(__redex_internal_original_name, th, "Updating expired image request failed.");
                    return C1FJ.A01;
                }
            }
        }
        return C1E6.A09(c2cd);
    }
}
