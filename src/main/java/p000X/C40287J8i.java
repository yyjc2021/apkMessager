package p000X;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.picker.MediaPickerPopupVideoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.common.VideoPlugin;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.J8i */
/* loaded from: classes8.dex */
public final class C40287J8i {
    public Context A00;
    public GridLayoutManager A01;
    public RecyclerView A02;
    public ViewTreeObserverOnGlobalLayoutListenerC42264K0v A03;
    public HtT A04;
    public C37520HsF A05;

    public void A00() {
        MediaPickerPopupVideoView mediaPickerPopupVideoView;
        RichVideoPlayer richVideoPlayer;
        HtT htT = this.A04;
        if (htT != null) {
            EnumC105054wK enumC105054wK = EnumC105054wK.A09;
            J6O j6o = htT.A04;
            if (j6o.A05 == C5VO.A0I && (mediaPickerPopupVideoView = j6o.A03) != null && (richVideoPlayer = mediaPickerPopupVideoView.A04) != null) {
                C6IX c6ixB6L = richVideoPlayer.B6L();
                if (c6ixB6L == null || (c6ixB6L != C6IX.A02 && c6ixB6L != C6IX.A06)) {
                    mediaPickerPopupVideoView.A04.Cgd(enumC105054wK);
                }
                mediaPickerPopupVideoView.A04.setVisibility(8);
            }
            this.A04 = null;
        }
    }

    public void A01(FbUserSession fbUserSession) {
        C37520HsF c37520HsF;
        HtT htT;
        MediaPickerPopupVideoView mediaPickerPopupVideoView;
        if (this.A01 == null || (c37520HsF = this.A05) == null || c37520HsF.getItemCount() == 0 || ((HRG) C1C7.A04(fbUserSession, 132652)).Bcc()) {
            return;
        }
        int iA1r = this.A01.A1r();
        int iA1t = this.A01.A1t();
        if (iA1r == -1 || iA1t == -1) {
            return;
        }
        List listUnmodifiableList = Collections.unmodifiableList(this.A05.A0K);
        HtT htT2 = null;
        HtT htT3 = null;
        int i = -1;
        while (iA1r <= iA1t) {
            C44C c44cA0l = this.A02.A0l(iA1r);
            if (c44cA0l != null && (c44cA0l instanceof HtT)) {
                HtT htT4 = (HtT) c44cA0l;
                if (htT4.A04.A05 != C5VO.A0I) {
                    continue;
                } else {
                    if (htT2 == null) {
                        htT2 = htT4;
                    }
                    if (listUnmodifiableList == null || listUnmodifiableList.isEmpty()) {
                        break;
                    }
                    MediaResource mediaResource = htT4.A09;
                    if (listUnmodifiableList.get(AnonymousClass001.A05(listUnmodifiableList)).equals(mediaResource)) {
                        htT3 = htT4;
                        break;
                    }
                    int iIndexOf = listUnmodifiableList.indexOf(mediaResource);
                    if (iIndexOf != -1 && iIndexOf > i) {
                        htT3 = htT4;
                        i = iIndexOf;
                    }
                }
            }
            iA1r++;
        }
        if (htT3 != null) {
            htT = this.A04;
            if (htT != htT3) {
                A00();
                this.A04 = htT3;
                htT = htT3;
            }
        } else {
            if (htT2 == null) {
                A00();
                return;
            }
            htT = this.A04;
            if (htT != htT2) {
                A00();
                this.A04 = htT2;
                htT = htT2;
            }
        }
        Preconditions.checkNotNull(htT);
        EnumC105054wK enumC105054wK = EnumC105054wK.A09;
        J6O j6o = htT.A04;
        C5VO c5vo = j6o.A05;
        C5VO c5vo2 = C5VO.A0I;
        if (c5vo != c5vo2 || (mediaPickerPopupVideoView = j6o.A03) == null) {
            return;
        }
        mediaPickerPopupVideoView.A06 = j6o.A08;
        MediaResource mediaResource2 = j6o.A06;
        C06D.A02(mediaResource2);
        ThreadKey threadKey = j6o.A04;
        Preconditions.checkArgument(C18O.A1W(mediaResource2.A0R, c5vo2));
        C475727j c475727j = mediaPickerPopupVideoView.A00;
        if (c475727j != null) {
            c475727j.A00(true);
            mediaPickerPopupVideoView.A00 = null;
        }
        if (mediaPickerPopupVideoView.A04 == null) {
            mediaPickerPopupVideoView.A01 = C271818c.A00(16397);
            mediaPickerPopupVideoView.A05 = (ExecutorService) C272118f.A01(16421);
            mediaPickerPopupVideoView.A0T(C01932._name_removed__res_0x7f1e03dc);
            RichVideoPlayer richVideoPlayer = (RichVideoPlayer) AbstractC07540Bh.A02(mediaPickerPopupVideoView, R.id._name_removed__res_0x7f0b0a71);
            mediaPickerPopupVideoView.A04 = richVideoPlayer;
            richVideoPlayer.A0S(FKZ.A02);
            RichVideoPlayer richVideoPlayer2 = mediaPickerPopupVideoView.A04;
            richVideoPlayer2.A0R(new VideoPlugin(richVideoPlayer2.getContext()));
            mediaPickerPopupVideoView.A04.A0K(C6I3.A0F);
            boolean z = mediaPickerPopupVideoView.A06;
            RichVideoPlayer richVideoPlayer3 = mediaPickerPopupVideoView.A04;
            if (z) {
                richVideoPlayer3.A0U(false);
            } else {
                richVideoPlayer3.A0U(true);
            }
            mediaPickerPopupVideoView.A04.A0O(PlayerOrigin.A0K);
            mediaPickerPopupVideoView.A04.setVisibility(4);
        }
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) ECG.A0t(mediaPickerPopupVideoView.A01)).submit(new CallableC43217Kaz(0, fbUserSession, threadKey, mediaPickerPopupVideoView, mediaResource2));
        C37820Hy2 c37820Hy2 = new C37820Hy2(fbUserSession, mediaPickerPopupVideoView, 6);
        mediaPickerPopupVideoView.A00 = new C475727j(c37820Hy2, listenableFutureSubmit);
        ExecutorService executorService = mediaPickerPopupVideoView.A05;
        Preconditions.checkNotNull(executorService);
        C1E6.A0E(c37820Hy2, listenableFutureSubmit, executorService);
        j6o.A03.A0U(fbUserSession, enumC105054wK);
    }
}
