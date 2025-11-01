package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.GroupThreadLimitWarningBottomSheetFragment;
import com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.leave.confirmation.GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.GroupThreadLimitWarningLeaveConfirmationModel;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.ListItem;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GlK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35145GlK implements HQ1 {

    /* renamed from: $t */
    public final int f1862$t;
    public final Object A00;
    public final Object A01;

    public C35145GlK(Object obj, Object obj2, int i) {
        this.f1862$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HQ1
    public void BxL() {
        switch (this.f1862$t) {
            case 0:
                if (C2TH.A07((ThreadSummary) this.A00)) {
                    C272118f.A01(68126);
                    C118315hS.A0A(CO7.A0U, 27);
                    return;
                }
                return;
            case 1:
                ((HQ1) this.A00).BxL();
                return;
            default:
                return;
        }
    }

    @Override // p000X.HQ1
    public void C4K() {
        Object obj;
        switch (this.f1862$t) {
            case 0:
                return;
            case 1:
                obj = this.A00;
                break;
            case 2:
            case 3:
            default:
                obj = this.A01;
                break;
            case 4:
                GroupThreadLimitWarningBottomSheetFragment groupThreadLimitWarningBottomSheetFragment = (GroupThreadLimitWarningBottomSheetFragment) this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                GQJ gqj = groupThreadLimitWarningBottomSheetFragment.A04;
                if (gqj == null || !GQJ.A01(gqj)) {
                    return;
                }
                gqj.A01 = false;
                gqj.A06.flowEndCancel(gqj.A02, C18M.A00(246), "Leave Group Failed");
                C34361GJw.A00(gqj.A04, gqj.A08);
                return;
        }
        ((HQ1) obj).C4K();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7 A[Catch: all -> 0x0270, TryCatch #0 {all -> 0x0270, blocks: (B:28:0x00a1, B:30:0x00a5, B:32:0x00a9, B:33:0x00ae, B:34:0x00b2, B:35:0x00b3, B:37:0x00be, B:38:0x00c0, B:47:0x00ee, B:49:0x00f4, B:39:0x00c3, B:41:0x00c7, B:43:0x00cd, B:44:0x00d9, B:46:0x00e8, B:50:0x00f7, B:52:0x0132, B:61:0x018a, B:63:0x01b2, B:65:0x01b6, B:67:0x01be, B:70:0x0246, B:53:0x0137, B:55:0x013d, B:57:0x0141, B:59:0x0147, B:60:0x0187, B:68:0x01e2, B:69:0x01e7), top: B:79:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8 A[Catch: all -> 0x0270, TryCatch #0 {all -> 0x0270, blocks: (B:28:0x00a1, B:30:0x00a5, B:32:0x00a9, B:33:0x00ae, B:34:0x00b2, B:35:0x00b3, B:37:0x00be, B:38:0x00c0, B:47:0x00ee, B:49:0x00f4, B:39:0x00c3, B:41:0x00c7, B:43:0x00cd, B:44:0x00d9, B:46:0x00e8, B:50:0x00f7, B:52:0x0132, B:61:0x018a, B:63:0x01b2, B:65:0x01b6, B:67:0x01be, B:70:0x0246, B:53:0x0137, B:55:0x013d, B:57:0x0141, B:59:0x0147, B:60:0x0187, B:68:0x01e2, B:69:0x01e7), top: B:79:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f7 A[Catch: all -> 0x0270, TryCatch #0 {all -> 0x0270, blocks: (B:28:0x00a1, B:30:0x00a5, B:32:0x00a9, B:33:0x00ae, B:34:0x00b2, B:35:0x00b3, B:37:0x00be, B:38:0x00c0, B:47:0x00ee, B:49:0x00f4, B:39:0x00c3, B:41:0x00c7, B:43:0x00cd, B:44:0x00d9, B:46:0x00e8, B:50:0x00f7, B:52:0x0132, B:61:0x018a, B:63:0x01b2, B:65:0x01b6, B:67:0x01be, B:70:0x0246, B:53:0x0137, B:55:0x013d, B:57:0x0141, B:59:0x0147, B:60:0x0187, B:68:0x01e2, B:69:0x01e7), top: B:79:0x00a1 }] */
    @Override // p000X.HQ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess() {
        GQJ gqj;
        ThreadSummary threadSummary;
        ImmutableList immutableListM413of;
        FOV fov;
        Object obj;
        switch (this.f1862$t) {
            case 0:
                boolean zA1b = ECF.A1b((ThreadSummary) this.A00);
                ThreadSettingsLeaveGroupClickHandler threadSettingsLeaveGroupClickHandler = (ThreadSettingsLeaveGroupClickHandler) this.A01;
                if (zA1b) {
                    threadSettingsLeaveGroupClickHandler.A0A.CBZ();
                    return;
                }
                ThreadKey threadKey = threadSettingsLeaveGroupClickHandler.A09;
                if (threadKey.A11() || threadKey.A1L() || threadKey.A1P() || threadKey.A18()) {
                    threadSettingsLeaveGroupClickHandler.A0A.CZq();
                    return;
                }
                return;
            case 1:
                C34678GdW c34678GdW = (C34678GdW) this.A01;
                C33777FvY c33777FvY = (C33777FvY) C273418w.A0D(c34678GdW.A06);
                Context context = c34678GdW.A00;
                C24750yX.A0G(context, 0);
                AbstractC93754aD.A13(context);
                ((EEN) C273418w.A0D(c33777FvY.A00)).A00(AbstractC22353AkE.A08(context), 2132034405);
                obj = this.A00;
                break;
            case 2:
            case 3:
            default:
                EVt.A05((EVt) ((C35254Gon) this.A00).A00, "close_button");
                obj = this.A01;
                break;
            case 4:
                GroupThreadLimitWarningBottomSheetFragment groupThreadLimitWarningBottomSheetFragment = (GroupThreadLimitWarningBottomSheetFragment) this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                GQJ gqj2 = groupThreadLimitWarningBottomSheetFragment.A04;
                if (gqj2 != null && GQJ.A01(gqj2)) {
                    gqj2.A01 = false;
                    gqj2.A06.flowMarkPoint(gqj2.A02, "csam_metadata_group_block_leave_group_end");
                }
                C0X0 c0x0 = (C0X0) this.A00;
                ReqContext reqContextA04 = C03H.A04("CSAMThreadMetadataWarningBottomSheetFragment", 0);
                try {
                    EnumC134146Rn enumC134146Rn = groupThreadLimitWarningBottomSheetFragment.A01;
                    if (enumC134146Rn == null) {
                        gqj = groupThreadLimitWarningBottomSheetFragment.A04;
                        if (gqj != null && GQJ.A01(gqj)) {
                            gqj.A00 = true;
                            gqj.A06.flowMarkPoint(gqj.A02, "csam_metadata_group_block_leave_group_confirmation_start");
                        }
                        C33959Fys c33959Fys = (C33959Fys) AbstractC272018e.A05(100615);
                        threadSummary = groupThreadLimitWarningBottomSheetFragment.A02;
                        if (threadSummary != null) {
                            EnumC134146Rn enumC134146Rn2 = groupThreadLimitWarningBottomSheetFragment.A01;
                            int i = groupThreadLimitWarningBottomSheetFragment.A00;
                            C33960Fyt c33960Fyt = (C33960Fyt) C273418w.A0D(c33959Fys.A00);
                            ImmutableList.m410of();
                            ImmutableList.m410of();
                            Context context2 = c33960Fyt.A00;
                            String string = context2.getString(2132017707);
                            C2N6.A07(string, "helpTitle");
                            String string2 = context2.getString(2132024665);
                            C2N6.A07(string2, "title");
                            ImmutableList immutableListA00 = AbstractC182618id.A00(threadSummary);
                            C2N6.A07(immutableListA00, "userKeys");
                            if (enumC134146Rn2 == null) {
                                immutableListM413of = C18N.A0c();
                            } else {
                                if (enumC134146Rn2.A00() || enumC134146Rn2 == EnumC134146Rn.A03) {
                                    String string3 = context2.getString(2132023595);
                                    C2N6.A07(string3, "description");
                                    EnumC32443FKk enumC32443FKk = EnumC32443FKk.A03;
                                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1h;
                                    String string4 = context2.getString(2132023598);
                                    C2N6.A07(string4, "title");
                                    ListItem listItem = new ListItem(enumC34131dQ, enumC32443FKk, string3, string4);
                                    String string5 = context2.getString(2132023228);
                                    C2N6.A07(string5, "description");
                                    EnumC32443FKk enumC32443FKk2 = EnumC32443FKk.A02;
                                    EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A50;
                                    String string6 = context2.getString(2132023229);
                                    C2N6.A07(string6, "title");
                                    ListItem listItem2 = new ListItem(enumC34131dQ2, enumC32443FKk2, string5, string6);
                                    String string7 = context2.getString(2132032747);
                                    C2N6.A07(string7, "description");
                                    EnumC32443FKk enumC32443FKk3 = EnumC32443FKk.A04;
                                    EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A4U;
                                    String string8 = context2.getString(2132032748);
                                    C2N6.A07(string8, "title");
                                    immutableListM413of = ImmutableList.m413of((Object) listItem, (Object) listItem2, (Object) new ListItem(enumC34131dQ3, enumC32443FKk3, string7, string8));
                                } else if (enumC134146Rn2.A01()) {
                                    String string9 = context2.getString(2132023596);
                                    C2N6.A07(string9, "description");
                                    EnumC32443FKk enumC32443FKk4 = EnumC32443FKk.A03;
                                    EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A1h;
                                    String string10 = context2.getString(2132023597);
                                    C2N6.A07(string10, "title");
                                    ListItem listItem3 = new ListItem(enumC34131dQ4, enumC32443FKk4, string9, string10);
                                    String string11 = context2.getString(2132032750);
                                    C2N6.A07(string11, "description");
                                    EnumC32443FKk enumC32443FKk5 = EnumC32443FKk.A04;
                                    EnumC34131dQ enumC34131dQ5 = EnumC34131dQ.A4U;
                                    String string12 = context2.getString(2132032751);
                                    C2N6.A07(string12, "title");
                                    immutableListM413of = ImmutableList.m412of((Object) listItem3, (Object) new ListItem(enumC34131dQ5, enumC32443FKk5, string11, string12));
                                } else {
                                    immutableListM413of = ImmutableList.m410of();
                                }
                                C24750yX.A0F(immutableListM413of);
                            }
                            C2N6.A07(immutableListM413of, "helpItems");
                            GroupThreadLimitWarningLeaveConfirmationModel groupThreadLimitWarningLeaveConfirmationModel = new GroupThreadLimitWarningLeaveConfirmationModel();
                            C2N6.A07(immutableListM413of, "helpItems");
                            groupThreadLimitWarningLeaveConfirmationModel.A00 = immutableListM413of;
                            C2N6.A07(string, "helpTitle");
                            groupThreadLimitWarningLeaveConfirmationModel.A02 = string;
                            C2N6.A07(string2, "title");
                            groupThreadLimitWarningLeaveConfirmationModel.A03 = string2;
                            C2N6.A07(immutableListA00, "userKeys");
                            groupThreadLimitWarningLeaveConfirmationModel.A01 = immutableListA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (C0A8.A01(c0x0)) {
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable("model", groupThreadLimitWarningLeaveConfirmationModel);
                                bundleA0G.putParcelable("thread_summary", threadSummary);
                                bundleA0G.putInt("thread_warning_entry_point", i);
                                GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment groupThreadLimitWarningLeaveConfirmationBottomSheetFragment = new GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment();
                                groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.setArguments(bundleA0G);
                                groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A0x(c0x0, "GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment");
                            } else {
                                GQJ gqj3 = groupThreadLimitWarningBottomSheetFragment.A04;
                                if (gqj3 != null && GQJ.A01(gqj3)) {
                                    gqj3.A00 = false;
                                    UserFlowLogger userFlowLogger = gqj3.A06;
                                    long j = gqj3.A02;
                                    userFlowLogger.flowMarkPoint(j, "csam_metadata_group_block_leave_group_confirmation_end");
                                    userFlowLogger.flowEndFail(j, AbstractC10760Rg.A0k("Failed to create Leave Group Confirmation BottomSheet", ", warning_type=", gqj3.A03.name()), null);
                                    C34361GJw.A00(gqj3.A04, gqj3.A08);
                                }
                            }
                            if (reqContextA04 != null) {
                                reqContextA04.close();
                                return;
                            }
                            return;
                        }
                        C24750yX.A0O("threadSummary");
                    } else {
                        GAJ gaj = groupThreadLimitWarningBottomSheetFragment.A03;
                        if (gaj == null) {
                            C24750yX.A0O("logger");
                        } else {
                            C24750yX.A0G(groupThreadLimitWarningBottomSheetFragment.fbUserSession, 0);
                            if (enumC134146Rn.A00()) {
                                fov = FOV.A0I;
                            } else {
                                if (enumC134146Rn.A01()) {
                                    fov = FOV.A05;
                                }
                                gqj = groupThreadLimitWarningBottomSheetFragment.A04;
                                if (gqj != null) {
                                    gqj.A00 = true;
                                    gqj.A06.flowMarkPoint(gqj.A02, "csam_metadata_group_block_leave_group_confirmation_start");
                                }
                                C33959Fys c33959Fys2 = (C33959Fys) AbstractC272018e.A05(100615);
                                threadSummary = groupThreadLimitWarningBottomSheetFragment.A02;
                                if (threadSummary != null) {
                                }
                            }
                            GAJ.A00(fov, gaj);
                            gqj = groupThreadLimitWarningBottomSheetFragment.A04;
                            if (gqj != null) {
                            }
                            C33959Fys c33959Fys22 = (C33959Fys) AbstractC272018e.A05(100615);
                            threadSummary = groupThreadLimitWarningBottomSheetFragment.A02;
                            if (threadSummary != null) {
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(reqContextA04, th);
                        throw th2;
                    }
                }
        }
        ((HQ1) obj).onSuccess();
    }
}
