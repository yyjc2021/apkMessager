package p000X;

import com.google.common.cache.LocalCache$Segment;

/* renamed from: X.2s8 */
/* loaded from: classes2.dex */
public final class C62382s8 extends C1Ws {

    /* renamed from: $t */
    public final int f158$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C62382s8(int i) {
        String str;
        int i2;
        this.f158$t = i;
        switch (i) {
            case 0:
                str = "STRONG";
                i2 = 0;
                break;
            case 1:
                str = "STRONG_ACCESS";
                i2 = 1;
                break;
            case 2:
                str = "STRONG_WRITE";
                i2 = 2;
                break;
            case 3:
                str = "STRONG_ACCESS_WRITE";
                i2 = 3;
                break;
            case 4:
                str = "WEAK";
                i2 = 4;
                break;
            case 5:
                str = "WEAK_ACCESS";
                i2 = 5;
                break;
            case 6:
                str = "WEAK_WRITE";
                i2 = 6;
                break;
            default:
                str = "WEAK_ACCESS_WRITE";
                i2 = 7;
                break;
        }
        super(str, i2);
    }

    @Override // p000X.C1Ws
    public AnonymousClass441 A01(LocalCache$Segment segment, AnonymousClass441 key, Object hash, int next) {
        switch (this.f158$t) {
            case 0:
                return new C90184Ir(key, hash, next);
            case 1:
                C56612g8 c56612g8 = new C56612g8(key, hash, next);
                c56612g8.A02 = Long.MAX_VALUE;
                EnumC54762cJ enumC54762cJ = EnumC54762cJ.A01;
                c56612g8.A00 = enumC54762cJ;
                c56612g8.A01 = enumC54762cJ;
                return c56612g8;
            case 2:
                C5RH c5rh = new C5RH(key, hash, next);
                c5rh.A02 = Long.MAX_VALUE;
                EnumC54762cJ enumC54762cJ2 = EnumC54762cJ.A01;
                c5rh.A00 = enumC54762cJ2;
                c5rh.A01 = enumC54762cJ2;
                return c5rh;
            case 3:
                C54722cF c54722cF = new C54722cF(key, hash, next);
                c54722cF.A04 = Long.MAX_VALUE;
                EnumC54762cJ enumC54762cJ3 = EnumC54762cJ.A01;
                c54722cF.A00 = enumC54762cJ3;
                c54722cF.A02 = enumC54762cJ3;
                c54722cF.A05 = Long.MAX_VALUE;
                c54722cF.A01 = enumC54762cJ3;
                c54722cF.A03 = enumC54762cJ3;
                return c54722cF;
            case 4:
                return new C74623bU(key, hash, segment.keyReferenceQueue, next);
            case 5:
                C37T c37t = new C37T(key, hash, segment.keyReferenceQueue, next);
                c37t.A02 = Long.MAX_VALUE;
                EnumC54762cJ enumC54762cJ4 = EnumC54762cJ.A01;
                c37t.A00 = enumC54762cJ4;
                c37t.A01 = enumC54762cJ4;
                return c37t;
            case 6:
                C37U c37u = new C37U(key, hash, segment.keyReferenceQueue, next);
                c37u.A02 = Long.MAX_VALUE;
                EnumC54762cJ enumC54762cJ5 = EnumC54762cJ.A01;
                c37u.A00 = enumC54762cJ5;
                c37u.A01 = enumC54762cJ5;
                return c37u;
            default:
                C37V c37v = new C37V(key, hash, segment.keyReferenceQueue, next);
                c37v.A04 = Long.MAX_VALUE;
                EnumC54762cJ enumC54762cJ6 = EnumC54762cJ.A01;
                c37v.A00 = enumC54762cJ6;
                c37v.A02 = enumC54762cJ6;
                c37v.A05 = Long.MAX_VALUE;
                c37v.A01 = enumC54762cJ6;
                c37v.A03 = enumC54762cJ6;
                return c37v;
        }
    }
}
