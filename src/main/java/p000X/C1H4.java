package p000X;

import android.content.Context;
import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: X.1H4 */
/* loaded from: classes2.dex */
public abstract class C1H4 extends C1GB {
    public static final C1H6 Companion = new C1H6();

    public static final C1H4 preload() {
        return new C1H7();
    }

    @Override // p000X.C1GB
    public final boolean canMeasure() {
        return false;
    }

    @Override // p000X.C1GB
    public final EnumC472725y getMountType() {
        return EnumC472725y.NONE;
    }

    @Override // p000X.C1GB
    public final String getSimpleName() {
        String strA00 = C29Z.A00(getClass());
        C24750yX.A0C(strA00);
        return strA00;
    }

    @Override // p000X.C1GB
    public final boolean isEquivalentProps(C1GB c1gb) {
        return this == c1gb || (c1gb != null && C24750yX.areEqual(getClass(), c1gb.getClass()) && (this.mId == c1gb.mId || C2HV.A03(this, c1gb)));
    }

    @Override // p000X.C1GB, p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return isEquivalentTo((C1GB) obj);
    }

    @Override // p000X.C1GB
    public final boolean isPureRender() {
        return false;
    }

    @Override // p000X.C1GB
    public final C1GB makeShallowCopy() {
        C1GB c1gbMakeShallowCopy = super.makeShallowCopy();
        C24750yX.A0C(c1gbMakeShallowCopy);
        return c1gbMakeShallowCopy;
    }

    @Override // p000X.C1GB
    public final Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        super.onCreateMountContent(context);
        throw C0RU.createAndThrow();
    }

    public abstract C1GB render(C479229a c479229a);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0273  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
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
    public final C2G3 resolve(C466623n c466623n, AnonymousClass260 anonymousClass260, int i, int i2) {
        AnonymousClass297 anonymousClass297;
        C1GB c1gb;
        C29G c2g4;
        C24750yX.A0G(c466623n, 0);
        C24750yX.A0G(anonymousClass260, 1);
        C41681s6 c41681s6 = anonymousClass260.A05;
        Set set = C1H9.A00;
        int i3 = 0;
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
                C24750yX.A0K(A0q2, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.rendercore.debug.TraceListener<kotlin.Any?>>");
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
                    c41681s6.A0I().A00 = C81873r0.A03.A00(new C61962rQ(0, c03g, c466623n, c41681s6, this), new C61792r9(anonymousClass260, 2), c466623n.A06);
                    Object obj3 = c03g.element;
                    if (obj3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    anonymousClass297 = (AnonymousClass297) obj3;
                } else {
                    C479229a c479229a = new C479229a(c41681s6);
                    if (!c479229a.A05) {
                        throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
                    }
                    c479229a.A05 = false;
                    try {
                        c479229a.A02 = c466623n;
                        C1GB c1gbRender = render(c479229a);
                        c479229a.A02 = null;
                        anonymousClass297 = new AnonymousClass297(c479229a.A03, c1gbRender, c479229a.A04);
                    } catch (Throwable th2) {
                        c479229a.A02 = null;
                        throw th2;
                    }
                }
                C18P.A0u();
                C91774Qf c91774Qf = new C91774Qf("Litho.Resolve.ComponentRendered", String.valueOf(c466623n.A06), linkedHashMapA10, jCurrentTimeMillis, System.nanoTime() - jNanoTime);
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
                    C18O.A1J(c91774Qf, it2);
                }
                c1gb = (C1GB) anonymousClass297.A01;
                if (c1gb == null) {
                    c2g4 = C472525w.A02(c1gb, c41681s6, c466623n);
                    if (c2g4 != null) {
                    }
                    return new C2G3(null, c2g4);
                }
                c2g4 = new C2G4();
                C472525w.A09(c2g4, anonymousClass297.A00, anonymousClass297.A02);
                return new C2G3(null, c2g4);
            }
            String strA0Z2 = AbstractC10760Rg.A0Z("render:", getSimpleName());
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01(strA0Z2);
            }
            if (AbstractC466123i.A00(c41681s6)) {
                C03G c03g2 = new C03G();
                c41681s6.A0I().A00 = C81873r0.A03.A00(new C61962rQ(0, c03g2, c466623n, c41681s6, this), new C61792r9(anonymousClass260, 2), c466623n.A06);
                Object obj5 = c03g2.element;
                if (obj5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                anonymousClass297 = (AnonymousClass297) obj5;
            } else {
                C479229a c479229a2 = new C479229a(c41681s6);
                if (!c479229a2.A05) {
                    throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
                }
                c479229a2.A05 = false;
                try {
                    c479229a2.A02 = c466623n;
                    C1GB c1gbRender2 = render(c479229a2);
                    c479229a2.A02 = null;
                    anonymousClass297 = new AnonymousClass297(c479229a2.A03, c1gbRender2, c479229a2.A04);
                } catch (Throwable th3) {
                    c479229a2.A02 = null;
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
            c41681s6.A0I().A00 = C81873r0.A03.A00(new C61962rQ(0, c03g3, c466623n, c41681s6, this), new C61792r9(anonymousClass260, 2), c466623n.A06);
            Object obj6 = c03g3.element;
            if (obj6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            anonymousClass297 = (AnonymousClass297) obj6;
        } else {
            C479229a c479229a3 = new C479229a(c41681s6);
            if (!c479229a3.A05) {
                throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
            }
            c479229a3.A05 = false;
            try {
                c479229a3.A02 = c466623n;
                C1GB c1gbRender3 = render(c479229a3);
                c479229a3.A02 = null;
                anonymousClass297 = new AnonymousClass297(c479229a3.A03, c1gbRender3, c479229a3.A04);
            } catch (Throwable th4) {
                c479229a3.A02 = null;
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
        return new C2G3(null, c2g4);
    }

    @Override // p000X.C1GB
    public C2G3 resolveDeferred(C4D3 c4d3, C41681s6 c41681s6, C41681s6 c41681s62) {
        C24750yX.A0G(c4d3, 0);
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c41681s62, 2);
        int i = C472525w.A00;
        return new C2G3(null, new C2GY(c41681s62, C466223j.A01(c4d3.Acy(), this.mId), c41681s6.A07));
    }

    @Override // p000X.C1GB
    public final boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C24750yX.A0G(c1gb, 0);
        C24750yX.A0G(c1gb2, 2);
        return super.shouldUpdate(c1gb, abstractC64162vT, c1gb2, abstractC64162vT2);
    }

    @Override // p000X.C1GB
    public final boolean isEquivalentTo(C1GB c1gb) {
        return isEquivalentProps(c1gb);
    }
}
