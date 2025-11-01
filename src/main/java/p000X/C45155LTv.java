package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.crossapp.BrowserMobileConfigFactory;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.LTv */
/* loaded from: classes9.dex */
public final class C45155LTv extends LL9 {
    public static final String __redex_internal_original_name = "BondiOverflowDialogFragment";
    public boolean A07;
    public FbUserSession A08;
    public final C47661Mm7 A09;
    public final C47032Maz A0A;
    public List A06 = AnonymousClass001.A0t();
    public List A05 = AnonymousClass001.A0t();
    public List A04 = AnonymousClass001.A0t();
    public InterfaceC44638Kzx A01 = null;
    public InterfaceC44638Kzx A00 = null;
    public String A03 = ConstantsKt.CAMERA_ID_FRONT;
    public OZQ A02 = null;

    public C45155LTv() {
        new BrowserMobileConfigFactory(C18N.A0G());
        this.A09 = new C47661Mm7();
        this.A0A = new C47032Maz();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        LithoView lithoView;
        IMB imb;
        this.A08 = AbstractC44815L6u.A0B(this);
        Context context = getContext();
        if (context == null) {
            return super.A0y(bundle);
        }
        ViewOnClickListenerC48817NbU viewOnClickListenerC48817NbU = this.A07 ? new ViewOnClickListenerC48817NbU(5, C17980lP.A00, this, context) : null;
        if (this.A01 != null) {
            LithoView lithoView2 = new LithoView(context);
            InterfaceC44638Kzx interfaceC44638Kzx = this.A00;
            List list = this.A05;
            List list2 = this.A04;
            InterfaceC44638Kzx interfaceC44638Kzx2 = this.A01;
            AbstractC22360AkL.A1O(list, list2);
            C24750yX.A0G(interfaceC44638Kzx2, 5);
            C38479IMy c38479IMy = new C38479IMy();
            c38479IMy.A01 = this;
            c38479IMy.A02 = interfaceC44638Kzx;
            c38479IMy.A05 = list;
            c38479IMy.A04 = list2;
            c38479IMy.A03 = interfaceC44638Kzx2;
            c38479IMy.A00 = viewOnClickListenerC48817NbU;
            imb = c38479IMy;
            lithoView = lithoView2;
        } else {
            LithoView lithoView3 = new LithoView(context);
            FbUserSession fbUserSession = this.A08;
            List list3 = this.A06;
            C18P.A1J(fbUserSession, list3);
            IMB imb2 = new IMB();
            imb2.A02 = fbUserSession;
            imb2.A01 = this;
            imb2.A03 = list3;
            imb2.A00 = viewOnClickListenerC48817NbU;
            imb = imb2;
            lithoView = lithoView3;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(imb);
        DialogC37023HhI dialogC37023HhIA11 = A11(lithoView, getString(R.string._name_removed__res_0x7f140021), this.A07);
        return dialogC37023HhIA11 != null ? dialogC37023HhIA11 : super.A0y(bundle);
    }
}
