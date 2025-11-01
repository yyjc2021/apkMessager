package p000X;

import java.util.Map;

/* renamed from: X.2YA */
/* loaded from: classes2.dex */
public final class C2YA extends C1H4 {
    public final C1GB A00;
    public final C03R[] A01;
    public final C03R[] A02;

    public C2YA(C1GB c1gb, C03R[] c03rArr, C03R[] c03rArr2) {
        C24750yX.A0G(c1gb, 3);
        this.A01 = c03rArr;
        this.A02 = c03rArr2;
        this.A00 = c1gb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArr = this.A01;
        if (c03rArr != null) {
            for (C03R c03r : c03rArr) {
                Class cls = (Class) c03r.first;
                Object obj = c03r.second;
                C41681s6 c41681s6 = c479229a.A06;
                if (!c41681s6.A0B) {
                    c41681s6.A07 = AbstractC45101yV.A00(c41681s6.A07);
                    c41681s6.A0B = true;
                }
                C45111yW c45111yW = c41681s6.A07;
                if (c45111yW != null) {
                    c45111yW.A03(cls, obj);
                }
            }
        }
        C03R[] c03rArr2 = this.A02;
        if (c03rArr2 != null) {
            for (C03R c03r2 : c03rArr2) {
                Object obj2 = c03r2.first;
                Object obj3 = c03r2.second;
                C41681s6 c41681s62 = c479229a.A06;
                if (!c41681s62.A0B) {
                    c41681s62.A07 = AbstractC45101yV.A00(c41681s62.A07);
                    c41681s62.A0B = true;
                }
                C45111yW c45111yW2 = c41681s62.A07;
                if (c45111yW2 != null) {
                    C24750yX.A0G(obj2, 0);
                    Map map = c45111yW2.A00;
                    C24750yX.A0B(map);
                    map.put(obj2, obj3);
                }
            }
        }
        return this.A00;
    }
}
