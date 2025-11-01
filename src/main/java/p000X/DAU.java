package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.profile.bottomsheet.dialog.AcceptFriendRequestBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DAU {
    public final C273418w A00 = C273518x.A00(69402);
    public final C22583Ao2 A01 = new C22583Ao2();

    @NeverInline
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, DAU dau, long j) {
        AbstractC93764aE.A13(fbUserSession, context, c0x0);
        ((C475527g) C1C7.A05(fbUserSession, 16751)).A07(new C28159DOj(context, c0x0, fbUserSession, interfaceC30122E9i, dau), ImmutableList.m411of((Object) Long.valueOf(j)));
    }

    @NeverInline
    public static final void A01(Context context, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, DAU dau, long j) {
        C24750yX.A0I(fbUserSession, context);
        ((C475527g) C1C7.A05(fbUserSession, 16751)).A07(new C28158DOi(context, fbUserSession, interfaceC30122E9i, dau), ImmutableList.m411of((Object) Long.valueOf(j)));
    }

    @NeverInline
    public static final void A02(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, String str, long j) {
        C24750yX.A0I(fbUserSession, c0x0);
        C24750yX.A0G(str, 3);
        ((C475527g) C1C7.A05(fbUserSession, 16751)).A07(new C28157DOh(c0x0, interfaceC30122E9i, str), ImmutableList.m411of((Object) Long.valueOf(j)));
    }

    public static final void A03(EnumC81693qi enumC81693qi, C2KN c2kn, C2KO c2ko, DAU dau, long j, boolean z) {
        dau.A01.A03(enumC81693qi, c2kn, c2ko, C2KS.A06, C2KL.SINGLE_CLICK, j, z);
    }

    public final void A04(Context context, C2KN c2kn, C2KO c2ko, FbUserSession fbUserSession, E81 e81, InterfaceC30122E9i interfaceC30122E9i, InterfaceC30148EAi interfaceC30148EAi, User user, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1O(context, 1, str);
        C477828k c477828k = (C477828k) C1C7.A05(fbUserSession, 82499);
        EnumC81693qi enumC81693qi = EnumC81693qi.A0O;
        String str2 = user.A17;
        A03(enumC81693qi, c2kn, c2ko, this, AbstractC93734aB.A09(str2), z);
        if (interfaceC30122E9i != null) {
            interfaceC30122E9i.CcV(true);
        }
        if (e81 != null) {
            e81.BoH(false);
        } else if (c2kn == C2KN.A0X) {
            D9W.A01(fbUserSession, C1CQ.UNKNOWN, user);
        }
        if (interfaceC30148EAi != null) {
            interfaceC30148EAi.BtH();
        }
        C24750yX.A0C(str2);
        c477828k.A05(context, str2, str, new C22552AnX(8, interfaceC30148EAi, fbUserSession, interfaceC30122E9i, user, e81, context), new C22534AnD(15, e81, context, interfaceC30122E9i, user, fbUserSession));
    }

    public final void A05(Context context, C2KN c2kn, C2KO c2ko, FbUserSession fbUserSession, E81 e81, InterfaceC30122E9i interfaceC30122E9i, InterfaceC30148EAi interfaceC30148EAi, User user, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1O(context, 1, str);
        C477828k c477828k = (C477828k) C1C7.A02(null, fbUserSession, 82499);
        EnumC81693qi enumC81693qi = EnumC81693qi.A05;
        String str2 = user.A17;
        A03(enumC81693qi, c2kn, c2ko, this, AbstractC93734aB.A09(str2), z);
        if (interfaceC30122E9i != null) {
            interfaceC30122E9i.CcV(true);
        }
        if (e81 != null) {
            e81.BoH(false);
        } else if (c2kn == C2KN.A0X) {
            D9W.A01(fbUserSession, C1CQ.UNKNOWN, user);
        }
        if (interfaceC30148EAi != null) {
            interfaceC30148EAi.CTW();
        }
        C24750yX.A0C(str2);
        c477828k.A08(str, null, null, null, C24750yX.A07(str2), new C22552AnX(9, interfaceC30148EAi, fbUserSession, interfaceC30122E9i, user, e81, context), new C22534AnD(16, e81, context, interfaceC30122E9i, user, fbUserSession));
    }

    public final void A06(Context context, C2KN c2kn, C2KO c2ko, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, InterfaceC30148EAi interfaceC30148EAi, User user, String str, boolean z) {
        AbstractC93764aE.A13(fbUserSession, context, user);
        C24750yX.A0G(str, 6);
        C477828k c477828k = (C477828k) C1C7.A02(null, fbUserSession, 82499);
        EnumC81693qi enumC81693qi = EnumC81693qi.A0O;
        String str2 = user.A17;
        A03(enumC81693qi, c2kn, c2ko, this, AbstractC93734aB.A09(str2), z);
        C1CQ c1cq = C1CQ.CAN_REQUEST;
        D9W.A00(fbUserSession, c1cq, user);
        D9W.A01(fbUserSession, c1cq, user);
        if (interfaceC30122E9i != null) {
            interfaceC30122E9i.C7A(c1cq);
        }
        if (interfaceC30148EAi != null) {
            interfaceC30148EAi.BtB();
        }
        C24750yX.A0C(str2);
        c477828k.A05(context, str2, str, null, new C22368AkU(48, context, interfaceC30122E9i, user, fbUserSession));
    }

    public final void A07(Context context, C2KN c2kn, C2KO c2ko, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, InterfaceC30148EAi interfaceC30148EAi, User user, String str, boolean z) {
        AbstractC93764aE.A13(fbUserSession, context, user);
        C24750yX.A0G(str, 6);
        C477828k c477828k = (C477828k) C1C7.A02(null, fbUserSession, 82499);
        EnumC81693qi enumC81693qi = EnumC81693qi.A05;
        String str2 = user.A17;
        A03(enumC81693qi, c2kn, c2ko, this, AbstractC93734aB.A09(str2), z);
        C1CQ c1cq = C1CQ.OUTGOING_REQUEST;
        D9W.A00(fbUserSession, c1cq, user);
        D9W.A01(fbUserSession, c1cq, user);
        if (interfaceC30122E9i != null) {
            interfaceC30122E9i.C7A(c1cq);
        }
        if (interfaceC30148EAi != null) {
            interfaceC30148EAi.C77();
        }
        C24750yX.A0C(str2);
        c477828k.A08(str, null, null, null, C24750yX.A07(str2), null, new C22368AkU(49, context, interfaceC30122E9i, user, fbUserSession));
    }

    public final void A08(C0X0 c0x0, Pj5 pj5, C2KN c2kn, C2KO c2ko, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, InterfaceC30148EAi interfaceC30148EAi, User user, C34218GDb c34218GDb, boolean z) {
        AbstractC93764aE.A13(fbUserSession, c0x0, user);
        C24750yX.A0G(pj5, 6);
        EnumC81693qi enumC81693qi = EnumC81693qi.A1X;
        String str = user.A17;
        A03(enumC81693qi, c2kn, c2ko, this, AbstractC93734aB.A09(str), z);
        C22583Ao2 c22583Ao2 = this.A01;
        long j = Long.parseLong(str);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c22583Ao2.A00), "friend_request_respond_click");
        if (c62112rgA0A.isSampled()) {
            AbstractC22363AkO.A16(pj5, c62112rgA0A, j);
        }
        c22583Ao2.A06(c2kn, C3E5.A00(c2kn), C2KS.A0F, z);
        CHG chg = MigBottomSheetDialogFragment.A00;
        String string = pj5.toString();
        C2KO c2koA00 = C3E5.A00(c2kn);
        C24750yX.A0I(user, string);
        Bundle bundleA05 = AbstractC22361AkM.A05("arg_minor_surface", c2koA00, C18N.A17("arg_loaded_user", user), C18N.A17("arg_friending_channel", string), C18N.A17("arg_major_surface", c2kn));
        AcceptFriendRequestBottomSheetDialogFragment acceptFriendRequestBottomSheetDialogFragment = new AcceptFriendRequestBottomSheetDialogFragment();
        acceptFriendRequestBottomSheetDialogFragment.setArguments(bundleA05);
        acceptFriendRequestBottomSheetDialogFragment.A03 = interfaceC30122E9i;
        acceptFriendRequestBottomSheetDialogFragment.A06 = c34218GDb;
        acceptFriendRequestBottomSheetDialogFragment.A04 = interfaceC30148EAi;
        acceptFriendRequestBottomSheetDialogFragment.A02 = c22583Ao2;
        acceptFriendRequestBottomSheetDialogFragment.A09 = z;
        acceptFriendRequestBottomSheetDialogFragment.A0x(c0x0, "ContextualProfileFriendshipStatusResource");
    }

    public final void A09(C0X0 c0x0, C2KN c2kn, C2KO c2ko, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, long j, boolean z) {
        C24750yX.A0I(fbUserSession, c0x0);
        A03(EnumC81693qi.A0v, c2kn, c2ko, this, j, z);
        C22583Ao2 c22583Ao2 = this.A01;
        int iOrdinal = c2kn.ordinal();
        c22583Ao2.A06(c2kn, iOrdinal != 47 ? iOrdinal != 48 ? iOrdinal != 17 ? C2KO.A0i : C2KO.A0G : C2KO.A1G : C2KO.A1K, C2KS.A0z, z);
        ((C475527g) C1C7.A05(fbUserSession, 16751)).A07(new C28160DOk(c0x0, c2kn, interfaceC30122E9i, this, z), ImmutableList.m411of((Object) Long.valueOf(j)));
    }
}
