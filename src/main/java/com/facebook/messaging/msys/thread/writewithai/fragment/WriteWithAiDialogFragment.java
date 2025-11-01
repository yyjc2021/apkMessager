package com.facebook.messaging.msys.thread.writewithai.fragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01914;
import p000X.AWu;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC43401vU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.AnonymousClass804;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C17700kr;
import p000X.C187108rC;
import p000X.C18N;
import p000X.C1CO;
import p000X.C207889tm;
import p000X.C22398Aky;
import p000X.C22589Ao8;
import p000X.C22615AoZ;
import p000X.C23149Ay1;
import p000X.C23937BRo;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C33151bO;
import p000X.C33291be;
import p000X.C50;
import p000X.C70z;
import p000X.CJV;
import p000X.CXs;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class WriteWithAiDialogFragment extends BaseMigBottomSheetDialogFragment {
    public int A00;
    public Drawable A01;
    public LithoView A02;
    public C23937BRo A03;
    public C207889tm A04;
    public C50 A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C0K4 A09;

    public WriteWithAiDialogFragment() {
        C187108rC c187108rC = new C187108rC(this, 28);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C187108rC(new C187108rC(this, 25), 26));
        this.A09 = AbstractC22352AkD.A0C(new C187108rC(c0k4A00, 27), c187108rC, C22398Aky.A04(null, c0k4A00, 34), AbstractC93734aB.A1G(C23149Ay1.class));
        this.A08 = C273318u.A00(68748);
        this.A06 = AbstractC29061Hl.A02(this.fbUserSession, 68393);
        this.A07 = C273518x.A00(68070);
        CJV cjv = CJV.A02;
        C17700kr c17700kr = C17700kr.A00;
        this.A03 = new C23937BRo(cjv, null, null, c17700kr, c17700kr, false, false, false, false);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(766089012);
        super.onCreate(bundle);
        A0q(2, R.style.Theme.NoTitleBar);
        C0DX.A08(1371132020, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(652616501);
        super.onDestroyView();
        this.A02 = null;
        if (this.A05 == null) {
            C24750yX.A0O("viewDataBridge");
            throw C0RU.createAndThrow();
        }
        C0DX.A08(-1644891725, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        Dialog dialog2 = this.mDialog;
        Window window2 = dialog2 != null ? dialog2.getWindow() : null;
        C273418w.A0G(this.A07);
        if (C18N.A1X(C1CO.A0A(this.fbUserSession), 36325175532214462L)) {
            this.A00 = A1U().BHB();
        } else {
            this.A00 = A1U().CsG(AbstractC22364AkP.A0R(this));
            Context contextRequireContext = requireContext();
            MigColorScheme migColorSchemeA1U = A1U();
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            AbstractC22353AkE.A1O(c33291beA0Z, C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__light);
            this.A01 = contextRequireContext.getDrawable(AbstractC22362AkN.A03(c33291beA0Z, migColorSchemeA1U, C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__dark));
        }
        if (window2 != null) {
            AbstractC43401vU.A04(window2, ((C33151bO) C273418w.A0D(this.A06)).A00());
            AbstractC43401vU.A03(window2, this.A00);
        }
        Object parent = view.getParent();
        C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewById = ((View) parent).findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b09ba);
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = 0.0f;
            i++;
        } while (i < 8);
        fArr[0] = 70.0f;
        fArr[1] = 60.0f;
        fArr[2] = 70.0f;
        fArr[3] = 60.0f;
        gradientDrawableA09.setCornerRadii(fArr);
        gradientDrawableA09.setColor(this.A00);
        viewFindViewById.setBackground(gradientDrawableA09);
        Context contextRequireContext2 = requireContext();
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
        C0K4 c0k4 = this.A09;
        C23149Ay1 c23149Ay1 = (C23149Ay1) c0k4.getValue();
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 96);
        AWu aWu = new AWu(this, 0);
        ThreadKey threadKeyA0a = AbstractC22352AkD.A0a(requireArguments(), "WriteWithAiDialogFragment.arg_thread_key");
        C24750yX.A0G(c23149Ay1, 4);
        C50 c50 = new C50();
        ((CXs) c50).A00 = "WriteWithAiDialogFragment.view_data_bridge_key";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c50.A00 = c0x0A0C;
        c50.A03 = c23149Ay1;
        c50.A04 = c22615AoZA0w;
        c50.A05 = aWu;
        c50.A02 = threadKeyA0a;
        C273318u.A01(contextRequireContext2, 65552);
        c50.A01 = C27791Ba.A00(contextRequireContext2, 82765);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c50;
        C23149Ay1 c23149Ay12 = (C23149Ay1) c0k4.getValue();
        if (!c23149Ay12.A0K) {
            AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(c23149Ay12.A02);
            C70z c70z = c23149Ay12.A09;
            ThreadKey threadKey = c23149Ay12.A08;
            C24750yX.A0G(c70z, 0);
            AnonymousClass804.A01(anonymousClass804).A0a(AnonymousClass804.A00(c70z), threadKey, null, 1);
        }
        c23149Ay12.A0K = true;
        AbstractC42681u7.A02(null, null, new C22589Ao8(this, null, 29), AbstractC22355AkG.A0E(this), 3);
    }
}
