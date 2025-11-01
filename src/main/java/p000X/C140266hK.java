package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6hK */
/* loaded from: classes4.dex */
public final class C140266hK extends AEU {
    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A02(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, JO0 jo0) {
        Preconditions.checkNotNull(interfaceC22305AjS);
        I8V i8vBHs = interfaceC22305AjS.BHs();
        Preconditions.checkNotNull(i8vBHs);
        ImmutableList immutableListA03 = AbstractC121895oX.A03(i8vBHs.AdN());
        String strA0t = i8vBHs.A0t(486946241);
        if (!TextUtils.isEmpty(strA0t)) {
            try {
                C0C4.A04(strA0t);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        String strA0m = i8vBHs.A0m();
        C7LM c7lm = (C7LM) jo0.A00;
        if (immutableListA03.isEmpty()) {
            c7lm.setVisibility(8);
            return;
        }
        c7lm.setVisibility(0);
        c7lm.A00.setVisibility(0);
        c7lm.A00.A0H(EnumC32459FLb.A0N, strA0m, immutableListA03);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        C7LM c7lm = new C7LM(context, null, AbstractC93744aC.A1W(context) ? 1 : 0);
        AbstractC39202Ij8.A02(c7lm);
        c7lm.A0T(C01932._name_removed__res_0x7f1e07fa);
        c7lm.A00 = (CallToActionContainerView) AbstractC07540Bh.A02(c7lm, R.id._name_removed__res_0x7f0b0608);
        return new C7LE(c7lm);
    }
}
