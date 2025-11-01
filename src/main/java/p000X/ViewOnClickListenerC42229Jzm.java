package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.VideoQualityPlugin;

/* renamed from: X.Jzm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42229Jzm implements View.OnClickListener {
    public boolean A00;
    public final /* synthetic */ VideoQualityPlugin A01;

    public ViewOnClickListenerC42229Jzm(VideoQualityPlugin videoQualityPlugin) {
        this.A01 = videoQualityPlugin;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        int i;
        C2R7 c2r7A00;
        Uri uri;
        int iA05 = C0DX.A05(1034827667);
        VideoQualityPlugin videoQualityPlugin = this.A01;
        L6Q l6q = ((AbstractC36482HUz) videoQualityPlugin).A08;
        if (l6q == null) {
            i = 236398335;
        } else {
            Integer num = this.A00 ? C0RG.A01 : C0RG.A00;
            C6IC c6ic = ((AbstractC36482HUz) videoQualityPlugin).A06;
            if (c6ic != null) {
                c6ic.A0A(new C6JX(EnumC105054wK.A2g, num, null));
            }
            boolean zA1W = C18O.A1W(l6q.BNU(), C0RG.A00);
            if (this.A00 != zA1W) {
                VideoPlayerParams videoPlayerParams = videoQualityPlugin.A04;
                if (videoPlayerParams != null) {
                    C77173i9 c77173i9 = videoPlayerParams.A0d;
                    String str = videoPlayerParams.A0u;
                    if (c77173i9 != null && str != null) {
                        FbUserSession fbUserSessionA02 = C1BN.A02();
                        C115545c3 c115545c3 = (C115545c3) C273418w.A0D(videoQualityPlugin.A0I);
                        PlayerOrigin playerOriginB6J = l6q.B6J();
                        C6I3 c6i3B6N = l6q.B6N();
                        int iAhp = l6q.Ahp();
                        boolean z = videoPlayerParams.A1i;
                        VideoDataSource videoDataSource = videoPlayerParams.A0a;
                        String host = (videoDataSource == null || (uri = videoDataSource.A07) == null) ? null : uri.getHost();
                        AbstractC93754aD.A1L(fbUserSessionA02, playerOriginB6J);
                        if (zA1W) {
                            C24750yX.A0G(c6i3B6N, 4);
                            c2r7A00 = AbstractC115555c4.A00(C0RG.A0F);
                        } else {
                            C24750yX.A0G(c6i3B6N, 4);
                            c2r7A00 = AbstractC115555c4.A00(C0RG.A0G);
                            c2r7A00.A0E(TraceFieldType.VideoId, str);
                        }
                        c2r7A00.A0B("video_time_position", iAhp / 1000.0f);
                        C115545c3.A09(c2r7A00, fbUserSessionA02, c6i3B6N, playerOriginB6J, c115545c3, c77173i9, str, host, z, false);
                    }
                }
                this.A00 = zA1W;
                FbTextView fbTextView = videoQualityPlugin.A02;
                if (fbTextView != null) {
                    fbTextView.setTextColor(zA1W ? videoQualityPlugin.A0F : videoQualityPlugin.A0E);
                    fbTextView.setText(2132022980);
                }
            }
            i = -1389671336;
        }
        C0DX.A0B(i, iA05);
    }
}
