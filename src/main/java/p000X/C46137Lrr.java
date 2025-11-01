package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Lrr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46137Lrr extends C1H4 {
    public FbUserSession A00;
    public AbstractC120575mF A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(69398);
        FbUserSession fbUserSession = this.A00;
        Context contextA00 = AbstractC480329m.A00(c479229a);
        AbstractC120575mF abstractC120575mF = this.A01;
        QuickPromotionDefinition quickPromotionDefinitionA00 = N63.A00(contextA00, fbUserSession, abstractC120575mF);
        if (quickPromotionDefinitionA00 == null) {
            return null;
        }
        InterstitialTrigger interstitialTriggerA00 = AbstractC47223MeW.A00(AbstractC480329m.A00(c479229a), abstractC120575mF);
        NM5 nm5A1H = AbstractC44812L6r.A0X().A1H(AbstractC480329m.A00(c479229a), fbUserSession, interstitialTriggerA00, quickPromotionDefinitionA00.A05(), quickPromotionDefinitionA00, abstractC120575mF.AuD());
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(AbstractC480329m.A00(c479229a), 66203);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29x = new C29X(null, new C61672qw(num, 1.0f, 1));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(16.0d);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29x, C0RG.A06, 0, jDoubleToRawLongBits), C0RG.A1O, 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(new Ls1(fbUserSession, c29y.A00(new C29X(null, new C61672qw(num, 1.0f, 1))), null, AbstractC47224MeX.A00(new K09(this, 115), interstitialTriggerA00 != null ? interstitialTriggerA00.A01 : null, quickPromotionDefinitionA00, nm5A1H), null, null, migColorScheme, false, true));
        return C2H5.A0W(c41681s6, c2h4A00, c29xA00);
    }
}
