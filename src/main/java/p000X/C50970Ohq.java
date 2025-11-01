package p000X;

import android.os.SystemClock;
import android.util.LruCache;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ohq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50970Ohq implements InterfaceC56032Rue {
    public C6PD A00;
    public C6PD A01;
    public C52337Pku A02;
    public C52337Pku A03;
    public final WeakReference A04;
    public final C50971Ohr A05;
    public final C50967Ohn A06 = new C50967Ohn(new Object() { // from class: X.Ohs
    }, new C53224Q7x());
    public final HeroPlayerSetting A07;
    public static final AtomicBoolean A09 = AbstractC93744aC.A10();
    public static final LruCache A08 = new LruCache(200);

    /* JADX WARN: Type inference failed for: r2v0, types: [X.Ohs] */
    public C50970Ohq(C118835ih c118835ih, HeroPlayerSetting heroPlayerSetting, Set set) {
        this.A05 = new C50971Ohr(set);
        this.A07 = heroPlayerSetting;
        this.A04 = AbstractC93734aB.A1C(c118835ih);
    }

    private C51087Ojo A00(C52338Pkv c52338Pkv) {
        C52338Pkv c52338Pkv2;
        C52338Pkv c52338Pkv3;
        C6PD c6pd = this.A01;
        if (c6pd == null) {
            c52338Pkv2 = null;
        } else {
            C24750yX.A0G(c6pd.mimeType, 2);
            c52338Pkv2 = new C52338Pkv();
        }
        C6PD c6pd2 = this.A00;
        if (c6pd2 == null) {
            c52338Pkv3 = null;
        } else {
            C24750yX.A0G(c6pd2.mimeType, 2);
            c52338Pkv3 = new C52338Pkv();
        }
        return new C51087Ojo(this.A03, this.A02, c52338Pkv2, c52338Pkv3, c52338Pkv);
    }

    private C51143Okt A01() {
        List list;
        C51141Okp c51141Okp;
        ArrayList arrayListA0v;
        C50967Ohn c50967Ohn = this.A06;
        synchronized (c50967Ohn) {
            if (c50967Ohn.A02 >= 0) {
                AbstractC103564sq.A02("StallTimeCalculation", "Must call .end() first", C18N.A1Z());
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - 1800000;
            while (true) {
                list = c50967Ohn.A09;
                if (!list.isEmpty()) {
                    C51141Okp c51141Okp2 = (C51141Okp) list.get(0);
                    if (c51141Okp2.A01 + c51141Okp2.A00 > jElapsedRealtime) {
                        break;
                    }
                    list.remove(0);
                } else {
                    break;
                }
            }
            c51141Okp = c50967Ohn.A04;
            arrayListA0v = AnonymousClass001.A0v(list);
            if (!arrayListA0v.isEmpty()) {
                Iterator itA0z = C18N.A0z(arrayListA0v);
                while (itA0z.hasNext()) {
                    itA0z.next();
                }
                C24750yX.A0C(arrayListA0v.get(0));
            }
        }
        C52340Pkx c52340Pkx = new C52340Pkx();
        C52339Pkw c52339Pkw = c51141Okp != null ? new C52339Pkw() : null;
        LinkedList linkedListA11 = C18N.A11();
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            it.next();
            linkedListA11.add(new C52339Pkw());
        }
        return new C51143Okt(c52339Pkw, c52340Pkx, linkedListA11);
    }

    private Integer A02(C6JP c6jp, Integer num) {
        C118835ih c118835ih = (C118835ih) this.A04.get();
        C132016Je c132016Je = c118835ih != null ? c118835ih.A0H.A07 : null;
        if (c132016Je != null) {
            int iOrdinal = c132016Je.A0R.A08.ordinal();
            if (iOrdinal == 2) {
                return C0RG.A0N;
            }
            if (iOrdinal == 0) {
                return C0RG.A01;
            }
            if (iOrdinal == 1) {
                return C0RG.A0C;
            }
        } else {
            if (c6jp != null) {
                try {
                    num = AbstractC132046Ji.A00(c6jp.A0e);
                    return num;
                } catch (IllegalArgumentException | NullPointerException unused) {
                }
            }
            if (num != null) {
                return num;
            }
        }
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bq5(int i) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void BqF(C6PD c6pd) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Bw5(String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bz2(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bzc(long j, String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C1s(C6PD c6pd, String str, List list, long j, boolean z) {
        A02(null, null);
        String str2 = c6pd.mimeType;
        if (str2 != null) {
            boolean zA1N = AnonymousClass001.A1N(str2.contains("video") ? 1 : 0);
            boolean z2 = str2.contains("audio");
            if (zA1N || z2) {
                C24750yX.A0G(c6pd.mimeType, 2);
                C51087Ojo c51087OjoA00 = A00(new C52338Pkv());
                this.A04.get();
                this.A05.A06(new P5Y(c51087OjoA00));
                if (zA1N) {
                    this.A01 = c6pd;
                }
                if (z2) {
                    this.A00 = c6pd;
                }
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C29() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6f() {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6v(String str, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C93(String str, byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C99(C53407QFy c53407QFy) {
        this.A04.get();
        C24750yX.A0G(c53407QFy, 1);
        C51822P5b c51822P5b = new C51822P5b(null);
        c51822P5b.A00 = c53407QFy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05.A04(c51822P5b);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CAC(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBO(String str, long j, long j2, long j3, long j4) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBn(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBo(String str, byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CBt(C52648Pqw c52648Pqw) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CFU(Object obj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHB(byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CHI(byte[] bArr) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CJb(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKU() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        A02(c6jp, null);
        AbstractC165637oT.A1P(c6jp, c6jq, c53860QhX);
        C24750yX.A0G(str, 5);
        C51825P5e c51825P5e = new C51825P5e(null);
        c51825P5e.A03 = c6jp;
        c51825P5e.A02 = c6jq;
        c51825P5e.A00 = qxj;
        c51825P5e.A01 = c53860QhX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05.A01(c51825P5e);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKg(EnumC116725e8 enumC116725e8) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKn(C6JP c6jp, float f, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CLy(long j, String str) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CM7() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CSj(long j, String str) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CX8(QXJ qxj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CXM(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CaF(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        this.A06.A01();
        C51143Okt c51143OktA01 = A01();
        A02(null, A02(c6jp, null));
        this.A05.A00(new C51166OlI(c6jp, c51143OktA01, str, str3));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        C118835ih c118835ih = (C118835ih) this.A04.get();
        if (c118835ih != null) {
            c118835ih.A0E();
        }
        C51143Okt c51143Okt = new C51143Okt(null, new C52340Pkx(), Collections.emptyList());
        A02(null, num);
        C51821P5a c51821P5a = new C51821P5a(A00(null));
        c51821P5a.A00 = c51143Okt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05.A02(c51821P5a);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdY(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
        C118835ih c118835ih = (C118835ih) this.A04.get();
        if (c118835ih != null) {
            c118835ih.A0E();
        }
        C51143Okt c51143Okt = new C51143Okt(null, new C52340Pkx(), Collections.emptyList());
        A02(null, num);
        C51824P5d c51824P5d = new C51824P5d(A00(null));
        c51824P5d.A00 = c6jp;
        c51824P5d.A01 = c51143Okt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05.A03(c51824P5d);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdm(C6JP c6jp) {
        C132016Je c132016Je;
        String str;
        A09.compareAndSet(false, true);
        WeakReference weakReference = this.A04;
        C118835ih c118835ih = (C118835ih) weakReference.get();
        long jA0E = c118835ih != null ? c118835ih.A0E() : -1L;
        C50967Ohn c50967Ohn = this.A06;
        c50967Ohn.A00();
        synchronized (c50967Ohn) {
            if (jA0E == -1) {
                if (c50967Ohn.A02 < 0) {
                    c50967Ohn.A02 = SystemClock.elapsedRealtime();
                }
            } else if (c50967Ohn.A02 < 0) {
                c50967Ohn.A02 = SystemClock.elapsedRealtime();
            }
        }
        C118835ih c118835ih2 = (C118835ih) weakReference.get();
        if (c118835ih2 != null && (c132016Je = c118835ih2.A0H.A07) != null && (str = c132016Je.A0R.A0K) != null) {
            LruCache lruCache = A08;
            synchronized (lruCache) {
                lruCache.get(str);
            }
        }
        A02(null, null);
        weakReference.get();
        this.A05.A07(new P5Z(null));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdn() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdo(int i, int i2, float f) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        C132016Je c132016Je;
        String str8;
        boolean z3;
        C118835ih c118835ih = (C118835ih) this.A04.get();
        if (c118835ih == null || (c132016Je = c118835ih.A0H.A07) == null || (str8 = c132016Je.A0R.A0K) == null) {
            return;
        }
        this.A06.A01();
        C51143Okt c51143OktA01 = A01();
        LruCache lruCache = A08;
        synchronized (lruCache) {
            z3 = lruCache.get(str8) == null;
            lruCache.put(str8, str8);
        }
        A02(c6jp, null);
        C51087Ojo c51087OjoA00 = A00(null);
        if (z3) {
            this.A05.A08(new C51144Oku(c6jq, c6jp, c51087OjoA00, c51143OktA01));
        } else {
            this.A05.A09(new OlO(c6jq, c6jp, c51087OjoA00, c51143OktA01));
        }
        C24750yX.A0G(C0RG.A00, 2);
        this.A03 = new C52337Pku();
        C24750yX.A0G(C0RG.A01, 2);
        this.A02 = new C52337Pku();
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Cdy(C6JP c6jp) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CeX(boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cei(C53860QhX c53860QhX) {
        this.A04.get();
        C24750yX.A0G(c53860QhX, 1);
        C51823P5c c51823P5c = new C51823P5c(null);
        c51823P5c.A00 = c53860QhX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05.A05(c51823P5c);
    }
}
