package p000X;

import com.google.android.gms.common.Feature;

/* loaded from: classes9.dex */
public final class LGF {
    public final int A00;
    public final boolean A01;
    public final Feature[] A02;
    public final /* synthetic */ LGG A03;

    public LGF(LGG lgg, Feature[] featureArr, int i, boolean z) {
        this.A03 = lgg;
        this.A02 = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.A01 = z2;
        this.A00 = i;
    }

    public static LGG A00() {
        LGG lgg = new LGG();
        lgg.A02 = true;
        lgg.A00 = 0;
        return lgg;
    }
}
