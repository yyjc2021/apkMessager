package p000X;

import android.os.Bundle;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NGU {
    public static final Set A06 = AbstractC23750vr.A07(MGn.A04, MGn.A0D, MGn.A09);
    public Handler A00;
    public C48736NPk A01;
    public C104524v2 A02;
    public OGM A03;
    public C104744vR A04;
    public ConcurrentLinkedQueue A05;

    /* JADX WARN: Multi-variable type inference failed */
    public static final OYR A00(boolean z) {
        C49713Nux c49713Nux;
        if (z) {
            C49712Nuw c49712Nuw = new C49712Nuw();
            c49712Nuw.A03 = 1000L;
            c49712Nuw.A02 = 4L;
            c49712Nuw.A01 = 16000L;
            c49712Nuw.A04 = 1000L;
            c49712Nuw.A00 = 1;
            c49713Nux = c49712Nuw;
        } else {
            C49713Nux c49713Nux2 = new C49713Nux();
            c49713Nux2.A00 = 3;
            c49713Nux2.A01 = 3;
            c49713Nux = c49713Nux2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49713Nux;
    }

    public void A01(OUD oud, String str, boolean z) {
        C24750yX.A0G(str, 2);
        C48931Ndb c48931Ndb = new C48931Ndb();
        c48931Ndb.A00 = oud;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LxN lxN = new LxN(c48931Ndb, A00(z), this, str);
        ((N3m) lxN).A00 = false;
        lxN.A02();
    }

    public void A02(NDJ ndj, Function2 function2, boolean z) {
        C06E c06e = new C06E();
        Map mapA0y = AbstractC93754aD.A0y(EnumC46557MFk.A03, ndj.A02, C18N.A17(EnumC46557MFk.A02, ndj.A01));
        ArrayList arrayListA11 = ECH.A11(mapA0y);
        Iterator itA12 = AnonymousClass001.A12(mapA0y);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            arrayListA11.add(new E4G(1, this, c06e, ndj, entryA13.getKey(), entryA13.getValue(), z));
        }
        AbstractC44810L6p.A1Q(c06e, new Function2[]{(Function2) arrayListA11.get(0), (Function2) arrayListA11.get(1), function2});
        Function2 function22 = (Function2) c06e.A0T();
        if (function22 != null) {
            function22.invoke(new Nv1(0), C17700kr.A00);
        }
    }

    public void A03(C47948Mqz c47948Mqz, String str) {
        NEj nEjA00;
        int i;
        C24750yX.A0G(str, 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.A02.A0L(EnumC46653MKf.GET_BILLING_CONFIG_ASYNC, str, null, null);
        C48736NPk c48736NPk = this.A01;
        N0H n0h = new N0H(this, c47948Mqz, str, jCurrentTimeMillis);
        if (!c48736NPk.A08()) {
            NQ8.A0A("BillingClient", "Service disconnected.");
            i = 2;
            nEjA00 = AbstractC47632Mlb.A0E;
        } else if (c48736NPk.A0F) {
            String str2 = c48736NPk.A05;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("playBillingLibraryVersion", str2);
            CallableC50213OGy callableC50213OGy = new CallableC50213OGy();
            callableC50213OGy.A01 = c48736NPk;
            callableC50213OGy.A00 = bundleA0G;
            callableC50213OGy.A02 = n0h;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            O6Z o6z = new O6Z();
            o6z.A00 = c48736NPk;
            o6z.A01 = n0h;
            if (C48736NPk.A02(c48736NPk, o6z, callableC50213OGy) != null) {
                return;
            }
            nEjA00 = C48736NPk.A00(c48736NPk);
            i = 25;
        } else {
            NQ8.A0A("BillingClient", "Current client doesn't support get billing config.");
            i = 32;
            nEjA00 = AbstractC47632Mlb.A00;
        }
        C48736NPk.A06(c48736NPk, nEjA00, i, 13);
        n0h.A00(nEjA00);
    }
}
