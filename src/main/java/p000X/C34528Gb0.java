package p000X;

import android.widget.SeekBar;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.Gb0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34528Gb0 implements SeekBar.OnSeekBarChangeListener {
    public int A00;
    public final /* synthetic */ C138126dU A01;

    public C34528Gb0(C138126dU c138126dU) {
        this.A01 = c138126dU;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        C0M4 c0m4;
        C138126dU c138126dU = this.A01;
        C138126dU.A0F(c138126dU);
        C138126dU.A0G(c138126dU);
        if (z) {
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
            if (threadViewVideoAttachmentRichPlayer == null) {
                C24750yX.A0O("threadViewRichPlayer");
                throw C0RU.createAndThrow();
            }
            threadViewVideoAttachmentRichPlayer.A05.Cub(EnumC105054wK.A2M, i);
            C0M4 c0m42 = c138126dU.A0O;
            if (c0m42 != null) {
                c138126dU.A05 = C18P.A0D(c0m42);
                return;
            }
            return;
        }
        SeekBar seekBar2 = c138126dU.A0E;
        if (seekBar2 == null || (c0m4 = c138126dU.A0O) == null) {
            return;
        }
        C24750yX.A0F(seekBar2);
        if (seekBar2.getVisibility() != 0 || C18P.A0D(c0m4) - c138126dU.A05 < 2000) {
            return;
        }
        C138126dU.A0L(c138126dU, false);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        C138126dU c138126dU = this.A01;
        CallerContext callerContext = C138126dU.A1h;
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        EnumC105054wK enumC105054wK = EnumC105054wK.A2M;
        RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
        richVideoPlayer.Cgd(enumC105054wK);
        this.A00 = richVideoPlayer.Ahp();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStopTrackingTouch(SeekBar seekBar) throws NumberFormatException {
        boolean z;
        Message message;
        String str;
        C24750yX.A0G(seekBar, 0);
        C138126dU c138126dU = this.A01;
        CallerContext callerContext = C138126dU.A1h;
        C138246dg c138246dg = c138126dU.A0d;
        String str2 = "threadViewRichPlayer";
        if (c138246dg != null && (message = c138126dU.A0Z) != null && (str = message.A1q) != null && str.equals(c138246dg.A00)) {
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
            if (threadViewVideoAttachmentRichPlayer != null) {
                threadViewVideoAttachmentRichPlayer.A05.ChJ(EnumC105054wK.A2M);
                if (c138126dU.A10 != null) {
                }
            }
        } else {
            if (c138126dU.A10 != null) {
                return;
            }
            C115545c3 c115545c3 = (C115545c3) C273418w.A0D(c138126dU.A1Z);
            if (c138126dU.A0I == null) {
                str2 = "fbUserSession";
            } else {
                VideoPlayerParams videoPlayerParams = c138126dU.A10;
                C77173i9 c77173i9 = videoPlayerParams != null ? videoPlayerParams.A0d : null;
                ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer2 = c138126dU.A0o;
                if (threadViewVideoAttachmentRichPlayer2 != null) {
                    RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer2.A05;
                    C6I3 c6i3B6N = richVideoPlayer.B6N();
                    String str3 = EnumC105054wK.A2M.value;
                    int i = this.A00;
                    int iAhp = richVideoPlayer.Ahp();
                    VideoPlayerParams videoPlayerParams2 = c138126dU.A10;
                    String str4 = videoPlayerParams2 != null ? videoPlayerParams2.A0u : null;
                    PlayerOrigin playerOrigin = richVideoPlayer.A0l;
                    VideoPlayerParams videoPlayerParams3 = c138126dU.A10;
                    C24750yX.A0F(videoPlayerParams3);
                    boolean z2 = videoPlayerParams3.A1i;
                    VideoPlayerParams videoPlayerParams4 = c138126dU.A10;
                    C24750yX.A0F(videoPlayerParams4);
                    boolean z3 = videoPlayerParams4.A1a;
                    L6Q l6qB5z = richVideoPlayer.B5z();
                    if (l6qB5z != null) {
                        z = l6qB5z.BYm();
                    }
                    c115545c3.A0m(c6i3B6N, playerOrigin, videoPlayerParams, c77173i9, str3, str4, i, iAhp, z2, z3, z);
                    return;
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
