package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.List;

/* renamed from: X.Jo8 */
/* loaded from: classes8.dex */
public abstract class AbstractC41815Jo8 {
    public static final long A00(J8E j8e, long j) {
        C49502Gb c49502Gb;
        C24750yX.A0G(j8e, 1);
        long jA00 = j8e.A00();
        long j2 = C2HK.A01;
        long jA002 = (jA00 == j2 || (c49502Gb = ((C38754IXr) j8e).A00.A0S) == null || !AbstractC49512Gc.A05(j, c49502Gb.A00, j8e.A00())) ? j2 : j8e.A00();
        if (jA002 != j2) {
            return jA002;
        }
        C38754IXr c38754IXr = (C38754IXr) j8e;
        C2I8 c2i8 = c38754IXr.A00.A07(((J8E) c38754IXr).A01.AfI(), j).A09;
        int i = c2i8.A03;
        int i2 = c2i8.A00;
        return C2HJ.A00(new int[]{i, i2}[0], i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac A[PHI: r5
      0x00ac: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:64:0x00a4, B:66:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A01(J8E j8e, JU9 ju9, long j) {
        int iAeY;
        AnonymousClass476 anonymousClass476;
        int iA02;
        int iAeU;
        int iMax;
        int i;
        C24750yX.A0G(j8e, 1);
        long j2 = C2HK.A01;
        if (j == j2 || ju9.A04 == EnumC44251wz.A02) {
            boolean z = false;
            if (ju9.A04 == EnumC44251wz.A02) {
                z = true;
                boolean z2 = ju9.A06;
                long jA00 = j8e.A00();
                if (!z2) {
                    iAeY = ju9.A03.AeY(j8e.A01, AbstractC49512Gc.A03(ju9.A01));
                } else if (jA00 != j2) {
                    int iMax2 = Math.max(C2HK.A00(j), C2HK.A00(jA00));
                    int i2 = AbstractC44311x6.A00;
                    iAeY = AbstractC22355AkG.A00(iMax2);
                } else {
                    iAeY = AbstractC44311x6.A00;
                }
                if (!z || ju9.A06) {
                    anonymousClass476 = ju9.A03;
                    iA02 = AbstractC49512Gc.A02(ju9.A01);
                    iAeU = anonymousClass476.AeU(j8e.A01, iA02);
                } else if (jA00 != j2) {
                    iMax = Math.max((int) (j & KeyPairVersion.UINT32MAX), (int) (jA00 & KeyPairVersion.UINT32MAX));
                    int i3 = AbstractC44311x6.A00;
                    iAeU = AbstractC22355AkG.A00(iMax);
                } else {
                    iAeU = AbstractC44311x6.A00;
                }
            }
        } else {
            double dB4Y = j8e.A01.B4Y();
            if (0.0d > dB4Y || dB4Y > 100.0d) {
                AnonymousClass476 anonymousClass4762 = ju9.A03;
                int iA00 = C2HK.A00(j);
                int i4 = AbstractC44311x6.A00;
                i = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                iAeY = anonymousClass4762.AeY(j8e.A01, View.MeasureSpec.makeMeasureSpec(iA00, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            } else {
                int iA002 = C27L.A00((C2HK.A00(j) * j8e.A01.B4Y()) / 100.0f);
                int i5 = AbstractC44311x6.A00;
                i = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                iAeY = View.MeasureSpec.makeMeasureSpec(iA002, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            }
            double dB4T = j8e.A01.B4T();
            if (0.0d > dB4T || dB4T > 100.0d) {
                anonymousClass476 = ju9.A03;
                iA02 = View.MeasureSpec.makeMeasureSpec(AbstractC36437HSs.A07(j), i);
                iAeU = anonymousClass476.AeU(j8e.A01, iA02);
            } else {
                iMax = C27L.A00((AbstractC36437HSs.A07(j) * j8e.A01.B4T()) / 100.0f);
                iAeU = AbstractC22355AkG.A00(iMax);
            }
        }
        Integer numValueOf = Integer.valueOf(iAeY);
        Integer numValueOf2 = Integer.valueOf(iAeU);
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        return AbstractC49552Gg.A00(iIntValue, iIntValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final long A02(JU9 ju9) {
        int iA01;
        int i;
        int iA00;
        int i2;
        long j = ju9.A01;
        boolean z = ju9.A06;
        boolean z2 = ju9.A07;
        EnumC44251wz enumC44251wz = ju9.A04;
        boolean zA1O = AnonymousClass001.A1O(z ? C49502Gb.A05(j) : C49502Gb.A06(j));
        boolean z3 = z ? C49502Gb.A06(j) : C49502Gb.A05(j) ? false : true;
        if (!z2 && zA1O) {
            throw AbstractC10760Rg.A04(z ? "Height" : "Width", "[main axis] has to be EXACTLY OR AT MOST for a scrolling RecyclerView.");
        }
        if (enumC44251wz == EnumC44251wz.A04 && z3) {
            throw C18O.A0S("Can't use Unspecified ", z ? Property.ICON_TEXT_FIT_WIDTH : Property.ICON_TEXT_FIT_HEIGHT, " on a scrolling RecyclerView if dynamic measurement is not allowed, please use [CrossAxisWrapMode.MatchFirstChild] or [CrossAxisWrapMode.Dynamic] instead.");
        }
        if (C49502Gb.A08(j) && C49502Gb.A07(j)) {
            iA01 = C49502Gb.A01(j);
            iA00 = C49502Gb.A00(j);
        } else {
            if (z) {
                iA01 = C49502Gb.A00(j);
                i2 = iA01;
                iA00 = C49502Gb.A01(j);
                i = iA00;
            } else {
                iA01 = C49502Gb.A01(j);
                i = iA01;
                iA00 = C49502Gb.A00(j);
                i2 = iA00;
            }
            int iA002 = 0;
            if (z2 || enumC44251wz == EnumC44251wz.A02) {
                InterfaceC44513Kxv interfaceC44513KxvAMF = ju9.A03.AMF(i, i2);
                long j2 = ju9.A02;
                int iMax = Math.max(0, C2HK.A00(j2));
                int iMax2 = Math.max(0, (int) (j2 & KeyPairVersion.UINT32MAX));
                int iMax3 = Math.max(0, ju9.A00);
                while (interfaceC44513KxvAMF.DLN()) {
                    List list = ju9.A05;
                    if (iMax3 >= list.size()) {
                        break;
                    }
                    J8E j8e = (J8E) list.get(iMax3);
                    long jA00 = A00(j8e, A01(j8e, ju9, j2));
                    C4Ln c4Ln = j8e.A01;
                    int iA003 = C2HK.A00(jA00);
                    int i3 = (int) (jA00 & KeyPairVersion.UINT32MAX);
                    interfaceC44513KxvAMF.A4w(c4Ln, iA003, i3);
                    iMax = Math.max(iMax, iA003);
                    iMax2 = Math.max(iMax2, i3);
                    iMax3++;
                }
                if (z2) {
                    iA01 = Math.min(iA01, interfaceC44513KxvAMF.Aop());
                }
                if (enumC44251wz == EnumC44251wz.A02) {
                    iA00 = iMax2;
                    if (z) {
                        iA00 = iMax;
                    }
                }
            }
            if (enumC44251wz == EnumC44251wz.A03) {
                List list2 = ju9.A05;
                if (!list2.isEmpty()) {
                    J8E j8e2 = (J8E) AbstractC12100Xa.A0U(list2);
                    long jA002 = A00(j8e2, A01(j8e2, ju9, ju9.A02));
                    iA002 = z ? C2HK.A00(jA002) : AbstractC36437HSs.A07(jA002);
                }
                iA00 = iA002;
            }
            if (z) {
                return C2HJ.A00(iA00, iA01);
            }
        }
        return C2HJ.A00(iA01, iA00);
    }
}
