package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.messagereply.MessageReplySummaryView;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.common.VideoPlugin;

/* loaded from: classes5.dex */
public final class AHZ implements InterfaceC76003eL {

    /* renamed from: $t */
    public final int f807$t;
    public final Object A00;

    public AHZ(Object obj, int i) {
        this.f807$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76003eL
    public /* bridge */ /* synthetic */ void C98(View view) {
        ImageView imageView;
        C190448xy c190448xy;
        int i;
        switch (this.f807$t) {
            case 0:
                TextView textView = (TextView) view;
                C24750yX.A0G(textView, 0);
                MessageReplySummaryView messageReplySummaryView = (MessageReplySummaryView) this.A00;
                MessageReplySummaryView.A03(messageReplySummaryView);
                C29T c29t = C29T.A02;
                textView.setTextSize(AbstractC165607oQ.A03(c29t));
                textView.setTypeface(AbstractC49822Hj.A04(c29t).A00(AbstractC93734aB.A0B(messageReplySummaryView)));
                return;
            case 1:
                imageView = (ImageView) view;
                C24750yX.A0G(imageView, 0);
                c190448xy = (C190448xy) this.A00;
                C53F c53f = C190448xy.A0T;
                C30389EKx c30389EKx = (C30389EKx) C273418w.A0D(c190448xy.A0L);
                Resources resourcesA08 = AbstractC165607oQ.A08(c190448xy);
                C36562HYp c36562HYp = new C36562HYp(C01903.m4_participant_actions_view_background, 0);
                C36562HYp c36562HYp2 = new C36562HYp(C01903.m4_participant_actions_view_background_pressed, 0);
                C36562HYp c36562HYp3 = new C36562HYp(C30389EKx.A00(c30389EKx).A04(EnumC34131dQ.A2o), 0);
                imageView.setImageDrawable(AbstractC36561HYo.A04(resourcesA08, null, c36562HYp, c36562HYp2, c36562HYp, c36562HYp2, c36562HYp3, c36562HYp3, c36562HYp3, c36562HYp3, false, false));
                i = 56;
                break;
            case 2:
                imageView = (ImageView) view;
                C24750yX.A0G(imageView, 0);
                c190448xy = (C190448xy) this.A00;
                C53F c53f2 = C190448xy.A0T;
                C30389EKx c30389EKx2 = (C30389EKx) C273418w.A0D(c190448xy.A0L);
                FbUserSession fbUserSession = c190448xy.A0I;
                Resources resourcesA082 = AbstractC165607oQ.A08(c190448xy);
                C24750yX.A0G(fbUserSession, 0);
                int iA04 = C30389EKx.A00(c30389EKx2).A04(EnumC34131dQ.A6M);
                int iA042 = C30389EKx.A00(c30389EKx2).A04(EnumC34131dQ.A6L);
                C45801zo c45801zo = (C45801zo) C273418w.A0D(c30389EKx2.A00);
                C36562HYp c36562HYp4 = new C36562HYp(C01903.m4_expand_view_background, 0);
                C36562HYp c36562HYp5 = new C36562HYp(C01903.m4_expand_view_background_pressed, 0);
                imageView.setImageDrawable(AbstractC36561HYo.A03(resourcesA082, c45801zo, c36562HYp4, c36562HYp5, new C36562HYp(C01903.m4_expand_view_background, 0), c36562HYp5, new C36562HYp(iA04, -1), new C36562HYp(iA04, -1), new C36562HYp(iA042, -1), new C36562HYp(iA042, -1), R.attr.state_checked, false, false, false, false));
                i = 55;
                break;
            case 3:
                ImageView imageView2 = (ImageView) view;
                C24750yX.A0G(imageView2, 0);
                C190448xy c190448xy2 = (C190448xy) this.A00;
                C53F c53f3 = C190448xy.A0T;
                imageView2.setImageDrawable(C30389EKx.A00((C30389EKx) C273418w.A0D(c190448xy2.A0L)).A0B(EnumC34131dQ.A57, EnumC45771zl.SIZE_28, AbstractC165607oQ.A08(c190448xy2).getColor(C01872._name_removed__res_0x7f180003, null)));
                return;
            default:
                RichVideoPlayer richVideoPlayer = (RichVideoPlayer) view;
                C24750yX.A0G(richVideoPlayer, 0);
                richVideoPlayer.A0K(C6I3.A0B);
                richVideoPlayer.A0R(new VideoPlugin((Context) this.A00));
                richVideoPlayer.A0U(true);
                richVideoPlayer.setBackgroundResource(C01872._name_removed__res_0x7f1800de);
                return;
        }
        A8B.A01(imageView, c190448xy, i);
    }
}
