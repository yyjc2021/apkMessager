package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class EIA implements HOR {
    public final List A00 = AnonymousClass001.A0t();

    @Override // p000X.HOR
    public void CRt(int i, int i2, int i3, int i4) {
        List list = this.A00;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((HOR) list.get(i5)).CRt(i, i2, i3, i4);
        }
    }
}
