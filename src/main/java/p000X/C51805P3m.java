package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.P3m */
/* loaded from: classes10.dex */
public final class C51805P3m extends QR8 {
    public final Map A00;

    public C51805P3m(Map map) {
        Integer num = C0RG.A04;
        Integer num2 = C0RG.A0C;
        Integer num3 = C0RG.A15;
        List listA07 = C24750yX.A07(PeC.A03);
        C51806P3n c51806P3n = C51806P3n.A00;
        this.A04 = "facepile_component_impression";
        this.A02 = num;
        this.A03 = num2;
        this.A01 = num3;
        super.A00 = c51806P3n;
        this.A05 = listA07;
        this.A06 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C51805P3m) && C24750yX.areEqual(this.A00, ((C51805P3m) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C51805P3m() {
        this(C05A.A0E());
    }
}
