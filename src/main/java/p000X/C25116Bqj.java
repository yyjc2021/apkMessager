package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bqj */
/* loaded from: classes6.dex */
public final class C25116Bqj extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final ColorStateList A03;
    public final ColorStateList A04;
    public final InterfaceC22548AnS A05;
    public final InterfaceC30135E9v A06;
    public final Boolean A07;
    public final String A08;
    public final Function2 A09;
    public final boolean A0A;

    public /* synthetic */ C25116Bqj(ColorStateList colorStateList, ColorStateList colorStateList2, InterfaceC22548AnS interfaceC22548AnS, InterfaceC30135E9v interfaceC30135E9v, Boolean bool, String str, Function2 function2, int i, int i2, boolean z) {
        i = (i2 & 8) != 0 ? 2132022429 : i;
        str = (i2 & 32) != 0 ? "" : str;
        bool = (i2 & 1024) != 0 ? C18N.A0g() : bool;
        C18O.A1O(interfaceC22548AnS, 1, str);
        C24750yX.A0G(function2, 10);
        this.A05 = interfaceC22548AnS;
        this.A0A = z;
        this.A06 = interfaceC30135E9v;
        this.A00 = i;
        this.A03 = colorStateList;
        this.A08 = str;
        this.A04 = colorStateList2;
        this.A01 = C01892.fb_ic_magnifying_glass_outline_16;
        this.A02 = -7829368;
        this.A09 = function2;
        this.A07 = bool;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Boolean boolA0K = AnonymousClass001.A0K();
        Drawable drawable = (Drawable) AbstractC22357AkI.A0k(c479229a, this, new Object[]{this.A05}, 6);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29585Dv2.A00);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29586Dv3.A00, new Object[0]);
        boolean z = this.A0A;
        C2JI.A00(c479229a, new C22687Apn(28, c57162hE, this, c1075453gA00, c479229a), AbstractC93744aC.A1a(z));
        List list = (List) C2J4.A00(c479229a, C43483KgC.A00, new Object[0]);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        BZI bziA06 = C25497BxZ.A06(c41681s6);
        bziA06.A2P(fbUserSessionA0G);
        C25497BxZ c25497BxZ = bziA06.A01;
        c25497BxZ.A06 = drawable;
        c25497BxZ.A00 = C01892.fb_ic_cross_circle_filled_16;
        c25497BxZ.A0J = false;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2ggA05, C61682qx.A00(null, C0RG.A0B, 0, C8t6.A02(C0RG.A0C)));
        c2ggA05.A2P(this.A02);
        c2ggA05.A2S(this.A01);
        bziA06.A2Q(AbstractC22352AkD.A0E(c2ggA05));
        C25497BxZ c25497BxZ2 = bziA06.A01;
        c25497BxZ2.A0I = z;
        c25497BxZ2.A0F = this.A08;
        c25497BxZ2.A0D = c57162hE;
        bziA06.A01.A0B = C22393Akt.A00(c479229a, this, 10);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22428AlS(22, c1075453gA00, c57162hE, c479229a, this));
        C25497BxZ c25497BxZ3 = bziA06.A01;
        c25497BxZ3.A0C = c49332FjA0b;
        c25497BxZ3.A02 = this.A00;
        c25497BxZ3.A05 = this.A04;
        c25497BxZ3.A0J = false;
        c25497BxZ3.A04 = this.A03;
        Boolean bool = this.A07;
        bziA06.A01.A0K = C24750yX.areEqual(bool, boolA0K);
        if (!C24750yX.areEqual(bool, boolA0K)) {
            list = null;
        }
        bziA06.A01.A0G = list;
        C25497BxZ c25497BxZA2N = bziA06.A2N();
        C24750yX.A0C(c25497BxZA2N);
        return c25497BxZA2N;
    }
}
