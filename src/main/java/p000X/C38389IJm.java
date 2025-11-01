package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.BitSet;

/* renamed from: X.IJm */
/* loaded from: classes8.dex */
public final class C38389IJm extends AbstractC88894Cm {
    public C41681s6 A00;
    public C38678IUt A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C38678IUt A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(InterstitialTrigger interstitialTrigger) {
        this.A01.A02 = interstitialTrigger;
        this.A02.set(1);
    }

    public void A2R(QuickPromotionDefinition quickPromotionDefinition) {
        this.A01.A03 = quickPromotionDefinition;
        this.A02.set(4);
    }

    public void A2S(Runnable runnable) {
        this.A01.A05 = runnable;
        this.A02.set(3);
    }

    public void A2T(String str) {
        this.A01.A06 = str;
        this.A02.set(2);
    }
}
