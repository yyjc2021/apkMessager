package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.photos.base.debug.DebugImageTracker;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.KYy */
/* loaded from: classes8.dex */
public final class RunnableC43128KYy implements Runnable {
    public static final String __redex_internal_original_name = "DebugImageTracker$updateRecord$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ CallerContext A02;
    public final /* synthetic */ InterfaceC44323Kui A03;
    public final /* synthetic */ DebugImageTracker A04;

    @NeverInline
    public RunnableC43128KYy(Uri uri, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC44323Kui interfaceC44323Kui, DebugImageTracker debugImageTracker) {
        this.A04 = debugImageTracker;
        this.A00 = uri;
        this.A01 = fbUserSession;
        this.A02 = callerContext;
        this.A03 = interfaceC44323Kui;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0044  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        J6W j6w;
        C0SS c0ss = this.A04.A00;
        Uri uri = this.A00;
        InterfaceC44323Kui interfaceC44323Kui = this.A03;
        synchronized (c0ss) {
            if (uri != null) {
                if (uri != Uri.EMPTY) {
                    Uri uriA00 = C0CU.A00(uri);
                    C24750yX.A0C(uriA00);
                    j6w = (J6W) c0ss.A03(uriA00);
                    if (j6w == null) {
                        j6w = new J6W();
                        j6w.A06 = "";
                        j6w.A07 = "";
                        j6w.A08 = "";
                        j6w.A00 = -1L;
                        j6w.A01 = -1L;
                        j6w.A0A = AnonymousClass001.A0w();
                        Uri uriA002 = C0CU.A00(uri);
                        j6w.A05 = uriA002;
                        uriA002.toString();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c0ss.A05(j6w.A05, j6w);
                    }
                } else {
                    j6w = null;
                }
                interfaceC44323Kui.DHO(j6w);
            }
        }
    }
}
