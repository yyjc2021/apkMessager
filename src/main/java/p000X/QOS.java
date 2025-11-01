package p000X;

import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class QOS {
    public boolean A03;
    public final HashMap A06 = AnonymousClass001.A0w();
    public UUID A02 = AbstractC51151Ol2.A04;
    public C53279QAg A00 = RHK.A03;
    public int[] A05 = new int[0];
    public boolean A04 = true;
    public Rl1 A01 = new RHY();

    public void A00(int... iArr) {
        for (int i : iArr) {
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            AbstractC116205dI.A05(z);
        }
        this.A05 = (int[]) iArr.clone();
    }
}
