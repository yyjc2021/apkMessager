package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.8kP */
/* loaded from: classes5.dex */
public class C183548kP implements C4EC {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public final C48992Ea A06;
    public final LinkedHashMap A07;
    public final int A08;

    public C183548kP(C48992Ea c48992Ea, int i, int i2) {
        this.A08 = i;
        this.A03 = i2;
        if (i2 <= 0) {
            throw AnonymousClass001.A0L(AnonymousClass000.A00(248));
        }
        this.A07 = new LinkedHashMap(0, 0.75f, true);
        this.A06 = c48992Ea;
    }

    @NeverInline
    public static final int A00(C183548kP c183548kP, Object obj, Object obj2) {
        int iA04 = c183548kP.A04(obj, obj2);
        if (iA04 >= 0) {
            return iA04;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(182));
        sbA0k.append(obj);
        sbA0k.append('=');
        throw AnonymousClass001.A0P(AnonymousClass001.A0b(obj2, sbA0k));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x002e A[Catch: all -> 0x0068, TryCatch #0 {, blocks: (B:37:0x0005, B:51:0x0028, B:56:0x0062, B:53:0x002e, B:55:0x0034), top: B:60:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0062 A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #0 {, blocks: (B:37:0x0005, B:51:0x0028, B:56:0x0062, B:53:0x002e, B:55:0x0034), top: B:60:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(int i, int i2) {
        LinkedHashMap linkedHashMap;
        int size;
        C03R c03rA17;
        Object obj;
        A03(this, i);
        synchronized (this) {
            linkedHashMap = this.A07;
            size = linkedHashMap.size();
        }
        if (size > i2) {
            int i3 = 0;
            do {
                synchronized (this) {
                    if (i3 >= 0) {
                        if (linkedHashMap.size() > i2) {
                            if (linkedHashMap.isEmpty()) {
                                c03rA17 = new C03R(null, null);
                            } else {
                                Map.Entry entry = (Map.Entry) C18N.A0o(AnonymousClass001.A10(linkedHashMap));
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                linkedHashMap.remove(key);
                                int iA00 = this.A01 - A00(this, key, value);
                                this.A01 = iA00;
                                A02(this, iA00);
                                this.A00++;
                                i3++;
                                c03rA17 = C18N.A17(key, value);
                            }
                        }
                    }
                }
                Object obj2 = c03rA17.first;
                obj = c03rA17.second;
                if (obj2 == null) {
                    break;
                }
            } while (obj != null);
            this.A06.A03(C0RG.A00, i3, 0L);
        }
    }

    public static final void A02(C183548kP c183548kP, int i) {
        int size;
        C48992Ea c48992Ea = c183548kP.A06;
        long j = i;
        Integer num = C0RG.A0C;
        if (C48992Ea.A01(c48992Ea)) {
            ((AbstractC63452u2) c48992Ea.A01.get()).A07(c48992Ea.A02(num), j);
        }
        synchronized (c183548kP) {
            size = c183548kP.A07.size();
        }
        long j2 = size;
        Integer num2 = C0RG.A0N;
        if (C48992Ea.A01(c48992Ea)) {
            ((AbstractC63452u2) c48992Ea.A01.get()).A07(c48992Ea.A02(num2), j2);
        }
    }

    public static final void A03(C183548kP c183548kP, int i) {
        int i2;
        C03R c03rA17;
        Object obj;
        synchronized (c183548kP) {
            i2 = c183548kP.A01;
        }
        if (i2 > i) {
            int i3 = 0;
            do {
                synchronized (c183548kP) {
                    int i4 = c183548kP.A01;
                    if (i4 >= 0) {
                        LinkedHashMap linkedHashMap = c183548kP.A07;
                        if (!linkedHashMap.isEmpty() || i4 == 0) {
                            if ((i3 < 0 || i4 > i) && !linkedHashMap.isEmpty()) {
                                Map.Entry entry = (Map.Entry) C18N.A0o(AnonymousClass001.A10(linkedHashMap));
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                linkedHashMap.remove(key);
                                int iA00 = c183548kP.A01 - A00(c183548kP, key, value);
                                c183548kP.A01 = iA00;
                                A02(c183548kP, iA00);
                                c183548kP.A00++;
                                i3++;
                                c03rA17 = C18N.A17(key, value);
                            } else {
                                c03rA17 = new C03R(null, null);
                            }
                        }
                    }
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0Z(AnonymousClass001.A0Y(c183548kP), AnonymousClass000.A00(162)));
                }
                Object obj2 = c03rA17.first;
                obj = c03rA17.second;
                if (obj2 == null) {
                    break;
                }
            } while (obj != null);
            c183548kP.A06.A03(C0RG.A00, i3, 0L);
        }
    }

    public int A04(Object obj, Object obj2) {
        return 1;
    }

    public final Object A05(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0R(AnonymousClass000.A00(136));
        }
        synchronized (this) {
            Object obj2 = this.A07.get(obj);
            if (obj2 != null) {
                this.A02++;
                C48992Ea.A00(this.A06, C0RG.A00, 1L);
                return obj2;
            }
            this.A04++;
            C48992Ea.A00(this.A06, C0RG.A01, 1L);
            return null;
        }
    }

    public final void A06(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0R(AnonymousClass000.A00(245));
        }
        synchronized (this) {
            this.A05++;
            this.A01 += A00(this, obj, obj2);
            Object objPut = this.A07.put(obj, obj2);
            if (objPut != null) {
                this.A01 -= A00(this, obj, objPut);
            }
            A02(this, this.A01);
        }
        A01(this.A03, this.A08);
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        int size;
        C24750yX.A0G(c4k0, 0);
        if (c4k0 != C4K0.A02) {
            double d = 1.0d - c4k0.mSuggestedTrimRatio;
            synchronized (this) {
                size = this.A07.size();
            }
            A01(Integer.MAX_VALUE, (int) (d * size));
        }
    }

    public synchronized String toString() {
        String strLocaleSafe;
        int i = this.A02;
        int i2 = this.A04;
        int i3 = i2 + i;
        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(AnonymousClass000.A00(177), Integer.valueOf(this.A03), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3 != 0 ? (i * 100) / i3 : 0));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }
}
