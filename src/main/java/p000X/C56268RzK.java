package p000X;

import android.graphics.Color;

/* renamed from: X.RzK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public class C56268RzK implements InterfaceC162247iQ {
    public int A00;
    public C58929TfC[] A01;

    public int[] A00() {
        int i;
        C58929TfC[] c58929TfCArr;
        int[] iArr = new int[this.A01.length];
        int i2 = 0;
        while (true) {
            i = this.A00;
            c58929TfCArr = this.A01;
            if (i2 >= i) {
                break;
            }
            C58929TfC c58929TfC = c58929TfCArr[i2];
            iArr[i2] = Color.argb(c58929TfC.A00, c58929TfC.A03, c58929TfC.A02, c58929TfC.A01);
            i2++;
        }
        int length = c58929TfCArr.length;
        if (length > i) {
            while (i < length) {
                iArr[i] = iArr[i - 1];
                i++;
            }
        }
        return iArr;
    }

    @Override // p000X.InterfaceC162247iQ
    public /* bridge */ /* synthetic */ void BUS(Object obj, Object obj2, float f) {
        C56268RzK c56268RzK = (C56268RzK) obj;
        C56268RzK c56268RzK2 = (C56268RzK) obj2;
        int i = this.A00;
        if (i != c56268RzK.A00) {
            throw AnonymousClass001.A0L("cannot interpolate between mismatched lengths");
        }
        c56268RzK2.A00 = i;
        for (int i2 = 0; i2 < this.A00; i2++) {
            this.A01[i2].BUS(c56268RzK.A01[i2], c56268RzK2.A01[i2], f);
        }
    }
}
