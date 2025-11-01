package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.Jmx */
/* loaded from: classes8.dex */
public final class C41752Jmx {
    public final C0M4 A01 = AbstractC36436HSr.A0b();
    public final C0M4 A03 = AbstractC36437HSs.A0g();
    public final C0M4 A00 = C271818c.A00(147462);
    public final C0M4 A02 = AbstractC36436HSr.A0Z();

    private void A00() {
        C0M4 c0m4 = this.A03;
        C18N.A0b(c0m4).A06();
        C18N.A0b(c0m4).A0C(AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)));
        if (C18N.A1X(C1CO.A08(), 36310632783086564L) || C18N.A1X(C1CO.A08(), 36310632783021027L)) {
            return;
        }
        AbstractC93734aB.A0t(this.A02).A05("fup_traffic_light");
    }

    public synchronized void A01() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36310632782496733L)) {
            mobileConfigUnsafeContext.Ac4(36310632782627806L);
            mobileConfigUnsafeContext.Ac4(36310632782693343L);
            mobileConfigUnsafeContext.Ac4(36310632782758880L);
            this.A00.get();
            A00();
        }
    }

    public synchronized void A02(View view, FbUserSession fbUserSession) {
        if (A03()) {
            AbstractC36435HSq.A12(this.A01).A04(fbUserSession, "freemium_banner_tooltip_with_fup", view.getResources().getString(2132022876));
            this.A00.get();
            A00();
        }
    }

    public boolean A03() {
        C0M4 c0m4 = this.A02;
        if (AbstractC93734aB.A0t(c0m4).A05("low_res_photos_on_zb") || AbstractC93734aB.A0t(c0m4).A05("zorp_new_res_banner_bottom_sheet")) {
            return C18N.A1X(C1CO.A08(), 2342153641995994074L);
        }
        return false;
    }
}
