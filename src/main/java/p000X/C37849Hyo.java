package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Hyo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37849Hyo extends C4JS {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C42015Jtq A04;

    public C37849Hyo(FbUserSession fbUserSession, C42015Jtq c42015Jtq, int i, int i2, int i3) {
        this.A04 = c42015Jtq;
        this.A02 = i;
        this.A00 = i2;
        this.A03 = fbUserSession;
        this.A01 = i3;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        C2D2 c2d2A00;
        int i;
        C24750yX.A0G(c4ag, 0);
        if (c4ag.BXc()) {
            C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
            if (c2d2A0p == null || !(c2d2A0p.A09() instanceof C2D5)) {
                c2d2A00 = null;
            } else {
                Object objA09 = c2d2A0p.A09();
                C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
                c2d2A00 = ((C2D5) objA09).A00();
            }
            try {
                C42015Jtq c42015Jtq = this.A04;
                c42015Jtq.A01 = -1;
                if (!c42015Jtq.A0I && c2d2A00 != null) {
                    int i2 = c42015Jtq.A00;
                    int i3 = this.A02;
                    if (i2 != i3) {
                        c42015Jtq.A00 = i3;
                        C2D2.A04(c42015Jtq.A06);
                        c42015Jtq.A06 = c2d2A00.A07();
                    }
                    try {
                        int i4 = c42015Jtq.A02;
                        if (i4 != -1 && (i = this.A00) == C42015Jtq.A00(c42015Jtq, i4)) {
                            C42015Jtq.A03(this.A03, c42015Jtq.A06, c42015Jtq, i, c42015Jtq.A02, this.A01, false);
                        }
                        c2d2A00.close();
                    } catch (Throwable th) {
                        c2d2A00.close();
                        throw th;
                    }
                }
            } finally {
                C2D2.A04(c2d2A00);
                C2D2.A04(c2d2A0p);
            }
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        this.A04.A01 = -1;
    }

    public C37849Hyo() {
    }
}
