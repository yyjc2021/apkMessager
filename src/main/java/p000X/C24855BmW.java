package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BmW */
/* loaded from: classes6.dex */
public final class C24855BmW extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ColorStateList A06;
    public ColorStateList A07;
    public FbUserSession A08;
    public C57162hE A09;
    public InterfaceC22548AnS A0A;
    public InterfaceC30135E9v A0B;
    public Boolean A0C;
    public String A0D;
    public Function2 A0E;
    public boolean A0F;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Boolean boolA0K = AnonymousClass001.A0K();
        Drawable drawable = (Drawable) AbstractC22357AkI.A0k(c479229a, this, new Object[]{this.A0A}, 7);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29587Dv4.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29588Dv5.A00);
        List list = (List) C2J4.A00(c479229a, C43484KgD.A00, new Object[0]);
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "searchbox_resize_transition_key");
        c51932RwA00.A03(C2IU.A06);
        AbstractC165607oQ.A1R(c51932RwA00, MapboxConstants.ANIMATION_DURATION_SHORT);
        c51932RwA00.A05 = new C28312DUg(c479229a, c1075453gA00, c2jgA00, this);
        C2S1.A00(c479229a, c51932RwA00);
        C41681s6 c41681s6 = c479229a.A06;
        BZI bziA06 = C25497BxZ.A06(c41681s6);
        bziA06.A2P(this.A08);
        bziA06.A01.A06 = drawable;
        bziA06.A0G();
        bziA06.A19(this.A03);
        bziA06.A01.A00 = C01892.fb_ic_cross_circle_filled_16;
        boolean z = !AbstractC165627oS.A1Y(c2jgA00);
        C25497BxZ c25497BxZ = bziA06.A01;
        c25497BxZ.A0H = z;
        boolean z2 = this.A0F;
        bziA06.A1J(z2 ? this.A01 : this.A00);
        bziA06.A2C("searchbox_resize_transition_key");
        bziA06.A1n(enumC51922Rv);
        c25497BxZ.A0J = false;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2ggA05, C61682qx.A00(null, C0RG.A0B, 0, C8t6.A02(C0RG.A0C)));
        c2ggA05.A2P(this.A05);
        c2ggA05.A2S(this.A04);
        bziA06.A2Q(AbstractC22352AkD.A0E(c2ggA05));
        C25497BxZ c25497BxZ2 = bziA06.A01;
        c25497BxZ2.A0I = z2;
        c25497BxZ2.A0F = this.A0D;
        c25497BxZ2.A0D = this.A09;
        bziA06.A01.A0B = C22393Akt.A00(c479229a, this, 11);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22394Aku(18, c1075453gA00, this, c479229a));
        C25497BxZ c25497BxZ3 = bziA06.A01;
        c25497BxZ3.A0C = c49332FjA0b;
        c25497BxZ3.A02 = this.A02;
        c25497BxZ3.A05 = this.A07;
        c25497BxZ3.A0J = false;
        c25497BxZ3.A04 = this.A06;
        Boolean bool = this.A0C;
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
