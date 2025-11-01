package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;

/* renamed from: X.Cx3 */
/* loaded from: classes6.dex */
public final class C27542Cx3 {
    public boolean A00;
    public boolean A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ C0X0 A03;
    public final /* synthetic */ FbUserSession A04;

    public C27542Cx3(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        this.A02 = context;
        this.A03 = c0x0;
        this.A04 = fbUserSession;
    }

    public void A00() {
        Context context = this.A02;
        if (AbstractC31971Xk.A00(context)) {
            AbstractC22362AkN.A15(context, AbstractC26482CeH.A00(context, "", "", this.A01), D2X.A03);
            return;
        }
        if (this.A00) {
            return;
        }
        if (this.A01) {
            AbstractC272018e.A05(147954);
            C0X0 c0x0 = this.A03;
            MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = new MsgrQuicksnapComposerFragment();
            msgrQuicksnapComposerFragment.A03 = this;
            AbstractC22359AkK.A1B(msgrQuicksnapComposerFragment, c0x0, "MsgrQuicksnapComposerFragment");
        } else {
            AbstractC272018e.A05(147952);
            D3G.A00(this.A04, this, new D3G(this.A03), "");
        }
        this.A00 = true;
    }
}
