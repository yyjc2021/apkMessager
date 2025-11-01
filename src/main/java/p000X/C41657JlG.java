package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.JlG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41657JlG {
    public final /* synthetic */ C41793Jng A00;

    public C41657JlG(C41793Jng c41793Jng) {
        this.A00 = c41793Jng;
    }

    public static final C40825JUc A00(C41657JlG c41657JlG) {
        C41793Jng c41793Jng = c41657JlG.A00;
        C5VT c5vt = c41793Jng.A05() ? C5VT.A07 : C5VT.A06;
        MediaResourceSendSource mediaResourceSendSource = MediaResourceSendSource.A03;
        MediaResourceCameraPosition mediaResourceCameraPosition = MediaResourceCameraPosition.A01;
        EnumC113715Vc enumC113715Vc = EnumC113715Vc.A03;
        C40265J7g c40265J7g = (C40265J7g) AbstractC93744aC.A0c(c41793Jng.A02, 1, 114881);
        EnumC39923Ix6 enumC39923Ix6 = c40265J7g.A03;
        int i = (enumC39923Ix6 == null ? 0 : ((enumC39923Ix6.degrees - c40265J7g.A04.degrees) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / 90;
        if (i == -1 || i == 0 || i == 1 || i == 2 || i == 3) {
            return new C40825JUc(C41793Jng.A00(c41793Jng), C5VV.A03, c5vt, enumC113715Vc, mediaResourceCameraPosition, mediaResourceSendSource, null, null, null, null, 0, i);
        }
        throw C18N.A0k();
    }

    public void A01(Exception exc) {
        JND jnd;
        C41976Jt4 c41976Jt4;
        C18960nH.A0H("montage_camera_core_take_photo", "onPhotoCaptureError", exc);
        C41793Jng c41793Jng = this.A00;
        JNE jne = c41793Jng.A0U;
        if (jne != null && (jnd = jne.A00.A01) != null && (c41976Jt4 = ((AbstractC37789HxV) jnd.A00).A02) != null) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1L.A09.A08.D2l(0);
        }
        c41793Jng.A04(false);
        c41793Jng.A02();
    }
}
