package p000X;

import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer;
import com.facebook.orca.R$color.C01872;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stash.core.Stash;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import redex.C$StoreFenceHelper;

/* renamed from: X.6dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138276dk implements InterfaceC22232AiA {
    public C138136dV A00;
    public final /* synthetic */ ThreadViewVideoAttachmentRichPlayer A01;

    public C138276dk(ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer) {
        this.A01 = threadViewVideoAttachmentRichPlayer;
    }

    @Override // p000X.InterfaceC22232AiA
    public void BrY(EnumC105054wK enumC105054wK) {
        InterfaceC164857ms interfaceC164857ms;
        C24750yX.A0G(enumC105054wK, 0);
        C138136dV c138136dV = this.A00;
        if (c138136dV != null) {
            C138126dU c138126dU = c138136dV.A00;
            CallerContext callerContext = C138126dU.A1h;
            Message message = c138126dU.A0Z;
            if (message == null || (interfaceC164857ms = c138126dU.A0p) == null) {
                return;
            }
            interfaceC164857ms.C9W(message, enumC105054wK);
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void BrZ() {
        InterfaceC164857ms interfaceC164857ms;
        C138136dV c138136dV = this.A00;
        if (c138136dV != null) {
            C138126dU c138126dU = c138136dV.A00;
            CallerContext callerContext = C138126dU.A1h;
            Message message = c138126dU.A0Z;
            if (message == null || (interfaceC164857ms = c138126dU.A0p) == null) {
                return;
            }
            interfaceC164857ms.C9X(message);
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void C3E(FbUserSession fbUserSession, C6IJ c6ij) {
        C24750yX.A0G(c6ij, 1);
        C0NH c0nhA06 = C273418w.A06(this.A01.A01);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RVPErrorEvent: ");
        sbA0k.append(c6ij.A02);
        sbA0k.append(" / ");
        c0nhA06.DBI("ThreadViewVideoAttachmentRichPlayer", AnonymousClass001.A0b(c6ij.A00, sbA0k));
        C138136dV c138136dV = this.A00;
        if (c138136dV != null) {
            C138126dU c138126dU = c138136dV.A00;
            CallerContext callerContext = C138126dU.A1h;
            ImageView imageView = c138126dU.A0D;
            if (imageView != null) {
                C1078054i c1078054i = new C1078054i();
                c1078054i.A00 = C01872._name_removed__res_0x7f180045;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC1286864n.A05(imageView, C53F.A0P, c1078054i, C138126dU.A1g);
            }
            TextView textView = c138126dU.A0G;
            if (textView != null) {
                textView.setText(2132023194);
            }
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void C6F() {
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A01;
        RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
        C6J9 c6j9 = richVideoPlayer.A08;
        if (c6j9 != null) {
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            C206359qb c206359qb = (C206359qb) C273418w.A0D(threadViewVideoAttachmentRichPlayer.A02);
            C6I3 c6i3B6N = richVideoPlayer.B6N();
            PlayerOrigin playerOrigin = richVideoPlayer.A0l;
            int iBND = richVideoPlayer.BND();
            int i = videoPlayerParams.A0O;
            boolean zA1S = AbstractC93754aD.A1S((Math.abs(i - iBND) > 2000L ? 1 : (Math.abs(i - iBND) == 2000L ? 0 : -1)));
            richVideoPlayer.Ahp();
            C2R7 c2r7 = new C2R7("messenger_video_started_playing");
            c2r7.A0E(TraceFieldType.VideoId, videoPlayerParams.A0u);
            c2r7.A0A(c6i3B6N, "player");
            c2r7.A0A(playerOrigin, "player_origin");
            if (i > 0) {
                c2r7.A0C(TraceFieldType.Duration, i);
            }
            c2r7.A0G("is_partial", !zA1S);
            C35291fi c35291fi = c206359qb.A00;
            if (C7CZ.A00 == null) {
                synchronized (C7CZ.class) {
                    if (C7CZ.A00 == null) {
                        C7CZ.A00 = new C7CZ(c35291fi);
                    }
                }
            }
            C7CZ.A00.A03(c2r7);
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void CKH(long j) {
        Message message;
        String str;
        C138226de c138226de;
        VideoPlayerParams videoPlayerParams;
        String str2;
        Stash stashA00;
        C138136dV c138136dV = this.A00;
        if (c138136dV != null) {
            C138126dU c138126dU = c138136dV.A00;
            CallerContext callerContext = C138126dU.A1h;
            if (c138126dU.A17) {
                c138126dU.A17 = false;
                C138126dU.A0A(c138126dU);
            }
            C138256dh c138256dh = c138126dU.A0q;
            if (c138256dh != null && (videoPlayerParams = c138126dU.A10) != null && (str2 = videoPlayerParams.A0u) != null && str2.length() != 0 && (stashA00 = C138256dh.A00(c138256dh)) != null) {
                C273418w.A0E(c138256dh.A01).execute(new HDA(stashA00, videoPlayerParams));
            }
            if (!c138126dU.A1C || (message = c138126dU.A0Z) == null || (str = message.A1f) == null || (c138226de = c138126dU.A0V) == null) {
                return;
            }
            FbUserSession fbUserSession = c138126dU.A0I;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C138226de.A00(fbUserSession, c138226de, str, "SEEN");
            c138126dU.A1C = false;
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void CXI(C6IQ c6iq) {
        InterfaceC164857ms interfaceC164857ms;
        C138136dV c138136dV = this.A00;
        if (c138136dV != null) {
            C138126dU c138126dU = c138136dV.A00;
            C138126dU.A0K(c138126dU);
            C138126dU.A04(c138126dU);
            C138126dU c138126dU2 = c138136dV.A00;
            Message message = c138126dU2.A0Z;
            if (message == null || (interfaceC164857ms = c138126dU2.A0p) == null) {
                return;
            }
            interfaceC164857ms.C9U(message, EnumC105054wK.A08);
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void CdJ() {
    }
}
