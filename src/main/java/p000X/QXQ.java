package p000X;

import android.util.Pair;

/* loaded from: classes10.dex */
public final class QXQ {
    public float A00;
    public int A01 = -1;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public Pair A08;
    public boolean A09;
    public byte[] A0A;
    public float[] A0B;
    public C207259sZ[] A0C;

    public static void A00(QXQ qxq) {
        if (qxq.A0C == null) {
            return;
        }
        int i = 0;
        while (true) {
            C207259sZ[] c207259sZArr = qxq.A0C;
            if (i >= c207259sZArr.length) {
                return;
            }
            if (c207259sZArr[i].A02 != null) {
                c207259sZArr[i].A02.clear();
            }
            i++;
        }
    }
}
