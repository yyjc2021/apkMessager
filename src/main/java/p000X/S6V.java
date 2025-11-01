package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S6V extends TBT {
    public S6V(float[] fArr) {
        this.A00 = fArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        return "VonKries";
    }
}
