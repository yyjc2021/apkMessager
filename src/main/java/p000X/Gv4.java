package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.p021ui.AutoIdentificationAccountSelectDialogFragment;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.links.p066ui.sharesheet.VideoChatLinkFullShareSheetDialogFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class Gv4 implements UBW {

    /* renamed from: $t */
    public final int f1927$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public Gv4(FbUserSession fbUserSession, C34340GIw c34340GIw, String str, int i) {
        this.f1927$t = i;
        switch (i) {
            case 4:
                this.A02 = str;
                this.A00 = fbUserSession;
                this.A01 = c34340GIw;
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
                this.A01 = c34340GIw;
                this.A02 = str;
                this.A00 = fbUserSession;
                break;
            case 8:
            default:
                this.A01 = c34340GIw;
                this.A00 = fbUserSession;
                this.A02 = str;
                break;
        }
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        String str;
        Context context;
        C8JM c8jm;
        String str2;
        Context context2;
        Context context3;
        Context context4;
        switch (this.f1927$t) {
            case 0:
                AutoIdentificationAccountSelectDialogFragment autoIdentificationAccountSelectDialogFragment = (AutoIdentificationAccountSelectDialogFragment) this.A00;
                autoIdentificationAccountSelectDialogFragment.A0z();
                if (autoIdentificationAccountSelectDialogFragment.A02 != null) {
                    String str3 = this.A02;
                    if (!str3.endsWith("@gmail.com")) {
                        C48702NLo c48702NLo = (C48702NLo) autoIdentificationAccountSelectDialogFragment.A07.get();
                        AnonymousClass066.A00(autoIdentificationAccountSelectDialogFragment.A00);
                        c48702NLo.A02(C0RG.A1G);
                        autoIdentificationAccountSelectDialogFragment.A02.A00(str3);
                        return;
                    }
                    autoIdentificationAccountSelectDialogFragment.A06.get();
                    C48702NLo c48702NLo2 = (C48702NLo) autoIdentificationAccountSelectDialogFragment.A07.get();
                    AnonymousClass066.A00(autoIdentificationAccountSelectDialogFragment.A00);
                    c48702NLo2.A02(C0RG.A0u);
                    C46193Lt3 c46193Lt3 = autoIdentificationAccountSelectDialogFragment.A02.A00;
                    FragmentActivity activity = c46193Lt3.getActivity();
                    if (activity != null) {
                        C28051Cd c28051Cd = C46193Lt3.A0x;
                        ((HTL) c46193Lt3.A0g.get()).A0F(activity, c46193Lt3.A03, c46193Lt3.A0n, C0RG.A0j, C0RG.A00, str3, "", "auto_identification_account_selection_dialog_oauth_login_").A06(c46193Lt3.A03, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
            case 2:
            default:
                C33774FvV c33774FvV = (C33774FvV) this.A01;
                String str4 = this.A02;
                EWI ewi = c33774FvV.A00;
                UserKey userKeyA0a = C18N.A0a(str4);
                C0X0 c0x0 = ewi.mFragmentManager;
                if (c0x0 != null) {
                    C32777FbY c32777FbY = (C32777FbY) ewi.A0P.get();
                    FbUserSession fbUserSession = ewi.A01;
                    AnonymousClass066.A00(fbUserSession);
                    Context context5 = ewi.getContext();
                    Preconditions.checkNotNull(context5);
                    c32777FbY.A05.A03(new Gk0(1, context5, c0x0, C272118f.A01(67656), fbUserSession, c32777FbY), userKeyA0a);
                    return;
                }
                return;
            case 3:
                InterfaceC36293HMu interfaceC36293HMu = (InterfaceC36293HMu) this.A00;
                if (interfaceC36293HMu != null) {
                    interfaceC36293HMu.C3m((User) this.A01, this.A02);
                    return;
                }
                return;
            case 4:
                String str5 = this.A02;
                if (str5 != null) {
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                    ((C185128nE) AbstractC29061Hl.A06(anonymousClass473, 67152)).A04(new C209629xy(FOQ.A02, null, null, str5, null, "copy_link", AnonymousClass001.A0x(), 0));
                    GS8 gs8 = (GS8) C273418w.A0D(((C34340GIw) this.A01).A03);
                    C273418w c273418wA02 = AbstractC29061Hl.A02(anonymousClass473, 68187);
                    try {
                        Object systemService = gs8.A01.getSystemService("clipboard");
                        C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, AbstractC33265Fmf.A00(str5)));
                        C0M4 c0m4 = gs8.A03.A00;
                        c0m4.get();
                        C03S.A01(new C03R(str5, str5));
                        C8JM.A09((C8JM) C273418w.A0D(c273418wA02), "link_copied", str5, "vcl_meetups_scrim");
                        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", AbstractC165597oP.A00(62), "link_copied", str5);
                        c0m4.get();
                    } catch (SecurityException unused) {
                        C8JM.A09((C8JM) C273418w.A0D(c273418wA02), "link_copy_failed", str5, "vcl_meetups_scrim");
                        AbstractC165627oS.A1P(C78343kV.A03, "link_copy_failed", str5);
                        C273418w.A0G(gs8.A03);
                    }
                    C155767Pb c155767Pb = gs8.A00;
                    if (c155767Pb != null) {
                        Toast toast = c155767Pb.A00;
                        if (toast.getView() != null && toast.getView().getWindowVisibility() == 0) {
                            c155767Pb.A00.cancel();
                        }
                    }
                    gs8.A00 = ECH.A0e(gs8.A04).A01(new C152387Av(2132032090));
                    return;
                }
                return;
            case 5:
                C34340GIw c34340GIw = (C34340GIw) this.A01;
                String str6 = this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C34340GIw.A01(fbUserSession2, "native_share", str6);
                C34166GAh c34166GAh = c34340GIw.A04;
                C273418w.A0G(c34166GAh.A02);
                if (str6 == null || str6.length() == 0 || c34166GAh.A00 == null) {
                    return;
                }
                String strA04 = ((GS8) C273418w.A0D(c34166GAh.A03)).A04(str6);
                GS8 gs82 = (GS8) C273418w.A0D(c34166GAh.A03);
                String strA00 = AbstractC33265Fmf.A00(str6);
                Context context6 = gs82.A02;
                Resources resources = context6.getResources();
                C273418w.A0G(gs82.A05);
                String strA0t = AbstractC165617oR.A0t(resources, ECK.A1B(context6), strA00, 2132031430);
                C24750yX.A0C(strA0t);
                Bundle bundleA04 = ECH.A04("link", str6);
                bundleA04.putString("share_text", strA04);
                bundleA04.putString("messenger_share_text", strA0t);
                VideoChatLinkFullShareSheetDialogFragment videoChatLinkFullShareSheetDialogFragment = new VideoChatLinkFullShareSheetDialogFragment();
                videoChatLinkFullShareSheetDialogFragment.setArguments(bundleA04);
                videoChatLinkFullShareSheetDialogFragment.A01 = new QIo(AbstractC29061Hl.A02(fbUserSession2, 68187), c34166GAh, str6);
                ((C8QY) C273418w.A0D(c34166GAh.A01)).A00(videoChatLinkFullShareSheetDialogFragment, "sharesheet");
                return;
            case 6:
                C34340GIw c34340GIw2 = (C34340GIw) this.A01;
                str = this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                C34340GIw.A01(fbUserSession3, "email", str);
                C34166GAh c34166GAh2 = c34340GIw2.A04;
                if (str != null && str.length() != 0 && (context = c34166GAh2.A00) != null) {
                    C273418w.A0G(c34166GAh2.A02);
                    Intent intentA00 = C34166GAh.A00(c34166GAh2, "android.intent.action.SENDTO", str);
                    AbstractC93734aB.A1H(intentA00, AbstractC93724aA.A00(392));
                    C09a.A00().A0A().A0B(context, Intent.createChooser(intentA00, null));
                    c8jm = (C8JM) C1C7.A02(null, fbUserSession3, 68187);
                    str2 = "email_share";
                    break;
                } else {
                    return;
                }
            case 7:
                C34340GIw c34340GIw3 = (C34340GIw) this.A01;
                str = this.A02;
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                C34340GIw.A01(fbUserSession4, "instagram", str);
                C34166GAh c34166GAh3 = c34340GIw3.A04;
                if (c34166GAh3.A01(str)) {
                    if (str == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C0FN c0fnA0B = C09a.A00().A0B();
                    Intent intentA002 = C34166GAh.A00(c34166GAh3, "android.intent.action.SEND", str);
                    intentA002.setPackage("com.instagram.android");
                    if (c0fnA0B.A0B(c34166GAh3.A00, intentA002)) {
                        c8jm = (C8JM) C1C7.A05(fbUserSession4, 68187);
                        str2 = "com.instagram.android";
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 8:
                C34166GAh c34166GAh4 = ((C34340GIw) this.A01).A04;
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A00;
                str = this.A02;
                if (str != null && str.length() != 0 && (context2 = c34166GAh4.A00) != null) {
                    C273418w.A0G(c34166GAh4.A02);
                    Bundle bundleA0G = C18N.A0G();
                    GS8 gs83 = (GS8) C273418w.A0D(c34166GAh4.A03);
                    String strA002 = AbstractC33265Fmf.A00(str);
                    Context context7 = gs83.A02;
                    Resources resources2 = context7.getResources();
                    C273418w.A0G(gs83.A05);
                    String strA0t2 = AbstractC165617oR.A0t(resources2, ECK.A1B(context7), strA002, 2132031430);
                    C24750yX.A0C(strA0t2);
                    bundleA0G.putString("android.intent.extra.TEXT", strA0t2);
                    bundleA0G.putParcelable("trigger2", NavigationTrigger.A03("vcl_home_scrim"));
                    new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW", 0, bundleA0G)).Bd4(context2, AbstractC93734aB.A0H("fb-messenger://share"));
                    c8jm = (C8JM) C1C7.A05(anonymousClass4732, 68187);
                    str2 = "com.facebook.orca";
                    break;
                } else {
                    return;
                }
            case 9:
                C34340GIw c34340GIw4 = (C34340GIw) this.A01;
                str = this.A02;
                FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                C34340GIw.A01(fbUserSession5, "sms", str);
                C34166GAh c34166GAh5 = c34340GIw4.A04;
                if (str != null && str.length() != 0 && (context4 = c34166GAh5.A00) != null) {
                    C273418w.A0G(c34166GAh5.A02);
                    AbstractC33131FkU.A00(context4, "", ((GS8) C273418w.A0D(c34166GAh5.A03)).A04(str));
                    c8jm = (C8JM) C1C7.A05(fbUserSession5, 68187);
                    str2 = "com.android.mms";
                    break;
                } else {
                    C273418w.A0G(c34166GAh5.A02);
                    return;
                }
                break;
            case 10:
                C34340GIw c34340GIw5 = (C34340GIw) this.A01;
                String str7 = this.A02;
                FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                C34340GIw.A01(fbUserSession6, "whatsapp", str7);
                C34166GAh c34166GAh6 = c34340GIw5.A04;
                if (str7 == null || str7.length() == 0 || (context3 = c34166GAh6.A00) == null) {
                    return;
                }
                try {
                    PackageManager packageManager = context3.getPackageManager();
                    if (packageManager != null) {
                        if (packageManager.getApplicationInfo("com.whatsapp", 0).enabled) {
                            Intent intentA003 = C34166GAh.A00(c34166GAh6, "android.intent.action.SEND", str7);
                            intentA003.setPackage("com.whatsapp");
                            C09a.A00().A0A().A0B(context3, intentA003);
                            ((C8JM) C1C7.A05(fbUserSession6, 68187)).A0D(str7, "com.whatsapp");
                            return;
                        }
                        return;
                    }
                    return;
                } catch (PackageManager.NameNotFoundException unused2) {
                    return;
                }
            case 11:
                GQ0 gq0 = (GQ0) this.A01;
                EW4 ew4 = gq0.A0L.A00;
                BroadcastFlowIntentModel broadcastFlowIntentModel = ew4.A0E;
                if (broadcastFlowIntentModel != null && (broadcastFlowIntentModel instanceof InviteLinkShareIntentModel)) {
                    GroupInviteLinkData groupInviteLinkData = ((InviteLinkShareIntentModel) broadcastFlowIntentModel).A00;
                    ThreadKey threadKey = groupInviteLinkData.A05;
                    Long lA0j = threadKey == null ? null : AbstractC165617oR.A0j(threadKey);
                    FLX flx = groupInviteLinkData.A04;
                    if (flx == FLX.A06) {
                        C272118f.A01(100340);
                        FbUserSession fbUserSession7 = ew4.A06;
                        if (fbUserSession7 != null) {
                            C30185ECc.A05(fbUserSession7, lA0j, 23, 16, 3);
                        }
                    } else if (flx == FLX.A05) {
                        C272118f.A01(68126);
                        C22369AkV.A02(CO7.A0T, lA0j, 10, 10, C22369AkV.A00());
                    }
                }
                EW4.A09(ew4, C0RG.A0C);
                ContactShareModel contactShareModel = ((G6C) this.A00).A0C;
                C41681s6 c41681s6 = gq0.A0B;
                if (contactShareModel == null) {
                    Context contextA00 = C41681s6.A00(c41681s6);
                    if (view == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    GSl.A03(contextA00, view, gq0.A0X, this.A02);
                    return;
                }
                Context contextA002 = C41681s6.A00(c41681s6);
                C24750yX.A0F(view);
                MigColorScheme migColorScheme = gq0.A0X;
                String strA0Z = this.A02;
                String str8 = contactShareModel.A03;
                if (str8 != null) {
                    strA0Z = AbstractC10760Rg.A0Z(str8, strA0Z);
                }
                AbstractC93764aE.A0k(2, view, migColorScheme, strA0Z);
                AbstractC18000lS.A02(contextA002, strA0Z, null);
                AbstractC22359AkK.A17(contextA002, view, migColorScheme, AbstractC22359AkK.A0g(contextA002), 2132019401);
                return;
            case 12:
                GQ0 gq02 = (GQ0) this.A01;
                EW4 ew42 = gq02.A0L.A00;
                BroadcastFlowIntentModel broadcastFlowIntentModel2 = ew42.A0E;
                if (broadcastFlowIntentModel2 != null && (broadcastFlowIntentModel2 instanceof InviteLinkShareIntentModel)) {
                    GroupInviteLinkData groupInviteLinkData2 = ((InviteLinkShareIntentModel) broadcastFlowIntentModel2).A00;
                    ThreadKey threadKey2 = groupInviteLinkData2.A05;
                    Long lA0j2 = threadKey2 == null ? null : AbstractC165617oR.A0j(threadKey2);
                    FLX flx2 = groupInviteLinkData2.A04;
                    if (flx2 == FLX.A06) {
                        C272118f.A01(100340);
                        FbUserSession fbUserSession8 = ew42.A06;
                        ECH.A1V(fbUserSession8);
                        C30185ECc.A05(fbUserSession8, lA0j2, 28, 48, 3);
                    } else if (flx2 == FLX.A05) {
                        C272118f.A01(68126);
                        Preconditions.checkNotNull(ew42.A06);
                        C22369AkV.A00.A0C(CO7.A0T, lA0j2);
                    }
                }
                EW4.A09(ew42, C0RG.A01);
                ContactShareModel contactShareModel2 = ((G6C) this.A00).A0C;
                C41681s6 c41681s62 = gq02.A0B;
                if (contactShareModel2 == null) {
                    GSl.A04(C41681s6.A00(c41681s62), this.A02);
                    return;
                }
                Context contextA003 = C41681s6.A00(c41681s62);
                String strA0Z2 = this.A02;
                String str9 = contactShareModel2.A03;
                if (str9 != null) {
                    strA0Z2 = AbstractC10760Rg.A0Z(str9, strA0Z2);
                }
                C24750yX.A0G(strA0Z2, 1);
                Intent intentA06 = AbstractC22362AkN.A06();
                intentA06.putExtra("android.intent.extra.TEXT", strA0Z2);
                AbstractC10200Or.A0B(contextA003, Intent.createChooser(intentA06, contextA003.getResources().getString(2132033027)));
                return;
        }
        c8jm.A0D(str, str2);
    }

    public Gv4(Object obj, Object obj2, String str, int i) {
        this.f1927$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }
}
