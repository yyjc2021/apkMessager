package p000X;

import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Brr */
/* loaded from: classes6.dex */
public final class C25186Brr extends C1H4 {
    public int A00;
    public long A01;
    public FbUserSession A02;
    public E8B A03;
    public MediaItem A04;
    public MigColorScheme A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;

    private final C26T A05(InterfaceC881248q interfaceC881248q, MediaItem mediaItem) {
        String strA00 = AbstractC26518Cer.A00(mediaItem.A05);
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c2gd, 1));
        long jA04 = AbstractC165617oR.A04();
        Integer num2 = C0RG.A0N;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, 1, jA04);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6AgU);
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A0C, 0, AbstractC165617oR.A07(resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190061)));
        Integer num3 = C0RG.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165637oT.A0P(c29xA002, num3, 0), num3, resourcesA09.getDrawable(C01903.media_manager_grid_item_top_gradient));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0G;
        MigColorScheme migColorScheme = this.A05;
        C29W c29w = C29W.A03;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(null, num, c2gd, 1), num3, C28u.FLEX_END, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA003 = C61682qx.A00(AbstractC22362AkN.A0c(c29xA01, enumC45451zD, num2, 1), num, 1, C18O.A05(enumC45451zD));
        return AbstractC165607oQ.A0Y(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA003, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA00, null, strA00, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6AgU, c2h4A0V, c29xA0T);
    }

    private final C26T A06(InterfaceC881248q interfaceC881248q, MediaItem mediaItem) {
        if (!C24750yX.areEqual(mediaItem.A0F, "video/mp4")) {
            return null;
        }
        long jA03 = AbstractC065506r.A03(C06q.A05, AbstractC93754aD.A0A(mediaItem.A0C));
        long jA07 = C065606s.A07(C06q.A06, jA03);
        String strA00 = StringLocaleUtil.A00("%d:%02d", AnonymousClass001.A1a(Long.valueOf(jA07), C065606s.A02(jA03)));
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num, c2gd, 1);
        long jA04 = AbstractC165617oR.A04();
        Integer num2 = C0RG.A0j;
        C29X c29xA00 = C61682qx.A00(c29xA01, num2, 1, jA04);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6AgU);
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A0C, 0, AbstractC165617oR.A07(resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190061)));
        Integer num3 = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0P(c29xA002, num3, 0), num3, resourcesA09.getDrawable(C01903.media_manager_grid_item_bottom_gradient), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0G;
        MigColorScheme migColorScheme = this.A05;
        C29W c29w = C29W.A03;
        C29X c29xA013 = C61692qy.A01(null, num, c2gd, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        long jA05 = C18O.A05(enumC45451zD);
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA013, num, 1, jA05), num2, 1, C18O.A05(enumC45451zD));
        return AbstractC165607oQ.A0Y(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA003, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6AgU, c2h4A0V, c29xA012);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA06;
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29479DtI.A00, AbstractC22352AkD.A1b(c479229a));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, 0), C0RG.A1G, C29975E3q.A01(this, 35), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A04.A0G);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A0q(100.0f);
        c53eA06.A0b(100.0f);
        Integer num3 = this.A06;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        MigColorScheme migColorScheme = this.A05;
        c53gA0E.A03(migColorScheme.AeB());
        AbstractC22352AkD.A1F(c53gA0E);
        ((HTF) c53gA0E).A07 = C8AF.A01(250, 250);
        if (num3.intValue() == 3) {
            ((HTF) c53gA0E).A0A = new BPD(4, 4.0f, migColorScheme.BCC());
        }
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iIntValue = this.A06.intValue();
        if (iIntValue == 0) {
            MediaItem mediaItem = this.A04;
            arrayListA0t.add(A05(c2h4A0V, mediaItem));
            c26tA06 = A06(c2h4A0V, mediaItem);
            if (c26tA06 != null) {
                arrayListA0t.add(c26tA06);
            }
        } else if (iIntValue == 1) {
            MediaItem mediaItem2 = this.A04;
            arrayListA0t.add(A05(c2h4A0V, mediaItem2));
            C26T c26tA062 = A06(c2h4A0V, mediaItem2);
            if (c26tA062 != null) {
                arrayListA0t.add(c26tA062);
            }
            boolean z = this.A07;
            boolean z2 = this.A08;
            if (z) {
                ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
                Paint paint = shapeDrawableA0G.getPaint();
                MigColorScheme migColorScheme2 = this.A05;
                paint.setColor(z2 ? migColorScheme2.AWr() : migColorScheme2.BOb());
                shapeDrawableA0G.getPaint().setStyle(Paint.Style.FILL);
                ScaleDrawable scaleDrawable = new ScaleDrawable(shapeDrawableA0G, 0, 0.5f, 0.5f);
                scaleDrawable.setLevel(2000);
                long jA07 = AbstractC22358AkJ.A07();
                Integer num4 = C0RG.A0C;
                C29X c29xA0R = AbstractC22362AkN.A0R(C61682qx.A00(null, num4, 0, jA07), AbstractC165607oQ.A0s(num, 0, jA07));
                EnumC45451zD enumC45451zD = EnumC45451zD.A07;
                C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0c(c29xA0R, enumC45451zD, num4, 1), C0RG.A0N, 1, C18O.A05(enumC45451zD));
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                Drawable drawableA0A = c45761zk.A0A(z2 ? EnumC34131dQ.A1q : EnumC34131dQ.A1z, migColorScheme2.AYk());
                C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V2, 0);
                c49312FhA0V.A2S(AbstractC22358AkJ.A0F(scaleDrawable, drawableA0A));
                AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA0V);
                c26tA06 = C2H5.A0E(c41681s62, c2h4A0V2, c29xA00);
            } else {
                long jA08 = AbstractC22358AkJ.A08();
                int iA02 = AbstractC165617oR.A02(c2h4A0V, jA08);
                MigColorScheme migColorScheme3 = this.A05;
                int iAWr = z2 ? migColorScheme3.AWr() : migColorScheme3.BOb();
                ShapeDrawable shapeDrawableA0G2 = AbstractC22358AkJ.A0G();
                shapeDrawableA0G2.getPaint().setColor(iAWr);
                shapeDrawableA0G2.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
                shapeDrawableA0G2.setIntrinsicHeight(iA02);
                shapeDrawableA0G2.setIntrinsicWidth(iA02);
                ShapeDrawable shapeDrawableA0G3 = AbstractC22358AkJ.A0G();
                shapeDrawableA0G3.getPaint().setColor(migColorScheme3.AYk());
                shapeDrawableA0G3.getPaint().setStyle(Paint.Style.STROKE);
                shapeDrawableA0G3.setIntrinsicHeight(iA02);
                shapeDrawableA0G3.setIntrinsicWidth(iA02);
                shapeDrawableA0G3.getPaint().setStrokeWidth(AbstractC165637oT.A05(c2h4A0V, 2.0d));
                LayerDrawable layerDrawable = new LayerDrawable(new ShapeDrawable[]{shapeDrawableA0G2, shapeDrawableA0G3});
                Integer num5 = C0RG.A0Y;
                C29X c29xA002 = C61672qw.A00(null, num5, 1.0f, 1);
                Integer num6 = C0RG.A0C;
                C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA002, num6, 0, jA08), num, 0, jA08);
                C2GD c2gd = C2GD.ABSOLUTE;
                C29X c29xA012 = C61692qy.A01(c29xA003, num5, c2gd, 1);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                long jA05 = C18O.A05(enumC45451zD2);
                C29X c29xA0c = AbstractC22362AkN.A0c(c29xA012, enumC45451zD2, num6, 1);
                Integer num7 = C0RG.A0N;
                C29X c29xA004 = C61682qx.A00(c29xA0c, num7, 1, jA05);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                AbstractC165607oQ.A1Q(c2h4A0V3, AbstractC165607oQ.A0g(layerDrawable, c2h4A0V3.A00, 0));
                arrayListA0t.add(C2H5.A0F(c41681s62, c2h4A0V3, c29xA004));
                int i = this.A00;
                if (i > 0) {
                    C29X c29xA005 = C61682qx.A00(AbstractC22362AkN.A0c(AbstractC165637oT.A0N(C61682qx.A00(null, num6, 0, jA08), AbstractC165607oQ.A0s(num, 0, jA08), num5, c2gd, 1), enumC45451zD2, num6, 1), num7, 1, C18O.A05(enumC45451zD2));
                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                    String strValueOf = String.valueOf(i);
                    C29T c29t = C29T.A04;
                    c26tA06 = AbstractC165607oQ.A0Z(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, C29V.A0G, null, c29t, this.A05, null, strValueOf, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s62, c2h4A0V4, c29xA005);
                }
            }
            arrayListA0t.add(c26tA06);
        } else if (iIntValue != 2) {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            long j = this.A01;
            C29X c29xA0L = AbstractC22361AkM.A0L(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), 1);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('+');
            sbA0k.append(j);
            String string = sbA0k.toString();
            C29T c29t2 = C29T.A05;
            c2h4A0V5.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, C29V.A0G, null, c29t2, this.A05, null, string, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
            c26tA06 = C2H5.A07(c41681s62, c2h4A0V5, c29xA0L);
            arrayListA0t.add(c26tA06);
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA01);
    }
}
