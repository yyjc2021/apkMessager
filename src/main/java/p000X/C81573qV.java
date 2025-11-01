package p000X;

import android.content.Context;
import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3qV */
/* loaded from: classes3.dex */
public final class C81573qV extends C1GB {
    public final Function2 A00;
    public final C29X A01;

    public C81573qV(C29X c29x, Function2 function2) {
        this.A01 = c29x;
        this.A00 = function2;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public String getSimpleName() {
        String strA00 = C29Z.A00(getClass());
        C24750yX.A0C(strA00);
        return strA00;
    }

    @Override // p000X.C1GB
    public boolean isEquivalentProps(C1GB c1gb) {
        return this == c1gb || (c1gb != null && C24750yX.A0T(this, c1gb) && (this.mId == c1gb.mId || C2HV.A03(this, c1gb)));
    }

    @Override // p000X.C1GB
    public C1GB makeShallowCopy() {
        C1GB c1gbMakeShallowCopy = super.makeShallowCopy();
        C24750yX.A0C(c1gbMakeShallowCopy);
        return c1gbMakeShallowCopy;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        super.onCreateMountContent(context);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02df  */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C1GB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2G3 resolve(C466623n c466623n, AnonymousClass260 anonymousClass260, int i, int i2) {
        AnonymousClass297 anonymousClass297;
        C1GB c1gb;
        C29G c2g4;
        C24750yX.A0G(c466623n, 0);
        C24750yX.A0G(anonymousClass260, 1);
        C41681s6 c41681s6 = anonymousClass260.A05;
        Set set = C1H9.A00;
        AnonymousClass205 anonymousClass205 = null;
        try {
        } catch (Throwable th) {
            C18P.A0u();
            throw th;
        }
        if (!set.isEmpty()) {
            ?? A0q = 0;
            for (Object obj : set) {
                String[] strArr = ((AnonymousClass493) obj).A00;
                if (AbstractC061004r.A0I("Litho.Resolve.ComponentRendered", strArr) || AbstractC061004r.A0I("*", strArr)) {
                    A0q = C18O.A0q(A0q);
                    A0q.add(obj);
                }
            }
            if (A0q == 0) {
                A0q = C17700kr.A00;
            }
            if (!A0q.isEmpty()) {
                ?? A0q2 = 0;
                for (Object obj2 : A0q) {
                    if (obj2 instanceof C81963r9) {
                        A0q2 = C18O.A0q(A0q2);
                        A0q2.add(obj2);
                    }
                }
                if (A0q2 == 0) {
                    A0q2 = C17700kr.A00;
                }
                C24750yX.A0K(A0q2, C18M.A00(517));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.put("component", getSimpleName());
                linkedHashMapA10.put("name", AnonymousClass001.A0Y(this));
                ArrayList arrayListA1R = AnonymousClass177.A1R(A0q2);
                Iterator it = A0q2.iterator();
                while (it.hasNext()) {
                    C18P.A1N("Litho.Resolve.ComponentRendered", arrayListA1R, it);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jNanoTime = System.nanoTime();
                String strA0Z = AbstractC10760Rg.A0Z("render:", getSimpleName());
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A01(strA0Z);
                }
                if (AbstractC466123i.A00(c41681s6)) {
                    C03G c03g = new C03G();
                    c41681s6.A0I().A00 = C81873r0.A03.A00(new C29121DnU(i2, i, 0, anonymousClass260, c466623n, c03g, this), new C61792r9(anonymousClass260, 2), c466623n.A06);
                    Object obj3 = c03g.element;
                    if (obj3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    anonymousClass297 = (AnonymousClass297) obj3;
                } else {
                    C24750yX.A0G(c41681s6, 1);
                    C81583qW c81583qW = new C81583qW(c41681s6);
                    if (!c81583qW.A05) {
                        throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
                    }
                    c81583qW.A05 = false;
                    try {
                        c81583qW.A02 = c466623n;
                        Function2 function2 = this.A00;
                        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                        C1GB c1gb2 = (C1GB) function2.invoke(c81583qW, new C49502Gb(AbstractC49552Gg.A00(i, i2)));
                        c81583qW.A02 = null;
                        anonymousClass297 = new AnonymousClass297(c81583qW.A03, c1gb2, c81583qW.A04);
                    } catch (Throwable th2) {
                        c81583qW.A02 = null;
                        throw th2;
                    }
                }
                C18P.A0u();
                C91774Qf c91774Qf = new C91774Qf("Litho.Resolve.ComponentRendered", String.valueOf(c466623n.A06), linkedHashMapA10, jCurrentTimeMillis, System.nanoTime() - jNanoTime);
                int i3 = 0;
                for (Object obj4 : A0q2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    ((C81963r9) obj4).A03(c91774Qf, arrayListA1R.get(i3));
                    i3 = i4;
                }
                Iterator it2 = A0q.iterator();
                while (it2.hasNext()) {
                    ((AnonymousClass493) it2.next()).A01(c91774Qf);
                }
                c1gb = (C1GB) anonymousClass297.A01;
                if (c1gb == null) {
                    c2g4 = C472525w.A02(c1gb, c41681s6, c466623n);
                    if (c2g4 != null) {
                    }
                    return new C2G3(anonymousClass205, c2g4);
                }
                c2g4 = new C2G4();
                C472525w.A09(c2g4, anonymousClass297.A00, anonymousClass297.A02);
                if (!(c2g4 instanceof C2G4)) {
                    anonymousClass205 = new AnonymousClass205();
                    C29X c29x = this.A01;
                    if (c29x != null) {
                        c29x.A01(anonymousClass205, c41681s6);
                    }
                }
                return new C2G3(anonymousClass205, c2g4);
            }
            String strA0Z2 = AbstractC10760Rg.A0Z("render:", getSimpleName());
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01(strA0Z2);
            }
            if (AbstractC466123i.A00(c41681s6)) {
                C03G c03g2 = new C03G();
                c41681s6.A0I().A00 = C81873r0.A03.A00(new C29121DnU(i2, i, 0, anonymousClass260, c466623n, c03g2, this), new C61792r9(anonymousClass260, 2), c466623n.A06);
                Object obj5 = c03g2.element;
                if (obj5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                anonymousClass297 = (AnonymousClass297) obj5;
            } else {
                C24750yX.A0G(c41681s6, 1);
                C81583qW c81583qW2 = new C81583qW(c41681s6);
                if (!c81583qW2.A05) {
                    throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
                }
                c81583qW2.A05 = false;
                try {
                    c81583qW2.A02 = c466623n;
                    Function2 function22 = this.A00;
                    C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
                    C1GB c1gb3 = (C1GB) function22.invoke(c81583qW2, new C49502Gb(AbstractC49552Gg.A00(i, i2)));
                    c81583qW2.A02 = null;
                    anonymousClass297 = new AnonymousClass297(c81583qW2.A03, c1gb3, c81583qW2.A04);
                } catch (Throwable th3) {
                    c81583qW2.A02 = null;
                    throw th3;
                }
            }
            C18P.A0u();
            throw th;
        }
        String strA0Z3 = AbstractC10760Rg.A0Z("render:", getSimpleName());
        if (ComponentsSystrace.A00.Bc3()) {
            ComponentsSystrace.A01(strA0Z3);
        }
        if (AbstractC466123i.A00(c41681s6)) {
            C03G c03g3 = new C03G();
            c41681s6.A0I().A00 = C81873r0.A03.A00(new C29121DnU(i2, i, 0, anonymousClass260, c466623n, c03g3, this), new C61792r9(anonymousClass260, 2), c466623n.A06);
            Object obj6 = c03g3.element;
            if (obj6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            anonymousClass297 = (AnonymousClass297) obj6;
        } else {
            C24750yX.A0G(c41681s6, 1);
            C81583qW c81583qW3 = new C81583qW(c41681s6);
            if (!c81583qW3.A05) {
                throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
            }
            c81583qW3.A05 = false;
            try {
                c81583qW3.A02 = c466623n;
                Function2 function23 = this.A00;
                C49502Gb c49502Gb3 = C49502Gb.$redex_init_class;
                C1GB c1gb4 = (C1GB) function23.invoke(c81583qW3, new C49502Gb(AbstractC49552Gg.A00(i, i2)));
                c81583qW3.A02 = null;
                anonymousClass297 = new AnonymousClass297(c81583qW3.A03, c1gb4, c81583qW3.A04);
            } catch (Throwable th4) {
                c81583qW3.A02 = null;
                throw th4;
            }
        }
        if (ComponentsSystrace.A00.Bc3()) {
            ComponentsSystrace.A00();
        }
        c1gb = (C1GB) anonymousClass297.A01;
        if (c1gb == null) {
        }
        C472525w.A09(c2g4, anonymousClass297.A00, anonymousClass297.A02);
        if (!(c2g4 instanceof C2G4)) {
        }
        return new C2G3(anonymousClass205, c2g4);
    }

    @Override // p000X.C1GB
    public C2G3 resolveDeferred(C4D3 c4d3, C41681s6 c41681s6, C41681s6 c41681s62) {
        AnonymousClass205 anonymousClass205;
        C24750yX.A0G(c4d3, 0);
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c41681s62, 2);
        C2GY c2gy = new C2GY(c41681s62, C466223j.A01(c4d3.Acy(), this.mId), c41681s6.A07);
        C29X c29x = this.A01;
        if (c29x != null) {
            anonymousClass205 = new AnonymousClass205();
            c29x.A01(anonymousClass205, c41681s6);
        } else {
            anonymousClass205 = null;
        }
        return new C2G3(anonymousClass205, c2gy);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C24750yX.A0G(c1gb, 0);
        C24750yX.A0G(c1gb2, 2);
        return super.shouldUpdate(c1gb, abstractC64162vT, c1gb2, abstractC64162vT2);
    }
}
