package com.facebook.messaging.rtc.incall.impl.vcl;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.SingletonImmutableSet;
import p000X.ADO;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC187008qz;
import p000X.AbstractC29061Hl;
import p000X.AbstractC40246J6j;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C40531pn;
import p000X.C41681s6;
import p000X.C49W;
import p000X.C62112rg;
import p000X.C78343kV;
import p000X.C8JM;
import p000X.C9MI;
import p000X.C9RQ;
import p000X.DialogC39082Ift;
import p000X.K61;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class RemoveUserInterstitialDialogFragment extends AbstractC48312Ay {
    public DialogC39082Ift A00;
    public LithoView A01;
    public ADO A02;
    public FbUserSession A03;
    public C273418w A04;
    public final C273418w A06 = C273318u.A00(82030);
    public final C273418w A05 = C273318u.A02(this, 66204);
    public final AbstractC40246J6j A07 = new AbstractC40246J6j() { // from class: X.9Cv
        @Override // p000X.AbstractC40246J6j
        public void A00(InterfaceC44231KtD interfaceC44231KtD) {
            if (C24750yX.areEqual(JIR.A00, interfaceC44231KtD)) {
                this.A00.A0z();
            }
        }
    };

    public static final C9MI A06(C41681s6 c41681s6, RemoveUserInterstitialDialogFragment removeUserInterstitialDialogFragment, UserKey userKey, String str, String str2, boolean z) {
        int i;
        String strA0Z;
        FbUserSession fbUserSession = removeUserInterstitialDialogFragment.A03;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (z) {
            C273418w.A0G(removeUserInterstitialDialogFragment.A06);
            i = 2132031608;
        } else {
            i = 2132031613;
        }
        String strA0u = AbstractC165617oR.A0u(c41681s6, str, i);
        if (z) {
            strA0Z = c41681s6.A0P(2132031607);
            C24750yX.A0F(strA0Z);
        } else {
            strA0Z = AbstractC10760Rg.A0Z(AbstractC10760Rg.A0m(AbstractC165617oR.A0u(c41681s6, str, 2132031609), (str2 == null || str2.length() == 0) ? "\n" : c41681s6.A0Q(2132031606, str, str2), "\n\n", ' '), AbstractC165617oR.A0u(c41681s6, AbstractC165607oQ.A09(c41681s6).getString(2132026101), 2132031605));
        }
        String strA0u2 = AbstractC165617oR.A0u(c41681s6, str, 2132031612);
        String strA0P = c41681s6.A0P(z ? 2132031611 : 2132031610);
        String strA0P2 = c41681s6.A0P(2132032185);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(removeUserInterstitialDialogFragment.A05);
        C9RQ c9rq = new C9RQ(removeUserInterstitialDialogFragment);
        AbstractC165617oR.A1U(strA0Z, 4, migColorSchemeA0o);
        C9MI c9mi = new C9MI();
        c9mi.A00 = fbUserSession;
        c9mi.A03 = userKey;
        c9mi.A07 = strA0u;
        c9mi.A08 = strA0Z;
        c9mi.A05 = strA0u2;
        c9mi.A04 = strA0P;
        c9mi.A06 = strA0P2;
        c9mi.A01 = c9rq;
        c9mi.A02 = migColorSchemeA0o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mi;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Bundle bundleRequireArguments = requireArguments();
        UserKey userKey = (UserKey) bundleRequireArguments.getParcelable("user_key_to_remove");
        if (userKey == null) {
            throw AnonymousClass001.A0O();
        }
        String string = bundleRequireArguments.getString("user_name_to_remove");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        String string2 = bundleRequireArguments.getString("link_creator_name");
        boolean z = bundleRequireArguments.getBoolean("is_meetup_link", false);
        C41681s6 c41681s6 = new C41681s6(requireContext());
        this.A01 = LithoView.A04(c41681s6, ComponentTree.A01(A06(c41681s6, this, userKey, string, string2, z), c41681s6).A00());
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(requireContext(), 0);
        this.A00 = dialogC39082Ift;
        dialogC39082Ift.A09(K61.A00);
        dialogC39082Ift.A0B(false);
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        dialogC39082Ift.setContentView(lithoView);
        C273418w c273418w = this.A04;
        if (c273418w == null) {
            C24750yX.A0O("videoChatLinksAnalyticsLogger");
            throw C0RU.createAndThrow();
        }
        C8JM c8jm = (C8JM) C273418w.A0D(c273418w);
        if (!C8JM.A0B(c8jm)) {
            C62112rg c62112rgA02 = AbstractC187008qz.A02();
            if (c62112rgA02.isSampled()) {
                AbstractC165637oT.A1B(c62112rgA02, "remove_guest_sheet_shown");
                C49W c49w = c8jm.A09;
                if (c49w.BV1()) {
                    C40531pn c40531pn = (C40531pn) c49w;
                    AbstractC165647oU.A10(c62112rgA02, c40531pn);
                    AbstractC165637oT.A1A(c62112rgA02, c40531pn);
                }
                C8JM.A04(c62112rgA02, c8jm);
                C8JM.A05(c62112rgA02, c8jm);
                C8JM.A03(c62112rgA02, c8jm);
                c62112rgA02.A7f("links_surface", "messenger_guest_removal_sheet");
                c62112rgA02.A7a("user_ids_to_be_removed", new SingletonImmutableSet(userKey.f3830id));
                c62112rgA02.Beo();
            }
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. User: %s.", "remove_guest_sheet_shown", userKey.f3830id);
        }
        DialogC39082Ift dialogC39082Ift2 = this.A00;
        if (dialogC39082Ift2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        dialogC39082Ift2.A08 = this.A07;
        return dialogC39082Ift2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008b  */
    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCancel(DialogInterface dialogInterface) {
        boolean z;
        C24750yX.A0G(dialogInterface, 0);
        C273418w c273418w = this.A04;
        if (c273418w == null) {
            C24750yX.A0O("videoChatLinksAnalyticsLogger");
            throw C0RU.createAndThrow();
        }
        C8JM c8jm = (C8JM) C273418w.A0D(c273418w);
        UserKey userKey = this.mArguments != null ? (UserKey) requireArguments().getParcelable("user_key_to_remove") : null;
        if (!C8JM.A0B(c8jm)) {
            C62112rg c62112rgA02 = AbstractC187008qz.A02();
            if (c62112rgA02.isSampled()) {
                AbstractC165637oT.A1B(c62112rgA02, "remove_guest_sheet_dismissed");
                z = true;
                C49W c49w = c8jm.A09;
                if (c49w.BV1()) {
                    C40531pn c40531pn = (C40531pn) c49w;
                    AbstractC165647oU.A10(c62112rgA02, c40531pn);
                    AbstractC165637oT.A1A(c62112rgA02, c40531pn);
                }
                C8JM.A04(c62112rgA02, c8jm);
                C8JM.A05(c62112rgA02, c8jm);
                C8JM.A03(c62112rgA02, c8jm);
            } else {
                z = false;
            }
            if (userKey != null) {
                if (z) {
                    c62112rgA02.A7a("user_ids_to_be_removed", new SingletonImmutableSet(userKey.f3830id));
                    c62112rgA02.A7f("links_surface", "messenger_guest_removal_sheet");
                    c62112rgA02.Beo();
                }
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. User: %s.", "remove_guest_sheet_dismissed", userKey == null ? userKey.f3830id : null);
            } else {
                if (z) {
                    c62112rgA02.A7f("links_surface", "messenger_guest_removal_sheet");
                    c62112rgA02.Beo();
                }
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. User: %s.", "remove_guest_sheet_dismissed", userKey == null ? userKey.f3830id : null);
            }
        }
        ADO ado = this.A02;
        if (ado != null) {
            ado.CGv();
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(476590580);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A03 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A04 = AbstractC29061Hl.A02(fbUserSessionA0L, 68187);
        C0DX.A08(1859867436, iA02);
    }
}
