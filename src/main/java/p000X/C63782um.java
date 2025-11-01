package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.quickpromotion.plugins.threadlist.threadlistbanner.ThreadListBannerImplementation;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.2um */
/* loaded from: classes2.dex */
public final class C63782um implements C4LW {

    /* renamed from: $t */
    public final int f248$t;
    public final Object A00;

    @NeverInline
    public C63782um(Object obj, int i) {
        this.f248$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        Object c0ak;
        switch (this.f248$t) {
            case 0:
                C18960nH.A0H("DirectShareShortcutManager", "Failure while updating dynamic shortcuts", th);
                break;
            case 1:
                C477828k c477828k = (C477828k) this.A00;
                c477828k.A03 = false;
                Iterator it = c477828k.A07.iterator();
                while (it.hasNext()) {
                    ((InterfaceC76173ec) it.next()).C4R();
                }
                break;
            case 2:
                C477828k c477828k2 = (C477828k) this.A00;
                c477828k2.A01 = false;
                Iterator it2 = c477828k2.A09.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC76173ec) it2.next()).C4R();
                }
                break;
            case 3:
                Iterator it3 = ((C21D) this.A00).A0C.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC88664Bi) it3.next()).C4R();
                }
                break;
            case 4:
                ThreadListBannerImplementation threadListBannerImplementation = (ThreadListBannerImplementation) this.A00;
                C41M c41m = threadListBannerImplementation.A00;
                if (c41m != null && (str = c41m.A02._promotionId) != null) {
                    C273418w c273418w = threadListBannerImplementation.A08;
                    ((C3MM) C273418w.A0D(c273418w)).A03(str, C0RG.A01);
                    ((C3MM) C273418w.A0D(c273418w)).A02(str);
                }
                if (threadListBannerImplementation.A00 != null) {
                    threadListBannerImplementation.A00 = null;
                    threadListBannerImplementation.A0A.Br8("quick_promotion");
                    break;
                }
                break;
            default:
                try {
                    c0ak = Boolean.valueOf(((ECD) this.A00).AH8(th));
                } catch (Throwable th2) {
                    c0ak = new C0AK(th2);
                }
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 != null) {
                    AbstractC47458MiS.A00(C0AR.A00, thA00);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        TreeJNI treeJNIA0O;
        HT4 ht42;
        TreeJNI treeJNIA0O2;
        String str;
        Object c0ak;
        switch (this.f248$t) {
            case 0:
                if (!AnonymousClass001.A1U(obj)) {
                    C18960nH.A0F("DirectShareShortcutManager", "Rate-limited while updating dynamic shortcuts");
                    break;
                }
                break;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C477828k c477828k = (C477828k) this.A00;
                c477828k.A03 = false;
                c477828k.A02 = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0O = ht4.A0O(C122075ow.class, -930407975)) == null) ? false : treeJNIA0O.getBooleanValue(-2010864753);
                Iterator it = c477828k.A07.iterator();
                while (it.hasNext()) {
                    ((InterfaceC76173ec) it.next()).onSuccess();
                }
                break;
            case 2:
                C477828k c477828k2 = (C477828k) this.A00;
                c477828k2.A00 = (C186328po) obj;
                c477828k2.A01 = false;
                Iterator it2 = c477828k2.A09.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC76173ec) it2.next()).onSuccess();
                }
                break;
            case 3:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                C21D c21d = (C21D) this.A00;
                c21d.A04 = true;
                c21d.A06 = (abstractC1519679d2 == null || (ht42 = (HT4) abstractC1519679d2.A03) == null || (treeJNIA0O2 = ht42.A0O(C122075ow.class, -930407975)) == null) ? false : treeJNIA0O2.getBooleanValue(-2010864753);
                Iterator it3 = c21d.A0C.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC88664Bi) it3.next()).onSuccess();
                }
                break;
            case 4:
                C41M c41m = (C41M) obj;
                ThreadListBannerImplementation threadListBannerImplementation = (ThreadListBannerImplementation) this.A00;
                C41M c41m2 = threadListBannerImplementation.A00;
                if (c41m2 != null && (str = c41m2.A02._promotionId) != null) {
                    C273418w c273418w = threadListBannerImplementation.A08;
                    ((C3MM) C273418w.A0D(c273418w)).A03(str, C0RG.A01);
                    ((C3MM) C273418w.A0D(c273418w)).A02(str);
                }
                if (c41m == null) {
                    if (threadListBannerImplementation.A00 != null) {
                        threadListBannerImplementation.A00 = null;
                        threadListBannerImplementation.A0A.Br8("quick_promotion");
                        break;
                    }
                } else {
                    C273418w c273418w2 = threadListBannerImplementation.A08;
                    C3MM c3mm = (C3MM) C273418w.A0D(c273418w2);
                    String strAuD = c41m.A01.AuD();
                    QuickPromotionDefinition quickPromotionDefinition = c41m.A02;
                    String str2 = quickPromotionDefinition._promotionId;
                    C18P.A1I(strAuD, str2);
                    long jA00 = C3MM.A00(c3mm, str2);
                    ((UserFlowLogger) C273418w.A0D(c3mm.A00)).flowStart(jA00, "QpRenderUserFlowLogger", false, C3MM.A01);
                    MarkerEditor markerEditorWithFlow = ((UserFlowLogger) C273418w.A0D(c3mm.A00)).withFlow(jA00);
                    markerEditorWithFlow.point("qp_render_begin");
                    markerEditorWithFlow.annotate("surface_id", strAuD);
                    markerEditorWithFlow.annotate(AbstractC93724aA.A00(1505), str2);
                    markerEditorWithFlow.markerEditingCompleted();
                    threadListBannerImplementation.A00 = c41m;
                    if (!threadListBannerImplementation.A0A.CrY("quick_promotion", quickPromotionDefinition._promotionId, false)) {
                        C3MM c3mm2 = (C3MM) C273418w.A0D(c273418w2);
                        String str3 = quickPromotionDefinition._promotionId;
                        C24750yX.A0G(str3, 1);
                        long jA002 = C3MM.A00(c3mm2, str3);
                        if (((UserFlowLogger) C273418w.A0D(c3mm2.A00)).isOngoingFlow(jA002)) {
                            ((UserFlowLogger) C273418w.A0D(c3mm2.A00)).flowMarkPoint(jA002, "qp_render_fail");
                            ((UserFlowLogger) C273418w.A0D(c3mm2.A00)).flowEndFail(jA002, "another_banner_is_showing", null);
                        }
                        threadListBannerImplementation.A00 = null;
                        break;
                    }
                }
                break;
            default:
                try {
                    c0ak = Boolean.valueOf(((C2C4) ((ECD) this.A00)).A0U(obj));
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 != null) {
                    AbstractC47458MiS.A00(C0AR.A00, thA00);
                    break;
                }
                break;
        }
    }
}
