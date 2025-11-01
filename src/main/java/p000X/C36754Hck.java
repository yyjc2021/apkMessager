package p000X;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.Preconditions;

/* renamed from: X.Hck, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36754Hck extends C4JS {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C36492HVl A01;
    public final /* synthetic */ boolean A02;

    public C36754Hck(C36492HVl c36492HVl, int i, boolean z) {
        this.A01 = c36492HVl;
        this.A00 = i;
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    @Override // p000X.C4JS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(C4AG c4ag) {
        C40740JQj c40740JQj;
        C4AG c4ag2;
        C36492HVl c36492HVl = this.A01;
        int i = this.A00;
        CallerContext callerContext = C36492HVl.A0P;
        if (c4ag.BXc() && ((c4ag2 = (c40740JQj = c36492HVl.A0E[i]).A00) == null || c4ag2 == c4ag)) {
            c40740JQj.A00 = null;
            int i2 = c36492HVl.A09.A01;
            if (i >= i2) {
                C18N.A0I(c36492HVl.A0L).DBI("T5504543", AbstractC10760Rg.A0q("Setting ThreadTile at an invalid index (", ", tileCount = ", ")", i, i2));
            } else {
                c36492HVl.A0C.A01();
                C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
                if (c2d2A0p == null || !((c2d2A0p.A09() instanceof C2D5) || (c2d2A0p.A09() instanceof C5H0))) {
                    C2D2.A04(c2d2A0p);
                } else {
                    c36492HVl.A09.A06(c2d2A0p, i);
                    C2CD c2cd = c40740JQj.A01;
                    c36492HVl.A04 = 0;
                    c36492HVl.A0A.BJY();
                    if (c2cd != null) {
                        Uri uri = c2cd.A05;
                        Uri uri2 = C0CP.A00;
                        if ("res".equals(uri == null ? null : uri.getScheme())) {
                            InterfaceC78183kB interfaceC78183kB = c36492HVl.A0A;
                            c36492HVl.A04 = interfaceC78183kB != null ? interfaceC78183kB.BJu() : 0;
                        }
                        int i3 = c36492HVl.A04;
                        if (i3 != 0) {
                            c36492HVl.A09.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
                        } else {
                            c36492HVl.A09.setColorFilter(null);
                        }
                        C36491HVk c36491HVk = c36492HVl.A09;
                        int i4 = c36492HVl.A02;
                        Paint paint = c36491HVk.A0A;
                        if (i4 != paint.getColor()) {
                            paint.setColor(i4);
                            c36491HVk.invalidateSelf();
                        }
                        C4LQ c4lq = (C4LQ) c2d2A0p.A09();
                        if (!(c4lq instanceof C2D5) && (c4lq instanceof C5H0)) {
                            C110695Gz c110695GzA00 = ((C5H0) c4lq).A00();
                            Preconditions.checkNotNull(c110695GzA00);
                            C2D2 c2d2A00 = c110695GzA00.A00();
                            if (c2d2A00 != null) {
                                c2d2A00.A09();
                            }
                        }
                    }
                }
            }
        }
        C36492HVl.A03(c36492HVl);
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        InterfaceC78183kB interfaceC78183kB;
        C36492HVl c36492HVl = this.A01;
        int i = this.A00;
        boolean z = this.A02;
        CallerContext callerContext = C36492HVl.A0P;
        ShapeDrawable shapeDrawable = c36492HVl.A09.A0B[i];
        if ((shapeDrawable == null || shapeDrawable.getShaderFactory() == null) && z && (interfaceC78183kB = c36492HVl.A0A) != null && interfaceC78183kB.BJY() == EnumC51172Oe.A0c) {
            C36492HVl.A01(c36492HVl);
            if (C36492HVl.A05(c36492HVl)) {
                c36492HVl.A0E[i].A01 = null;
            } else {
                InterfaceC78183kB interfaceC78183kB2 = c36492HVl.A0A;
                int i2 = c36492HVl.A03;
                C2CD c2cdA00 = C2CD.A00(interfaceC78183kB2.Anu(i, i2, i2));
                if (c2cdA00 != null) {
                    C36492HVl.A00(c2cdA00, c36492HVl, i, false);
                }
            }
        }
        C36492HVl.A03(c36492HVl);
    }
}
