package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GlD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35138GlD implements HQ0 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ long A05;
    public final /* synthetic */ Context A06;
    public final /* synthetic */ C0X0 A07;
    public final /* synthetic */ ThreadSummary A08;
    public final /* synthetic */ C30229EEa A09;
    public final /* synthetic */ FN5 A0A;
    public final /* synthetic */ InterfaceC36423HSd A0B;
    public final /* synthetic */ C30246EEu A0C;

    public C35138GlD(Context context, C0X0 c0x0, ThreadSummary threadSummary, C30229EEa c30229EEa, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, int i4, int i5, long j) {
        this.A09 = c30229EEa;
        this.A0C = c30246EEu;
        this.A0B = interfaceC36423HSd;
        this.A06 = context;
        this.A0A = fn5;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A08 = threadSummary;
        this.A05 = j;
        this.A07 = c0x0;
    }

    @Override // p000X.HQ0
    public void Bkz(GroupInviteLinkData groupInviteLinkData) {
        int i;
        ThreadKey threadKey = groupInviteLinkData.A05;
        if (threadKey != null) {
            C30229EEa c30229EEa = this.A09;
            Context context = this.A06;
            long j = this.A05;
            C0X0 c0x0 = this.A07;
            C141006ie c141006ieA0c = ECG.A0c(threadKey);
            c141006ieA0c.A02(EnumC28021Bz.A25);
            Parcelable.Creator creator = ThreadPreviewParams.CREATOR;
            boolean z = groupInviteLinkData.A0L;
            FLX flx = groupInviteLinkData.A04;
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
            ECI.A1G(null, c141006ieA0c, i, z);
            c141006ieA0c.A0D = iOrdinal != 5 ? iOrdinal != 6 ? null : FKV.A02 : FKV.A03;
            ThreadViewParams threadViewParams = new ThreadViewParams(c141006ieA0c);
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C25W.A00(fbUserSession, context);
            ThreadKey threadKey2 = threadViewParams.A08;
            ECJ.A19(threadKey2, threadViewParams, C18O.A03(threadKey2), j);
            DiscoverablePublicBroadcastChatJoinNuxFragment.A02.A01(c0x0, groupInviteLinkData);
        }
        C30229EEa c30229EEa2 = this.A09;
        C30246EEu c30246EEu = this.A0C;
        InterfaceC36423HSd interfaceC36423HSd = this.A0B;
        Context context2 = this.A06;
        C30229EEa.A0M(c30229EEa2, interfaceC36423HSd, c30246EEu);
        FN5 fn5 = this.A0A;
        int i2 = this.A00;
        int i3 = this.A02;
        int i4 = this.A01;
        int i5 = this.A04;
        int i6 = this.A03;
        ThreadSummary threadSummary = this.A08;
        C1072752b c1072752b = c30229EEa2.A0C;
        if (c1072752b == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListA01 = C1072752b.A01(c1072752b, threadSummary, true);
        C24750yX.A0C(immutableListA01);
        C30229EEa.A0G(new C31755Es2(context2, groupInviteLinkData, threadSummary, fn5, interfaceC36423HSd, c30246EEu, immutableListA01, null, i2, i3, i4, i5, i6, 0, true), c30229EEa2, EnumC28021Bz.A25);
    }

    @Override // p000X.HQ0
    public void Cfn(GroupInviteLinkData groupInviteLinkData) {
        AbstractC272018e.A05(67868);
        C2MT c2mtA00 = groupInviteLinkData.A00();
        if (c2mtA00 == C2MT.A04 || c2mtA00 == C2MT.A05) {
            ((C179708cY) C273418w.A0D(this.A09.A0x)).A03();
        }
        C0X0 c0x0 = this.A07;
        if (c0x0.A0a("BaseGroupInviteLinkJoinFragment") == null) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            C30229EEa c30229EEa = this.A09;
            C30246EEu c30246EEu = this.A0C;
            Context context = this.A06;
            InterfaceC36423HSd interfaceC36423HSd = this.A0B;
            GroupInviteLinkJoinFragment groupInviteLinkJoinFragmentA00 = AbstractC33097Fjt.A00(new C35137GlC(context, this.A08, c30229EEa, this.A0A, interfaceC36423HSd, c30246EEu, this.A00, this.A02, this.A01, this.A04, this.A03), groupInviteLinkData, "public_chats:messenger_search");
            if (c0x0.A1S() || c0x0.A0B) {
                return;
            }
            C0A7 c0a7A0F = ECF.A0F(c0x0);
            c0a7A0F.A0R(groupInviteLinkJoinFragmentA00, "BaseGroupInviteLinkJoinFragment");
            c0a7A0F.A07();
        }
    }

    @Override // p000X.HQ0
    public void DAY(EnumC32447FKp enumC32447FKp) {
        C24750yX.A0G(enumC32447FKp, 0);
        C30229EEa.A08(this.A06, this.A09, null, enumC32447FKp == EnumC32447FKp.A03 ? 2132023306 : 2132023314);
    }
}
