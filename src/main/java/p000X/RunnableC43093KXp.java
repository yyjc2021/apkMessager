package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.KXp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43093KXp implements Runnable {
    public static final String __redex_internal_original_name = "EphemeralMediaViewerPhotoController$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37855Hyu A01;
    public final /* synthetic */ J6V A02;
    public final /* synthetic */ MediaResource A03;

    public RunnableC43093KXp(FbUserSession fbUserSession, C37855Hyu c37855Hyu, J6V j6v, MediaResource mediaResource) {
        this.A02 = j6v;
        this.A00 = fbUserSession;
        this.A03 = mediaResource;
        this.A01 = c37855Hyu;
    }

    @Override // java.lang.Runnable
    public void run() {
        ListenableFuture listenableFutureA03;
        J6V j6v = this.A02;
        C183388k3 c183388k3 = (C183388k3) j6v.A06.get();
        FbUserSession fbUserSession = this.A00;
        String strA02 = this.A03.A02();
        C37855Hyu c37855Hyu = this.A01;
        if (((C1CI) c183388k3.A00.get()).A0A()) {
            C18960nH.A0G(AbstractC165597oP.A00(347), "Running getDraweeControllerBuilder which can potentially do http request on main/ui thread");
        }
        C2CD[] c2cdArr = (C2CD[]) ((AbstractC41776JnM) c37855Hyu).A05;
        ListenableFuture listenableFutureA032 = c183388k3.A03(fbUserSession, (CallerContext) ((AbstractC41776JnM) c37855Hyu).A01, (C2CD) ((AbstractC41776JnM) c37855Hyu).A03, strA02);
        ListenableFuture listenableFutureA01 = C183388k3.A01(fbUserSession, (CallerContext) ((AbstractC41776JnM) c37855Hyu).A01, c183388k3, strA02, c2cdArr);
        if (c2cdArr == null || c2cdArr.length == 0) {
            listenableFutureA03 = c183388k3.A03(fbUserSession, (CallerContext) ((AbstractC41776JnM) c37855Hyu).A01, (C2CD) ((AbstractC41776JnM) c37855Hyu).A02, strA02);
        } else {
            listenableFutureA03 = C1FJ.A01;
        }
        C1RC c1rcA01 = C1E6.A05(listenableFutureA032, listenableFutureA03, listenableFutureA01).A01(new CallableC36776Hd6(1, c37855Hyu, c183388k3, listenableFutureA032, listenableFutureA03, listenableFutureA01), C1E5.A01);
        C1E6.A0C(j6v.A09, KJX.A01(this, 6), c1rcA01);
    }
}
