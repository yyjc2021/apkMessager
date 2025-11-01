package com.facebook.messaging.rtc.incall.impl.widgets.useractions.creating;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import java.util.BitSet;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC40246J6j;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C200919g4;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C37887Hzd;
import p000X.C40601pw;
import p000X.C40611px;
import p000X.C41681s6;
import p000X.C42594KDo;
import p000X.C42597KDr;
import p000X.C45761zk;
import p000X.C4FH;
import p000X.C4JB;
import p000X.C8HQ;
import p000X.C8LI;
import p000X.C8MC;
import p000X.C8MF;
import p000X.C8MN;
import p000X.DialogC39082Ift;
import p000X.ECH;
import p000X.EnumC198569Zn;
import p000X.GS8;
import p000X.IHY;
import p000X.IUG;
import p000X.InterfaceC22287Aj7;
import p000X.InterfaceC44558Kye;
import p000X.K61;
import p000X.KGV;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class UserActionsDialogFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public DialogC39082Ift A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public LithoView A08;
    public InterfaceC44558Kye A09;
    public final C273418w A0A = C273318u.A02(this, 66204);
    public final C273418w A0B = AbstractC165607oQ.A0M();
    public final C273418w A0C = C273318u.A00(68627);
    public final AbstractC40246J6j A0D = new C37887Hzd(this);
    public final KGV A0F = new KGV(this);
    public final C4JB A0E = new C42594KDo(this, 3);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0066 A[PHI: r26
      0x0066: PHI (r26v1 boolean) = (r26v0 boolean), (r26v0 boolean), (r26v0 boolean), (r26v0 boolean), (r26v0 boolean), (r26v2 boolean) binds: [B:82:0x001f, B:89:0x0039, B:91:0x003f, B:93:0x0048, B:98:0x0062, B:99:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final IUG A06(C41681s6 c41681s6, UserActionsDialogFragment userActionsDialogFragment, UserKey userKey) {
        String strA0k;
        String str;
        C0M4 c0m4;
        Set set;
        if (userKey.f3830id != null) {
            C0M4 c0m42 = userActionsDialogFragment.A02;
            if (c0m42 != null) {
                C4FH c4fh = (C4FH) c0m42.get();
                String str2 = userKey.f3830id;
                C24750yX.A0C(str2);
                C8MC c8mcB4a = c4fh.B4a(str2);
                strA0k = "";
                if (c8mcB4a != null) {
                    String strA01 = C8MF.A01(c8mcB4a);
                    if (c8mcB4a.A01() == C0RG.A0C) {
                        strA0k = AbstractC10760Rg.A0k("\"", strA01, "\"");
                    } else if (strA01 != null) {
                        strA0k = strA01;
                    }
                }
                C24750yX.A0C(strA0k);
            }
            str = "callParticipantsStateReader";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        strA0k = "";
        C0M4 c0m43 = userActionsDialogFragment.A02;
        if (c0m43 != null) {
            C4FH c4fh2 = (C4FH) c0m43.get();
            String str3 = userKey.f3830id;
            C24750yX.A0C(str3);
            C8MC c8mcB4a2 = c4fh2.B4a(str3);
            boolean z = false;
            if (c8mcB4a2 == null) {
                c0m4 = userActionsDialogFragment.A02;
                if (c0m4 == null) {
                    C4FH c4fh3 = (C4FH) c0m4.get();
                    String str4 = userKey.f3830id;
                    C24750yX.A0C(str4);
                    boolean z2 = c4fh3.B4a(str4) == null ? false : !r0.A03.A06;
                    C273418w.A0G(userActionsDialogFragment.A0C);
                    FbUserSession fbUserSession = userActionsDialogFragment.A00;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0O();
                    }
                    VideoChatLink videoChatLink = ((C40611px) C1C7.A05(fbUserSession, 66479)).A01;
                    if (videoChatLink != null) {
                        if (!videoChatLink.A06.A0n.equals(C18N.A0a(((FbUserSessionImpl) fbUserSession).A02))) {
                            C0M4 c0m44 = userActionsDialogFragment.A07;
                            if (c0m44 == null) {
                                str = "videoChatLinkSharedState";
                            } else {
                                VideoChatLink videoChatLink2 = ((C40611px) c0m44.get()).A01;
                                boolean z3 = videoChatLink2 != null && videoChatLink2.A0g;
                                Boolean bool = true;
                                C0M4 c0m45 = userActionsDialogFragment.A05;
                                if (c0m45 != null) {
                                    boolean z4 = !bool.equals(((C8HQ) ((InterfaceC22287Aj7) c0m45.get())).A0E.get(userKey));
                                    FbUserSession fbUserSession2 = userActionsDialogFragment.A00;
                                    if (fbUserSession2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    Context context = c41681s6.A0C;
                                    String strA0t = C18N.A0t(context, 2132032217);
                                    String strA0t2 = C18N.A0t(context, 2132032266);
                                    String strA0t3 = C18N.A0t(context, 2132032218);
                                    String strA0t4 = C18N.A0t(context, 2132032159);
                                    String strA0t5 = C18N.A0t(context, 2132032391);
                                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(userActionsDialogFragment.A0A);
                                    C42597KDr c42597KDr = new C42597KDr(userActionsDialogFragment);
                                    C45761zk c45761zkA0D = AbstractC165617oR.A0D(userActionsDialogFragment.A0B);
                                    C24750yX.A0G(strA0k, 2);
                                    C24750yX.A0G(migColorSchemeA0o, 12);
                                    C24750yX.A0G(c45761zkA0D, 14);
                                    IUG iug = new IUG();
                                    IHY ihy = new IHY(iug, c41681s6, 0, 0);
                                    String[] strArr = {"canMute", "colorScheme", "fbUserSession", "hideVideoText", "isMuted", "isVideoShown", "listener", "migIconResolver", "muteText", "mutedText", "primaryText", "removeText", "showRemove", "showVideoText"};
                                    ihy.A03 = strArr;
                                    BitSet bitSetA1D = AbstractC93734aB.A1D(14);
                                    ihy.A02 = bitSetA1D;
                                    ihy.A01 = iug;
                                    ihy.A00 = c41681s6;
                                    bitSetA1D.clear();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    iug.A00 = fbUserSession2;
                                    bitSetA1D.set(2);
                                    iug.A07 = strA0k;
                                    bitSetA1D.set(10);
                                    iug.A0A = z;
                                    bitSetA1D.set(0);
                                    iug.A05 = strA0t;
                                    bitSetA1D.set(8);
                                    iug.A0D = z3;
                                    bitSetA1D.set(12);
                                    iug.A08 = strA0t2;
                                    bitSetA1D.set(11);
                                    iug.A0B = z2;
                                    bitSetA1D.set(4);
                                    iug.A06 = strA0t3;
                                    bitSetA1D.set(9);
                                    iug.A0C = z4;
                                    bitSetA1D.set(5);
                                    iug.A04 = strA0t4;
                                    bitSetA1D.set(3);
                                    iug.A09 = strA0t5;
                                    bitSetA1D.set(13);
                                    iug.A02 = c42597KDr;
                                    bitSetA1D.set(6);
                                    iug.A01 = c45761zkA0D;
                                    bitSetA1D.set(7);
                                    iug.A03 = migColorSchemeA0o;
                                    AbstractC93744aC.A1G(ihy, bitSetA1D, strArr, 1, 14);
                                    IUG iug2 = ihy.A01;
                                    C24750yX.A0C(iug2);
                                    return iug2;
                                }
                                str = "multiParticipantSharedState";
                            }
                        }
                    } else if (((C8LI) C1C7.A05(fbUserSession, 66443)).A04()) {
                        String str5 = userKey.f3830id;
                        C24750yX.A0C(str5);
                        if (GS8.A03(fbUserSession, str5)) {
                        }
                    }
                } else {
                    str = "callParticipantsStateReader";
                }
            } else {
                C0M4 c0m46 = userActionsDialogFragment.A04;
                if (c0m46 == null) {
                    str = "moderatorControlsStateSyncTopicManager";
                } else {
                    C8MN c8mn = (C8MN) c0m46.get();
                    if (c8mn.A06() && (set = c8mn.A01.A06) != null && set.contains(EnumC198569Zn.SOFT_MUTE)) {
                        C0M4 c0m47 = userActionsDialogFragment.A03;
                        if (c0m47 == null) {
                            str = "moderatorControlsSharedState";
                        } else {
                            C200919g4 c200919g4 = (C200919g4) c0m47.get();
                            String str6 = c8mcB4a2.A03.A03;
                            C24750yX.A0C(str6);
                            if (c200919g4.A00(str6)) {
                                z = true;
                            }
                            c0m4 = userActionsDialogFragment.A02;
                            if (c0m4 == null) {
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A08(UserActionsDialogFragment userActionsDialogFragment) {
        DialogC39082Ift dialogC39082Ift = userActionsDialogFragment.A01;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            return;
        }
        DialogC39082Ift dialogC39082Ift2 = userActionsDialogFragment.A01;
        if (dialogC39082Ift2 == null) {
            throw AnonymousClass001.A0O();
        }
        dialogC39082Ift2.dismiss();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String str;
        Parcelable parcelable = requireArguments().getParcelable("participant_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        IUG iugA06 = A06(AbstractC22357AkI.A0I(this), this, (UserKey) parcelable);
        C0M4 c0m4 = this.A02;
        if (c0m4 == null) {
            str = "callParticipantsStateReader";
        } else {
            ((C4FH) c0m4.get()).A5e(this.A0F);
            C0M4 c0m42 = this.A06;
            if (c0m42 != null) {
                ((C40601pw) c0m42.get()).A02(this.A0E);
                LithoView lithoViewA0E = ECH.A0E(this);
                this.A08 = lithoViewA0E;
                lithoViewA0E.A10(iugA06);
                DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(requireContext(), 0);
                this.A01 = dialogC39082Ift;
                dialogC39082Ift.A09(K61.A00);
                dialogC39082Ift.A0B(false);
                LithoView lithoView = this.A08;
                if (lithoView == null) {
                    throw AnonymousClass001.A0O();
                }
                dialogC39082Ift.setContentView(lithoView);
                dialogC39082Ift.A08 = this.A0D;
                return dialogC39082Ift;
            }
            str = "pictureInPictureSharedState";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(191353054);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1098535142, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A06 = AbstractC29061Hl.A02(fbUserSessionA0L, 68132);
        this.A04 = AbstractC29061Hl.A02(fbUserSessionA0L, 66074);
        this.A03 = AbstractC29061Hl.A02(fbUserSessionA0L, 65781);
        this.A07 = AbstractC29061Hl.A02(fbUserSessionA0L, 66479);
        this.A05 = AbstractC29061Hl.A02(fbUserSessionA0L, 66477);
        this.A02 = AbstractC29061Hl.A02(fbUserSessionA0L, 65714);
        C0DX.A08(-1659099021, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1126900596);
        super.onDestroyView();
        this.A08 = null;
        C0DX.A08(1240593709, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        String str;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C0M4 c0m4 = this.A02;
        if (c0m4 == null) {
            str = "callParticipantsStateReader";
        } else {
            ((C4FH) c0m4.get()).CoT(this.A0F);
            C0M4 c0m42 = this.A06;
            if (c0m42 != null) {
                ((C40601pw) c0m42.get()).A03(this.A0E);
                return;
            }
            str = "pictureInPictureSharedState";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
