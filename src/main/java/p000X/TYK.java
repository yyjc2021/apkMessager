package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYK implements InterfaceC60157UBm {
    public TM9 A00;

    /* JADX WARN: Removed duplicated region for block: B:62:0x007d  */
    @Override // p000X.InterfaceC60157UBm
    /* renamed from: A00, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C58579TYa DKI(InterfaceC60042U5c interfaceC60042U5c) {
        TM9 tm9 = this.A00;
        C56373S3s c56373S3s = tm9.A01;
        int i = c56373S3s.A01;
        int i2 = i + 2;
        C56372S3r c56372S3r = new C56372S3r();
        c56372S3r.A01 = i2 == 0 ? S1T.A00 : new int[i2];
        C56373S3s c56373S3s2 = new C56373S3s(i);
        int[] iArr = c56373S3s.A02;
        Object[] objArr = c56373S3s.A04;
        long[] jArr = c56373S3s.A03;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i3, length);
                    for (int i4 = 0; i4 < iA09; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i3 << 3) + i4;
                            int i6 = iArr[i5];
                            AbstractC57119Sem abstractC57119Sem = (AbstractC57119Sem) objArr[i5];
                            c56372S3r.A02(i6);
                            AbstractC57330SlU abstractC57330SlU = (AbstractC57330SlU) ((TYT) interfaceC60042U5c).A01.invoke(abstractC57119Sem.A01);
                            U7H u7h = abstractC57119Sem.A00;
                            C57309Skx c57309Skx = new C57309Skx();
                            c57309Skx.A00 = abstractC57330SlU;
                            c57309Skx.A01 = u7h;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c56373S3s2.A06(i6, c57309Skx);
                        }
                        j >>= 8;
                    }
                    if (iA09 != 8) {
                        break;
                    }
                    if (i3 == length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        if (!c56373S3s.A03(0)) {
            int i7 = c56372S3r.A00;
            if (0 > i7) {
                THX.A01("Index must be between 0 and size");
                throw C0RU.createAndThrow();
            }
            C56372S3r.A00(c56372S3r, i7 + 1);
            int[] iArr2 = c56372S3r.A01;
            int i8 = c56372S3r.A00;
            if (0 != i8) {
                C14O.A0N(iArr2, iArr2, 1, 0, i8);
            }
            iArr2[0] = 0;
            c56372S3r.A00++;
        }
        int i9 = tm9.A00;
        if (!c56373S3s.A03(i9)) {
            c56372S3r.A02(i9);
        }
        int i10 = c56372S3r.A00;
        if (i10 != 0) {
            int[] iArr3 = c56372S3r.A01;
            C24750yX.A0G(iArr3, 0);
            Arrays.sort(iArr3, 0, i10);
        }
        int i11 = tm9.A00;
        U7H u7h2 = T9I.A01;
        C58579TYa c58579TYa = new C58579TYa();
        c58579TYa.A01 = c56372S3r;
        c58579TYa.A02 = c56373S3s2;
        c58579TYa.A00 = i11;
        c58579TYa.A04 = u7h2;
        c58579TYa.A08 = T9A.A02;
        float[] fArr = T9A.A01;
        c58579TYa.A07 = fArr;
        c58579TYa.A05 = fArr;
        c58579TYa.A06 = fArr;
        c58579TYa.A03 = T9A.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58579TYa;
    }
}
