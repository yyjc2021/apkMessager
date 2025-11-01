package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dii */
/* loaded from: classes6.dex */
public final class RunnableC28907Dii implements Runnable {
    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentVisibilityChanged$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6Xc A02;
    public final /* synthetic */ C8XC A03;
    public final /* synthetic */ C8XB A04;
    public final /* synthetic */ C8Wz A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ C8X8[] A08;

    @NeverInline
    public RunnableC28907Dii(FbUserSession fbUserSession, C6Xc c6Xc, C8XC c8xc, C8XB c8xb, C8Wz c8Wz, String str, String str2, C8X8[] c8x8Arr, long j) {
        this.A04 = c8xb;
        this.A03 = c8xc;
        this.A00 = j;
        this.A05 = c8Wz;
        this.A01 = fbUserSession;
        this.A02 = c6Xc;
        this.A07 = str;
        this.A08 = c8x8Arr;
        this.A06 = str2;
    }

    public static void A00(Iterable iterable, AbstractCollection abstractCollection, int i) {
        List listA0s = AbstractC12100Xa.A0s(iterable, new C22559Ane(i));
        if (listA0s.isEmpty()) {
            return;
        }
        abstractCollection.add(listA0s.get(0));
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x007d A[PHI: r1
      0x007d: PHI (r1v19 boolean) = (r1v13 boolean), (r1v20 boolean) binds: [B:143:0x009e, B:134:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00a1 A[PHI: r1
      0x00a1: PHI (r1v14 boolean) = (r1v13 boolean), (r1v20 boolean) binds: [B:143:0x009e, B:134:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01b8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CS7[] cs7Arr;
        CKK ckk;
        boolean zA1U;
        boolean z;
        CKK ckk2;
        C8XB c8xb = this.A04;
        AtomicInteger atomicInteger = new AtomicInteger(c8xb.A09.get());
        AtomicInteger atomicInteger2 = new AtomicInteger(c8xb.A07.get());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C8XC c8xc = this.A03;
        int iA02 = c8xc.A02();
        if (iA02 >= -1 && iA02 <= 100) {
            c8xb.A09.set(iA02);
        }
        int iA01 = c8xc.A01();
        if (iA01 >= -1 && iA01 <= 100) {
            c8xb.A07.set(iA01);
        }
        if (c8xb.A06 == null) {
            c8xb.A06 = Long.valueOf(this.A00);
        }
        if (!c8xc.A03()) {
            c8xb.A06 = null;
        }
        C177788Wy c177788Wy = this.A05.A00;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(c177788Wy, 2);
        Iterator it = c177788Wy.A01.iterator();
        while (it.hasNext()) {
            int iA08 = C18P.A08(it);
            if (iA08 == 0) {
                zA1U = AbstractC165627oS.A1W(atomicInteger.get(), 0);
                z = c8xc.A02() > 0;
            } else {
                zA1U = C18O.A1U(atomicInteger.get(), iA08);
                if (c8xc.A02() >= iA08) {
                }
            }
            if (zA1U) {
                if (!z) {
                    ckk2 = CKK.A07;
                    arrayListA0v.add(new BTF(ckk2, iA08));
                }
            } else if (z) {
                ckk2 = CKK.A04;
                arrayListA0v.add(new BTF(ckk2, iA08));
            }
        }
        Iterator it2 = c177788Wy.A00.iterator();
        while (it2.hasNext()) {
            int iA082 = C18P.A08(it2);
            boolean zA1U2 = C18O.A1U(atomicInteger2.get(), iA082);
            boolean zA1U3 = C18O.A1U(c8xc.A01(), iA082);
            if (zA1U2) {
                if (!zA1U3) {
                    ckk = CKK.A06;
                    arrayListA0v.add(new BTF(ckk, iA082));
                }
            } else if (zA1U3) {
                ckk = CKK.A03;
                arrayListA0v.add(new BTF(ckk, iA082));
            }
        }
        long j = this.A00;
        C6Xc c6Xc = this.A02;
        String str = this.A07;
        C8X8[] c8x8Arr = this.A08;
        String str2 = this.A06;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it3 = arrayListA0v.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            ((List) AbstractC22361AkM.A0n(((BTF) next).A01, linkedHashMapA10)).add(next);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        CKK ckk3 = CKK.A04;
        Iterable iterable = (Iterable) linkedHashMapA10.get(ckk3);
        if (iterable != null) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            A00(iterable, arrayListA0t2, 2);
            arrayListA0t.addAll(arrayListA0t2);
        }
        Iterable iterable2 = (Iterable) linkedHashMapA10.get(CKK.A03);
        if (iterable2 != null) {
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            A00(iterable2, arrayListA0t3, 2);
            arrayListA0t.addAll(arrayListA0t3);
        }
        CKK ckk4 = CKK.A07;
        Iterable iterable3 = (Iterable) linkedHashMapA10.get(ckk4);
        if (iterable3 != null) {
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            A00(iterable3, arrayListA0t4, 3);
            arrayListA0t.addAll(arrayListA0t4);
            if (arrayListA0t4.isEmpty() || ((BTF) arrayListA0t4.get(0)).A00 != 0) {
                Iterable iterable4 = (Iterable) linkedHashMapA10.get(CKK.A06);
                if (iterable4 != null) {
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    A00(iterable4, arrayListA0t5, 3);
                    arrayListA0t.addAll(arrayListA0t5);
                }
            }
        }
        Iterator it4 = arrayListA0t.iterator();
        boolean z2 = false;
        while (it4.hasNext()) {
            BTF btf = (BTF) it4.next();
            int i = btf.A00;
            CKK ckk5 = (CKK) btf.A01;
            if (ckk5 != ckk3 || atomicInteger.get() > 0 || z2) {
                cs7Arr = null;
            } else {
                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                for (C8X8 c8x8 : c8x8Arr) {
                    arrayListA0t6.add(C8X8.A00(c8x8));
                }
                cs7Arr = (CS7[]) arrayListA0t6.toArray(new CS7[0]);
                z2 = true;
            }
            if (i == 0) {
                if (ckk5 == ckk4) {
                    ckk5 = CKK.A05;
                } else if (ckk5 == ckk3) {
                    ckk5 = CKK.A02;
                }
            }
            c6Xc.A04(new C28042DJn(ckk5, str, str2, C17700kr.A00, cs7Arr, i, j));
        }
    }
}
