package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.creatorcue.membershipmilestone.component.BroadcastChannelMembershipMilestoneBottomsheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ar9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22758Ar9 implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC163717ku A02;

    @NeverInline
    public C22758Ar9(FbUserSession fbUserSession, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC163717ku, 2);
        this.A00 = fbUserSession;
        this.A02 = interfaceC163717ku;
        this.A01 = AbstractC22354AkF.A0I();
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Number number;
        int iIntValue;
        C18O.A1K(interfaceC872644c, 0, str);
        if (!AbstractC22353AkE.A1b(str)) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        ThreadKey threadKey = onThreadOpened.A01;
        if (threadKey.A1J()) {
            C33901cz c33901cz = onThreadOpened.A02;
            if (c33901cz.A02(null, EnumC28021Bz.class) != EnumC28021Bz.A0R || (number = (Number) c33901cz.A02(AbstractC93724aA.A00(1387), null)) == null || (iIntValue = number.intValue()) <= 0 || !C18N.A1X(AbstractC165637oT.A0d(), 36318990788410207L)) {
                return;
            }
            long j = threadKey.A04;
            C273418w.A0G(this.A01);
            Long lValueOf = Long.valueOf(j);
            C22369AkV.A04(CO7.A0Y, lValueOf, null, null, C18O.A0x("milestone_number", String.valueOf(iIntValue)), 343, 2, 62, C22369AkV.A00());
            CHG chg = MigBottomSheetDialogFragment.A00;
            C0X0 c0x0BH4 = this.A02.BH4();
            BroadcastChannelMembershipMilestoneBottomsheet broadcastChannelMembershipMilestoneBottomsheet = new BroadcastChannelMembershipMilestoneBottomsheet();
            AbstractC22362AkN.A1A(broadcastChannelMembershipMilestoneBottomsheet, "thread_fbid", lValueOf, C18N.A17("milestone_number", number));
            broadcastChannelMembershipMilestoneBottomsheet.A0x(c0x0BH4, "BroadcastChannelMembershipMilestoneBottomsheet");
        }
    }
}
