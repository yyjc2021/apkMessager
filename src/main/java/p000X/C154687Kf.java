package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Deprecated;

@Deprecated(message = "Use\n      [com.facebook.xapp.messaging.threadlist.thread.unread.renderer.UnreadBadgeRenderer] instead")
/* renamed from: X.7Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154687Kf extends C1H4 {
    public MigColorScheme A00;
    public Integer A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(16.0d);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A00, zA1b ? 1 : 0, jDoubleToRawLongBits), C0RG.A0C, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C78993ln c78993lnA05 = C78983lm.A05(c2h4A00.A00);
        c78993lnA05.A2R(this.A00.AWr());
        c78993lnA05.A2L(this.A02);
        c78993lnA05.A1B(zA1b ? 1 : 0);
        c78993lnA05.A2Q(this.A01 != null ? r0.intValue() : 14);
        c2h4A00.A00(c78993lnA05.A2O());
        return C2H5.A0a(c41681s6, c2h4A00, c29xA00);
    }
}
