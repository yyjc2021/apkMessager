package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;

/* renamed from: X.GlE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35139GlE implements HQ0 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ InterfaceC36374HPz A04;
    public final /* synthetic */ GBF A05;

    public C35139GlE(Context context, Intent intent, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36374HPz interfaceC36374HPz, GBF gbf) {
        this.A05 = gbf;
        this.A03 = fbUserSession;
        this.A01 = intent;
        this.A00 = context;
        this.A02 = c0x0;
        this.A04 = interfaceC36374HPz;
    }

    public static final EnumC28021Bz A00(Intent intent) {
        if (intent.getBooleanExtra(AbstractC76793hO.A00(74), false)) {
            return EnumC28021Bz.A0u;
        }
        if (intent.getBooleanExtra(AbstractC76793hO.A00(36), false)) {
            return EnumC28021Bz.A0W;
        }
        String stringExtra = intent.getStringExtra("extra_mdotme_source");
        return C24750yX.areEqual(stringExtra, "messenger_link_handler") ? EnumC28021Bz.A1N : C24750yX.areEqual(stringExtra, Pj8.A0m.mValue) ? EnumC28021Bz.A0n : EnumC28021Bz.A1O;
    }

    @Override // p000X.HQ0
    public void Bkz(GroupInviteLinkData groupInviteLinkData) {
        int i;
        ThreadKey threadKey = groupInviteLinkData.A05;
        if (threadKey != null) {
            GBF gbf = this.A05;
            FbUserSession fbUserSession = this.A03;
            Intent intent = this.A01;
            Context context = this.A00;
            C0X0 c0x0 = this.A02;
            InterfaceC36374HPz interfaceC36374HPz = this.A04;
            C273418w.A0G(gbf.A03);
            long j = threadKey.A04;
            Long lValueOf = Long.valueOf(j);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "user_click_invite_link_in_thread");
            if (c62112rgA0A.isSampled()) {
                ECI.A1H(c62112rgA0A, lValueOf);
                c62112rgA0A.Beo();
            }
            FLX flx = groupInviteLinkData.A04;
            boolean zA1W = C18O.A1W(flx, FLX.A06);
            if (zA1W) {
                C273418w.A0G(gbf.A05);
                C30185ECc.A03(fbUserSession, lValueOf, 31, 19);
            }
            long longExtra = intent.getLongExtra(AbstractC76793hO.A00(504), 0L);
            Pj8 pj8A00 = AbstractC33249FmP.A00(intent);
            C141006ie c141006ieA0c = ECG.A0c(threadKey);
            c141006ieA0c.A02(A00(intent));
            c141006ieA0c.A0W = groupInviteLinkData.A0K;
            String str = groupInviteLinkData.A09;
            if (str == null) {
                str = "";
            }
            c141006ieA0c.A0G = str;
            Parcelable.Creator creator = ThreadPreviewParams.CREATOR;
            boolean z = groupInviteLinkData.A0L;
            C24750yX.A0C(flx);
            int iOrdinal = flx.ordinal();
            if (z) {
                i = 152;
                if (iOrdinal == 5) {
                    i = 154;
                }
            } else {
                i = 155;
                if (iOrdinal == 6) {
                    i = 153;
                }
            }
            ECI.A1G(pj8A00, c141006ieA0c, i, z);
            c141006ieA0c.A0D = iOrdinal != 5 ? iOrdinal != 6 ? null : FKV.A02 : FKV.A03;
            ThreadViewParams threadViewParams = new ThreadViewParams(c141006ieA0c);
            C25W.A00(fbUserSession, context);
            ThreadKey threadKey2 = threadViewParams.A08;
            ECJ.A19(threadKey2, threadViewParams, C18O.A03(threadKey2), longExtra);
            DiscoverablePublicBroadcastChatJoinNuxFragment.A02.A01(c0x0, groupInviteLinkData);
            interfaceC36374HPz.DAh(threadViewParams);
            if (z) {
                if (flx == FLX.A05) {
                    ((C118315hS) C273418w.A0D(gbf.A00)).A0E(fbUserSession, EnumC28201Db.A0O, EnumC28021Bz.A1N, lValueOf, pj8A00.mValue);
                }
            } else if (zA1W) {
                C273418w.A0G(gbf.A05);
                C30185ECc.A04(fbUserSession, lValueOf, 201, 46, 13);
            } else if (flx == FLX.A05) {
                C118315hS c118315hS = (C118315hS) C273418w.A0D(gbf.A00);
                EnumC28021Bz enumC28021BzA00 = A00(intent);
                String str2 = pj8A00.mValue;
                C24750yX.A0C(str2);
                c118315hS.A0F(fbUserSession, enumC28021BzA00, str2, j);
            }
        }
    }

    @Override // p000X.HQ0
    public void Cfn(GroupInviteLinkData groupInviteLinkData) {
        BaseGroupInviteLinkJoinFragment channelNotificationGroupInviteFragment;
        Long lA0t = ECI.A0t(groupInviteLinkData.A05);
        GBF gbf = this.A05;
        C273418w.A0G(gbf.A03);
        FbUserSession fbUserSession = this.A03;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "user_click_invite_link_in_thread");
        if (c62112rgA0A.isSampled()) {
            ECI.A1H(c62112rgA0A, lA0t);
            c62112rgA0A.Beo();
        }
        if (groupInviteLinkData.A04 == FLX.A06) {
            C273418w.A0G(gbf.A05);
            C30185ECc.A03(fbUserSession, lA0t, 31, 19);
        }
        C273418w.A0G(gbf.A01);
        C2MT c2mtA00 = groupInviteLinkData.A00();
        if (c2mtA00 == C2MT.A04 || c2mtA00 == C2MT.A05) {
            ((C179708cY) C273418w.A0D(gbf.A02)).A03();
        }
        C0X0 c0x0 = this.A02;
        if (c0x0.A1S() || c0x0.A0B) {
            return;
        }
        Fragment fragmentA0a = c0x0.A0a("BaseGroupInviteLinkJoinFragment");
        if (fragmentA0a instanceof AbstractC48312Ay) {
            ((C09Z) fragmentA0a).A10();
        }
        Context context = this.A00;
        InterfaceC36374HPz interfaceC36374HPz = this.A04;
        Intent intent = this.A01;
        String stringExtra = intent.getStringExtra("thread_key");
        Pj8 pj8A00 = AbstractC33249FmP.A00(intent);
        String str = pj8A00.mValue;
        C24750yX.A0C(str);
        C35136GlB c35136GlB = new C35136GlB(context, fbUserSession, interfaceC36374HPz, gbf, groupInviteLinkData, str);
        boolean zA1W = C18O.A1W(pj8A00, Pj8.A0d);
        boolean zA1W2 = C18O.A1W(pj8A00, Pj8.A0l);
        if (zA1W || zA1W2) {
            interfaceC36374HPz.DAA();
            channelNotificationGroupInviteFragment = new ChannelNotificationGroupInviteFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("arg_group_info", groupInviteLinkData);
            bundleA0G.putBoolean("arg_is_channel_direct_invite", zA1W);
            bundleA0G.putBoolean("arg_is_new_channel_notif", zA1W2);
            bundleA0G.putString("arg_channel_id", stringExtra);
            channelNotificationGroupInviteFragment.setArguments(bundleA0G);
            channelNotificationGroupInviteFragment.A01 = c35136GlB;
        } else {
            CHG chg = MigBottomSheetDialogFragment.A00;
            String str2 = pj8A00.mValue;
            C24750yX.A0C(str2);
            channelNotificationGroupInviteFragment = AbstractC33097Fjt.A00(c35136GlB, groupInviteLinkData, str2);
        }
        channelNotificationGroupInviteFragment.A0x(c0x0, "BaseGroupInviteLinkJoinFragment");
    }

    @Override // p000X.HQ0
    public void DAY(EnumC32447FKp enumC32447FKp) {
        C24750yX.A0G(enumC32447FKp, 0);
        this.A04.DAW(C18N.A0t(this.A00, enumC32447FKp.ordinal() == 0 ? 2132023306 : 2132023314));
    }
}
