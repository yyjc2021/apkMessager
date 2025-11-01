package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quickpromotion.filterextensions.impl.PostLoadInitializer;
import com.facebook.quickpromotion.filterextensions.impl.PostLoadInitializer$performPostloadInitialization$1$1;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2pe */
/* loaded from: classes2.dex */
public final class C61002pe {
    public long A00;
    public InterstitialTrigger A01;
    public ImmutableList A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final AbstractC120575mF A0I;
    public final Context A0J;

    public C61002pe(Context context, FbUserSession fbUserSession, AbstractC120575mF abstractC120575mF) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A0J = context;
        this.A0I = abstractC120575mF;
        this.A08 = C273318u.A00(131264);
        this.A05 = C273318u.A00(131655);
        this.A0A = C273318u.A00(131108);
        this.A0G = C273518x.A00(65663);
        this.A0E = C273518x.A00(131680);
        this.A06 = C273518x.A00(131160);
        this.A07 = C273518x.A00(131263);
        this.A0B = C273518x.A00(65727);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A02 = immutableListM410of;
        this.A0F = C273318u.A00(115634);
        this.A09 = C273318u.A00(131107);
        this.A0C = C273318u.A00(131106);
        this.A0H = C273518x.A00(131109);
        this.A0D = C273318u.A00(131681);
    }

    public static final QuickPromotionDefinition A00(C61002pe c61002pe) {
        C119195jf c119195jfA02;
        InterstitialTrigger interstitialTrigger = c61002pe.A01;
        if (interstitialTrigger == null || (c119195jfA02 = ((C119125jD) C273418w.A0D(c61002pe.A0C)).A00.A02((C121275nV) C273418w.A0D(c61002pe.A0H), interstitialTrigger)) == null) {
            return null;
        }
        N1k n1kA00 = ((C118995iy) C273418w.A0D(c61002pe.A05)).A00(c61002pe.A04);
        if (n1kA00 != null) {
            n1kA00.A01(AbstractC44809L6o.A00(82), null, C18O.A0x("trigger_id", C23Z.A0A(interstitialTrigger.A00)), C18N.A13(C18O.A0c(c119195jfA02.A00._promotionId)), Long.parseLong(c61002pe.A0I.AuD()));
        }
        C0M4 c0m4 = c61002pe.A0G.A00;
        if (!C18N.A1W(C18N.A0R(c0m4), AbstractC121185nL.A00) && interstitialTrigger.A00 != 116 && !c119195jfA02.A00() && !c119195jfA02.A00.A01.contains(QuickPromotionDefinition.Attribute.A03)) {
            C18P.A13(c61002pe.A06.A00, C18P.A0U(c0m4), C18O.A0K(AbstractC121185nL.A05, Uri.encode(c61002pe.A0I.AuD())));
        }
        return c119195jfA02.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C121605o2 A01(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, C61002pe c61002pe, String str) {
        C121605o2 c121605o2;
        MarkerEditor markerEditorWithMarker;
        C69723Hb c69723Hb;
        C121415nj c121415njA02 = A02(fbUserSession, interstitialTrigger, c61002pe, str);
        C119145jF c119145jF = ((C119125jD) c61002pe.A0C.A00.get()).A00;
        C118915ip c118915ip = c119145jF.A01;
        String str2 = c121415njA02.A0K;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) str2);
        C24750yX.A0C(immutableListM411of);
        C118915ip.A01(c118915ip, immutableListM411of, c118915ip.A00);
        int i = c118915ip.A00;
        QuickPerformanceLogger quickPerformanceLogger = c118915ip.A02;
        MarkerEditor markerEditorWithMarker2 = quickPerformanceLogger.withMarker(716778457, i);
        if (markerEditorWithMarker2 != null) {
            C118925iq c118925iq = c118915ip.A03;
            markerEditorWithMarker2.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0Z("check_cache_for_surface_nux_id_", str2), false, false));
            markerEditorWithMarker2.point(C118925iq.A00(c118925iq, "choose_best_promotion_partial_sync", true, false));
            markerEditorWithMarker2.annotate("nux_id", str2);
            markerEditorWithMarker2.markerEditingCompleted();
            ImmutableList immutableList = c119145jF.A00;
            Integer numA00 = c121415njA02.A0G.A00(c121415njA02.A0I);
            long j = c121415njA02.A03;
            if (j <= 0 || numA00 == null) {
                C119195jf c119195jf = C119145jF.A00(c119145jF, c121415njA02, immutableList).A00;
                if (numA00 != null) {
                    synchronized (c119145jF) {
                        if (c119195jf == null) {
                            c119145jF.A02.remove(numA00);
                        } else {
                            c119145jF.A02.put(numA00, new C69723Hb(c119195jf, c121415njA02.A00));
                        }
                    }
                }
                c121605o2 = new C121605o2(c119195jf, false);
                markerEditorWithMarker = quickPerformanceLogger.withMarker(716778457, c118915ip.A00);
                if (markerEditorWithMarker != null) {
                    markerEditorWithMarker.point(C118925iq.A00(c118925iq, "choose_best_promotion_partial_sync", false, true));
                    markerEditorWithMarker.markerEditingCompleted();
                    C118915ip.A00(c118915ip, c118915ip.A00);
                    return c121605o2;
                }
            } else {
                synchronized (c119145jF) {
                    c69723Hb = (C69723Hb) c119145jF.A02.get(numA00);
                }
                if (c69723Hb != null && c121415njA02.A00 - c69723Hb.A00 < j) {
                    c121605o2 = new C121605o2(c69723Hb.A01, true);
                }
                markerEditorWithMarker = quickPerformanceLogger.withMarker(716778457, c118915ip.A00);
                if (markerEditorWithMarker != null) {
                }
            }
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static final C121415nj A02(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, C61002pe c61002pe, String str) {
        C121175nK c121175nK = (C121175nK) c61002pe.A09.A00.get();
        AbstractC120575mF abstractC120575mF = c61002pe.A0I;
        return c121175nK.A00(fbUserSession, interstitialTrigger, abstractC120575mF, str, c61002pe.A00, abstractC120575mF.A00(), ((FbSharedPreferences) c61002pe.A0G.A00.get()).Ac7(AbstractC121185nL.A00, false));
    }

    public static final void A03(FbUserSession fbUserSession, C61002pe c61002pe, String str, List list) {
        Object c0ak;
        C119245jk c119245jk;
        N1k n1kA00 = ((C118995iy) c61002pe.A05.A00.get()).A00(fbUserSession);
        C0M4 c0m4 = c61002pe.A0C.A00;
        if (!((C119125jD) c0m4.get()).A00.A00.isEmpty() && n1kA00 != null) {
            long j = Long.parseLong(c61002pe.A0I.AuD());
            ImmutableList immutableList = ((C119125jD) c0m4.get()).A00.A00;
            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(C18O.A0c(((C119195jf) it.next()).A00._promotionId));
            }
            n1kA00.A01("CACHE_EVICT", str, null, AbstractC12100Xa.A0x(arrayListA1S), j);
        }
        if (list == null || list.isEmpty()) {
            ((C119125jD) c0m4.get()).A00.A03(C17700kr.A00);
            c61002pe.A02 = ImmutableList.m410of();
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) it2.next();
            hashSet.addAll(quickPromotionDefinition.triggers);
            arrayList.add(new C119195jf(quickPromotionDefinition));
            c61002pe.A0F.A00.get();
        }
        C0M4 c0m42 = c61002pe.A0F.A00;
        c0m42.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314859021083557L)) {
            c61002pe.A0D.A00.get();
            C119215jh c119215jh = new C119215jh(fbUserSession);
            C119225ji c119225ji = new Object(c119215jh) { // from class: X.5ji
                public final C273418w A00 = C273518x.A00(65727);
                public final C119215jh A01;

                public C119225ji(C119215jh c119215jh2) {
                    this.A01 = c119215jh2;
                }

                public static final void A00(C119225ji c119225ji2, C119195jf c119195jf, C119245jk c119245jk2) {
                    for (C119255jl c119255jl : (List) c119245jk2.A02.getValue()) {
                        try {
                            c119225ji2.A01.A00(c119255jl);
                        } catch (Throwable th) {
                            C273418w.A06(c119225ji2.A00).softReport("CriticalPostLoadInitializer", AbstractC10760Rg.A0Z("Error initializing ", c119255jl.A00.type.name()), th);
                        }
                    }
                    Iterator it3 = ((List) c119245jk2.A01.getValue()).iterator();
                    while (it3.hasNext()) {
                        A00(c119225ji2, c119195jf, (C119245jk) it3.next());
                    }
                }
            };
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C119195jf c119195jf = (C119195jf) it3.next();
                C119235jj c119235jj = (C119235jj) c119195jf.A02.getValue();
                if (c119235jj != null && (c119245jk = (C119245jk) c119235jj.A01.getValue()) != null) {
                    C119225ji.A00(c119225ji, c119195jf, c119245jk);
                }
            }
            C272118f.A01(68430);
            PostLoadInitializer postLoadInitializer = new PostLoadInitializer(c119215jh2);
            c0m42.get();
            try {
                AbstractC102924rJ.A00(C0AR.A00, new PostLoadInitializer$performPostloadInitialization$1$1(null, AbstractC42681u7.A02(null, null, new C186498q8(arrayList, postLoadInitializer, null, 7), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3), ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36596333997853853L)));
                c0ak = C0Es.A00;
            } catch (Throwable th) {
                c0ak = new C0AK(th);
            }
            Throwable thA00 = C0AW.A00(c0ak);
            if (thA00 != null) {
                ((C0NH) postLoadInitializer.A00.A00.get()).softReport("PostLoadInitializer", "Error in performPostloadInitialization", thA00);
            }
        }
        ((C119125jD) c0m4.get()).A00.A03(arrayList);
        c61002pe.A02 = ImmutableList.copyOf((Collection) hashSet);
        if (n1kA00 != null) {
            long j2 = Long.parseLong(c61002pe.A0I.AuD());
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                arrayListA1S2.add(C18O.A0c(((QuickPromotionDefinition) it4.next())._promotionId));
            }
            n1kA00.A01("CACHE_WRITE", str, null, AbstractC12100Xa.A0x(arrayListA1S2), j2);
        }
    }

    public final EnumC1288965i A04(InterstitialTrigger interstitialTrigger) {
        FbUserSession fbUserSession = this.A04;
        this.A01 = interstitialTrigger;
        C119195jf c119195jf = A01(fbUserSession, interstitialTrigger, this, null).A00;
        if (c119195jf != null) {
            QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
            this.A03 = !r2.A01;
            if (quickPromotionDefinition._promotionId != null) {
                return EnumC1288965i.A02;
            }
        }
        return EnumC1288965i.A03;
    }

    public final C119195jf A05(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, String str) {
        boolean z;
        C74803bt c74803bt = null;
        Object objA0D = null;
        long jNow = ((InterfaceC17960lN) this.A06.A00.get()).now();
        C121165nJ c121165nJ = (C121165nJ) this.A08.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314854727033753L)) {
            objA0D = C273418w.A0D(c121165nJ.A00);
            z = true;
            C24750yX.A0G(objA0D, 1);
            c74803bt = C74803bt.A00;
        } else {
            z = false;
        }
        if (z) {
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) this.A0I.AuD());
            C24750yX.A0C(immutableListM411of);
            Iterator<E> it = immutableListM411of.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                C24750yX.A0F(str2);
                C24750yX.A0G(str2, 2);
                String strA0b = AbstractC10760Rg.A0b("entry", "internal_sdk_chooseBestEligibleSdkPromotion", '_');
                C0Ma c0Ma = (C0Ma) c74803bt.invoke(objA0D);
                if (C0JZ.A00(c0Ma)) {
                    c0Ma.A0C("event", strA0b);
                    c0Ma.A0B("surface_id", C18O.A0c(str2));
                    c0Ma.A00.A5g("event_time", Double.valueOf(jNow));
                    c0Ma.Beo();
                }
            }
        }
        C121605o2 c121605o2A01 = A01(fbUserSession, interstitialTrigger, this, str);
        if (z) {
            String strAuD = this.A0I.AuD();
            C24750yX.A0G(strAuD, 0);
            String strA0b2 = AbstractC10760Rg.A0b("exit", "internal_sdk_chooseBestEligibleSdkPromotion", '_');
            C0Ma c0Ma2 = (C0Ma) c74803bt.invoke(objA0D);
            if (C0JZ.A00(c0Ma2)) {
                c0Ma2.A0C("event", strA0b2);
                c0Ma2.A0B("surface_id", C18O.A0c(strAuD));
                c0Ma2.A00.A5g("event_time", Double.valueOf(jNow));
                c0Ma2.Beo();
            }
        }
        return c121605o2A01.A00;
    }

    public final List A06() {
        ImmutableList immutableList = ((C119125jD) C273418w.A0D(this.A0C)).A00.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C119195jf) it.next()).A00);
        }
        return arrayListA1R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A07(InterfaceC61012pg interfaceC61012pg, String str) {
        HT4 ht4;
        QuickPromotionDefinition quickPromotionDefinitionA03;
        if (interfaceC61012pg == 0 || (ht4 = (HT4) ((HT4) interfaceC61012pg).A0L(994220080, C58462jc.class, 783863446)) == null) {
            A03(this.A04, this, null, null);
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = ht4.A0c(96356950, C119115jC.class, 627135294).iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C119115jC c119115jC = (C119115jC) it.next();
            try {
                quickPromotionDefinitionA03 = QuickPromotionDefinition.Companion.A03(c119115jC);
            } catch (NullPointerException e) {
                C58462jc c58462jcB28 = c119115jC.B28();
                if (c58462jcB28 != null) {
                    C273418w.A06(this.A0B).softReport("QuickPromotionGraphQLInvalid", AbstractC10760Rg.A0Z("Error creating QuickPromotionDefinition for QP data ", c58462jcB28.A0t(1962741303)), e);
                }
            }
            if (quickPromotionDefinitionA03 == null) {
                throw AnonymousClass001.A0O();
            }
            builder.add((Object) quickPromotionDefinitionA03);
        }
        A03(this.A04, this, str, builder.build());
    }
}
