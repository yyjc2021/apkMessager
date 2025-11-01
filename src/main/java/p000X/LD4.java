package p000X;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class LD4 implements InterfaceC44569Kyp {
    public final LGP A06;
    public final LD5 A07;
    public final LGO A08;
    public final OT2 A09;
    public final OSV A0A;
    public final C44890LAj A0E;
    public final AtomicLong A0B = new AtomicLong();
    public final AtomicReference A0C = new AtomicReference(LDG.A02);
    public final AtomicReference A0D = new AtomicReference();
    public C4D5 A01 = null;
    public InterfaceC50491OVd A05 = null;
    public LDE A00 = null;
    public Integer A02 = C0RG.A00;
    public final List A0F = AnonymousClass001.A0t();
    public boolean A04 = false;
    public boolean A03 = false;

    public LD4(LD5 ld5, LGO lgo, OSV osv) {
        C44890LAj c44890LAj = (HY0.A0D == null ? HY0.A00() : HY0.A0D).A01;
        this.A0E = c44890LAj;
        OT2 ot2 = c44890LAj.A00;
        this.A09 = ot2;
        this.A07 = ld5;
        this.A08 = lgo;
        this.A0A = osv;
        this.A06 = new LGP(ot2.now());
    }

    public static LD4 A00(Context context, SparseArray sparseArray, LGO lgo, HYD hyd, InterfaceC44480KxM interfaceC44480KxM, OSV osv) {
        SparseArray sparseArrayClone = lgo.A04.clone();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArrayClone.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
        }
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0235, lgo.A09);
        Map map = lgo.A0G;
        int i2 = lgo.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (map != null) {
            mapA0w.putAll(map);
        }
        String strValueOf = String.valueOf(i2);
        mapA0w.put("ttrc_instance_id", strValueOf);
        Map map2 = lgo.A0F;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        if (map2 != null) {
            mapA0w2.putAll(map2);
        }
        mapA0w2.put("ttrc_instance_id", strValueOf);
        return new LD4(new LD5(context, sparseArrayClone, hyd, interfaceC44480KxM, mapA0w, mapA0w2), lgo, osv);
    }

    @NeverInline
    public static String A01(String str, int i) {
        return AbstractC10760Rg.A0Z((i == 0 || i == 2) ? "cc_" : "nc_", str);
    }

    @NeverInline
    public static void A02(LD4 ld4) {
        if (ld4.A03 || ld4.A04 || ld4.A02 != C0RG.A01 || ld4.Abs() == null) {
            return;
        }
        C2IO.A01(new RunnableC44941LDl(ld4, ld4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
    
        if (r1 != 2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
    
        r14.BlB("bloks_query", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        if (r4.A07 < r13.A08.A02) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007c, code lost:
    
        r14.AD1(r4.A03, "bloks_query", true, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(LD4 ld4, C4D5 c4d5, LDG ldg) {
        long jNow = ld4.A09.now();
        LDC ldc = ldg.A01;
        if (ldc.A0E) {
            Iterator itA10 = AnonymousClass001.A10(ldc.A02());
            while (itA10.hasNext()) {
                Map.Entry entry = (Map.Entry) itA10.next();
                c4d5.Bim((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            Iterator itA102 = AnonymousClass001.A10(ldc.A01());
            while (itA102.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itA102.next();
                c4d5.Bia((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        int i = ldg.A00;
        if (i == 0) {
            c4d5.BiZ("prefetched_data_ready_at", ld4.A0B.get());
        }
    }

    public Pair A04(Context context) {
        boolean z;
        InterfaceC50491OVd interfaceC50491OVd;
        try {
            LD5 ld5 = this.A07;
            C36783HdD c36783HdD = new C36783HdD(context);
            ld5.A00 = c36783HdD;
            C36768Hcy c36768Hcy = ld5.A01;
            if (c36768Hcy != null) {
                z = true;
                c36768Hcy.A04(c36783HdD);
            } else {
                z = false;
                if (ld5.A09.compareAndSet(false, true)) {
                    AbstractC36793HdN abstractC36793HdN = ld5.A06;
                    if (abstractC36793HdN == null) {
                        LD5.A00(ld5, 0);
                    } else {
                        LD5.A00(ld5, 1);
                        LD5.A01(ld5, (C36795HdP) abstractC36793HdN, 2, 3);
                    }
                }
            }
            Pair pairCreate = Pair.create(ld5.A00, Boolean.valueOf(z));
            LDE lde = this.A00;
            if (lde != null) {
                lde.A00(ld5);
                LDF ldf = new LDF(this, ld5);
                this.A05 = ldf;
                LDE lde2 = this.A00;
                synchronized (lde2) {
                    interfaceC50491OVd = lde2.A00;
                    lde2.A00 = ldf;
                }
                if (interfaceC50491OVd == null) {
                    lde2.A01.D1s(lde2);
                }
            }
            return pairCreate;
        } catch (Throwable th) {
            LDE lde3 = this.A00;
            if (lde3 != null) {
                LD5 ld52 = this.A07;
                lde3.A00(ld52);
                LDF ldf2 = new LDF(this, ld52);
                this.A05 = ldf2;
                LDE lde4 = this.A00;
                synchronized (lde4) {
                    InterfaceC50491OVd interfaceC50491OVd2 = lde4.A00;
                    lde4.A00 = ldf2;
                    if (interfaceC50491OVd2 == null) {
                        lde4.A01.D1s(lde4);
                    }
                }
            }
            throw th;
        }
    }

    public void A05() {
        HTZ htz;
        int i;
        C118825ig c118825igA02;
        HYP hypA04;
        this.A03 = true;
        Object obj = this.A08.A07;
        if ((obj instanceof HTZ) && (htz = (HTZ) obj) != null) {
            if (htz.A05 != 13647) {
                i = LFN.A07(htz) ? 44 : 48;
            }
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(i);
            if (interfaceC44543KyPAnO != null) {
                C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                LD5 ld5 = this.A07;
                C36768Hcy c36768Hcy = ld5.A01;
                C44871L9k c44871L9kA0Z = AbstractC44810L6p.A0Z(c36443HSzA0Y, c36768Hcy != null ? c36768Hcy.A02() : null);
                C36768Hcy c36768Hcy2 = ld5.A01;
                if (c36768Hcy2 != null && (hypA04 = HYL.A04((c118825igA02 = c36768Hcy2.A02()))) != null) {
                    AbstractC36766Hcw.A01(hypA04.A06, c118825igA02, c44871L9kA0Z, interfaceC44543KyPAnO);
                }
            }
        }
        LDE lde = this.A00;
        if (lde != null) {
            lde.A01.destroy();
        }
        this.A00 = null;
        LD5 ld52 = this.A07;
        C36768Hcy c36768Hcy3 = ld52.A01;
        if (c36768Hcy3 != null) {
            c36768Hcy3.A03();
        }
        ld52.A01 = null;
        ld52.A0A.set(null);
        this.A0D.set(null);
        Iterator it = this.A0F.iterator();
        while (it.hasNext()) {
            ((InterfaceC50443OSw) it.next()).CRd(this);
        }
    }

    public void A06() {
        try {
            InterfaceC50491OVd interfaceC50491OVd = this.A05;
            if (interfaceC50491OVd != null) {
                LDE lde = this.A00;
                if (lde != null) {
                    lde.A00(interfaceC50491OVd);
                }
                this.A05 = null;
            }
        } finally {
            C4D5 c4d5 = this.A01;
            if (c4d5 != null) {
                c4d5.Bdj("BloksSurfaceController_onDestroyView");
            }
        }
    }

    public void A07(Context context, InterfaceC50440OSt interfaceC50440OSt) {
        C4D5 c4d5A00;
        if (this.A01 == null) {
            LGP lgp = this.A06;
            C44890LAj c44890LAj = this.A0E;
            LGO lgo = this.A08;
            boolean z = lgo.A0H;
            int i = lgo.A01;
            int i2 = lgo.A00;
            long j = lgo.A02;
            if (z) {
                c4d5A00 = C70823Nq.A00;
            } else {
                String str = lgo.A09;
                c4d5A00 = C44890LAj.A00(c44890LAj, i, i2, j);
                if (str != null) {
                    c4d5A00.Bia("app_id", str);
                }
                Map map = lgo.A0E;
                if (map != null) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        LDH.A01(c4d5A00, entryA13.getValue(), AnonymousClass001.A0j(entryA13));
                    }
                }
                for (C47898Mq8 c47898Mq8 : lgo.A0D) {
                    c4d5A00.Bia("app_id", c47898Mq8.A01);
                    BR6 br6 = c47898Mq8.A00;
                    c4d5A00.Bib("is_bloks_initialized", br6.A02);
                    c4d5A00.Bim("install_bloks_start_point", br6.A01);
                    c4d5A00.Bim("install_bloks_end_point", br6.A00);
                }
            }
            this.A01 = c4d5A00;
            c4d5A00.Bim("surface_core_created_at", lgp.A00);
        }
        C4D5 c4d5 = this.A01;
        LGO lgo2 = this.A08;
        String str2 = lgo2.A09;
        if (str2 == null || lgo2.A0I) {
            c4d5.A7e("initial_content_step");
        } else {
            c4d5.A7P("bloks_query", TimeUnit.SECONDS, lgo2.A03);
        }
        if (this.A00 == null && !lgo2.A0I && str2 != null) {
            HashMap map2 = lgo2.A0C;
            String str3 = lgo2.A0A;
            LG2 lg2A01 = (HY0.A0D == null ? HY0.A00() : HY0.A0D).A01();
            ENY enyA00 = lg2A01.A01.A00(context, str2, str3, map2, 0L);
            ((LDP) lg2A01.A00).put(enyA00.A03(), enyA00);
            this.A00 = new LDE(C84233vo.A05.A04(context, enyA00));
        }
        this.A07.A0A.set(new LD3(this, interfaceC50440OSt, c4d5));
    }

    @Override // p000X.InterfaceC44569Kyp
    public void A7V(InterfaceC50443OSw interfaceC50443OSw) {
        this.A0F.add(interfaceC50443OSw);
    }

    @Override // p000X.InterfaceC44569Kyp
    public Context AZ5() {
        return this.A07.A02;
    }

    @Override // p000X.InterfaceC44569Kyp
    public C118825ig Abs() {
        C36768Hcy c36768Hcy = this.A07.A01;
        if (c36768Hcy != null) {
            return c36768Hcy.A02();
        }
        return null;
    }

    @Override // p000X.InterfaceC44569Kyp
    public Integer AgB() {
        return null;
    }

    @Override // p000X.InterfaceC44569Kyp
    public String BC8() {
        return this.A08.A0B;
    }
}
