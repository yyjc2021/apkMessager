package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.nativepagereply.plugins.richmedia.keyboard.BusinessInboxSendFileKeyboardView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.LuM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46228LuM extends AbstractC42536KBi {
    public FbUserSession A00;

    @Override // p000X.AbstractC42536KBi
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) throws Resources.NotFoundException {
        C24750yX.A0G(viewGroup, 0);
        Context contextA0B = AbstractC93734aB.A0B(viewGroup);
        BusinessInboxSendFileKeyboardView businessInboxSendFileKeyboardView = new BusinessInboxSendFileKeyboardView(contextA0B, null, 0);
        businessInboxSendFileKeyboardView.A02 = C273318u.A01(contextA0B, 66203);
        businessInboxSendFileKeyboardView.A01 = C273518x.A00(83015);
        M29 m29 = new M29(contextA0B);
        m29.A01 = (MigColorScheme) AbstractC22352AkD.A0J(contextA0B, 66203).get();
        m29.A0T(C01932._name_removed__res_0x7f1e00e6);
        m29.A00 = (LithoView) AbstractC07540Bh.A02(m29, R.id._name_removed__res_0x7f0b0340);
        M29.A00(C1BN.A08(AbstractC272018e.A07(contextA0B, 65552)), m29);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        businessInboxSendFileKeyboardView.A04 = m29;
        LithoView lithoView = (LithoView) AbstractC22353AkE.A0G(m29, R.id._name_removed__res_0x7f0b0341);
        businessInboxSendFileKeyboardView.A03 = lithoView;
        businessInboxSendFileKeyboardView.A06 = new C137236bs(contextA0B);
        businessInboxSendFileKeyboardView.A05 = AbstractC165627oS.A0o(businessInboxSendFileKeyboardView.A02);
        m29.A02 = new C22490AmU(1, businessInboxSendFileKeyboardView, AbstractC44810L6p.A0A(AbstractC272018e.A07(contextA0B, 65552)));
        businessInboxSendFileKeyboardView.A0Z(m29, lithoView);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return businessInboxSendFileKeyboardView;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean Bqr() {
        View view = super.A00;
        if (view != null) {
            return ((AbstractC39182Ii6) view).A0f();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CxQ(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((AbstractC39182Ii6) view).A0c(migColorScheme);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean D84() {
        return true;
    }
}
