package p000X;

import com.facebook.messaging.media.editing.photo.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerPhotoViewer;
import com.facebook.messaging.media.editing.video.player.VVPMultimediaEditorVideoPlayer;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KHU implements InterfaceC55734RnZ {

    /* renamed from: $t */
    public final int f2422$t;
    public final Object A00;

    public KHU(Object obj, int i) {
        this.f2422$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55734RnZ
    public void CKq(EnumC52188Pet enumC52188Pet, EnumC52188Pet enumC52188Pet2) {
        InterfaceC55734RnZ interfaceC55734RnZ;
        switch (this.f2422$t) {
            case 0:
                C24750yX.A0G(enumC52188Pet2, 1);
                MultimediaEditorVirtualVideoPlayerPhotoViewer multimediaEditorVirtualVideoPlayerPhotoViewer = (MultimediaEditorVirtualVideoPlayerPhotoViewer) this.A00;
                int[] iArr = multimediaEditorVirtualVideoPlayerPhotoViewer.A05;
                if (iArr != null && enumC52188Pet2 == EnumC52188Pet.A05) {
                    ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03)).A0a(iArr);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(enumC52188Pet2, 1);
                if (enumC52188Pet2 == EnumC52188Pet.A05) {
                    HVH hvh = (HVH) this.A00;
                    C24750yX.A0K(hvh, "null cannot be cast to non-null type com.facebook.video.player.events.common.RichVideoPlayerEventSubscriber<com.facebook.video.player.events.RVPAfterVideoPlayedEvent>");
                    hvh.A06(new C6IE(0L));
                    break;
                }
                break;
            case 2:
                C24750yX.A0G(enumC52188Pet2, 1);
                VVPMultimediaEditorVideoPlayer vVPMultimediaEditorVideoPlayer = (VVPMultimediaEditorVideoPlayer) this.A00;
                vVPMultimediaEditorVideoPlayer.A03 = enumC52188Pet2;
                if (enumC52188Pet2 == EnumC52188Pet.A07) {
                    vVPMultimediaEditorVideoPlayer.A06 = false;
                    break;
                }
                break;
            case 3:
                C24750yX.A0G(enumC52188Pet2, 1);
                if (enumC52188Pet2 == EnumC52188Pet.A05) {
                    ((GDL) C273418w.A0D(((MultimediaEditorVirtualVideoPlayerView) this.A00).A0A)).A00();
                    break;
                }
                break;
            case 4:
                C24750yX.A0I(enumC52188Pet, enumC52188Pet2);
                EnumC52188Pet enumC52188Pet3 = EnumC52188Pet.A02;
                if (enumC52188Pet2 != enumC52188Pet3 || enumC52188Pet != enumC52188Pet3) {
                    if (enumC52188Pet2 == EnumC52188Pet.A08) {
                        ((JXQ) this.A00).A09 = null;
                    }
                    Iterator it = ((JXQ) this.A00).A0D.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC55734RnZ) it.next()).CKq(enumC52188Pet, enumC52188Pet2);
                    }
                    break;
                }
            default:
                C24750yX.A0I(enumC52188Pet, enumC52188Pet2);
                EnumC52188Pet enumC52188Pet4 = EnumC52188Pet.A02;
                if (enumC52188Pet2 != enumC52188Pet4) {
                    if ((enumC52188Pet != enumC52188Pet4 || enumC52188Pet2 != EnumC52188Pet.A08) && (interfaceC55734RnZ = ((RBX) this.A00).A04) != null) {
                        interfaceC55734RnZ.CKq(enumC52188Pet, enumC52188Pet2);
                        break;
                    }
                }
                break;
        }
    }
}
