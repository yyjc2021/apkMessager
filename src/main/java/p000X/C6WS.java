package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.6WS */
/* loaded from: classes4.dex */
public final class C6WS extends AbstractC1518678r {
    public C0X0 A00;
    public ThreadSummary A01;
    public String A02;
    public InterfaceC76673fl A03;
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 163996);
    public final InterfaceC12750aj A05;
    public final InterfaceC12750aj A06;

    public C6WS(C45U c45u) {
        this.A03 = c45u.BBz();
        Object objA09 = AbstractC272018e.A09(null, 66026);
        this.A05 = new C8sZ(objA09, this, 3);
        this.A06 = new C8sZ(objA09, this, 4);
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025215;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "VIEW_PROFILE";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) throws NumberFormatException {
        C58462jc c58462jc = super.A01;
        boolean zA04 = C0Nt.A04(context.getPackageManager(), "com.facebook.katana");
        boolean zA01 = AbstractC157357Zr.A01(this.A01, this.A02);
        String strA03 = ((C158067bB) this.A04.get()).A03(fbUserSession, c58462jc);
        if (TextUtils.isEmpty(strA03)) {
            return;
        }
        if (!zA04 || zA01) {
            C1CP c1cp = new C1CP();
            c1cp.A04(strA03);
            ((C34410GQa) this.A05.get()).A03(this.A00, fbUserSession, new User(c1cp));
            return;
        }
        String string = AbstractC93734aB.A0H(AbstractC10760Rg.A0Z(C33651cP.A1C, "marketplace_profile_full_screen")).buildUpon().appendQueryParameter("id", strA03).toString();
        C32846FdE c32846FdE = (C32846FdE) this.A06.get();
        try {
            Uri uriA04 = C0C4.A04(string);
            if (uriA04 != null) {
                uriA04.buildUpon().appendQueryParameter("ref", "MESSENGER_BANNER");
                ((C140926iV) c32846FdE.A00.get()).A0M(context, uriA04, fbUserSession, "MarketplaceUniversalNavigationUtil.openDeeplinkWithReferralSurface");
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
