package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195589Kf extends C1H4 {
    public FbUserSession A00;
    public CharSequence A01;
    public Integer A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC78663l7 enumC78663l7;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C9NZ c9nz = new C9NZ(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A08, C18M.A00(2163))), C29W.A08, this.A01, C0RG.A15, C0RG.A0Z, 1, zA1b);
        C44301x5 c44301x5 = new C44301x5();
        C41681s6 c41681s6 = c479229a.A06;
        c9nz.measure(c41681s6, View.MeasureSpec.makeMeasureSpec(zA1b ? 1 : 0, zA1b ? 1 : 0), View.MeasureSpec.makeMeasureSpec(zA1b ? 1 : 0, zA1b ? 1 : 0), c44301x5);
        int iIntValue = this.A02.intValue();
        if (iIntValue == 1) {
            enumC78663l7 = EnumC78663l7.A0I;
        } else {
            if (iIntValue != zA1b) {
                throw C18N.A16();
            }
            enumC78663l7 = EnumC78663l7.A0x;
        }
        Integer num = C0RG.A0C;
        AnonymousClass271 anonymousClass271A0O = AbstractC165647oU.A0O(new C78673l8(null, enumC78663l7, num, C0RG.A0O), c41681s6, C61682qx.A00(C61672qw.A00(null, num, 0.0f, 1), num, zA1b ? 1 : 0, c44301x5.A00 | 9221401712017801216L), AbstractC165607oQ.A0s(C0RG.A00, zA1b ? 1 : 0, c44301x5.A00 | 9221401712017801216L));
        C28u c28u = C28u.BASELINE;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(anonymousClass271A0O);
        c2h4A0V.A00(c9nz);
        return C2H5.A0j(c41681s6, c2h4A0V, null, c28u);
    }
}
