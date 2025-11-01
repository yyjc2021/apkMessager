package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.LithoView;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.OEq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50156OEq implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewMessagesFragmentBannerNotificationController$5";
    public final /* synthetic */ InterstitialTrigger A00;
    public final /* synthetic */ C135206Vq A01;
    public final /* synthetic */ QuickPromotionDefinition A02;
    public final /* synthetic */ Integer A03;

    public RunnableC50156OEq(InterstitialTrigger interstitialTrigger, C135206Vq c135206Vq, QuickPromotionDefinition quickPromotionDefinition, Integer num) {
        this.A01 = c135206Vq;
        this.A00 = interstitialTrigger;
        this.A02 = quickPromotionDefinition;
        this.A03 = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        LithoView lithoView;
        LithoView lithoView2;
        C135206Vq c135206Vq = this.A01;
        if (c135206Vq.A05 || ((C40191pC) c135206Vq.A0A.get()).A07.A03() != null) {
            return;
        }
        InterstitialTrigger interstitialTrigger = this.A00;
        QuickPromotionDefinition quickPromotionDefinition = this.A02;
        Integer num = this.A03;
        ECH.A1I(c135206Vq.A0F);
        C0M4 c0m4 = c135206Vq.A0B;
        if (c0m4.get() == null || (lithoView2 = ((C135316Wb) c0m4.get()).A01) == null) {
            z = false;
        } else {
            z = true;
            if (lithoView2.getVisibility() != 0) {
            }
        }
        C135206Vq.A02(c135206Vq);
        c0m4.get();
        ((C135316Wb) c0m4.get()).A02(ViewOnClickListenerC48815NbS.A00(c135206Vq, 3), c135206Vq.A08, interstitialTrigger, quickPromotionDefinition, "3545");
        ((C135316Wb) c0m4.get()).A01();
        C135316Wb c135316Wb = (C135316Wb) c0m4.get();
        if ((c0m4.get() == null || ((lithoView = ((C135316Wb) c0m4.get()).A01) != null && lithoView.getVisibility() == 0)) && !C0RG.A00.equals(num)) {
            if (C0RG.A01.equals(num) || !z) {
                NM5 nm5 = c135316Wb.A05;
                C24750yX.A0F(nm5);
                AbstractC47222MeV.A00(null, nm5);
            }
        }
    }
}
