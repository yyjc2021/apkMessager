package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.GroupThreadLimitWarningBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.threadwarning.GroupThreadWarningCardFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HIk */
/* loaded from: classes7.dex */
public final class C36188HIk extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f2079$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C36188HIk(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f2079$t = i;
        switch (i) {
            case 0:
            case 1:
            case 2:
                cls = C2BU.class;
                str = "shouldSampleWithSoftError()Z";
                i2 = 0;
                str2 = "shouldSampleWithSoftError";
                break;
            case 3:
                cls = GroupThreadLimitWarningBottomSheetFragment.class;
                str = "onGroupLeaveClick()V";
                i2 = 0;
                str2 = "onGroupLeaveClick";
                break;
            default:
                cls = GroupThreadWarningCardFragment.class;
                str = "dismiss()V";
                i2 = 0;
                str2 = "dismiss";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        C09Z c09z;
        FOV fov;
        switch (this.f2079$t) {
            case 0:
            case 1:
            case 2:
                return C18N.A0g();
            case 3:
                GroupThreadLimitWarningBottomSheetFragment groupThreadLimitWarningBottomSheetFragment = (GroupThreadLimitWarningBottomSheetFragment) this.receiver;
                CHG chg = MigBottomSheetDialogFragment.A00;
                ReqContext reqContextA04 = C03H.A04("CSAMThreadMetadataWarningBottomSheetFragment", 0);
                try {
                    EnumC134146Rn enumC134146Rn = groupThreadLimitWarningBottomSheetFragment.A01;
                    if (enumC134146Rn != null) {
                        GAJ gaj = groupThreadLimitWarningBottomSheetFragment.A03;
                        if (gaj == null) {
                            C24750yX.A0O("logger");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0G(groupThreadLimitWarningBottomSheetFragment.fbUserSession, 0);
                        if (enumC134146Rn.A00()) {
                            fov = FOV.A0U;
                        } else if (enumC134146Rn.A01()) {
                            fov = FOV.A0Z;
                        } else if (enumC134146Rn == EnumC134146Rn.A03) {
                            fov = FOV.A0P;
                        }
                        GAJ.A00(fov, gaj);
                    }
                    GQJ gqj = groupThreadLimitWarningBottomSheetFragment.A04;
                    if (gqj != null && GQJ.A01(gqj)) {
                        gqj.A01 = true;
                        gqj.A06.flowMarkPoint(gqj.A02, "csam_metadata_group_block_leave_group_start");
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    C0X0 parentFragmentManager = groupThreadLimitWarningBottomSheetFragment.getParentFragmentManager();
                    C34678GdW c34678GdW = (C34678GdW) AbstractC165617oR.A0l(groupThreadLimitWarningBottomSheetFragment, 100157);
                    FbUserSession fbUserSession = groupThreadLimitWarningBottomSheetFragment.fbUserSession;
                    ThreadSummary threadSummary = groupThreadLimitWarningBottomSheetFragment.A02;
                    if (threadSummary != null) {
                        c34678GdW.A02(parentFragmentManager, fbUserSession, new C35145GlK(parentFragmentManager, groupThreadLimitWarningBottomSheetFragment, 4), threadSummary, null);
                        c09z = groupThreadLimitWarningBottomSheetFragment;
                        break;
                    } else {
                        C24750yX.A0O("threadSummary");
                        throw C0RU.createAndThrow();
                    }
                } finally {
                }
            case 4:
                c09z = (C09Z) this.receiver;
                break;
            default:
                return null;
        }
        c09z.A0z();
        return C0Es.A00;
    }
}
