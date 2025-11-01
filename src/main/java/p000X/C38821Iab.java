package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.io.Serializable;

/* renamed from: X.Iab, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38821Iab extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "SuggestedReplySettingsFragment";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public JXV A03;
    public boolean A04;
    public final C0M4 A05 = C271918d.A00(82246);
    public final C0M4 A06 = C271918d.A00(115325);
    public final UBW A08 = new KE8(this, 0);
    public final InterfaceC44266Ktn A07 = new KBH(this);

    @Override // p000X.AbstractC25831CFz
    public void A1d() throws Resources.NotFoundException {
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(this);
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132033718;
        C27357CtL c27357CtLA00 = c27605CyS.A00();
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6A0j);
        DBB dbbA00 = ((C27464CvY) this.A05.get()).A00(c41681s6A0j, A1a());
        dbbA00.A0J(this.A08, resourcesA09.getString(2132033720), this.A04);
        dbbA00.A0C(2132033719);
        C24134Bat c24134BatA1Z = A1Z(dbbA00.A0A(), c41681s6A0j, c27357CtLA00);
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            ECI.A1N(c24134BatA1Z, c41681s6A0j, lithoView);
        } else {
            componentTree.A0M(c24134BatA1Z);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C273418w c273418w;
        super.onAttach(context);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A00 = fbUserSessionA09;
        this.A01 = C271918d.A00(115326);
        this.A02 = C271918d.A00(115322);
        this.A04 = ((C41736Jmh) this.A06.get()).A02();
        ((C40840JUr) this.A01.get()).A00(fbUserSessionA09, this.A07);
        Bundle bundle = this.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE) : null;
        C40721JPp c40721JPp = (C40721JPp) this.A02.get();
        if (C24750yX.areEqual(serializable, "sayt")) {
            c273418w = c40721JPp.A00;
        } else {
            C24750yX.areEqual(serializable, "suggested_reply");
            c273418w = c40721JPp.A01;
        }
        this.A03 = (JXV) C273418w.A0D(c273418w);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(831614977);
        if (getContext() != null) {
            Bundle bundle2 = this.mArguments;
            EnumC40056IzW enumC40056IzW = bundle2 != null ? (EnumC40056IzW) bundle2.getSerializable("settings_entrypoint") : null;
            FbUserSession fbUserSessionA09 = ECJ.A09(this);
            this.A00 = fbUserSessionA09;
            JXV jxv = this.A03;
            C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), C18M.A00(1034));
            if (c62112rgA0A.isSampled()) {
                AbstractC36436HSr.A1I(c62112rgA0A);
                C37685Huy c37685Huy = new C37685Huy();
                c37685Huy.A01(enumC40056IzW, "entry");
                AbstractC36439HSu.A1H(c37685Huy, c62112rgA0A, fbUserSessionA09);
                JXV.A00(c62112rgA0A, jxv);
            }
        }
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(1850729858, iA02);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(2047396837);
        super.onResume();
        A1d();
        C0DX.A08(-2025602132, iA02);
    }
}
