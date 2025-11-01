package p000X;

import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import redex.C$StoreFenceHelper;

/* renamed from: X.GbY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34561GbY implements Observer {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ Long A04;

    public C34561GbY(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadSummary threadSummary, Long l, long j) {
        this.A02 = c41681s6;
        this.A01 = fbUserSession;
        this.A03 = threadSummary;
        this.A00 = j;
        this.A04 = l;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        String str;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        ThreadKey threadKey4;
        ProfileSheet profileSheet = (ProfileSheet) obj;
        if (profileSheet != null) {
            C41681s6 c41681s6 = this.A02;
            FVO fvo = new FVO();
            fvo.A00 = 1;
            fvo.A01 = profileSheet;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22360AkL.A0S(fvo), "updateState:ProfileBottomSheetHeaderUnitSection.updateLoadingState");
            }
            C34218GDb c34218GDb = (C34218GDb) AbstractC22356AkH.A0m(c41681s6, 100128);
            ThreadSummary threadSummary = this.A03;
            Long lA12 = null;
            Long lA122 = (threadSummary == null || (threadKey4 = threadSummary.A0i) == null) ? null : AbstractC165607oQ.A12(threadKey4);
            Long lValueOf = Long.valueOf(this.A00);
            Long l = this.A04;
            c34218GDb.A02(lA122, lValueOf, l, "ANDROID_CM_STAGE_1");
            Integer num = profileSheet.A01;
            if (num != null) {
                int iIntValue = num.intValue();
                if (C18N.A1X(C22937Au9.A01((C22937Au9) C272118f.A01(82551)), 36321408848119335L)) {
                    if (iIntValue == 2) {
                        if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                            lA12 = AbstractC165607oQ.A12(threadKey);
                        }
                        str = "RESPOND_FRIEND";
                    } else if (iIntValue == 3) {
                        if (threadSummary != null && (threadKey2 = threadSummary.A0i) != null) {
                            lA12 = AbstractC165607oQ.A12(threadKey2);
                        }
                        str = "REQUESTED_FRIEND";
                    } else {
                        if (iIntValue != 4) {
                            return;
                        }
                        if (threadSummary != null && (threadKey3 = threadSummary.A0i) != null) {
                            lA12 = AbstractC165607oQ.A12(threadKey3);
                        }
                        str = "ADD_FRIEND";
                    }
                    c34218GDb.A02(lA12, lValueOf, l, str);
                }
            }
        }
    }
}
