package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3vK */
/* loaded from: classes3.dex */
public final class C84003vK {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final C273418w A04;

    public C84003vK() {
        C273418w c273418wA00 = C273518x.A00(131089);
        this.A04 = c273418wA00;
        if (((MobileConfigUnsafeContext) ((C4A5) c273418wA00.A00.get())).Ac4(72339069020864525L)) {
            C4A5 c4a5 = (C4A5) this.A04.A00.get();
            C1DO c1do = C1DO.A07;
            this.A02 = C18N.A1V(c1do, c4a5, 72339069016473600L);
            this.A03 = C18N.A1V(c1do, (C4A5) this.A04.A00.get(), 72339069016932355L);
            this.A00 = C18N.A1V(c1do, A00(c1do, this, (C4A5) this.A04.A00.get(), 72339069016801281L), 72339069016866818L);
            this.A01 = C18N.A1V(c1do, A00(c1do, this, A00(c1do, this, A00(c1do, this, A00(c1do, this, A00(c1do, this, A00(c1do, this, A00(c1do, this, A00(c1do, this, A00(c1do, this, (C4A5) this.A04.A00.get(), 72339069019291652L), 72339069019357189L), 72339069019422726L), 72339069019488263L), 72339069019553800L), 72339593000978622L), 72339593001306304L), 72340035382284360L), 72339593001437377L), 72339593001502914L);
        }
    }

    @NeverInline
    public static C4A5 A00(C1DO c1do, C84003vK c84003vK, Object obj, long j) {
        ((MobileConfigUnsafeContext) obj).AcD(c1do, j);
        return (C4A5) c84003vK.A04.A00.get();
    }
}
