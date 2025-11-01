package p000X;

import android.util.LruCache;
import redex.C$StoreFenceHelper;

/* renamed from: X.11r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C255511r implements InterfaceC255011m {
    public long A00;
    public LruCache A01;
    public C07900Ct A02;
    public C255211o A03;
    public Long A04;
    public String A05;
    public Long A06;

    @Override // p000X.InterfaceC255011m
    public void CNE(long j, String str, int i) {
        A01(str, null, i, j, true);
    }

    @Override // p000X.InterfaceC255011m
    public void CNI(long j, String str, int i, String str2) {
        A01(str, str2, i, j, false);
    }

    @Override // p000X.InterfaceC255011m
    public void CNJ(long j, String str, int i) {
        A01(str, null, i, j, false);
    }

    private void A00(long j, String str, String str2) {
        Long l = this.A06;
        if (l != null) {
            this.A03.A09(Long.valueOf(System.currentTimeMillis() - l.longValue()), str, str2, j, this.A00);
            this.A06 = null;
        }
    }

    private void A01(String str, String str2, int i, long j, boolean z) {
        LruCache lruCache = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        C255411q c255411q = (C255411q) lruCache.get(numValueOf);
        if (c255411q != null) {
            long j2 = c255411q.A01;
            if (j2 == 0 || z) {
                lruCache.remove(numValueOf);
            }
            this.A03.A0F(str, c255411q.A03, str2, j, j2, c255411q.A00, System.currentTimeMillis() - c255411q.A02, z);
        }
    }

    @Override // p000X.InterfaceC255011m
    public void AOe(long j, String str) {
        this.A00 = 0L;
        Long l = this.A04;
        if (l != null) {
            C255211o c255211o = this.A03;
            String str2 = this.A05;
            c255211o.A0C(str, str2, j, System.currentTimeMillis() - l.longValue(), AnonymousClass001.A1T(str2));
            this.A04 = null;
            this.A05 = null;
        }
    }

    @Override // p000X.InterfaceC255011m
    public void CND(String str, String str2, byte[] bArr, int i, long j) {
        this.A03.A08(Long.valueOf(i), Long.valueOf(bArr.length), str, str2, j);
    }

    @Override // p000X.InterfaceC255011m
    public void CvS(String str, byte[] bArr, int i, int i2) {
        LruCache lruCache = this.A01;
        Integer numValueOf = Integer.valueOf(i2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long length = bArr.length;
        C255411q c255411q = new C255411q();
        c255411q.A02 = jCurrentTimeMillis;
        c255411q.A03 = str;
        c255411q.A00 = length;
        c255411q.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lruCache.put(numValueOf, c255411q);
    }

    @Override // p000X.InterfaceC255011m
    public void BxM(long j, String str, String str2) {
        A00(j, str, str2);
    }

    @Override // p000X.InterfaceC255011m
    public void BxO(long j, String str) {
        this.A04 = AnonymousClass002.A06();
        A00(j, str, null);
    }

    @Override // p000X.InterfaceC255011m
    public void connect() {
        this.A06 = AnonymousClass002.A06();
        this.A00++;
    }

    @Override // p000X.InterfaceC255011m
    public void CyU(String str) {
        this.A05 = str;
    }
}
