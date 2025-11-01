package p000X;

import android.content.Context;
import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: X.4DG */
/* loaded from: classes3.dex */
public abstract class C4DG extends C1GB {
    public abstract C2G1 A0A(C49352Fl c49352Fl);

    @Override // p000X.C1GB
    public final boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final EnumC472725y getMountType() {
        return EnumC472725y.PRIMITIVE;
    }

    @Override // p000X.C1GB
    public final String getSimpleName() {
        String strA00 = C29Z.A00(getClass());
        C24750yX.A0C(strA00);
        return strA00;
    }

    @Override // p000X.C1GB
    public final boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public final boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        return C24750yX.A0V(c41681s6, c41681s62);
    }

    @Override // p000X.C1GB
    public final boolean isEquivalentProps(C1GB c1gb) {
        return this == c1gb || (c1gb != null && C24750yX.A0T(this, c1gb) && (this.mId == c1gb.mId || C2HV.A03(this, c1gb)));
    }

    @Override // p000X.C1GB
    public final boolean isPureRender() {
        return true;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0289  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C1GB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2G3 resolve(C466623n c466623n, AnonymousClass260 anonymousClass260, int i, int i2) {
        AnonymousClass297 anonymousClass297;
        C29X c29x;
        AnonymousClass205 anonymousClass205;
        C24750yX.A0G(c466623n, 0);
        C24750yX.A0G(anonymousClass260, 1);
        C29G c29g = new C29G();
        C41681s6 c41681s6 = anonymousClass260.A05;
        Set set = C1H9.A00;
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
                    c41681s6.A0I().A00 = C81873r0.A03.A00(new C4NL(c41681s6, this, c466623n, c03g), new C61792r9(anonymousClass260, 2), c466623n.A06);
                    Object obj3 = c03g.element;
                    if (obj3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    anonymousClass297 = (AnonymousClass297) obj3;
                } else {
                    C24750yX.A0G(c41681s6, 1);
                    C49352Fl c49352Fl = new C49352Fl(c41681s6);
                    if (!c49352Fl.A05) {
                        throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
                    }
                    c49352Fl.A05 = false;
                    try {
                        c49352Fl.A02 = c466623n;
                        C2G1 c2g1A0A = A0A(c49352Fl);
                        c49352Fl.A02 = null;
                        if (c49352Fl.A00) {
                            AbstractC89014Dc.A01(c2g1A0A);
                        }
                        anonymousClass297 = new AnonymousClass297(c49352Fl.A03, c2g1A0A, c49352Fl.A04);
                    } catch (Throwable th2) {
                        c49352Fl.A02 = null;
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
                C2G1 c2g1 = (C2G1) anonymousClass297.A01;
                c29g.A0R = c2g1.A01;
                c29x = c2g1.A00;
                if (c29x == null) {
                    anonymousClass205 = new AnonymousClass205();
                    c29x.A01(anonymousClass205, c41681s6);
                } else {
                    anonymousClass205 = null;
                }
                C472525w.A09(c29g, anonymousClass297.A00, anonymousClass297.A02);
                return new C2G3(anonymousClass205, c29g);
            }
            String strA0Z2 = AbstractC10760Rg.A0Z("render:", getSimpleName());
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01(strA0Z2);
            }
            if (AbstractC466123i.A00(c41681s6)) {
                C03G c03g2 = new C03G();
                c41681s6.A0I().A00 = C81873r0.A03.A00(new C4NL(c41681s6, this, c466623n, c03g2), new C61792r9(anonymousClass260, 2), c466623n.A06);
                Object obj5 = c03g2.element;
                if (obj5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                anonymousClass297 = (AnonymousClass297) obj5;
            } else {
                C24750yX.A0G(c41681s6, 1);
                C49352Fl c49352Fl2 = new C49352Fl(c41681s6);
                if (!c49352Fl2.A05) {
                    throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
                }
                c49352Fl2.A05 = false;
                try {
                    c49352Fl2.A02 = c466623n;
                    C2G1 c2g1A0A2 = A0A(c49352Fl2);
                    c49352Fl2.A02 = null;
                    if (c49352Fl2.A00) {
                        AbstractC89014Dc.A01(c2g1A0A2);
                    }
                    anonymousClass297 = new AnonymousClass297(c49352Fl2.A03, c2g1A0A2, c49352Fl2.A04);
                } catch (Throwable th3) {
                    c49352Fl2.A02 = null;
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
            c41681s6.A0I().A00 = C81873r0.A03.A00(new C4NL(c41681s6, this, c466623n, c03g3), new C61792r9(anonymousClass260, 2), c466623n.A06);
            Object obj6 = c03g3.element;
            if (obj6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            anonymousClass297 = (AnonymousClass297) obj6;
        } else {
            C24750yX.A0G(c41681s6, 1);
            C49352Fl c49352Fl3 = new C49352Fl(c41681s6);
            if (!c49352Fl3.A05) {
                throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
            }
            c49352Fl3.A05 = false;
            try {
                c49352Fl3.A02 = c466623n;
                C2G1 c2g1A0A3 = A0A(c49352Fl3);
                c49352Fl3.A02 = null;
                if (c49352Fl3.A00) {
                    AbstractC89014Dc.A01(c2g1A0A3);
                }
                anonymousClass297 = new AnonymousClass297(c49352Fl3.A03, c2g1A0A3, c49352Fl3.A04);
            } catch (Throwable th4) {
                c49352Fl3.A02 = null;
                throw th4;
            }
        }
        if (ComponentsSystrace.A00.Bc3()) {
            ComponentsSystrace.A00();
        }
        C2G1 c2g12 = (C2G1) anonymousClass297.A01;
        c29g.A0R = c2g12.A01;
        c29x = c2g12.A00;
        if (c29x == null) {
        }
        C472525w.A09(c29g, anonymousClass297.A00, anonymousClass297.A02);
        return new C2G3(anonymousClass205, c29g);
    }

    @Override // p000X.C1GB
    public C2G3 resolveDeferred(C4D3 c4d3, C41681s6 c41681s6, C41681s6 c41681s62) {
        C24750yX.A0I(c4d3, c41681s6);
        C24750yX.A0G(c41681s62, 2);
        int i = C472525w.A00;
        return new C2G3(null, new C2GY(c41681s62, C466223j.A01(c4d3.Acy(), this.mId), c41681s6.A07));
    }

    @Override // p000X.C1GB
    public final boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C24750yX.A0H(c1gb, 0, c1gb2);
        return super.shouldUpdate(c1gb, abstractC64162vT, c1gb2, abstractC64162vT2);
    }
}
