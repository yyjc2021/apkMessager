package p000X;

import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.LZt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45209LZt extends JB8 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public C46408Lzd A03;

    @Override // p000X.JB8
    public int A00() {
        return this.A00;
    }

    @Override // p000X.JB8
    public int A01() {
        return C01932._name_removed__res_0x7f1e0760;
    }

    @Override // p000X.JB8
    public void A02(C44C c44c, int i) {
        ViewStub viewStub = (ViewStub) c44c.A0I.findViewById(R.id._name_removed__res_0x7f0b1261);
        if (viewStub != null) {
            C43961wV c43961wV = new C43961wV();
            c43961wV.A01 = viewStub;
            C135316Wb c135316Wb = (C135316Wb) AbstractC272018e.A05(131118);
            c135316Wb.A08 = true;
            c135316Wb.A02 = this.A02;
            c135316Wb.A07 = c43961wV;
            FbUserSession fbUserSession = this.A01;
            C46408Lzd c46408Lzd = this.A03;
            C47847MpI c47847MpI = new C47847MpI(c135316Wb);
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(c46408Lzd, 1);
            C43961wV c43961wV2 = c135316Wb.A07;
            if (c43961wV2 == null) {
                throw AnonymousClass001.A0P(AbstractC93724aA.A00(1580));
            }
            c43961wV2.A02();
            c135316Wb.A06 = c47847MpI;
            C273418w.A0G(c135316Wb.A0B);
            C43961wV c43961wV3 = c135316Wb.A07;
            C24750yX.A0F(c43961wV3);
            QuickPromotionDefinition quickPromotionDefinitionA00 = N63.A00(AbstractC93734aB.A0B(c43961wV3.A02()), fbUserSession, c46408Lzd);
            C24750yX.A0F(quickPromotionDefinitionA00);
            C43961wV c43961wV4 = c135316Wb.A07;
            C24750yX.A0F(c43961wV4);
            InterstitialTrigger interstitialTriggerA00 = AbstractC47223MeW.A00(AbstractC93734aB.A0B(c43961wV4.A02()), c46408Lzd);
            C24750yX.A0F(interstitialTriggerA00);
            InterstitialTriggerContext interstitialTriggerContext = interstitialTriggerA00 != null ? interstitialTriggerA00.A01 : null;
            if ((quickPromotionDefinitionA00 == null || quickPromotionDefinitionA00.equals(c135316Wb.A04)) && (interstitialTriggerContext == null || interstitialTriggerContext.equals(c135316Wb.A00))) {
                return;
            }
            c135316Wb.A02(new ViewOnClickListenerC42241Jzy(5, C273418w.A0D(c135316Wb.A0A), c135316Wb, fbUserSession, c47847MpI), fbUserSession, interstitialTriggerA00, quickPromotionDefinitionA00, "12057");
            NM5 nm5 = c135316Wb.A05;
            C24750yX.A0F(nm5);
            AbstractC47222MeV.A00(null, nm5);
            c135316Wb.A01();
        }
    }

    @Override // p000X.JB8
    public boolean A03() {
        return true;
    }

    @Override // p000X.JB8
    public boolean A04(JB8 jb8) {
        return (jb8 instanceof C45209LZt) && this.A00 == ((C45209LZt) jb8).A00;
    }

    @Override // p000X.JB8
    public boolean A05(JB8 jb8) {
        return (jb8 instanceof C45209LZt) && this.A00 == ((C45209LZt) jb8).A00;
    }
}
