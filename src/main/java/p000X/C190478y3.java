package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.io.File;
import java.util.Map;

/* renamed from: X.8y3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190478y3 extends C1H4 {
    public final InterfaceC22044Aeg A00;
    public final InterfaceC22180Ah9 A01;
    public final InterfaceC22189AhI A02;
    public final C190438xx A03;
    public final InterfaceC22192AhL A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final C08Q A09;
    public final int A0A;
    public final int A0B;
    public final InterfaceC22045Aeh A0C;
    public final InterfaceC90084Ig A0D;
    public final EnumC190538yA A0E;
    public final C1727985d A0F;
    public final Map A0G;
    public final boolean A0H;

    public C190478y3(InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22189AhI interfaceC22189AhI, C190438xx c190438xx, EnumC190538yA enumC190538yA, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, Long l, String str, String str2, String str3, Map map, C08Q c08q, int i, int i2, boolean z) {
        AbstractC93744aC.A1L(str, 1, interfaceC22044Aeg);
        this.A06 = str;
        this.A07 = str2;
        this.A08 = str3;
        this.A0E = enumC190538yA;
        this.A03 = c190438xx;
        this.A0B = i;
        this.A0A = i2;
        this.A0D = interfaceC90084Ig;
        this.A00 = interfaceC22044Aeg;
        this.A02 = interfaceC22189AhI;
        this.A0H = z;
        this.A0G = map;
        this.A09 = c08q;
        this.A01 = interfaceC22180Ah9;
        this.A0C = interfaceC22045Aeh;
        this.A0F = c1727985d;
        this.A04 = interfaceC22192AhL;
        this.A05 = l;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        final long jA00;
        Integer num;
        Drawable drawable;
        C4ZN bpd;
        C78673l8 c78673l8;
        String str;
        C24750yX.A0G(c479229a, 0);
        final CallerContext callerContextA0B = CallerContext.A0B("SharedStackCardImageComponent");
        C190438xx c190438xx = this.A03;
        boolean z = c190438xx.A0Q;
        C1282862g c1282862g = (C1282862g) C188018sx.A01(c479229a, this, new Object[]{this.A02}, 48);
        if (this.A0C != null) {
            String str2 = this.A06;
            C24750yX.A0G(str2, 0);
            jA00 = C66I.A00(AbstractC93734aB.A0G(str2));
        } else {
            jA00 = -1;
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, C8y5.A00);
        Object objA00 = c2jgA00.A00();
        if (c1282862g != null) {
            num = c1282862g.A06;
            drawable = c1282862g.A00;
        } else {
            num = null;
            drawable = null;
        }
        C2JI.A00(c479229a, new C29110DnJ(9, jA00, this, c2jgA00), new Object[]{this.A01, Long.valueOf(jA00), objA00});
        if (num != null && drawable != null) {
            return new C38520IOn(drawable, this.A0E, num.intValue());
        }
        C53G c53gA0P = AbstractC165627oS.A0P();
        ((HTF) c53gA0P).A09 = null;
        ((HTF) c53gA0P).A07 = C8AF.A01(this.A0B, this.A0A);
        AbstractC165607oQ.A1J(c53gA0P, AbstractC165637oT.A05(c479229a, this.A0E.cornerRadiusDp));
        C1282862g c1282862g2 = c190438xx.A07;
        if (c1282862g2 != null) {
            C1727985d c1727985d = this.A0F;
            bpd = c1727985d != null ? (AbstractC36457HTv) c1727985d.A00.getValue() : null;
        } else if (z) {
            bpd = new BPD(20, c190438xx.A00, 1308622847);
        }
        ((HTF) c53gA0P).A0A = bpd;
        Integer num2 = c190438xx.A0E;
        if (num2 != null) {
            c53gA0P.A03(num2.intValue());
            c53gA0P.A0M = true;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C53E c53eA06 = C53C.A06(c41681s6);
        String strA03 = this.A06;
        Context context = c41681s6.A0C;
        String path = context.getCacheDir().getPath();
        C24750yX.A0C(path);
        if (AbstractC18130li.A0V(strA03, path, false)) {
            strA03 = C24750yX.A03(Uri.fromFile(new File(strA03)));
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strA03);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2S(C5LL.A01(uriA04, this.A0G));
        AbstractC165617oR.A18(c53eA06, c53gA0P);
        c53eA06.A2T(callerContextA0B);
        c53eA06.A0q(100.0f);
        c53eA06.A0b(100.0f);
        C2GD c2gd = C2GD.ABSOLUTE;
        c53eA06.A25(c2gd);
        c53eA06.A2H(false);
        c53eA06.A00.A07 = Boolean.valueOf(this.A0H);
        String str3 = "";
        if (c190438xx.A09.ordinal() == 1 && (str = c190438xx.A0G) != null) {
            str3 = str;
        }
        c53eA06.A2L(str3);
        c53eA06.A2Q(new AbstractC36459HTy() { // from class: X.8y6
            @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
            public void C4k(Drawable drawable2, Throwable th, long j) {
                InterfaceC22180Ah9 interfaceC22180Ah9;
                long j2 = jA00;
                if (j2 == -1 || (interfaceC22180Ah9 = this.A01) == null) {
                    return;
                }
                interfaceC22180Ah9.DIV(EnumC1728985n.A04, j2, false);
            }

            @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
            public void C5g(Drawable drawable2, C4LF c4lf, int i, long j) {
                Photo photo;
                InterfaceC22192AhL interfaceC22192AhL;
                InterfaceC22180Ah9 interfaceC22180Ah9;
                C08Q c08q;
                C190478y3 c190478y3 = this;
                String str4 = c190478y3.A07;
                if (str4 != null && str4.length() != 0 && (c08q = c190478y3.A09) != null) {
                    c08q.invoke(str4, c190478y3.A08, false, c190478y3.A06);
                }
                long j2 = jA00;
                if (j2 != -1 && (interfaceC22180Ah9 = c190478y3.A01) != null) {
                    interfaceC22180Ah9.DIV(EnumC1728985n.A05, j2, false);
                }
                if (!AbstractC23750vr.A07(AbstractC165637oT.A1b(5)).contains(Integer.valueOf(i)) || (photo = c190478y3.A03.A06) == null || (interfaceC22192AhL = c190478y3.A04) == null) {
                    return;
                }
                CallerContext callerContext = callerContextA0B;
                C24750yX.A0F(callerContext);
                interfaceC22192AhL.BjN(callerContext, photo, c190478y3.A05);
            }
        });
        c53eA06.A2E(AnonymousClass001.A1S(null));
        c53eA06.A1a(null);
        C53C c53cA0E = AbstractC165617oR.A0E(c53eA06);
        if (c2jgA00.A00() == EnumC1728985n.A04 || c2jgA00.A00() == EnumC1728985n.A03) {
            int color = context.getColor(C01872._name_removed__res_0x7f1800de);
            float fA04 = AbstractC165627oS.A04(context);
            float[] fArr = {fA04, fA04, fA04, fA04, 0.0f, 0.0f, 0.0f, 0.0f};
            AbstractC165637oT.A1U(fArr, fA04);
            C29Y c29y = C29X.A02;
            Integer num3 = C0RG.A00;
            C29X c29xA0Q = AbstractC165637oT.A0Q(null, num3, color, 2);
            Integer num4 = C0RG.A01;
            return new C169417vu(C2H5.A0Q(c41681s6, AbstractC165647oU.A0Q(C61672qw.A00(c29xA0Q, num4, 1.0f, 1), num3, num4, 100.0f, 0)), null, fArr);
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A00, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c53cA0E);
        if (C18O.A1Y(c190438xx.A0C, true)) {
            EnumC78663l7 enumC78663l7 = EnumC78663l7.A0f;
            Integer num5 = C0RG.A0C;
            Integer num6 = C0RG.A0l;
            Integer num7 = C0RG.A0Y;
            C29X c29xA01 = C61692qy.A01(null, num7, c2gd, 1);
            long jA02 = C8t6.A02(num7);
            c78673l8 = new C78673l8(AbstractC120875mq.A00(AbstractC165637oT.A0U(C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A15, 1, jA02), C0RG.A1O, 0, jA02), AbstractC480029j.A08(c2h4A0V, 2132023450), 0), 0.7f), enumC78663l7, num5, num6);
        } else {
            c78673l8 = null;
        }
        c2h4A0V.A00(c78673l8);
        return AbstractC165617oR.A0J(c1282862g2 != null ? new C9O6(AbstractC93754aD.A0O(), c1282862g2, true, false) : null, c41681s6, c2h4A0V, c29xA00);
    }
}
