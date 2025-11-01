package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.5fc */
/* loaded from: classes4.dex */
public final class C117475fc implements CallerContextable {
    public static final String __redex_internal_original_name = "RegularPhotoUploadHandler";
    public Context A00;
    public List A01;
    public Map A02;
    public final FbUserSession A03;
    public final C49Y A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C104134tx A0A;
    public final C117385fT A0B;
    public final C117485fd A0C;
    public final C117425fX A0D;
    public final C5fG A0E;
    public final C117495fe A0G;
    public final C117515fg A0H;
    public final C117295fK A0I;
    public final C117275fI A0J;
    public final ScheduledExecutorService A0L;
    public final C77713jH A0M;
    public final C0M4 A0N;
    public final C117415fW A0O;
    public final C117365fR A0K = (C117365fR) C272118f.A01(49526);
    public final C117255fF A0F = (C117255fF) C272118f.A01(132625);

    public C117475fc(FbUserSession fbUserSession) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A04 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A05 = new C271818c(65727);
        this.A0I = (C117295fK) C272118f.A01(132639);
        this.A09 = new C271818c(16398);
        this.A07 = new C271818c(16433);
        this.A0L = (ScheduledExecutorService) C272118f.A01(16427);
        this.A0B = (C117385fT) AbstractC272018e.A05(131878);
        this.A0E = (C5fG) AbstractC272018e.A05(132624);
        this.A0J = (C117275fI) AbstractC272018e.A05(132648);
        this.A0N = new C271918d(65947);
        this.A08 = new C271918d(114866);
        this.A06 = new C271818c(100972);
        this.A0A = (C104134tx) C272118f.A01(49410);
        this.A0M = (C77713jH) C272118f.A01(32774);
        this.A0C = (C117485fd) C272118f.A01(132635);
        this.A03 = fbUserSession;
        this.A01 = new ArrayList();
        this.A02 = new HashMap();
        this.A0O = (C117415fW) C1C7.A04(fbUserSession, 132621);
        this.A0D = (C117425fX) C1C7.A04(fbUserSession, 132623);
        this.A0G = (C117495fe) C1C7.A04(fbUserSession, 132626);
        this.A0H = (C117515fg) C1C7.A04(fbUserSession, 132627);
    }

    public static C2AH A00(Bundle bundle, C117475fc c117475fc, MediaResource mediaResource, String str) {
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) c117475fc.A0N.get();
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundle, c117475fc.A03, CallerContext.A08(C117475fc.class, C18M.A00(1542)), blueServiceOperationFactory, str, -973594016), true);
        c117475fc.A0O.A02(c1ezA00, mediaResource);
        return C2AA.A02(new O45(c117475fc, 2), c1ezA00, C18N.A14(c117475fc.A09));
    }

    public C2AH A01(PhotoQuality photoQuality, MediaResource mediaResource, Integer num, long j) {
        Integer num2 = C0RG.A00;
        if (num == num2) {
            this.A0J.A08(this.A03, mediaResource, C0RG.A01, num2);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("mediaResource", mediaResource);
        bundleA0G.putParcelable(AbstractC44809L6o.A00(519), photoQuality);
        bundleA0G.putInt("phase", num.intValue() != 0 ? 2 : 1);
        C117275fI c117275fI = this.A0J;
        C5VO c5vo = mediaResource.A0R;
        C5VO c5vo2 = C5VO.A0G;
        String strA00 = C18M.A00(530);
        if (c5vo == c5vo2) {
            boolean z = c117275fI.A00;
            if (z) {
                strA00 = C18M.A00(531);
            }
            c117275fI.A00 = !z;
        }
        ((GDM) this.A06.get()).A01(mediaResource.A10);
        bundleA0G.putLong("attempt_id", j);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, this.A03, CallerContext.A08(C117475fc.class, "media_transcode"), (BlueServiceOperationFactory) this.A0N.get(), strA00, -123604530), true);
        this.A0O.A02(c1ezA00, mediaResource);
        return C2AA.A02(new AOA(2, num, mediaResource, this), c1ezA00, C18N.A14(this.A09));
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A02(H9G h9g, MediaResource mediaResource) {
        boolean z;
        ListenableFuture listenableFutureA01;
        MediaResource mediaResourceA00;
        C117275fI c117275fI;
        MediaResource mediaResource2;
        ImmutableSet immutableSet = C7XD.A01;
        C5VO c5vo = mediaResource.A0R;
        Preconditions.checkArgument(immutableSet.contains(c5vo));
        long jA00 = AbstractC09130Jc.A00();
        C117385fT c117385fT = this.A0B;
        FbUserSession fbUserSession = this.A03;
        c117385fT.A00(fbUserSession, mediaResource);
        C5fG c5fG = this.A0E;
        C1C7.A04(fbUserSession, 132623);
        MediaResource mediaResourceA002 = ((C117255fF) c5fG.A00.get()).A00(mediaResource);
        boolean z2 = false;
        if (mediaResourceA002 != null) {
            if (c5vo != C5VO.A0G || (mediaResource2 = mediaResourceA002.A0S) == null || mediaResource2.A07 == mediaResource.A07) {
                z2 = true;
                if (c5vo != null) {
                }
            }
            if (c5vo != C5VO.A0B) {
                c117275fI = this.A0J;
                ListenableFuture listenableFutureA05 = c117275fI.A05(fbUserSession, mediaResource);
                ListenableFuture listenableFuture = listenableFutureA05;
                if (z2) {
                }
                SettableFuture settableFutureA0f = C18N.A0f();
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                c117275fI.A07(fbUserSession, mediaResource, C7VY.A00(null, settableFutureA0f, num, num));
                c117275fI.A07.A0B(mediaResource, jA00);
                if (!C117275fI.A01(mediaResource)) {
                }
            }
        } else if (c5vo != null) {
            if (c5vo != C5VO.A0B && c5vo != C5VO.A0C) {
                c117275fI = this.A0J;
                ListenableFuture listenableFutureA052 = c117275fI.A05(fbUserSession, mediaResource);
                ListenableFuture listenableFuture2 = listenableFutureA052;
                if (z2 || listenableFutureA052 == null) {
                    SettableFuture settableFutureA0f2 = C18N.A0f();
                    Integer num2 = C0RG.A00;
                    C24750yX.A0G(num2, 0);
                    c117275fI.A07(fbUserSession, mediaResource, C7VY.A00(null, settableFutureA0f2, num2, num2));
                    c117275fI.A07.A0B(mediaResource, jA00);
                    if (!C117275fI.A01(mediaResource)) {
                        c117275fI.A0A(fbUserSession, mediaResource, null, settableFutureA0f2);
                        listenableFuture2 = settableFutureA0f2;
                    }
                }
                ((GDM) this.A06.get()).A00(mediaResource.A10);
                return listenableFuture2;
            }
        }
        if (!C7XD.A02.contains(c5vo) || C7XD.A00.contains(mediaResource.A0y)) {
            z = false;
        } else {
            z = true;
            if (h9g.mUploadOriginalMedia) {
            }
        }
        C117385fT c117385fT2 = this.A0J.A06;
        ThreadKey threadKey = mediaResource.A0K;
        if (C18N.A08(AbstractC93744aC.A0L(((C117465fb) C273418w.A0D(c117385fT2.A01)).A00), 36595599558314830L) <= 0 && threadKey != null) {
            ((N10) C273418w.A0D(c117385fT2.A03)).A08.AsH(threadKey);
        }
        PhotoQuality photoQualityA00 = c117385fT2.A00(fbUserSession, mediaResource);
        if (c5vo == C5VO.A0G) {
            C1C7.A04(fbUserSession, 132623);
            C1C7.A04(fbUserSession, 132623);
        }
        Integer num3 = C0RG.A00;
        if (!z) {
            ((GDM) this.A06.get()).A00(mediaResource.A10);
            listenableFutureA01 = C1FJ.A01;
        } else if (c5vo == null || c5vo == C5VO.A0B || c5vo == C5VO.A0C || (mediaResourceA00 = this.A0F.A00(mediaResource)) == null) {
            listenableFutureA01 = A01(photoQualityA00, mediaResource, num3, jA00);
        } else {
            C40728JPx c40728JPx = (C40728JPx) this.A08.get();
            C24750yX.A0G(fbUserSession, 0);
            ListenableFuture listenableFutureSubmit = c40728JPx.A01.submit(new CallableC43209Kar(fbUserSession, c40728JPx, mediaResourceA00));
            C24750yX.A0C(listenableFutureSubmit);
            listenableFutureA01 = C2AA.A00(new C35933H7x(2, jA00, mediaResource, this, photoQualityA00, num3), listenableFutureSubmit, C18N.A14(this.A09));
        }
        AOE aoe = new AOE(0, fbUserSession, this, mediaResource);
        C0M4 c0m4 = this.A09;
        C2AC c2acA00 = C2AA.A00(new C35933H7x(1, jA00, h9g, this, mediaResource, fbUserSession), C2AA.A00(aoe, listenableFutureA01, C18N.A14(c0m4)), C18N.A14(c0m4));
        SettableFuture settableFutureA0f3 = C18N.A0f();
        C1E6.A0C(c0m4, new H8S(2, mediaResource, fbUserSession, h9g, this, settableFutureA0f3), c2acA00);
        return settableFutureA0f3;
    }
}
