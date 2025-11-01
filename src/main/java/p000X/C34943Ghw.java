package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ghw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34943Ghw implements L0J {
    public static final String __redex_internal_original_name = "SaveVideoMenuItem$requestPermissionSaveVideo$1$onPermissionsGranted$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C35549GuC A02;
    public final /* synthetic */ InterfaceC165107nL A03;

    public C34943Ghw(Context context, FbUserSession fbUserSession, C35549GuC c35549GuC, InterfaceC165107nL interfaceC165107nL) {
        this.A02 = c35549GuC;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = interfaceC165107nL;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C34820Gfu c34820GfuA01;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        VideoAttachmentData videoAttachmentData = (VideoAttachmentData) obj;
        C35549GuC c35549GuC = this.A02;
        C34360GJv.A00((C34360GJv) C273418w.A0D(c35549GuC.A03), FN2.A0m);
        Context context = this.A00;
        InterfaceC165107nL interfaceC165107nL = this.A03;
        C273418w.A0G(c35549GuC.A04);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A03(), 72340168526270830L)) {
            c34820GfuA01 = ((GDQ) c35549GuC.A00.get()).A01(context, 2132026338);
            c34820GfuA01.ABM();
        } else {
            c34820GfuA01 = null;
        }
        SettableFuture settableFutureA0B = ((C137366cA) C273418w.A0D(c35549GuC.A05)).A0B(context, CallerContext.A0C("SaveVideoMenuItem", "video_save_thread_view"), videoAttachmentData, interfaceC165107nL, true);
        if (c34820GfuA01 != null) {
            H85 h85 = new H85();
            h85.A00 = c34820GfuA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C273418w.A0J(c35549GuC.A08, h85, settableFutureA0B);
        }
    }
}
