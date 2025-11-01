package p000X;

import android.content.Context;
import com.facebook.messaging.livelocation.bindings.usernotice.LocationSharingUserNoticeBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.Cxq */
/* loaded from: classes6.dex */
public final class C27572Cxq {
    public final /* synthetic */ LocationSharingUserNoticeBottomSheetFragment A00;

    public C27572Cxq(LocationSharingUserNoticeBottomSheetFragment locationSharingUserNoticeBottomSheetFragment) {
        this.A00 = locationSharingUserNoticeBottomSheetFragment;
    }

    public void A00() {
        C27139CpV c27139CpV = (C27139CpV) AbstractC272018e.A05(82116);
        LocationSharingUserNoticeBottomSheetFragment locationSharingUserNoticeBottomSheetFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        AbstractC22359AkK.A1Q(C273418w.A0A(c27139CpV.A00), ((C29071Hm) AbstractC29061Hl.A06(C273418w.A05(c27139CpV.A01), 131496)).A00("location_share_user_notice_responded"));
        locationSharingUserNoticeBottomSheetFragment.A0z();
    }

    public void A01(Context context) {
        GTB gtbA0W = AbstractC22359AkK.A0W();
        LocationSharingUserNoticeBottomSheetFragment locationSharingUserNoticeBottomSheetFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        String strBGD = mobileConfigUnsafeContext.Ac4(36320502608052673L) ? mobileConfigUnsafeContext.BGD(36883452561524162L) : C18M.A00(1387);
        C24750yX.A0F(strBGD);
        gtbA0W.A0D(context, C0C4.A04(strBGD), locationSharingUserNoticeBottomSheetFragment.fbUserSession, EnumC93794aH.A0i);
    }
}
