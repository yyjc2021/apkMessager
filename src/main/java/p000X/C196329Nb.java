package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.stickers.model.Sticker;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196329Nb extends C1H4 {
    public final FbUserSession A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final C4H5 A03;
    public final C146146rz A04;
    public final Integer A05;
    public final String A06;
    public final Function0 A07;

    public C196329Nb(FbUserSession fbUserSession, C29X c29x, MigColorScheme migColorScheme, C4H5 c4h5, C146146rz c146146rz, Integer num, String str, Function0 function0) {
        C18O.A1P(migColorScheme, 3, function0);
        C24750yX.A0G(c4h5, 8);
        this.A00 = fbUserSession;
        this.A01 = c29x;
        this.A02 = migColorScheme;
        this.A06 = str;
        this.A04 = c146146rz;
        this.A05 = num;
        this.A07 = function0;
        this.A03 = c4h5;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C56568SHz c56568SHz;
        C28u c28u;
        int iB7P;
        Cloneable cloneableA02;
        C4BA c4baA2N;
        int iAWt;
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, AZQ.A00, new Object[0]);
        MigColorScheme migColorScheme = this.A02;
        C146146rz c146146rz = this.A04;
        C6s0 c6s0 = c146146rz.A07;
        float f = c6s0.A00;
        Object objA01 = C188018sx.A01(c479229a, this, new Object[]{migColorScheme, Float.valueOf(f)}, 20);
        String str = c146146rz.A0A;
        String str2 = c146146rz.A0B;
        InterfaceC78183kB interfaceC78183kB = (InterfaceC78183kB) C187728sQ.A00(c479229a, this, new Object[]{str, str2}, 16);
        String str3 = (String) C187728sQ.A00(c479229a, this, new Object[]{c146146rz.A09}, 15);
        String str4 = c146146rz.A0D;
        if (str4 == null) {
            c56568SHz = null;
        } else {
            String strA0Z = AbstractC10760Rg.A0Z("PILL_USERTILE_TRANSITION_KEY", str3);
            String strA0Z2 = AbstractC10760Rg.A0Z("PILL_TEXT_TRANSITION_KEY", str4);
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
            C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, "PILL_TRANSITION_KEY", strA0Z2);
            c51932RwA01.A03(C2IU.A06);
            AbstractC165607oQ.A1R(c51932RwA01, 200);
            C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "PILL_TRANSITION_KEY", strA0Z, strA0Z2, "PILL_ARROW_TRANSITION_KEY");
            c51932RwA012.A03(C2IU.A07);
            AbstractC165607oQ.A1R(c51932RwA012, 200);
            C123295rH c123295rH = new C123295rH(c51932RwA01, c51932RwA012);
            C51932Rw c51932RwA013 = AbstractC51872Rq.A01(enumC51922Rv, strA0Z, strA0Z2);
            AnonymousClass488 anonymousClass488 = C2IU.A00;
            c51932RwA013.A03(anonymousClass488);
            c51932RwA013.A02(0.0f);
            AbstractC165607oQ.A1R(c51932RwA013, 200);
            C51932Rw c51932RwA014 = AbstractC51872Rq.A01(enumC51922Rv, strA0Z, strA0Z2);
            c51932RwA014.A03(anonymousClass488);
            c51932RwA014.A01(0.0f);
            AbstractC165607oQ.A1R(c51932RwA014, 200);
            c56568SHz = new C56568SHz(c51932RwA013, c123295rH, c51932RwA014);
        }
        C2S1.A00(c479229a, c56568SHz);
        GestureDetector gestureDetector = new GestureDetector(AbstractC480329m.A00(c479229a), new AnonymousClass962(this, 3));
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        C29X c29xA01 = AbstractC210199zU.A01(c479229a, f);
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0j, 1, Double.doubleToRawLongBits(c6s0.A01));
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA01, c61682qxA0s);
        Integer num = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(c29xA0d, num, objA01, 2);
        int iIntValue = c6s0.A03.intValue();
        if (iIntValue == 0) {
            c28u = C28u.CENTER;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            c28u = C28u.FLEX_END;
        }
        C29X c29xA013 = C61692qy.A01(c29xA012, num, c28u, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(c6s0.A02);
        Integer num2 = C0RG.A0G;
        C29X c29xA00 = C61682qx.A00(c29xA013, num2, 0, jDoubleToRawLongBits);
        String str5 = this.A06;
        if (str5 != null) {
            c29xA00 = AbstractC165637oT.A0U(c29xA00, str5, 0);
        }
        C41681s6 c41681s6 = c479229a.A06;
        EnumC51922Rv enumC51922Rv2 = EnumC51922Rv.LOCAL;
        C29X c29xA002 = AbstractC165627oS.A0X(c41681s6, c29xA00, enumC51922Rv2, "PILL_TRANSITION_KEY").A00(this.A01);
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A04, C187118rD.A00(gestureDetector, 28), 2);
        if (c29xA002 == c29y) {
            c29xA002 = null;
        }
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA002, c61692qyA0t);
        C28u c28u2 = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = iIntValue != 0 ? EnumC49622Gn.FLEX_END : EnumC49622Gn.CENTER;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        FbUserSession fbUserSession = this.A00;
        if (str2 != null) {
            C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
            c53332ZjA05.A2P(fbUserSession);
            c53332ZjA05.A1o(c28u2);
            c53332ZjA05.A2Q(AbstractC53282Ze.A04);
            c53332ZjA05.A1A(C01882._name_removed__res_0x7f190009);
            c53332ZjA05.A1K(C01882._name_removed__res_0x7f190009);
            c53332ZjA05.A2S(interfaceC78183kB);
            c53332ZjA05.A2R(migColorScheme);
            c53332ZjA05.A2C(AbstractC10760Rg.A0Z("PILL_USERTILE_TRANSITION_KEY", str3));
            arrayListA0t.add(c53332ZjA05.A2N());
        }
        if (str4 != null) {
            C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, C61692qy.A01(AbstractC165637oT.A0O(null, num2, EnumC45451zD.A07.A00(), 0), num, c28u2, 1), enumC51922Rv2, AbstractC10760Rg.A0Z("PILL_TEXT_TRANSITION_KEY", str4));
            C29T c29t = C29T.A0E;
            if (c146146rz.A0K) {
                Integer num3 = this.A05;
                if (num3 == null || (iAWt = num3.intValue()) == 0) {
                    iAWt = migColorScheme.AWt();
                }
                Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(C41681s6.A00(c41681s6));
                long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, str4, 0, iAWt);
                C41731sB c41731sB = c41681s6.A0E;
                C24750yX.A0C(c41731sB);
                AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, jA0A);
                AbstractC165647oU.A0t(typefaceA00, c2imA0Y, c41731sB, jA04);
                c2imA0Y.A2Q();
                AbstractC165647oU.A16(c2imA0Y, 1, false);
                c2imA0Y.A32(null);
                c2imA0Y.A2Y(C2H6.A00(c41731sB, jA04));
                c2imA0Y.A2S();
                AbstractC165637oT.A1J(c2imA0Y, true, false);
                c4baA2N = AbstractC165627oS.A0Z(c29xA0X, c2imA0Y);
            } else {
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2g(1);
                c2heA05.A2o(c29t);
                c2heA05.A2n(c146146rz.A01);
                AbstractC165627oS.A1N(migColorScheme, c2heA05, str4);
                c2heA05.A2R();
                AbstractC49322Fi.A00(c2heA05, c29xA0X);
                c4baA2N = c2heA05.A2N();
            }
            arrayListA0t.add(c4baA2N);
        }
        C79553mp c79553mp = (C79553mp) AbstractC29061Hl.A06(fbUserSession, 68591);
        if (c146146rz.A0J) {
            C187068r8 c187068r8A06 = HUJ.A06(c41681s6);
            C187068r8.A06(c187068r8A06, c79553mp, migColorScheme.BCT());
            AbstractC93744aC.A1D(c187068r8A06, EnumC45451zD.A05);
            arrayListA0t.add(c187068r8A06.A2N());
        }
        if (c146146rz.A0H) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(c45761zk.A0A(EnumC34131dQ.A0h, migColorScheme.B7P()));
            c49312FhA05.A0j(270.0f);
            c49312FhA05.A1A(C01882._name_removed__res_0x7f190009);
            c49312FhA05.A2T(ImageView.ScaleType.CENTER_INSIDE);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
            Context contextA00 = C41681s6.A00(c41681s6);
            int iA00 = C0CS.A00(contextA00, f);
            Resources resources = contextA00.getResources();
            c49312FhA05.A1y(anonymousClass277, ((iA00 - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009)) / 2) - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
            c49312FhA05.A1o(c28u2);
            c49312FhA05.A2C("PILL_ARROW_TRANSITION_KEY");
            arrayListA0t.add(c49312FhA05.A2N());
        }
        if (c146146rz.A0I) {
            long jA0D = AbstractC165627oS.A0D();
            C29X c29xA0O = AbstractC165637oT.A0O(C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, jA0D), num, 0, jA0D), num2, ((f - 32.0f) / 2.0f) - 6.0f, 0);
            EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (c146146rz.A0K) {
                Integer num4 = this.A05;
                if (num4 == null || (iB7P = num4.intValue()) == 0) {
                    iB7P = migColorScheme.AWt();
                }
            } else {
                iB7P = migColorScheme.B7P();
            }
            Drawable drawableA0A = c45761zk.A0A(EnumC34131dQ.A4h, iB7P);
            Sticker sticker = c146146rz.A02;
            if (sticker != null) {
                cloneableA02 = C168957v8.A00.A00(new C34631eO(C18N.A0B(interfaceC90164IoA08, 36603532362914700L)), c41681s6, sticker, this.A03, c146146rz.A0E, c146146rz.A0C, false, true);
            } else {
                Drawable drawable = c146146rz.A00;
                boolean z = c146146rz.A0F;
                C168957v8 c168957v8 = C168957v8.A00;
                if (z) {
                    Emoji emoji = c146146rz.A04;
                    if (drawable == null) {
                        drawable = drawableA0A;
                    }
                    C24750yX.A0F(drawable);
                    cloneableA02 = c168957v8.A01(drawable, c41681s6, AbstractC165607oQ.A0b(C187118rD.A00(this, 25)), emoji, c146146rz.A03, iB7P, false, true, false);
                } else {
                    Emoji emoji2 = c146146rz.A04;
                    if (drawable != null) {
                        drawableA0A = drawable;
                    }
                    C24750yX.A0F(drawableA0A);
                    cloneableA02 = c168957v8.A02(drawableA0A, c41681s6, AbstractC165607oQ.A0b(C187118rD.A00(this, 26)), emoji2, c146146rz.A03, iB7P, false, C18N.A1X(interfaceC90164IoA08, 36319493290933604L), true, false);
                }
            }
            arrayListA0t2.add(cloneableA02);
            AnonymousClass271 anonymousClass271 = new AnonymousClass271(null, null, enumC49622Gn2, null, null, arrayListA0t2, false);
            c29xA0O.A01(anonymousClass271.A0J(), c41681s6);
            arrayListA0t.add(anonymousClass271);
        }
        C201579hQ c201579hQ = c146146rz.A06;
        if (c201579hQ != null && c201579hQ.A04) {
            float f2 = ((f - 32.0f) / 2.0f) - 6.0f;
            EnumC34131dQ enumC34131dQ = c201579hQ.A05 ? EnumC34131dQ.A7m : EnumC34131dQ.A7v;
            long jA0D2 = AbstractC165627oS.A0D();
            Integer num5 = C0RG.A0C;
            C29X c29xA0O2 = AbstractC165637oT.A0O(C61682qx.A00(C61682qx.A00(null, num5, 0, jA0D2), num, 0, jA0D2), num2, f2, 0);
            EnumC49622Gn enumC49622Gn3 = EnumC49622Gn.CENTER;
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A29(c201579hQ.A01);
            AbstractC49322Fi.A00(c2ggA05, AbstractC165627oS.A0Y(C61682qx.A00(C61682qx.A00(null, num, 0, jA0D2), num5, 0, jA0D2), C0RG.A0Y, C187118rD.A00(this, 27)));
            AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zk);
            c2ggA05.A2P(c201579hQ.A00);
            c2ggA05.A0D();
            C2GF c2gf = c2ggA05.A00;
            if (c2gf != null) {
                arrayListA0t3.add(c2gf);
            }
            AnonymousClass271 anonymousClass2712 = new AnonymousClass271(null, null, enumC49622Gn3, null, null, arrayListA0t3, false);
            c29xA0O2.A01(anonymousClass2712.A0J(), c41681s6);
            arrayListA0t.add(anonymousClass2712);
        }
        AnonymousClass271 anonymousClass2713 = new AnonymousClass271(c28u2, c28u2, enumC49622Gn, null, null, arrayListA0t, false);
        c29xA0d2.A01(anonymousClass2713.A0J(), c41681s6);
        return new C2YA(anonymousClass2713, c03rArrA1Q, null);
    }
}
