package com.facebook.messaging.groups.invitelink.join;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26051CPu;
import p000X.AbstractC272018e;
import p000X.AbstractC34251GEu;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C179708cY;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C22369AkV;
import p000X.C22951AuO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29931Lm;
import p000X.C30185ECc;
import p000X.C34820Gfu;
import p000X.C62112rg;
import p000X.CO7;
import p000X.ECF;
import p000X.ECG;
import p000X.ECI;
import p000X.ECJ;
import p000X.ECr;
import p000X.EDM;
import p000X.EnumC32447FKp;
import p000X.F87;
import p000X.FLX;
import p000X.G7r;
import p000X.GDQ;
import p000X.Gx5;
import p000X.HK8;
import p000X.InterfaceC36373HPy;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public abstract class BaseGroupInviteLinkJoinFragment extends MigBottomSheetDialogFragment {
    public C34820Gfu A00;
    public InterfaceC36373HPy A01;
    public GroupInviteLinkData A02;
    public boolean A03;

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1F(bundle, layoutInflater, view, viewGroup);
        if (this.A03 || this.A02 == null) {
            return;
        }
        if (this instanceof GroupInviteLinkJoinFragment) {
            GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = (GroupInviteLinkJoinFragment) this;
            Long lA0t = ECI.A0t(groupInviteLinkJoinFragment.A1e().A05);
            GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(groupInviteLinkJoinFragment.fbUserSession, 0), C18M.A00(2218));
            if (c62112rgA0A.isSampled()) {
                if (lA0t != null) {
                    c62112rgA0A.A7f("thread_id", ECG.A12(lA0t));
                }
                c62112rgA0A.Beo();
            }
            if (ECF.A0h(groupInviteLinkJoinFragment) == FLX.A06) {
                C273418w.A0G(groupInviteLinkJoinFragment.A01);
                C30185ECc.A09(groupInviteLinkJoinFragment.fbUserSession, lA0t, groupInviteLinkJoinFragment.A04, 7, false, false, ECJ.A1S(groupInviteLinkJoinFragment));
            }
        } else {
            ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = (ChannelNotificationGroupInviteFragment) this;
            boolean z = channelNotificationGroupInviteFragment.A00;
            boolean zA1W = C18O.A1W(ECF.A0h(channelNotificationGroupInviteFragment), FLX.A06);
            if (z) {
                if (zA1W) {
                    C273418w.A0G(channelNotificationGroupInviteFragment.A05);
                    FbUserSession fbUserSession = channelNotificationGroupInviteFragment.fbUserSession;
                    long jA06 = ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment);
                    String strA0B = ChannelNotificationGroupInviteFragment.A0B(channelNotificationGroupInviteFragment);
                    C24750yX.A0G(fbUserSession, 0);
                    C30185ECc.A0A(fbUserSession, Long.valueOf(jA06), null, null, ECI.A15("entry_point", strA0B), 168, 1, 92, 38, 1);
                } else if (ECF.A0h(channelNotificationGroupInviteFragment) == FLX.A05) {
                    C273418w.A0G(channelNotificationGroupInviteFragment.A02);
                    FbUserSession fbUserSession2 = channelNotificationGroupInviteFragment.fbUserSession;
                    long jA062 = ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment);
                    String strA0B2 = ChannelNotificationGroupInviteFragment.A0B(channelNotificationGroupInviteFragment);
                    C24750yX.A0G(fbUserSession2, 0);
                    C22369AkV.A04(CO7.A06, Long.valueOf(jA062), null, null, ECI.A15("entry_point", strA0B2), 103, 2, 67, C22369AkV.A00());
                }
            } else if (zA1W) {
                C273418w.A0G(channelNotificationGroupInviteFragment.A05);
                C30185ECc.A09(channelNotificationGroupInviteFragment.fbUserSession, Long.valueOf(ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment)), ChannelNotificationGroupInviteFragment.A0B(channelNotificationGroupInviteFragment), 7, false, false, ECJ.A1S(channelNotificationGroupInviteFragment));
            }
        }
        this.A03 = true;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(100);
    }

    public final GroupInviteLinkData A1e() {
        GroupInviteLinkData groupInviteLinkData = this.A02;
        if (groupInviteLinkData != null) {
            return groupInviteLinkData;
        }
        C24750yX.A0O("groupInfo");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1f() {
        int i;
        GDQ gdq = (GDQ) AbstractC165617oR.A0l(this, 82473);
        if (ECF.A0h(this) == FLX.A06) {
            i = A1e().A0N ? 2132023319 : 2132023318;
        }
        C34820Gfu c34820GfuA01 = gdq.A01(requireContext(), i);
        this.A00 = c34820GfuA01;
        c34820GfuA01.ABM();
    }

    public void A1g(String str) {
        if (this instanceof GroupInviteLinkJoinFragment) {
            ((C179708cY) C273418w.A0D(((GroupInviteLinkJoinFragment) this).A02)).A0D(false, str);
        } else {
            ((C179708cY) C273418w.A0D(((ChannelNotificationGroupInviteFragment) this).A03)).A0D(false, str);
        }
    }

    @NeverInline
    public final void A1h(String str) {
        Executor executorA18 = ECI.A18();
        G7r g7r = (G7r) AbstractC272018e.A05(99649);
        FbUserSession fbUserSession = this.fbUserSession;
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                EDM.A02(g7r.A00(uriA04, fbUserSession), this, executorA18, 22);
                return;
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        throw AnonymousClass001.A0O();
    }

    public final void A1i(String str, String str2, Function1 function1, Function1 function12) {
        C24750yX.A0G(str2, 1);
        AbstractC272018e.A05(99650);
        FbUserSession fbUserSession = this.fbUserSession;
        FLX flxA0h = ECF.A0h(this);
        C24750yX.A0C(flxA0h);
        C24750yX.A0G(fbUserSession, 0);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 82841);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        String strA01 = AbstractC34251GEu.A01(str);
        if (strA01 == null) {
            mutableLiveDataA0A.postValue(EnumC32447FKp.A02);
        } else {
            F87 f87 = (F87) c29931LmA0L.get();
            int i = flxA0h.value;
            ECr eCrA00 = ECr.A00(mutableLiveDataA0A, 31);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f87, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCrA00);
            AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA06, interfaceExecutorC879147rA0P, new Gx5(f87, mailboxFutureImplA06, mailboxFutureImplA04, strA01, str2, i), false);
        }
        ECG.A1C(this, mutableLiveDataA0A, new HK8(function12, function1, str, 5), 16);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(835815020);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("arg_group_info");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1054561567, iA02);
            throw illegalStateExceptionA0O;
        }
        GroupInviteLinkData groupInviteLinkData = (GroupInviteLinkData) parcelable;
        C24750yX.A0G(groupInviteLinkData, 0);
        this.A02 = groupInviteLinkData;
        if (bundle != null) {
            this.A03 = bundle.getBoolean("invitelink_bottomsheet_impression_logged");
        }
        C0DX.A08(-1067672170, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("invitelink_bottomsheet_impression_logged", this.A03);
    }
}
