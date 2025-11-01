package p000X;

import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bpm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25057Bpm extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("MagicModSegmentedImageComponent");
    public float A00;
    public FbUserSession A01;
    public BTS A02;
    public BTR A03;
    public C25687C4h A04;
    public MigColorScheme A05;
    public boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e4  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C53C c53cA0G;
        C24750yX.A0G(c479229a, 0);
        C53F c53f = (C53F) C2J4.A00(c479229a, new C29674DwT(this, 25), AbstractC93744aC.A1a(this.A06));
        C29Y c29y = C29X.A02;
        C53C c53cA0G2 = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A01, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        BTR btr = this.A03;
        c53eA06.A2P(btr != null ? (Uri) btr.A00 : null);
        c53eA06.A0R();
        c53eA06.A2R(c53f);
        float f = this.A00;
        c53eA06.A2O(f);
        CallerContext callerContext = A07;
        c53eA06.A2T(callerContext);
        c53eA06.A1i(AbstractC165607oQ.A0b(C29965E3g.A00(this, 39)));
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        BTS bts = this.A02;
        if (bts != null) {
            Bitmap bitmap = (Bitmap) bts.A01;
            if (bitmap.isRecycled()) {
                c53cA0G = null;
            } else {
                C53E c53eA062 = C53C.A06(c41681s62);
                c53eA062.A2S(new C5M1(bitmap));
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A01(InterfaceC84623wX.A08);
                c53gA0E.A05 = new PorterDuffColorFilter(this.A05.BOc(), PorterDuff.Mode.SRC_IN);
                AbstractC165617oR.A18(c53eA062, c53gA0E);
                c53eA062.A0R();
                c53eA062.A2O(f);
                c53cA0G = AbstractC22355AkG.A0G(c53eA062, callerContext);
            }
        }
        c2h4A0V.A00(c53cA0G);
        if (bts != null) {
            C2D2 c2d2 = (C2D2) bts.A00;
            if (c2d2.A0A()) {
                C53E c53eA063 = C53C.A06(c41681s62);
                Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
                C24750yX.A0G(bitmapA0C, 0);
                c53eA063.A2S(new C5M1(bitmapA0C));
                C53G c53gA0E2 = AbstractC165607oQ.A0E();
                c53gA0E2.A01(InterfaceC84623wX.A08);
                AbstractC165617oR.A18(c53eA063, c53gA0E2);
                c53eA063.A2O(f);
                c53eA063.A0R();
                c53eA063.A1i(AbstractC165607oQ.A0b(C29965E3g.A00(this, 40)));
                c53cA0G2 = AbstractC22355AkG.A0G(c53eA063, callerContext);
            }
        }
        return AbstractC165607oQ.A0a(c53cA0G2, c41681s6, c2h4A0V, c29xA0d);
    }
}
