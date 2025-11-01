package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.businesschatdisclosure.p030ui.BusinessChatDisclosureFragment;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.user.model.User;

/* renamed from: X.94A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C94A implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f642$t;
    public final Object A00;
    public final Object A01;

    public C94A(Object obj, Object obj2, int i) {
        this.f642$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        if (this.f642$t != 0) {
            if (user != null) {
                ((AdvancedCryptoThreadOpener) AbstractC29061Hl.A06((AnonymousClass473) this.A01, 82943)).A04(((C137236bs) this.A00).A00, EnumC28021Bz.A0r, user);
                return;
            }
            return;
        }
        if (user != null) {
            C181008fR c181008fR = (C181008fR) this.A01;
            if (user.A0D()) {
                String str = ((FbUserSessionImpl) c181008fR.A00).A02;
                String str2 = user.A17;
                C24750yX.A0C(str2);
                if (AbstractC119615kT.A01(true) && ((C119775kl) C273418w.A0D(c181008fR.A01)).A02()) {
                    C0X0 c0x0BH4 = c181008fR.A03.BH4();
                    C0A7 c0a7 = new C0A7(c0x0BH4);
                    Fragment fragmentA0a = c0x0BH4.A0a("BusinessChatDisclosureFragment");
                    if (fragmentA0a != null) {
                        c0a7.A0L(fragmentA0a);
                    }
                    c0a7.A0X(null);
                    BusinessChatDisclosureFragment businessChatDisclosureFragment = new BusinessChatDisclosureFragment();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("user_id", str);
                    bundleA0G.putString("page_id", str2);
                    businessChatDisclosureFragment.setArguments(bundleA0G);
                    businessChatDisclosureFragment.A0x(c0x0BH4, "BusinessChatDisclosureFragment");
                }
            }
        }
    }
}
