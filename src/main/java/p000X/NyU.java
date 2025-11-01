package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class NyU implements InterfaceC55701Rn2 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadViewOnDemandBannerImplementation A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ LC1 A03;
    public final /* synthetic */ NyP A04;

    public NyU(FbUserSession fbUserSession, ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation, ThreadSummary threadSummary, LC1 lc1, NyP nyP) {
        this.A01 = threadViewOnDemandBannerImplementation;
        this.A00 = fbUserSession;
        this.A03 = lc1;
        this.A02 = threadSummary;
        this.A04 = nyP;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0163  */
    @Override // p000X.InterfaceC55701Rn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BuM(QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        boolean z;
        C27294Cs9 c27294Cs9;
        C27294Cs9 c27294Cs92;
        QuickPromotionDefinition.Action action;
        QuickPromotionDefinition.Action action2;
        InterstitialTrigger interstitialTrigger;
        long jA0w;
        HashMap mapA0w;
        String str;
        String str2;
        ThreadKey threadKey;
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A01;
        if (!threadViewOnDemandBannerImplementation.A01 || quickPromotionDefinition == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        LC1 lc1 = this.A03;
        ThreadSummary threadSummary = this.A02;
        Long lValueOf = null;
        HTL htl = (HTL) C273418w.A0D(threadViewOnDemandBannerImplementation.A06);
        Context context = threadViewOnDemandBannerImplementation.A02;
        QuickPromotionDefinition.Creative creativeA05 = quickPromotionDefinition.A05();
        InterstitialTrigger interstitialTrigger2 = ThreadViewOnDemandBannerImplementation.A0B;
        if (interstitialTrigger2 != null) {
            NM5 nm5A1H = htl.A1H(context, fbUserSession, interstitialTrigger2, creativeA05, quickPromotionDefinition, "10206");
            if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
                z = false;
                c27294Cs9 = null;
                c27294Cs92 = null;
                C2N6.A07(lc1, "updateHandler");
                String str3 = quickPromotionDefinition.title;
                String str4 = quickPromotionDefinition.content;
                QuickPromotionDefinition.ImageParameters imageParameters = quickPromotionDefinition.imageParams;
                String str5 = imageParameters == null ? imageParameters.uri : null;
                C49619Nra c49619Nra = new C49619Nra(1, threadViewOnDemandBannerImplementation, lc1, nm5A1H);
                Boolean boolValueOf = Boolean.valueOf(z);
                action = quickPromotionDefinition.primaryAction;
                if (action != null && (str2 = action.title) != null && str2.length() != 0) {
                    c27294Cs9 = new C27294Cs9(new ViewOnClickListenerC48817NbU(10, lc1, nm5A1H, threadViewOnDemandBannerImplementation), !z ? MFO.PRIMARY : MFO.SECONDARY, str2);
                }
                action2 = quickPromotionDefinition.secondaryAction;
                if (action2 != null && (str = action2.title) != null && str.length() != 0) {
                    c27294Cs92 = new C27294Cs9(new ViewOnClickListenerC48817NbU(11, lc1, nm5A1H, threadViewOnDemandBannerImplementation), MFO.SECONDARY, str);
                }
                if (threadSummary == null) {
                    ThreadViewOnDemandBannerImplementation.A0F = quickPromotionDefinition;
                    interstitialTrigger = ThreadViewOnDemandBannerImplementation.A0B;
                    if (interstitialTrigger != null) {
                        ThreadViewOnDemandBannerImplementation.A0C = interstitialTrigger.A01;
                        lc1.A01(new C6Y8(c49619Nra, lc1, c27294Cs9, c27294Cs92, null, boolValueOf, str4, str5, str3));
                        if (threadSummary == null) {
                            String str6 = this.A04.A00;
                            if (str6 != null) {
                                jA0w = Long.parseLong(str6);
                            }
                            String str7 = quickPromotionDefinition._promotionId;
                            Long lA0c = str7 != null ? C18O.A0c(str7) : null;
                            if (lValueOf != null || lA0c == null) {
                                return;
                            }
                            ((C48254My6) AbstractC272018e.A05(131659)).A00(threadViewOnDemandBannerImplementation.A03, lValueOf.longValue(), lA0c.longValue(), 0L);
                            return;
                        }
                        jA0w = threadSummary.A0i.A0w();
                        lValueOf = Long.valueOf(jA0w);
                        String str72 = quickPromotionDefinition._promotionId;
                        if (str72 != null) {
                        }
                        if (lValueOf != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                } else if (ThreadViewOnDemandBannerImplementation.A0B != null) {
                    if (quickPromotionDefinition.equals(ThreadViewOnDemandBannerImplementation.A0F)) {
                        InterstitialTrigger interstitialTrigger3 = ThreadViewOnDemandBannerImplementation.A0B;
                        if (interstitialTrigger3 != null) {
                            if (!C24750yX.areEqual(interstitialTrigger3.A01, ThreadViewOnDemandBannerImplementation.A0C)) {
                            }
                            ThreadViewOnDemandBannerImplementation.A0F = quickPromotionDefinition;
                            interstitialTrigger = ThreadViewOnDemandBannerImplementation.A0B;
                            if (interstitialTrigger != null) {
                            }
                        }
                    } else {
                        C24750yX.A0F(nm5A1H);
                        String strA00 = ThreadViewOnDemandBannerImplementation.A00(threadSummary);
                        ThreadKey threadKey2 = threadSummary.A0g;
                        String strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : null;
                        String strA0g2 = C18O.A0g(threadSummary.A0i);
                        if (strA00 == null || strA0g == null || strA0g2 == null) {
                            mapA0w = null;
                        } else {
                            mapA0w = AnonymousClass001.A0w();
                            mapA0w.put("group_id", strA00);
                            mapA0w.put("community_id", strA0g);
                            mapA0w.put("thread_id", strA0g2);
                        }
                        NM5.A02(nm5A1H, null, mapA0w);
                        ThreadViewOnDemandBannerImplementation.A0F = quickPromotionDefinition;
                        interstitialTrigger = ThreadViewOnDemandBannerImplementation.A0B;
                        if (interstitialTrigger != null) {
                        }
                    }
                }
            } else {
                z = true;
                if (threadKey.A17()) {
                    if (!C18N.A1X(C22937Au9.A01((C22937Au9) C272118f.A01(82551)), 36314786019222343L)) {
                    }
                    c27294Cs9 = null;
                    c27294Cs92 = null;
                    C2N6.A07(lc1, "updateHandler");
                    String str32 = quickPromotionDefinition.title;
                    String str42 = quickPromotionDefinition.content;
                    QuickPromotionDefinition.ImageParameters imageParameters2 = quickPromotionDefinition.imageParams;
                    if (imageParameters2 == null) {
                    }
                    C49619Nra c49619Nra2 = new C49619Nra(1, threadViewOnDemandBannerImplementation, lc1, nm5A1H);
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    action = quickPromotionDefinition.primaryAction;
                    if (action != null) {
                        c27294Cs9 = new C27294Cs9(new ViewOnClickListenerC48817NbU(10, lc1, nm5A1H, threadViewOnDemandBannerImplementation), !z ? MFO.PRIMARY : MFO.SECONDARY, str2);
                    }
                    action2 = quickPromotionDefinition.secondaryAction;
                    if (action2 != null) {
                        c27294Cs92 = new C27294Cs9(new ViewOnClickListenerC48817NbU(11, lc1, nm5A1H, threadViewOnDemandBannerImplementation), MFO.SECONDARY, str);
                    }
                    if (threadSummary == null) {
                    }
                }
            }
        }
        C24750yX.A0O("interstitialTrigger");
        throw C0RU.createAndThrow();
    }
}
