package p000X;

import java.util.ArrayList;

/* renamed from: X.4OE */
/* loaded from: classes3.dex */
public abstract class C4OE extends C91044Mv implements InterfaceC93144Ya {
    public C91044Mv[] A01 = new C91044Mv[4];
    public int A00 = 0;

    public void A0W(C4T7 c4t7, ArrayList arrayList, int i) {
        for (int i2 = 0; i2 < this.A00; i2++) {
            C91044Mv c91044Mv = this.A01[i2];
            ArrayList arrayList2 = c4t7.A04;
            if (!arrayList2.contains(c91044Mv)) {
                arrayList2.add(c91044Mv);
            }
        }
        for (int i3 = 0; i3 < this.A00; i3++) {
            C4TA.A00(this.A01[i3], c4t7, arrayList, i);
        }
    }
}
