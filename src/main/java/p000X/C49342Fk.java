package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.2Fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49342Fk extends C4DG {
    public final Drawable A00;
    public final ImageView.ScaleType A01;
    public final C29X A02;
    public final boolean A03;

    public C49342Fk(Drawable drawable, ImageView.ScaleType scaleType, C29X c29x, boolean z) {
        this.A00 = drawable;
        this.A01 = scaleType;
        this.A03 = z;
        this.A02 = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        final Drawable drawable = this.A00;
        final ImageView.ScaleType scaleType = this.A01;
        final boolean z = this.A03;
        return new C2G1(this.A02, new C4FA(drawable, scaleType, z) { // from class: X.2Fm
            public final Drawable A00;
            public final ImageView.ScaleType A01;
            public final boolean A02;

            {
                C24750yX.A0G(scaleType, 2);
                this.A00 = drawable;
                this.A01 = scaleType;
                this.A02 = z;
            }

            @Override // p000X.C4FA
            /* renamed from: BX5 */
            public boolean isEquivalentTo(C4FA c4fa) {
                C24750yX.A0G(c4fa, 1);
                return C2HV.A03(this, c4fa);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0081 A[PHI: r6
              0x0081: PHI (r6v1 X.2HL) = (r6v0 X.2HL), (r6v3 X.2HL), (r6v3 X.2HL), (r6v3 X.2HL) binds: [B:21:0x0068, B:25:0x007b, B:26:0x007d, B:27:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // p000X.C4FA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C2HS Bdb(C2HH c2hh, long j) {
                long jA00;
                C2HQ c2hq;
                C24750yX.A0G(c2hh, 0);
                long jA03 = C2HI.A03(j);
                Drawable drawable2 = this.A00;
                C2HL c2hlA00 = null;
                if (drawable2 != null) {
                    boolean z2 = false;
                    if (jA03 == C2HK.A01) {
                        z2 = true;
                        if (drawable2.getIntrinsicWidth() <= 0 || drawable2.getIntrinsicHeight() <= 0) {
                            jA00 = 0 << 32;
                            c2hq = new C2HQ(null, 0, 0);
                        }
                    }
                    int intrinsicWidth = drawable2.getIntrinsicWidth();
                    int intrinsicHeight = drawable2.getIntrinsicHeight();
                    if (z2) {
                        if (C49502Gb.A06(j) || C49502Gb.A05(j)) {
                            float f = intrinsicWidth / intrinsicHeight;
                            jA03 = this.A02 ? C2HI.A00(f, intrinsicWidth, intrinsicHeight, j) : C2HI.A01(f, j);
                        } else {
                            jA03 = C2HJ.A00(intrinsicWidth, intrinsicHeight);
                        }
                    }
                    jA00 = C2HJ.A00(Math.max(0, C2HK.A00(jA03)), Math.max(0, (int) (jA03 & KeyPairVersion.UINT32MAX)));
                    ImageView.ScaleType scaleType2 = this.A01;
                    ImageView.ScaleType scaleType3 = ImageView.ScaleType.FIT_XY;
                    if (scaleType2 == scaleType3) {
                        intrinsicWidth = C2HK.A00(jA00);
                        intrinsicHeight = (int) (jA00 & KeyPairVersion.UINT32MAX);
                        c2hq = new C2HQ(c2hlA00, intrinsicWidth, intrinsicHeight);
                    } else {
                        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                            c2hlA00 = C2HL.A01.A00(drawable2, scaleType2, C2HK.A00(jA00), (int) (jA00 & KeyPairVersion.UINT32MAX));
                        }
                        if (scaleType3 == scaleType2 || intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                        }
                        c2hq = new C2HQ(c2hlA00, intrinsicWidth, intrinsicHeight);
                    }
                }
                return new C2HS(c2hq, jA00);
            }

            @Override // p000X.C4BZ
            public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
                C24750yX.A0G(obj, 1);
                return C2HV.A03(this, obj);
            }
        }, new C49402Fq(new C49392Fp(C49382Fo.A00, C49372Fn.A00, 30, true), new C61792r9(this, 8), c49352Fl.A02()));
    }
}
