package p000X;

import android.os.Bundle;

/* renamed from: X.Mcx */
/* loaded from: classes9.dex */
public abstract class AbstractC47137Mcx {
    public static final LSt A00(String str, int i) {
        LSt lSt = new LSt();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("requests_type", i);
        bundleA0G.putString("destination", str);
        lSt.setArguments(bundleA0G);
        return lSt;
    }
}
