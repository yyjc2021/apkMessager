package com.facebook.messenger.bugreporter.bottomsheet;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import java.util.List;
import p000X.AbstractC272018e;
import p000X.AbstractC35491g3;
import p000X.AbstractC44810L6p;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.BuC;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C1GB;
import p000X.C271818c;
import p000X.C41681s6;
import p000X.C46123Lrd;
import p000X.C49625Nrl;
import p000X.FN1;
import p000X.InterfaceC36401HRb;
import p000X.InterfaceC90234Iy;
import p000X.LFS;
import p000X.S2B;
import p000X.ViewOnClickListenerC48815NbS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class MessengerBugReporterConsentFlowBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public long A00;
    public FbUserSession A01;
    public FN1 A02;
    public C0M4 A03;
    public final C0M4 A07 = C271818c.A00(131190);
    public final C0M4 A08 = C271818c.A00(66011);
    public List A04 = null;
    public boolean A05 = true;
    public final S2B A09 = new C49625Nrl(this, 2);
    public final View.OnClickListener A06 = ViewOnClickListenerC48815NbS.A00(this, 1);
    public final InterfaceC36401HRb A0A = new LFS(this, 13);

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        BuC buC = new BuC();
        C46123Lrd c46123Lrd = new C46123Lrd(buC, c41681s6, 0, 0);
        c46123Lrd.A03 = new String[]{"backButtonClickListener", "colorScheme", "doNotIncludeButtonClickListener", "fbUserSession", "includeButtonClickListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c46123Lrd.A02 = bitSetA1D;
        c46123Lrd.A01 = buC;
        c46123Lrd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        c46123Lrd.A01.A01 = fbUserSession;
        c46123Lrd.A02.set(3);
        MigColorScheme migColorSchemeA1U = A1U();
        BuC buC2 = c46123Lrd.A01;
        buC2.A03 = migColorSchemeA1U;
        BitSet bitSet = c46123Lrd.A02;
        bitSet.set(1);
        buC2.A02 = this.A09;
        bitSet.set(4);
        buC2.A00 = this.A06;
        bitSet.set(2);
        buC2.A04 = this.A0A;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, c46123Lrd.A03, 5);
        c46123Lrd.A0D();
        return c46123Lrd.A01;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-733700582);
        super.onCreate(bundle);
        this.A01 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC272018e.A07(requireContext(), 65552));
        this.A03 = C271818c.A00(132456);
        Bundle bundle2 = this.mArguments;
        FN1 fn1 = bundle2 != null ? (FN1) bundle2.get(Property.SYMBOL_Z_ORDER_SOURCE) : FN1.A0Q;
        this.A02 = fn1;
        if (fn1 == null) {
            this.A02 = FN1.A0b;
        }
        Bundle bundle3 = this.mArguments;
        long j = bundle3 != null ? bundle3.getLong("flow_start_time_ms") : 0L;
        this.A00 = j;
        if (j == 0) {
            this.A00 = System.currentTimeMillis();
        }
        Bundle bundle4 = this.mArguments;
        this.A04 = bundle4 != null ? bundle4.getParcelableArrayList("screenshots") : null;
        C0DX.A08(-1955486113, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-555769436);
        super.onPause();
        if (this.A05) {
            AbstractC44810L6p.A0L(this.A03).A02();
        }
        C0DX.A08(812928564, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        int iA02 = C0DX.A02(895170329);
        super.onResume();
        if (A1J() == null) {
            i = -485484872;
        } else {
            Preconditions.checkNotNull(this.A02, "mSource null. OnCreate() should guarantee not null.");
            AbstractC44810L6p.A0L(this.A03).A03(this.A02);
            i = 1397083780;
        }
        C0DX.A08(i, iA02);
    }
}
