package p000X;

import java.util.Iterator;

/* renamed from: X.8GK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8GK {
    public final /* synthetic */ C8GH A00;

    public C8GK(C8GH c8gh) {
        this.A00 = c8gh;
    }

    public void A00(AbstractC198729aC abstractC198729aC) {
        C8GH c8gh = this.A00;
        C8HR c8hr = (C8HR) c8gh.A0U.A00.get();
        if (!C24750yX.areEqual(c8hr.A00, abstractC198729aC)) {
            c8hr.A00 = abstractC198729aC;
            Iterator it = c8hr.A03.iterator();
            while (it.hasNext()) {
                ((AbstractC200829fv) it.next()).A00();
            }
            AbstractC165617oR.A0M(c8hr.A02).A04(EnumC175668Hv.A0L);
        }
        C175818Im c175818ImA01 = C8GH.A01(c8gh);
        c175818ImA01.A00(abstractC198729aC);
        c175818ImA01.A0J = C8GH.A00(c8gh).A06();
        c8gh.A0a(new C175828In(c175818ImA01));
    }
}
