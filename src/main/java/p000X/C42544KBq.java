package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.livelocation.bindings.usernotice.LocationSharingUserNoticeBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.KBq */
/* loaded from: classes8.dex */
public final class C42544KBq implements OWV {
    public final Boolean A00;
    public final /* synthetic */ C38760IXx A01;

    public C42544KBq(C38760IXx c38760IXx, Boolean bool) {
        this.A01 = c38760IXx;
        this.A00 = bool;
    }

    @Override // p000X.OWV
    public void CDD() {
        C41593Jk9 c41593Jk9 = (C41593Jk9) AbstractC272018e.A05(82532);
        InterfaceC44599KzJ interfaceC44599KzJ = this.A01.A03;
        if (interfaceC44599KzJ == null || !c41593Jk9.A01) {
            return;
        }
        interfaceC44599KzJ.AOh(null, C0RG.A0J);
    }

    @Override // p000X.OWV
    public void CDE() {
        if (this.A00.booleanValue()) {
            Fragment fragment = this.A01.A00;
            C0X0 childFragmentManager = fragment.getChildFragmentManager();
            CHG chg = MigBottomSheetDialogFragment.A00;
            if (AbstractC26431CdM.A00(childFragmentManager)) {
                new LocationSharingUserNoticeBottomSheetFragment().A0x(fragment.getChildFragmentManager(), "LocationSharingUserNoticeBottomSheetFragment");
            }
        }
    }
}
