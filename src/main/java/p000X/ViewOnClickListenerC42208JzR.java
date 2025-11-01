package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.JzR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42208JzR implements View.OnClickListener {
    public final /* synthetic */ C40783JSc A00;

    public ViewOnClickListenerC42208JzR(C40783JSc c40783JSc) {
        this.A00 = c40783JSc;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C40640JMi c40640JMi;
        boolean z;
        int iA05 = C0DX.A05(2079275544);
        C40783JSc c40783JSc = this.A00;
        if (view != c40783JSc.A02) {
            BetterTextView betterTextView = c40783JSc.A03;
            if (view == betterTextView) {
                if (betterTextView != null) {
                    betterTextView.setSelected(true);
                    AbstractC36439HSu.A0z(c40783JSc.A00, betterTextView, C01872._name_removed__res_0x7f18000c);
                    betterTextView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                }
                BetterTextView betterTextView2 = c40783JSc.A02;
                if (betterTextView2 != null) {
                    betterTextView2.setSelected(false);
                    AbstractC36439HSu.A0z(c40783JSc.A00, betterTextView2, C01872._name_removed__res_0x7f180003);
                    betterTextView2.setShadowLayer(2.0f, 2.0f, 2.0f, C01872._name_removed__res_0x7f180052);
                }
                c40640JMi = c40783JSc.A01;
                z = false;
            }
            C0DX.A0B(454421257, iA05);
        }
        C40783JSc.A00(c40783JSc);
        c40640JMi = c40783JSc.A01;
        z = true;
        C42349K4c c42349K4c = c40640JMi.A00.A0A;
        KDA kda = c42349K4c.A1L;
        kda.A0T.A01 = z;
        C53779Qay c53779Qay = c42349K4c.A1I;
        if (c53779Qay != null) {
            if (z) {
                C52829Pu8 c52829Pu8 = c53779Qay.A09;
                if (c52829Pu8 != null) {
                    c52829Pu8.A01();
                }
                C53779Qay.A00(c53779Qay.A01, c53779Qay);
                InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(kda);
                if (interfaceC44619KzdA00 != null && interfaceC44619KzdA00.BNo().getVisibility() == 0) {
                    c42349K4c.A1I.A03();
                }
            } else {
                C52829Pu8 c52829Pu82 = c53779Qay.A09;
                if (c52829Pu82 != null) {
                    FbUserSession fbUserSession = c53779Qay.A01;
                    C24750yX.A0G(fbUserSession, 0);
                    c52829Pu82.A03.A04(fbUserSession);
                }
            }
        }
        C0DX.A0B(454421257, iA05);
    }
}
