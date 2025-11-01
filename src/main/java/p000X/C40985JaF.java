package p000X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.google.common.base.Preconditions;

/* renamed from: X.JaF */
/* loaded from: classes8.dex */
public final class C40985JaF {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41570Jjm A01;
    public final /* synthetic */ J6C A02;

    public C40985JaF(FbUserSession fbUserSession, C41570Jjm c41570Jjm, J6C j6c) {
        this.A02 = j6c;
        this.A00 = fbUserSession;
        this.A01 = c41570Jjm;
    }

    public void A00() {
        JVC jvc = this.A02.A07;
        if (jvc != null) {
            InboxAdsPostClickFragment inboxAdsPostClickFragment = jvc.A00;
            if (inboxAdsPostClickFragment.A02 != null) {
                if (inboxAdsPostClickFragment.A03 != null) {
                    AbstractC36438HSt.A0k(inboxAdsPostClickFragment).A00("postclick_user_action_close", inboxAdsPostClickFragment.A03.A00.A0F);
                }
                ((JUN) inboxAdsPostClickFragment.A09.get()).A04 = C0RG.A01;
                ((InputMethodManager) inboxAdsPostClickFragment.A07.get()).hideSoftInputFromWindow(inboxAdsPostClickFragment.A02.getWindowToken(), 0);
                inboxAdsPostClickFragment.A10();
                FbUserSession fbUserSession = inboxAdsPostClickFragment.A00;
                AnonymousClass066.A00(fbUserSession);
                ((C465523b) ((AnonymousClass280) C1C7.A04(fbUserSession, 16752)).A06.get()).A01 = false;
            }
        }
    }

    public void A01() {
        J6C j6c = this.A02;
        C36831iR c36831iR = (C36831iR) j6c.A03.get();
        FbUserSession fbUserSession = this.A00;
        String str = j6c.A06.A0F;
        C24750yX.A0I(fbUserSession, str);
        C65D c65d = C65D.A02;
        C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00(c36831iR), C18M.A00(1408));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("client_token", str);
            c62112rgA0A.A7f("see_more_source", "see_more");
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA0A.A7f("tap_context", c65d.toString());
            c62112rgA0A.Beo();
        }
    }

    public void A02() {
        JVC jvc = this.A02.A07;
        if (jvc != null) {
            InboxAdsPostClickFragment inboxAdsPostClickFragment = jvc.A00;
            Context context = inboxAdsPostClickFragment.getContext();
            C0X0 c0x0 = inboxAdsPostClickFragment.mFragmentManager;
            if (context == null || c0x0 == null || inboxAdsPostClickFragment.A03 == null) {
                return;
            }
            JRX jrx = (JRX) inboxAdsPostClickFragment.A0A.get();
            EnumC105054wK enumC105054wK = EnumC105054wK.A09;
            if (jrx.A01) {
                ((K4T) jrx.A02.get()).A00(enumC105054wK);
            }
            C40720JPn c40720JPn = (C40720JPn) inboxAdsPostClickFragment.A08.get();
            FbUserSession fbUserSession = inboxAdsPostClickFragment.A00;
            AnonymousClass066.A00(fbUserSession);
            InboxAdsData inboxAdsData = inboxAdsPostClickFragment.A03.A00;
            JLT jlt = new JLT(jvc);
            C0M4 c0m4 = c40720JPn.A00;
            ((C120385ls) c0m4.get()).A01 = new KBC(jlt, c40720JPn);
            C120385ls c120385ls = (C120385ls) c0m4.get();
            C65D c65d = C65D.A02;
            Preconditions.checkNotNull(inboxAdsData);
            C36831iR c36831iR = (C36831iR) c120385ls.A06.get();
            String str = inboxAdsData.A0F;
            C24750yX.A0G(str, 1);
            C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00(c36831iR), C18M.A00(1409));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("client_token", str);
                c62112rgA0A.A7f("tap_context", c65d.toString());
                c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
                c62112rgA0A.Beo();
            }
            MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(C120385ls.A00(context, inboxAdsData)));
            Preconditions.checkNotNull(c120385ls.A01);
            menuDialogFragmentA06.A02 = new ACB(0, context, c0x0, fbUserSession, inboxAdsData, c120385ls);
            menuDialogFragmentA06.A1K(new H5N(c120385ls, 0));
            menuDialogFragmentA06.A0x(c0x0, "messenger_inbox_ads_setting_dialog");
        }
    }

    public void A03(C65K c65k, int i) {
        J6C j6c = this.A02;
        if (j6c.A00 == null || j6c.A01 == null || j6c.A07 == null) {
            return;
        }
        if (((J7Z) j6c.A04.get()).A00(j6c.A01, this.A00, j6c.A06, C65D.A02, c65k, this.A01, i)) {
            j6c.A07.A00();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A04(String str) {
        J6C j6c = this.A02;
        C36831iR c36831iR = (C36831iR) j6c.A03.get();
        InboxAdsData inboxAdsData = j6c.A06;
        String str2 = inboxAdsData.A0F;
        C65D c65d = C65D.A02;
        int i = ((InboxAdsMediaInfo) inboxAdsData.A07().get(0)).A01;
        C24750yX.A0H(str2, 0, str);
        C36831iR.A02(c36831iR, c65d, str2, str, i);
    }
}
