package p000X;

import java.util.Comparator;

/* renamed from: X.AVs */
/* loaded from: classes5.dex */
public final class C21672AVs implements Comparator {
    public int A00;
    public int A01;
    public final Object A02;
    public final /* synthetic */ A6J A03;

    public C21672AVs(A6J a6j, Object obj) {
        this.A03 = a6j;
        this.A02 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C53568QOk c53568QOk) {
        synchronized (this.A02) {
            if (c53568QOk != null) {
                Integer num = c53568QOk.A0A;
                int iIntValue = num != null ? num.intValue() : 30;
                this.A01 = iIntValue;
                this.A00 = iIntValue;
            }
        }
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int[] iArr = (int[]) obj;
        int[] iArr2 = (int[]) obj2;
        int i = iArr[1];
        int i2 = iArr2[1];
        return i == i2 ? iArr[0] - iArr2[0] : i - i2;
    }
}
