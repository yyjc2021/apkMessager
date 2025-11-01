package p000X;

import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;

/* loaded from: classes7.dex */
public final class F71 extends XMALinearLayout implements CallerContextable {
    public static final String __redex_internal_original_name = "CommerceProductItemView";
    public TextView A00;
    public TextView A01;
    public TextView A02;
    public FbDraweeView A03;
    public C0M4 A04;
    public G21 A05;
    public CallToActionContainerView A06;

    @Override // com.facebook.messaging.xma.p073ui.XMALinearLayout
    public void A0F(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0) {
        this.A06.D6v(fbUserSession, interfaceC187018r0);
    }
}
