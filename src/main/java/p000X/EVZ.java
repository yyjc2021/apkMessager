package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVZ extends C62082rd {
    public static final String __redex_internal_original_name = "PageContactsTabFragment";
    public FbUserSession A00;
    public C4EB A01;
    public C0M4 A02;
    public C33744Fut A03;
    public C33745Fuu A04;
    public LithoView A08;
    public C35101fK A09;
    public C35715Gzi A0A;
    public final C4GZ A0H = new GwR(this, 4);
    public boolean A07 = true;
    public boolean A06 = false;
    public boolean A05 = false;
    public final C0M4 A0E = C271918d.A00(698);
    public final C0M4 A0B = C271918d.A00(49372);
    public final C33842Fwk A0G = new C33842Fwk(this);
    public final C52082Sn A0C = new C52082Sn();
    public final AbstractC89334Eq A0D = new C30471EOy(this, 4);
    public final InterfaceC878747m A0F = new C30444ENj(this, 2);

    public static void A01(EVZ evz) {
        C35101fK c35101fK = evz.A09;
        if (c35101fK == null || !c35101fK.A05 || !evz.A06 || evz.A05) {
            return;
        }
        ((C145216qE) evz.A0B.get()).A01();
        evz.A05 = true;
        evz.A06 = false;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        Context context = getContext();
        FEc fEc = new FEc();
        ECF.A1J(context, fEc);
        BitSet bitSetA16 = ECG.A16(1);
        fEc.A00 = 500;
        bitSetA16.set(0);
        fEc.A01 = this.A00;
        AbstractC120205lZ.A00(bitSetA16, new String[]{"limit"}, 1);
        ((C145216qE) this.A0B.get()).A05(this, LoggingConfiguration.A00(__redex_internal_original_name).A00(), fEc);
        ((C40461pg) C272118f.A01(65982)).A01(this, this.A0H);
        C4MP c4mp = (C4MP) this.A0E.get();
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A00;
        C33842Fwk c33842Fwk = this.A0G;
        AbstractC89334Eq abstractC89334Eq = this.A0D;
        C52082Sn c52082Sn = this.A0C;
        AbstractC272018e.A0F(c4mp);
        try {
            C35715Gzi c35715Gzi = new C35715Gzi();
            c35715Gzi.A00 = contextRequireContext;
            c35715Gzi.A02 = fbUserSession;
            c35715Gzi.A04 = c33842Fwk;
            c35715Gzi.A01 = abstractC89334Eq;
            c35715Gzi.A03 = c52082Sn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A0A = c35715Gzi;
            this.A09 = AbstractC35081fI.A00(this, this.A0F);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1554244507);
        AnonymousClass066.A00(this.A0A);
        LithoView lithoViewA00 = ((C145216qE) this.A0B.get()).A00(this.A0A);
        this.A08 = lithoViewA00;
        C0DX.A08(-893396708, iA02);
        return lithoViewA00;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-573034272);
        super.onDestroy();
        C4EB c4eb = this.A01;
        if (c4eb != null && c4eb.BaV()) {
            this.A01.DGl();
        }
        C0M4 c0m4 = this.A0B;
        C145246qI c145246qI = (C145246qI) ((C145216qE) c0m4.get()).A00.get();
        A1U(c145246qI.A03.A0A);
        A1U(c145246qI.A0D);
        ((C145246qI) ((C145216qE) c0m4.get()).A00.get()).A06();
        C0DX.A08(-277998005, iA02);
    }
}
