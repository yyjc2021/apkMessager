package p000X;

import android.view.View;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcBotCreationProfileBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcProfileEducationalBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* loaded from: classes6.dex */
public final class DRB implements UBW {
    public final /* synthetic */ C25239Bsr A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public DRB(C25239Bsr c25239Bsr, boolean z, boolean z2) {
        this.A01 = z;
        this.A00 = c25239Bsr;
        this.A02 = z2;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        boolean z = this.A01;
        C25239Bsr c25239Bsr = this.A00;
        int[] iArr = C25239Bsr.A0O;
        if (z) {
            AbstractC27651CzM abstractC27651CzM = c25239Bsr.A0A;
            C22456Alw c22456Alw = c25239Bsr.A06;
            String str = c22456Alw != null ? c22456Alw.A0G : null;
            C0C c0c = (C0C) abstractC27651CzM;
            C56332fO c56332fOA01 = D9Z.A01(c0c.A07);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "creation_profile_eligible_cell_click", str));
            }
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            C0X0 c0x0 = c0c.A01;
            C24750yX.A0G(c0x0, 0);
            if (c0x0.A0a("UgcBotCreationProfileBottomSheetFragment") == null) {
                UgcBotCreationProfileBottomSheetFragment ugcBotCreationProfileBottomSheetFragment = new UgcBotCreationProfileBottomSheetFragment();
                ugcBotCreationProfileBottomSheetFragment.A01 = str;
                ugcBotCreationProfileBottomSheetFragment.A1H(c0x0, "UgcBotCreationProfileBottomSheetFragment", true);
                return;
            }
            return;
        }
        C22456Alw c22456Alw2 = c25239Bsr.A06;
        if (c22456Alw2 != null && c22456Alw2.A0M && !this.A02) {
            c25239Bsr.A0E.invoke();
            return;
        }
        AbstractC27651CzM abstractC27651CzM2 = c25239Bsr.A0A;
        if (c22456Alw2 != null) {
            boolean z2 = c22456Alw2.A0M;
            String str2 = c22456Alw2.A0G;
            if (str2 != null) {
                String str3 = c22456Alw2.A0I;
                C0C c0c2 = (C0C) abstractC27651CzM2;
                C56332fO c56332fOA08 = AbstractC27651CzM.A08(c0c2);
                if (C0JZ.A00(c56332fOA08)) {
                    AbstractC22352AkD.A1B(c56332fOA08, "settings_main_screen_profile_clicked");
                    AbstractC22356AkH.A18(c56332fOA08, AbstractC18180ln.A0g(str2));
                }
                if (!z2) {
                    C0C.A05(c0c2, str2);
                    return;
                }
                C272118f.A01(67762);
                if (C18N.A1X(AbstractC93734aB.A0o(c0c2.A03, 0), 72341650292612517L)) {
                    if (str3 != null) {
                        InterfaceC875145m interfaceC875145m = c0c2.A04;
                        C24750yX.A0G(interfaceC875145m, 0);
                        AbstractC22352AkD.A18(new B58(), interfaceC875145m, B58.__redex_internal_original_name);
                        return;
                    }
                    return;
                }
                if (str3 != null) {
                    C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                    C0X0 c0x02 = c0c2.A01;
                    C24750yX.A0G(c0x02, 0);
                    if (c0x02.A0a("UgcBotCreationProfileBottomSheetFragment") == null) {
                        UgcProfileEducationalBottomSheetFragment ugcProfileEducationalBottomSheetFragment = new UgcProfileEducationalBottomSheetFragment();
                        ugcProfileEducationalBottomSheetFragment.A01 = str3;
                        ugcProfileEducationalBottomSheetFragment.A00 = str2;
                        ugcProfileEducationalBottomSheetFragment.A1H(c0x02, "UgcBotCreationProfileBottomSheetFragment", true);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        throw AnonymousClass001.A0O();
    }
}
