package p000X;

import java.util.List;

/* renamed from: X.8p8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8p8 {
    public final int A00;
    public final List A01;
    public final List A02;
    public final List A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;

    public C8p8(List list, List list2, List list3, List list4, List list5, List list6, List list7, int i) {
        this.A00 = i;
        this.A02 = list;
        this.A05 = list2;
        this.A06 = list3;
        this.A01 = list4;
        this.A04 = list5;
        this.A07 = list6;
        this.A03 = list7;
    }

    public final boolean A00() {
        return (this.A02.isEmpty() && this.A05.isEmpty() && this.A06.isEmpty() && this.A01.isEmpty() && this.A04.isEmpty() && this.A07.isEmpty() && this.A03.isEmpty()) ? false : true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8p8() {
        C17700kr c17700kr = C17700kr.A00;
        this(c17700kr, c17700kr, c17700kr, c17700kr, c17700kr, c17700kr, c17700kr, 0);
    }
}
