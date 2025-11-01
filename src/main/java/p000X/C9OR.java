package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.9OR */
/* loaded from: classes5.dex */
public final class C9OR extends C1H4 {
    public static final AtomicInteger A0D = new AtomicInteger();
    public final E8H A00;
    public final String A01;
    public final boolean A02;
    public final int A03;
    public final int A04;
    public final FbUserSession A05;
    public final C29X A06;
    public final MigColorScheme A07;
    public final UserKey A08;
    public final Integer A09;
    public final String A0A;
    public final List A0B;
    public final boolean A0C;

    public C9OR(FbUserSession fbUserSession, C29X c29x, E8H e8h, MigColorScheme migColorScheme, UserKey userKey, Integer num, String str, String str2, List list, int i, int i2, boolean z, boolean z2) {
        C18P.A1J(fbUserSession, str);
        this.A05 = fbUserSession;
        this.A00 = e8h;
        this.A0A = str;
        this.A07 = migColorScheme;
        this.A08 = userKey;
        this.A0B = list;
        this.A01 = str2;
        this.A04 = i;
        this.A09 = num;
        this.A03 = i2;
        this.A0C = z;
        this.A02 = z2;
        this.A06 = c29x;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0186  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        AnonymousClass277 anonymousClass277;
        float f;
        C24750yX.A0G(c479229a, 0);
        String str = this.A01;
        boolean z2 = this.A0C;
        AbstractC51872Rq c123295rH = null;
        AtomicInteger atomicInteger = A0D;
        String strA0V = AbstractC10760Rg.A0V("PILL_USERTILE_TRANSITION_KEY", atomicInteger.get());
        String strA0V2 = AbstractC10760Rg.A0V("PILL_TEXT_TRANSITION_KEY", atomicInteger.get());
        atomicInteger.incrementAndGet();
        if (str != null) {
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
            C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, "PILL_TRANSITION_KEY", strA0V2);
            c51932RwA01.A03(C2IU.A06);
            AbstractC165607oQ.A1R(c51932RwA01, 200);
            C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "PILL_TRANSITION_KEY", strA0V, strA0V2, "PILL_ARROW_TRANSITION_KEY");
            c51932RwA012.A03(C2IU.A07);
            AbstractC165607oQ.A1R(c51932RwA012, 200);
            c123295rH = new C123295rH(c51932RwA01, c51932RwA012);
            C51932Rw c51932RwA013 = AbstractC51872Rq.A01(enumC51922Rv, strA0V, strA0V2);
            AnonymousClass488 anonymousClass488 = C2IU.A00;
            c51932RwA013.A03(anonymousClass488);
            c51932RwA013.A02(0.0f);
            AbstractC165607oQ.A1R(c51932RwA013, 200);
            C51932Rw c51932RwA014 = AbstractC51872Rq.A01(enumC51922Rv, strA0V, strA0V2);
            c51932RwA014.A03(anonymousClass488);
            c51932RwA014.A01(0.0f);
            AbstractC165607oQ.A1R(c51932RwA014, 200);
            if (!z2) {
                c123295rH = new C56568SHz(c51932RwA013, c123295rH, c51932RwA014);
            }
        }
        C2S1.A00(c479229a, c123295rH);
        C45801zo c45801zo = (C45801zo) C272118f.A01(67699);
        C28u c28u = C28u.FLEX_START;
        C28u c28u2 = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29X c29x = this.A06;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0C, 0, Double.doubleToRawLongBits(36.0d));
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61682qxA0s);
        MigColorScheme migColorScheme = this.A07;
        float[] fArr = new float[8];
        C18Q.A0b(fArr, C0CS.A00(AbstractC480329m.A00(c479229a), 36.0f));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setColorFilter(AbstractC53852aZ.A00(migColorScheme, migColorScheme.AlR()), PorterDuff.Mode.SRC_ATOP);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(c29xA0d, num, shapeDrawable, 2), C0RG.A08, 0, AbstractC165617oR.A03());
        Integer num2 = C0RG.A0N;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0R(c29xA00, num2, 2, false), C0RG.A1G, new C22439Ald(this, 18), 2);
        String str2 = this.A0A;
        if (str2 != null) {
            c29xA01 = C61692qy.A01(c29xA01, num2, str2, 0);
        }
        C41681s6 c41681s6 = c479229a.A06;
        EnumC51922Rv enumC51922Rv2 = EnumC51922Rv.GLOBAL;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, c29xA01, enumC51922Rv2, "PILL_TRANSITION_KEY");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        FbUserSession fbUserSession = this.A05;
        UserKey userKey = this.A08;
        if (userKey != null) {
            String strA0V3 = AbstractC10760Rg.A0V("PILL_USERTILE_TRANSITION_KEY", atomicInteger.get());
            C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, C01942._name_removed__res_0x7f1f021a);
            c53482ZyA05.A2P(C53512a1.A03(userKey));
            c53482ZyA05.A0a(24.0f);
            c53482ZyA05.A0p(24.0f);
            c53482ZyA05.A1o(c28u2);
            c53482ZyA05.A2C(strA0V3);
            c53482ZyA05.A1n(enumC51922Rv2);
            arrayListA0t.add(c53482ZyA05.A2N());
        }
        List list = this.A0B;
        if (list != null) {
            C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
            c56842geA0m.A2U(migColorScheme);
            AbstractC186978qw.A03(c56842geA0m, list);
            c56842geA0m.A2S(3);
            c56842geA0m.A2R(24.0f);
            AbstractC165617oR.A1I(c56842geA0m, EnumC45451zD.A05);
            c56842geA0m.A1o(c28u2);
            c56842geA0m.A2W(false);
            arrayListA0t.add(c56842geA0m.A2N());
        }
        int i = this.A03;
        if (!z2) {
            z = this.A09 == null;
        }
        if (str != null) {
            String strA0V4 = AbstractC10760Rg.A0V("PILL_TEXT_TRANSITION_KEY", atomicInteger.get());
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2g(1);
            c2heA05.A2q(str);
            c2heA05.A2W();
            c2heA05.A2p(migColorScheme);
            c2heA05.A0w(6.0f);
            c2heA05.A0t(z ? 6.0f : 0.0f);
            AbstractC165617oR.A1R(c2heA05, i);
            c2heA05.A2R();
            c2heA05.A1o(c28u2);
            c2heA05.A2C(strA0V4);
            c2heA05.A1n(enumC51922Rv2);
            arrayListA0t.add(c2heA05.A2N());
        }
        int i2 = this.A04;
        Integer num3 = this.A09;
        boolean zA1T = AnonymousClass001.A1T(str);
        int i3 = i2;
        if (num3 != null) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            if (i2 == 0) {
                i3 = -16743169;
            }
            c49312FhA05.A2S(c45801zo.A01(C01892.jump_pill_arrow, i3));
            c49312FhA05.A0j(num3 == num ? 180 : 0);
            c49312FhA05.A0a(14.0f);
            c49312FhA05.A2T(ImageView.ScaleType.CENTER_INSIDE);
            if (zA1T) {
                anonymousClass277 = AnonymousClass277.HORIZONTAL;
                f = 5.0f;
            } else {
                anonymousClass277 = AnonymousClass277.START;
                f = 3.0f;
            }
            c49312FhA05.A1s(anonymousClass277, f);
            c49312FhA05.A1o(c28u2);
            c49312FhA05.A2C("PILL_ARROW_TRANSITION_KEY");
            c49312FhA05.A1n(enumC51922Rv2);
            arrayListA0t.add(c49312FhA05.A2N());
        }
        if (this.A02) {
            C79553mp c79553mp = (C79553mp) AbstractC29061Hl.A06(fbUserSession, 68591);
            C187068r8 c187068r8A06 = HUJ.A06(c41681s6);
            C187068r8.A06(c187068r8A06, c79553mp, i);
            c187068r8A06.A10(8.0f);
            arrayListA0t.add(c187068r8A06.A2N());
        }
        if (z2) {
            C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
            c1071951tA05.A2P(i2);
            c1071951tA05.A0a(20.0f);
            c1071951tA05.A0p(20.0f);
            c1071951tA05.A0w(3.0f);
            c1071951tA05.A1o(c28u2);
            c1071951tA05.A0D();
            C1071851s c1071851s = c1071951tA05.A01;
            if (c1071851s != null) {
                arrayListA0t.add(c1071851s);
            }
        }
        AnonymousClass271 anonymousClass271 = new AnonymousClass271(c28u2, c28u, enumC49622Gn, null, null, arrayListA0t, false);
        c29xA0X.A01(anonymousClass271.A0J(), c41681s6);
        return anonymousClass271;
    }
}
