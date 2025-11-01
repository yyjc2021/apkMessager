package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hwo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37748Hwo extends C62082rd {
    public static final String __redex_internal_original_name = "BugReporterAssignToMeFragment";
    public boolean A00;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1330929121);
        C43769Kkr c43769Kkr = new C43769Kkr(this, 15);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        IK0 ik0 = new IK0();
        ik0.A00 = c43769Kkr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA04 = LithoView.A04(AbstractC36437HSs.A0j(this), ComponentTree.A01(ik0, c41681s6A0I).A00());
        C0DX.A08(1717249517, iA02);
        return lithoViewA04;
    }
}
