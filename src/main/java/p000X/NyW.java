package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.wellbeing.ixt.MessengerIXTActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public final class NyW implements InterfaceC55701Rn2 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterstitialTrigger A01;
    public final /* synthetic */ LCU A02;
    public final /* synthetic */ C48345Mzi A03;
    public final /* synthetic */ EnumC46596MHe A04;
    public final /* synthetic */ String A05;

    public NyW(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, LCU lcu, C48345Mzi c48345Mzi, EnumC46596MHe enumC46596MHe, String str) {
        this.A03 = c48345Mzi;
        this.A02 = lcu;
        this.A00 = fbUserSession;
        this.A04 = enumC46596MHe;
        this.A01 = interstitialTrigger;
        this.A05 = str;
    }

    @Override // p000X.InterfaceC55701Rn2
    public final void BuM(QuickPromotionDefinition quickPromotionDefinition) {
        JT1 jt1A00;
        if (quickPromotionDefinition == null) {
            this.A03.A00();
            return;
        }
        HTL htlA0X = AbstractC44812L6r.A0X();
        LCU lcu = this.A02;
        Context context = lcu.A01;
        NM5 nm5A1H = htlA0X.A1H(context, this.A00, this.A01, quickPromotionDefinition.A05(), quickPromotionDefinition, this.A04.nuxId);
        if (quickPromotionDefinition.A00() == null || (jt1A00 = AbstractC36921HfV.A00(quickPromotionDefinition.A00(), (C104284ub) C273418w.A0D(lcu.A05))) == null) {
            return;
        }
        this.A03.A01 = jt1A00;
        AbstractC44814L6t.A10(C18N.A0E(context, MessengerIXTActivity.class), context);
        NM5.A02(nm5A1H, this.A05, null);
    }
}
