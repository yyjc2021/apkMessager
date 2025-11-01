package p000X;

import android.util.SparseArray;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class HYK extends C1H4 {
    public final SparseArray A00;
    public final HYD A01;
    public final InterfaceC44480KxM A02;
    public final InterfaceC44157Ks1 A03;
    public final boolean A04;
    public final C29X A05;
    public final Map A06;

    public HYK(SparseArray sparseArray, C29X c29x, HYD hyd, InterfaceC44480KxM interfaceC44480KxM, InterfaceC44157Ks1 interfaceC44157Ks1, Map map) {
        boolean zA1Z = AbstractC22357AkI.A1Z(hyd);
        this.A02 = interfaceC44480KxM;
        this.A01 = hyd;
        this.A06 = map;
        this.A00 = sparseArray;
        this.A04 = zA1Z;
        this.A03 = interfaceC44157Ks1;
        this.A05 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List listEmptyList;
        C36652Hb1 c36652Hb1;
        InterfaceC89304El c42642KFl;
        List listEmptyList2;
        C118825ig c118825ig = (C118825ig) C2J4.A00(c479229a, HUP.A00(c479229a, this, 13), AbstractC22352AkD.A1b(c479229a));
        Object objA00 = C2J4.A00(c479229a, C36639Hao.A00, new Object[0]);
        C36638Han c36638Han = (C36638Han) objA00;
        C40706JOz c40706JOz = (C40706JOz) C2J4.A00(c479229a, C36640Hap.A00, new Object[0]);
        C46818MRi c46818MRi = (C46818MRi) C2J4.A00(c479229a, new C50368OOe(c118825ig, 25), new Object[0]);
        boolean zA0A = HYL.A0A(c118825ig);
        AbstractC36593Ha4 abstractC36593Ha4 = (AbstractC36593Ha4) C2J4.A00(c479229a, new C36642Har(6, c40706JOz, c118825ig, c36638Han, zA0A), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C36643Has.A00);
        AtomicReference atomicReference = (AtomicReference) C2J4.A00(c479229a, new HU8(22, c118825ig, c2jgA00, this), new Object[0]);
        C36626Hab c36626Hab = new C36626Hab(new C36612HaN(c2jgA00, c36638Han), c118825ig);
        Map mapA0E = this.A06;
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        HashMap mapA02 = HYD.A02(this.A01.A01.A02, mapA0E);
        C36667HbG c36667HbG = c40706JOz.A00;
        if (zA0A) {
            C41973Jsq c41973Jsq = c36667HbG != null ? (C41973Jsq) c36667HbG.A02 : null;
            HYN hynA07 = ((C36611HaM) atomicReference.get()).A00.A07(mapA02);
            HTZ htz = ((C36611HaM) atomicReference.get()).A02;
            C24750yX.A0B(htz);
            synchronized (objA00) {
                List list = c36638Han.A00;
                listEmptyList2 = list.isEmpty() ? Collections.emptyList() : AnonymousClass001.A0v(list);
            }
            C24750yX.A0C(listEmptyList2);
            c36652Hb1 = AbstractC41190Jde.A00(c36626Hab, c118825ig, hynA07, htz, c41973Jsq, listEmptyList2);
            InterfaceC89304El interfaceC89304El = c36652Hb1.A00;
            if (interfaceC89304El == null) {
                C24750yX.A0K(interfaceC89304El, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
            } else {
                HTZ htz2 = (HTZ) interfaceC89304El;
                Object obj = c36652Hb1.A01;
                if (obj == null) {
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.instagram.common.bloks.signals.EvaluationContext");
                } else {
                    c42642KFl = new C42642KFl(htz2, (C41973Jsq) obj);
                }
            }
            throw C0RU.createAndThrow();
        }
        C36648Hax c36648Hax = c36667HbG != null ? (C36648Hax) c36667HbG.A02 : null;
        C36651Hb0 c36651Hb0A00 = AbstractC36610HaL.A00(c118825ig, (C36611HaM) atomicReference.get(), c36648Hax != null ? c36648Hax.A01 : null, mapA02);
        C36652Hb1 c36652Hb12 = c36648Hax != null ? c36648Hax.A00 : null;
        synchronized (objA00) {
            List list2 = c36638Han.A00;
            listEmptyList = list2.isEmpty() ? Collections.emptyList() : AnonymousClass001.A0v(list2);
        }
        C24750yX.A0C(listEmptyList);
        C36704Hbr c36704Hbr = C36704Hbr.A00;
        C24750yX.A0D(c36704Hbr);
        C36652Hb1 c36652Hb1A00 = AbstractC36649Hay.A00(c36626Hab, c36652Hb12, c36651Hb0A00, c36704Hbr, listEmptyList);
        C36648Hax c36648Hax2 = new C36648Hax(c36652Hb1A00, c36651Hb0A00);
        c36652Hb1 = new C36652Hb1(c36648Hax2.A00.A00, c36648Hax2, c36652Hb1A00.A02);
        c42642KFl = c36652Hb1.A00;
        Object obj2 = c36652Hb1.A01;
        if (abstractC36593Ha4 == null) {
            C24750yX.A0K(abstractC36593Ha4, "null cannot be cast to non-null type com.instagram.common.bloks.components.RenderResultCommitHandler<kotlin.Any>");
            throw C0RU.createAndThrow();
        }
        List list3 = c36652Hb1.A02;
        return new C36645Hau(this.A05, c42642KFl, c118825ig, c46818MRi, abstractC36593Ha4, obj2, list3 != null ? list3 : null);
    }
}
