package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Htr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37618Htr extends AbstractC40270J7p {
    public int A00;
    public String A02;
    public JPO[] A03 = null;
    public int A01 = 0;

    public static JPO[] A00(JPO[] jpoArr) {
        int length = jpoArr.length;
        JPO[] jpoArr2 = new JPO[length];
        for (int i = 0; i < length; i++) {
            JPO jpo = jpoArr[i];
            JPO jpo2 = new JPO();
            jpo2.A00 = jpo.A00;
            float[] fArr = jpo.A01;
            int length2 = fArr.length;
            int iMin = Math.min(length2, length2);
            float[] fArr2 = new float[length2];
            System.arraycopy(fArr, 0, fArr2, 0, iMin);
            jpo2.A01 = fArr2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jpoArr2[i] = jpo2;
        }
        return jpoArr2;
    }

    public JPO[] getPathData() {
        return this.A03;
    }

    public String getPathName() {
        return this.A02;
    }

    public void setPathData(JPO[] jpoArr) {
        int length;
        int length2;
        JPO[] jpoArr2 = this.A03;
        if (jpoArr2 != null && jpoArr != null && (length = jpoArr2.length) == (length2 = jpoArr.length)) {
            for (int i = 0; i < length; i++) {
                if (jpoArr2[i].A00 == jpoArr[i].A00 && jpoArr2[i].A01.length == jpoArr[i].A01.length) {
                }
            }
            for (int i2 = 0; i2 < length2; i2++) {
                jpoArr2[i2].A00 = jpoArr[i2].A00;
                for (int i3 = 0; i3 < jpoArr[i2].A01.length; i3++) {
                    jpoArr2[i2].A01[i3] = jpoArr[i2].A01[i3];
                }
            }
            return;
        }
        this.A03 = A00(jpoArr);
    }
}
