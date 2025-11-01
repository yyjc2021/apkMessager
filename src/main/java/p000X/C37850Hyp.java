package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.Preconditions;

/* renamed from: X.Hyp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37850Hyp extends C4JS {
    public static final InterfaceC09790Ms A09 = new C0KE(15);
    public int A00;
    public int A01;
    public Uri A02;
    public CallerContext A03;
    public C4AG A04;
    public C36491HVk A05;
    public final EnumC49252Fb A07;
    public final C0M4 A06 = ECK.A0N();
    public final C0M4 A08 = C271818c.A00(32785);

    public C37850Hyp() {
        this.A07 = ((C02S) C272118f.A01(131140)).A02 == C02P.A0Q ? EnumC49252Fb.SMALL : EnumC49252Fb.DEFAULT;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        if (this.A05 == null || c4ag != this.A04 || !c4ag.BXc() || c4ag.isClosed()) {
            return;
        }
        C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
        if (c2d2A0p == null || !(c2d2A0p.A09() instanceof C2D5)) {
            C2D2.A04(c2d2A0p);
        } else {
            this.A05.A06(c2d2A0p, this.A00);
            this.A05.setAlpha(this.A01);
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        Uri uri;
        if (this.A05 == null || c4ag != this.A04 || (uri = this.A02) == null) {
            return;
        }
        C2F8 c2f8A01 = C2F8.A01(uri);
        c2f8A01.A0A = this.A07;
        C2CD c2cdA04 = c2f8A01.A04();
        C36491HVk c36491HVk = this.A05;
        int i = this.A00;
        C4AG c4agA09 = ((C2DT) this.A08.get()).A09(c2cdA04, this.A03);
        int i2 = this.A01;
        CallerContext callerContext = this.A03;
        Preconditions.checkNotNull(c4agA09);
        this.A04 = c4agA09;
        this.A00 = i;
        Preconditions.checkNotNull(c36491HVk);
        this.A05 = c36491HVk;
        this.A02 = null;
        this.A01 = i2;
        Preconditions.checkNotNull(callerContext);
        this.A03 = callerContext;
        c4agA09.DDv(this, C18N.A14(this.A06));
        c36491HVk.A07(this, i);
    }
}
