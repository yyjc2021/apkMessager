package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ovc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51570Ovc extends C7BG {
    @Override // p000X.InterfaceC164097lZ
    public AbstractC50930OhC AJX() {
        List list = this.A00;
        C51567OvZ c51567OvZ = new C51567OvZ(list);
        int iMax = 0;
        for (int i = 0; i < list.size(); i++) {
            C52847PuR c52847PuR = (C52847PuR) ((C112065Mx) list.get(i)).A0E;
            if (c52847PuR != null) {
                iMax = Math.max(iMax, c52847PuR.A01.length);
            }
        }
        float[] fArr = new float[iMax];
        int[] iArr = new int[iMax];
        C52847PuR c52847PuR2 = new C52847PuR();
        c52847PuR2.A00 = fArr;
        c52847PuR2.A01 = iArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51567OvZ.A00 = c52847PuR2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51567OvZ;
    }
}
