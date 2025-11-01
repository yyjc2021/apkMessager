package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKS {
    public long A00;
    public Context A01;
    public C4EB A02;
    public C49Y A03;
    public C48J A04;
    public C58462jc A05;
    public C0M4 A06;
    public C0M4 A07;
    public C32669FUv A08;
    public FXC A09;
    public boolean A0A;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.GKS) */
    public static synchronized ListenableFuture A00(GKS gks, Integer num, int i, int i2) {
        ListenableFuture listenableFutureSubmit;
        synchronized (gks) {
            if (gks.A08 != null) {
                gks.A08 = null;
            }
            listenableFutureSubmit = gks.A04.submit(C0w1.A02("MessengerSettingsKidsDataStore", new HGG(gks, num, i, i2), 0));
            C32669FUv c32669FUv = new C32669FUv();
            c32669FUv.A01 = num;
            c32669FUv.A00 = listenableFutureSubmit;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            gks.A08 = c32669FUv;
        }
        return listenableFutureSubmit;
    }

    public static ArrayList A01(C58462jc c58462jc) {
        String strA0m;
        String strA0l;
        HT4 ht4A0O;
        String strA0n;
        HT4 ht4A0D;
        C58462jc c58462jcA0K;
        HT4 ht4A0F = AbstractC165607oQ.A0F(c58462jc, C58462jc.class, 451510084);
        ImmutableList immutableListM410of = (ht4A0F == null || (ht4A0D = ECH.A0D(ht4A0F, C58462jc.class, -1430266968)) == null || (c58462jcA0K = C18N.A0K(ht4A0D, -954429273, 227722351)) == null) ? ImmutableList.m410of() : c58462jcA0K.A1K(96356950, 40080271);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = immutableListM410of.iterator();
        while (it.hasNext()) {
            HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C58462jc.class, 501912952);
            if (ht4A0N != null && (strA0m = ht4A0N.A0m()) != null && (strA0l = ht4A0N.A0l()) != null && (ht4A0O = ECF.A0O(ht4A0N, C58462jc.class, 1728350053)) != null && (strA0n = ht4A0O.A0n()) != null) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                arrayListA0t.add(new C27646CzH(strA0m, strA0l, strA0n, AbstractC22362AkN.A13("profilePicUrl", AbstractC22362AkN.A13("name", ECJ.A0m(strA0m, "id", hashSetA0x, hashSetA0x))), ht4A0N.getIntValue(-946020029)));
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A02() {
        boolean z;
        C58462jc c58462jc;
        C58462jc c58462jcA0K;
        C58462jc c58462jcA0K2;
        C58462jc c58462jc2 = this.A05;
        if (c58462jc2 == null || (c58462jc = (C58462jc) c58462jc2.A0O(C58462jc.class, 451510084)) == null || (c58462jcA0K = C18N.A0K(c58462jc, 92645877, -1430266968)) == null || (c58462jcA0K2 = C18N.A0K(c58462jcA0K, -954429273, 227722351)) == null) {
            z = false;
        } else {
            z = true;
            if (c58462jcA0K2.A1K(96356950, 40080271) == null) {
            }
        }
        return z;
    }
}
