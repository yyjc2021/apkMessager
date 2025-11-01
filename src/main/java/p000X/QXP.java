package p000X;

import java.nio.ShortBuffer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QXP {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public C51046Oj8 A07;
    public final C4KU A08;
    public final C52791PtR A09;
    public final float[] A0A;
    public final C52602Pq9[] A0B;

    public QXP(C4KU c4ku) {
        C24750yX.A0G(c4ku, 1);
        this.A08 = c4ku;
        C52791PtR c52791PtR = new C52791PtR();
        short[] sArr = new short[600];
        c52791PtR.A06 = sArr;
        int i = 0;
        short s = 0;
        do {
            short s2 = s;
            sArr[i] = s2;
            sArr[i + 1] = (short) (s + 1);
            short s3 = (short) (s + 2);
            sArr[i + 2] = s3;
            sArr[i + 3] = s3;
            sArr[i + 4] = (short) (s + 3);
            sArr[i + 5] = s2;
            i += 6;
            s = (short) (s + 4);
        } while (i < 600);
        C51738Ozg c51738Ozg = new C51738Ozg();
        ShortBuffer shortBufferAllocate = ShortBuffer.allocate(600);
        shortBufferAllocate.put(sArr);
        c51738Ozg.A02 = shortBufferAllocate.position(0);
        ((AbstractC52530Pox) c51738Ozg).A00 = 600;
        c51738Ozg.A01 = 5123;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51738Ozg.A00 = 600;
        c52791PtR.A03 = c51738Ozg;
        C8DA c8da = new C8DA(new float[800]);
        c52791PtR.A04 = c8da;
        C8DA c8da2 = new C8DA(new float[800]);
        c52791PtR.A05 = c8da2;
        C8DB c8db = new C8DB(400);
        c8db.A00 = 4;
        c8db.A00(c8da, "aPosition");
        c8db.A00(c8da2, "aTextureCoord");
        c8db.A01 = c51738Ozg;
        c52791PtR.A02 = new C8DC(c8db);
        c52791PtR.A00 = 100;
        c52791PtR.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c52791PtR;
        this.A05 = -1;
        this.A0A = new float[96];
        this.A0B = new C52602Pq9[96];
    }

    public QXP() {
        this((C4KU) C272118f.A01(32821));
    }
}
