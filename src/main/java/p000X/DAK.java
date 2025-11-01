package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DAK {
    public D5U A00;
    public KQA A01;
    public boolean A02;
    public boolean A03;
    public final Handler A04;
    public final D5W A05;
    public final C27078CoV A06;
    public final Runnable A07;
    public final Map A08;

    public /* synthetic */ DAK(Handler handler, D5W d5w, C27078CoV c27078CoV, DefaultConstructorMarker defaultConstructorMarker, int i) {
        D5W d5w2 = new D5W(null, 0.0f, 0, 63, 0L, 0L, false, false);
        C27078CoV c27078CoV2 = new C27078CoV();
        c27078CoV2.A00 = d5w2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Handler handlerA09 = AnonymousClass001.A09();
        this.A05 = d5w2;
        this.A06 = c27078CoV2;
        this.A04 = handlerA09;
        this.A08 = C18N.A10();
        C18170lm c18170lm = C18170lm.A00;
        boolean zA1a = AbstractC22357AkI.A1a(c18170lm);
        D5U d5u = new D5U();
        d5u.A00 = null;
        d5u.A01 = null;
        d5u.A02 = c18170lm;
        d5u.A03 = zA1a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = d5u;
        this.A07 = new RunnableC28674Dex(this);
    }

    private final void A00() {
        C27320Csa c27320Csa;
        KQA kqa = this.A01;
        if (kqa != null && (c27320Csa = (C27320Csa) this.A08.get(kqa)) != null) {
            c27320Csa.A01.A02();
        }
        this.A01 = null;
        D5U d5u = this.A00;
        this.A00 = D5U.A00(null, d5u.A01, d5u.A02, d5u.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005d, B:16:0x0065, B:18:0x006b, B:20:0x007d, B:22:0x0083, B:23:0x0087, B:24:0x0093, B:26:0x0099, B:28:0x00a3, B:29:0x00a7, B:31:0x00ad, B:33:0x00b9, B:35:0x00c1, B:37:0x00cc, B:39:0x00d4, B:41:0x00da, B:45:0x00ee, B:42:0x00e7, B:44:0x00eb, B:46:0x00f2, B:47:0x00fa, B:49:0x0100, B:51:0x0112, B:53:0x0118, B:54:0x011c, B:56:0x0126, B:58:0x012a, B:60:0x0130, B:62:0x0134, B:63:0x0137, B:64:0x013b, B:66:0x0141), top: B:74:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0134 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005d, B:16:0x0065, B:18:0x006b, B:20:0x007d, B:22:0x0083, B:23:0x0087, B:24:0x0093, B:26:0x0099, B:28:0x00a3, B:29:0x00a7, B:31:0x00ad, B:33:0x00b9, B:35:0x00c1, B:37:0x00cc, B:39:0x00d4, B:41:0x00da, B:45:0x00ee, B:42:0x00e7, B:44:0x00eb, B:46:0x00f2, B:47:0x00fa, B:49:0x0100, B:51:0x0112, B:53:0x0118, B:54:0x011c, B:56:0x0126, B:58:0x012a, B:60:0x0130, B:62:0x0134, B:63:0x0137, B:64:0x013b, B:66:0x0141), top: B:74:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(DAK dak) {
        KQA kqa;
        String str;
        if (dak.A02) {
            try {
                if (dak.A03) {
                    D5U d5u = dak.A00;
                    dak.A00 = D5U.A00(d5u.A00, d5u.A01, C18170lm.A00, d5u.A03);
                    dak.A03 = false;
                }
                Map map = dak.A08;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    C27320Csa c27320Csa = (C27320Csa) entryA13.getValue();
                    if (AbstractC165627oS.A1Y(c27320Csa.A00)) {
                        AbstractC22356AkH.A1V(key, c27320Csa, arrayListA0t);
                    }
                }
                Map mapA08 = C05A.A08(arrayListA0t);
                C27078CoV c27078CoV = dak.A06;
                D5U d5u2 = dak.A00;
                C24750yX.A0G(d5u2, 1);
                D5W d5w = c27078CoV.A00;
                Set set = d5u2.A02;
                if (set.size() < d5w.A01) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Iterator itA122 = AnonymousClass001.A12(mapA08);
                    while (itA122.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                        String str2 = ((C27320Csa) entryA132.getValue()).A03.A04.A0A;
                        if (str2 != null && str2.length() != 0) {
                            AbstractC93754aD.A1P(linkedHashMapA10, entryA132);
                        }
                    }
                    Set setKeySet = linkedHashMapA10.keySet();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj : setKeySet) {
                        if (!set.contains(obj)) {
                            arrayListA0t2.add(obj);
                        }
                    }
                    if (arrayListA0t2.isEmpty() || (kqa = (KQA) AbstractC12100Xa.A0V(AbstractC12100Xa.A0l(arrayListA0t2))) == null) {
                        if (dak.A01 != null) {
                            dak.A00();
                        } else {
                            LinkedHashMap linkedHashMapA102 = C18N.A10();
                            Iterator itA123 = AnonymousClass001.A12(mapA08);
                            while (itA123.hasNext()) {
                                Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                                String str3 = ((C27320Csa) entryA133.getValue()).A03.A04.A0A;
                                if (str3 != null && str3.length() != 0) {
                                    AbstractC93754aD.A1P(linkedHashMapA102, entryA133);
                                }
                            }
                            Set setKeySet2 = linkedHashMapA102.keySet();
                            if (!setKeySet2.isEmpty()) {
                                if (!(setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
                                    Iterator it = setKeySet2.iterator();
                                    while (it.hasNext()) {
                                        if (!dak.A00.A02.contains(it.next())) {
                                            break;
                                        }
                                    }
                                    if (!dak.A03) {
                                        dak.A03 = true;
                                    }
                                } else if (!dak.A03) {
                                }
                            }
                        }
                    } else if (!kqa.equals(dak.A01)) {
                        dak.A00();
                        C27320Csa c27320Csa2 = (C27320Csa) map.get(kqa);
                        if (c27320Csa2 != null && (str = c27320Csa2.A03.A04.A0A) != null && str.length() != 0) {
                            dak.A04.postDelayed(new RunnableC28838Dhb(dak, kqa, c27320Csa2), 100L);
                        }
                    }
                }
                A02(dak);
            } catch (Exception e) {
                C18960nH.A0H("AiHomeAutoplayCoordinator", "Error during autoplay measurement and update", e);
                A02(dak);
            }
        }
    }

    @NeverInline
    public static final void A02(DAK dak) {
        if (dak.A02) {
            dak.A04.postDelayed(dak.A07, 200L);
        }
    }

    public final void A03(KQA kqa) {
        C24750yX.A0G(kqa, 0);
        Map map = this.A08;
        map.remove(kqa);
        if (C24750yX.areEqual(this.A01, kqa)) {
            this.A01 = null;
            D5U d5u = this.A00;
            this.A00 = D5U.A00(null, d5u.A01, d5u.A02, d5u.A03);
        }
        D5U d5u2 = this.A00;
        this.A00 = D5U.A00(d5u2.A00, d5u2.A01, AbstractC061104s.A03(kqa, d5u2.A02), d5u2.A03);
        if (map.isEmpty()) {
            this.A02 = false;
            this.A04.removeCallbacks(this.A07);
        }
    }

    public DAK() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }
}
