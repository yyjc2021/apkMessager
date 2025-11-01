package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.TyF */
/* loaded from: classes11.dex */
public final class C59823TyF implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3436$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C59823TyF(int i, int i2, Object obj, Object obj2) {
        this.f3436$t = i2;
        this.A01 = obj2;
        this.A00 = i;
        this.A02 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00a8  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        switch (this.f3436$t) {
            case 0:
                S62 s62 = (S62) this.A01;
                int i = this.A00;
                TUX tux = (TUX) this.A02;
                AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
                int iAtu = s62.A00.A03.Atu();
                int i2 = 0;
                if (iAtu < 0) {
                    iAtu = 0;
                }
                if (iAtu > i) {
                    iAtu = i;
                }
                int i3 = -iAtu;
                int i4 = i3;
                if (s62.A01) {
                    i4 = 0;
                    i2 = i3;
                }
                abstractC58758TcA.A00 = true;
                AbstractC58758TcA.A02(abstractC58758TcA, tux, T8W.A01, i4, i2);
                C0Es c0Es = C0Es.A00;
                abstractC58758TcA.A00 = false;
                return c0Es;
            case 1:
                C58610TZj c58610TZj = (C58610TZj) this.A01;
                int i5 = this.A00;
                C56375S3u c56375S3u = (C56375S3u) this.A02;
                U96 u96 = (U96) obj;
                if (c58610TZj.A00 == i5 && C24750yX.areEqual(c56375S3u, c58610TZj.A02) && (u96 instanceof C58604TZc)) {
                    long[] jArr = c56375S3u.A03;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr[i6];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA09 = AbstractC56224RyX.A09(i6, length);
                                for (int i7 = 0; i7 < iA09; i7++) {
                                    if ((255 & j) < 128) {
                                        int i8 = (i6 << 3) + i7;
                                        Object obj2 = c56375S3u.A04[i8];
                                        if (c56375S3u.A02[i8] != i5) {
                                            C58604TZc c58604TZc = (C58604TZc) u96;
                                            C42121sv c42121sv = c58604TZc.A05;
                                            AbstractC58544TNc.A02(c42121sv, obj2, c58610TZj);
                                            if (obj2 instanceof UC0) {
                                                if (!c42121sv.A06(obj2)) {
                                                    AbstractC58544TNc.A00(c58604TZc.A04, obj2);
                                                }
                                                C42121sv c42121sv2 = c58610TZj.A03;
                                                if (c42121sv2 != null) {
                                                    c42121sv2.A0A(obj2);
                                                }
                                            }
                                            c56375S3u.A01--;
                                            long[] jArr2 = c56375S3u.A03;
                                            C18Q.A0c(jArr2, i8, ((THL) c56375S3u).A00, C18Q.A05(jArr2, i8));
                                            c56375S3u.A04[i8] = null;
                                        }
                                    }
                                    j >>= 8;
                                }
                                if (iA09 != 8) {
                                    break;
                                } else if (i6 == length) {
                                    break;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                C25437Bwb.A05((C41681s6) this.A01, (C26993Cmv) this.A02, this.A00);
                break;
        }
        return C0Es.A00;
    }
}
