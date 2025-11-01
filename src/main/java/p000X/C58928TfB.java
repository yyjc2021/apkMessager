package p000X;

/* renamed from: X.TfB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public class C58928TfB implements InterfaceC162247iQ {
    public int A00;
    public float[] A01;

    @Override // p000X.InterfaceC162247iQ
    public /* bridge */ /* synthetic */ void BUS(Object obj, Object obj2, float f) {
        int i;
        float[] fArr;
        C58928TfB c58928TfB = (C58928TfB) obj;
        C58928TfB c58928TfB2 = (C58928TfB) obj2;
        int i2 = this.A00;
        if (i2 != c58928TfB.A00) {
            throw AnonymousClass001.A0L("cannot interpolate between mismatched lengths");
        }
        c58928TfB2.A00 = i2;
        int i3 = 0;
        while (true) {
            i = this.A00;
            fArr = c58928TfB2.A01;
            if (i3 >= i) {
                break;
            }
            float f2 = c58928TfB.A01[i3];
            float f3 = this.A01[i3];
            fArr[i3] = ((f2 - f3) * f) + f3;
            i3++;
        }
        int length = fArr.length;
        if (length > i) {
            while (i < length) {
                fArr[i] = fArr[i - 1];
                i++;
            }
        }
    }
}
