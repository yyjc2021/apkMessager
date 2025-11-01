package p000X;

import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JVO {
    public final /* synthetic */ MultimediaEditorVirtualVideoPlayerView A00;

    public JVO(MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView) {
        this.A00 = multimediaEditorVirtualVideoPlayerView;
    }

    public final void A00(C53733QZw c53733QZw) {
        MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = this.A00;
        C24750yX.A0F(c53733QZw);
        Integer num = C0RG.A0C;
        int i = c53733QZw.A05;
        int i2 = c53733QZw.A03;
        int i3 = c53733QZw.A04;
        int width = multimediaEditorVirtualVideoPlayerView.getWidth();
        int height = multimediaEditorVirtualVideoPlayerView.getHeight();
        C24750yX.A0G(num, 1);
        C38285IEu c38285IEu = new C38285IEu();
        c38285IEu.A05 = num;
        c38285IEu.A02 = i;
        c38285IEu.A00 = i2;
        c38285IEu.A01 = i3;
        c38285IEu.A04 = width;
        c38285IEu.A03 = height;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JVN jvn = multimediaEditorVirtualVideoPlayerView.A00;
        if (jvn != null) {
            jvn.A00(c38285IEu);
        }
    }
}
