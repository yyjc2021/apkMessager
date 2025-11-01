package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.Map;

/* renamed from: X.EHt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30313EHt {
    public BTS A00;
    public C30316EHw A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final InterfaceC22198AhW A0A;
    public final MontageViewerQuickRepliesOverlay A0B;
    public final C30315EHv A0C;
    public final C43961wV A0D;

    public C30313EHt(FbUserSession fbUserSession, MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay, C43961wV c43961wV) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A0A = new C30314EHu(this);
        this.A0C = new C30315EHv(this);
        this.A07 = C273518x.A00(99697);
        this.A08 = AbstractC22354AkF.A0A();
        this.A06 = C273518x.A00(98439);
        this.A09 = C273518x.A00(67301);
        this.A0D = c43961wV;
        this.A0B = montageViewerQuickRepliesOverlay;
    }

    public static final BTS A00(FbUserSession fbUserSession, String str, String str2) {
        ImmutableList immutableListM410of;
        Map map;
        C30334EIq c30334EIq = (C30334EIq) AbstractC29061Hl.A06(fbUserSession, 99696);
        synchronized (c30334EIq) {
            if (str == null || (map = (Map) c30334EIq.A00.get(str)) == null || (immutableListM410of = (ImmutableList) map.get(str2)) == null) {
                immutableListM410of = ImmutableList.m410of();
                C24750yX.A0C(immutableListM410of);
            }
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Integer num = C0RG.A00;
        C4GG c4ggA0e = C18N.A0e(immutableListM410of);
        while (c4ggA0e.hasNext()) {
            HT4 ht4 = (HT4) ((HT4) c4ggA0e.next()).A0W(EJU.class, -681199062, 127132465, -1583047085);
            if (ht4 != null && ht4.A0t(3556653) != null && ht4.A0t(3355) != null) {
                ht4.A0t(3355);
                ht4.A0t(3556653);
                String strA0t = ht4.A0t(3355);
                if (strA0t == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t2 = ht4.A0t(3556653);
                if (strA0t2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                builderA0x.add((Object) new EJS(strA0t, strA0t2));
            }
        }
        return new BTS(C1C4.A01(builderA0x), num, 28);
    }

    public final void A01() {
        this.A03 = false;
        this.A00 = null;
        this.A02 = null;
        this.A04 = false;
        C43961wV c43961wV = this.A0D;
        c43961wV.A03();
        if (c43961wV.A05()) {
            View viewA01 = c43961wV.A01();
            C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.contextualreplies.MontageViewerContextualRepliesView");
            ((ViewGroup) viewA01).removeAllViews();
        }
        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = this.A0B;
        if (montageViewerQuickRepliesOverlay != null) {
            montageViewerQuickRepliesOverlay.A0D.removeAllViews();
            montageViewerQuickRepliesOverlay.A0E.removeAllViews();
            montageViewerQuickRepliesOverlay.A06 = false;
        }
    }

    public final void A02(FbUserSession fbUserSession, MontageBucket montageBucket, MontageCard montageCard) {
        MontageMetadata montageMetadata;
        ImmutableList immutableList;
        C24750yX.A0G(fbUserSession, 0);
        if (montageBucket == null || montageCard == null || montageBucket.A03() || !EIF.A02(montageCard.A0J) || (montageMetadata = montageCard.A0A) == null || (immutableList = montageBucket.A03) == null || !montageMetadata.A0P) {
            return;
        }
        String strA0x = ECH.A0x(montageBucket);
        String str = montageMetadata.A0I;
        Object objA0W = AbstractC12100Xa.A0W(immutableList);
        C24750yX.A0C(objA0W);
        MontageMetadata montageMetadata2 = ((MontageCard) objA0W).A0A;
        if (montageMetadata2 == null || str == null) {
            return;
        }
        String str2 = montageMetadata2.A0I;
        C30334EIq c30334EIq = (C30334EIq) C1C7.A05(fbUserSession, 99696);
        BTS btsA00 = A00(fbUserSession, strA0x, str);
        synchronized (c30334EIq) {
            if (strA0x != null && str2 != null) {
                Map map = (Map) c30334EIq.A00.get(strA0x);
                if (map != null) {
                    boolean zContainsKey = map.containsKey(str2);
                    if (zContainsKey) {
                    }
                }
                C273418w.A0E(this.A08).execute(new RunnableC30328EIk(fbUserSession, this, strA0x, str2, str));
            }
            if (!((AbstractCollection) btsA00.A00).isEmpty() || !C18N.A1X(AbstractC165617oR.A0Q(this.A06), 72340842839545842L)) {
                BTS btsA002 = A00(fbUserSession, strA0x, str);
                C30316EHw c30316EHw = this.A01;
                if (c30316EHw != null) {
                    c30316EHw.A01(btsA002, str);
                    return;
                }
                return;
            }
            C273418w.A0E(this.A08).execute(new RunnableC30328EIk(fbUserSession, this, strA0x, str2, str));
        }
    }

    public final void A03(boolean z) {
        C43961wV c43961wV = this.A0D;
        if (z) {
            c43961wV.A01().animate().alpha(0.0f).setStartDelay(300L).setListener(new C30359EJr(this, 0)).start();
        } else {
            c43961wV.A03();
        }
    }
}
