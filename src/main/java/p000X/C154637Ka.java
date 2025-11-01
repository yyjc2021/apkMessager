package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154637Ka extends C1H4 {
    public FbUserSession A00;
    public C59S A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8 A[PHI: r16
      0x00e8: PHI (r16v1 boolean) = (r16v0 boolean), (r16v4 boolean) binds: [B:26:0x00e2, B:28:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f0 A[PHI: r16
      0x00f0: PHI (r16v3 boolean) = (r16v1 boolean), (r16v4 boolean) binds: [B:30:0x00ee, B:28:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011e A[PHI: r12
      0x011e: PHI (r12v5 float) = (r12v0 float), (r12v6 float) binds: [B:41:0x011c, B:39:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0121 A[PHI: r12
      0x0121: PHI (r12v4 float) = (r12v0 float), (r12v5 float) binds: [B:41:0x011c, B:43:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012a A[PHI: r0
      0x012a: PHI (r0v38 float) = (r0v29 float), (r0v39 float) binds: [B:49:0x0128, B:47:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0F;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(new C29X(null, new C61672qw(num, 100.0f, zA1b ? 1 : 0)), C0RG.A0G, zA1b ? 1 : 0, Double.doubleToRawLongBits(16.0d)), C0RG.A0H, zA1b ? 1 : 0, Double.doubleToRawLongBits(4.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C59S c59s = this.A01;
        ImmutableList immutableListA02 = c59s.A03;
        int size = immutableListA02.size();
        if (4 <= size && size < 6) {
            immutableListA02 = C1C4.A02(AbstractC93734aB.A0x(), AbstractC12100Xa.A0p(immutableListA02, 3));
        }
        int i = 0;
        while (i * 3 < immutableListA02.size()) {
            FbUserSession fbUserSession = this.A00;
            C29X c29xA002 = C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, Double.doubleToRawLongBits(i == 0 ? 0.0f : 1.0f));
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            int i2 = 0;
            do {
                C28215DQn c28215DQn = new C28215DQn(c59s.A01);
                float f = 0.0f;
                float f2 = i2 == 2 ? 0.0f : 1.0f;
                int i3 = (i * 3) + i2;
                if (i3 >= immutableListA02.size()) {
                    C29X c29xA003 = C61672qw.A00(C61672qw.A00(C61682qx.A00(null, C0RG.A0F, zA1b ? 1 : 0, Double.doubleToRawLongBits(f2)), num, 100.0f, zA1b ? 1 : 0), C0RG.A01, 100.0f, zA1b ? 1 : 0);
                    C41681s6 c41681s63 = c2h4A002.A00;
                    c1gbA0F = C2H5.A0F(c41681s63, C1GB.A00(c41681s63), c29xA003);
                } else {
                    boolean zA1O = AnonymousClass001.A1O(i);
                    boolean z = true;
                    if (i2 != 0) {
                        z = false;
                        if (i2 != 2) {
                            boolean z2 = i3 == immutableListA02.size() - 1;
                            boolean z3 = i == 1 || i == ((int) ((float) Math.ceil((double) (((float) immutableListA02.size()) / 3.0f)))) - 1;
                            float fA03 = C0CS.A03(C18N.A0F(c2h4A002.A00.A0C), 8.0f);
                            if (zA1O) {
                                float f3 = fA03;
                                if (!z) {
                                    f3 = 0.0f;
                                    if (zA1O) {
                                        float f4 = fA03;
                                        if (!z2) {
                                            f4 = 0.0f;
                                        }
                                        if (z3) {
                                            float f5 = fA03;
                                            if (!z2) {
                                                f5 = 0.0f;
                                                if (z3) {
                                                    if (z) {
                                                        f = fA03;
                                                    }
                                                }
                                                C127185yz c127185yz = new C127185yz();
                                                c127185yz.A01(f3, f4, f5, f);
                                                SharedMedia sharedMedia = (SharedMedia) immutableListA02.get(i3);
                                                C24750yX.A0F(sharedMedia);
                                                C29X c29xA004 = C61682qx.A00(C61672qw.A00(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), C0RG.A01, 100.0f, zA1b ? 1 : 0), C0RG.A0F, zA1b ? 1 : 0, Double.doubleToRawLongBits(f2));
                                                C24750yX.A0G(fbUserSession, 1);
                                                C24750yX.A0G(sharedMedia, 2);
                                                C25093BqM c25093BqM = new C25093BqM();
                                                c25093BqM.A00 = fbUserSession;
                                                c25093BqM.A03 = sharedMedia;
                                                c25093BqM.A08 = immutableListA02;
                                                c25093BqM.A04 = c28215DQn;
                                                c25093BqM.A01 = c127185yz;
                                                c25093BqM.A07 = null;
                                                c25093BqM.A05 = null;
                                                c25093BqM.A06 = null;
                                                c25093BqM.A02 = c29xA004;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c1gbA0F = c25093BqM;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                c2h4A002.A00(c1gbA0F);
                i2++;
            } while (i2 < 3);
            c2h4A00.A00(C2H5.A0Y(c41681s62, c2h4A002, c29xA002));
            i++;
            if (i >= 2) {
                break;
            }
        }
        return C2H5.A0F(c41681s6, c2h4A00, c29xA00);
    }
}
