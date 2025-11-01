package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38581IQx extends C1H4 {
    public static final Integer A06 = C0RG.A1G;
    public List A04 = null;
    public C40949JZe A02 = null;
    public List A03 = null;
    public C41766JnB A01 = null;
    public AnonymousClass473 A00 = null;
    public Function0 A05 = null;

    public C38581IQx() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0T;
        String strA08;
        EnumC40028Iys enumC40028Iys;
        EnumC40033Iyx enumC40033Iyx;
        EnumC40033Iyx enumC40033Iyx2;
        EnumC40033Iyx enumC40033Iyx3;
        Float f;
        C24750yX.A0G(c479229a, 0);
        float fA00 = AbstractC42038JuL.A00(c479229a, EnumC40024Iyo.A0E);
        Drawable drawableA01 = AbstractC41132Jch.A01(c479229a, new C43374KeM(c479229a, this, fA00, 5), new Object[]{Float.valueOf(fA00)});
        List list = this.A03;
        if (list == null) {
            list = C17700kr.A00;
        }
        C29Y c29y = C29X.A02;
        C43994Kop c43994Kop = new C43994Kop(1, c479229a, this);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, c43994Kop);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int size = list.size();
        if (size > 3) {
            size = 3;
        }
        C40949JZe c40949JZe = this.A02;
        if (c40949JZe == null || (c29xA0T = c40949JZe.A00) == null) {
            C29X c29xA0U = AbstractC22362AkN.A0U(AbstractC165637oT.A0J(null, AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A0o), 0), AbstractC165607oQ.A0s(C0RG.A1G, 0, AbstractC165627oS.A0F()), 0, AbstractC165617oR.A06());
            if (drawableA01 == null) {
                drawableA01 = null;
            }
            c29xA0T = AbstractC165637oT.A0T(c29xA0U, num, drawableA01);
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA00 = C61692qy.A01(AbstractC165637oT.A0I(null, AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A0q), 0), C0RG.A08, "meta_ai_sources", 2).A00(c29xA0T);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        boolean z = false;
        if (size > 0) {
            z = true;
            C40949JZe c40949JZe2 = this.A02;
            float fFloatValue = (c40949JZe2 == null || (f = c40949JZe2.A04) == null) ? 20.0f : f.floatValue();
            C2GD c2gd = C2GD.RELATIVE;
            Integer num2 = C0RG.A0Y;
            float f2 = fFloatValue - 6.0f;
            C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(null, num2, c2gd, 1), num, (f2 * size) + 6.0f, 0);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            int i = 0;
            for (Object obj : AbstractC12100Xa.A0p(list, size)) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                String str = (String) obj;
                C29X c29xA01 = C61692qy.A01(null, num2, C2GD.ABSOLUTE, 1);
                C28u c28u = C28u.CENTER;
                C29X c29xA0H = AbstractC22362AkN.A0H(C80U.A00(C61692qy.A01(c29xA01, num, c28u, 1), C0RG.A1O, C2H6.A03(AbstractC22356AkH.A07(), -i)), f2 * i, 0);
                C41681s6 c41681s64 = c2h4A0V3.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uriA04, null);
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                C53V c53v = C53V.A05;
                C29X c29xA0O2 = AbstractC22363AkO.A0O(AbstractC22361AkM.A0O(null, num2, 1), num, fFloatValue, 0);
                C40949JZe c40949JZe3 = this.A02;
                if (c40949JZe3 == null || (enumC40033Iyx2 = c40949JZe3.A01) == null) {
                    enumC40033Iyx2 = EnumC40033Iyx.A0D;
                }
                C29X c29xA0N = AbstractC165637oT.A0N(c29xA0O2, AbstractC22358AkJ.A0n(num, AbstractC42038JuL.A03(c2h4A0V4, enumC40033Iyx2, null)), num, c28u, 1);
                C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c2h4A0V4.A00, 0);
                C40949JZe c40949JZe4 = this.A02;
                if (c40949JZe4 == null || (enumC40033Iyx3 = c40949JZe4.A01) == null) {
                    enumC40033Iyx3 = EnumC40033Iyx.A0D;
                }
                int iA03 = AbstractC42038JuL.A03(c2h4A0V4, enumC40033Iyx3, null);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                c1287564uA0K.A07(anonymousClass277, 2.0f);
                c1287564uA0K.A08(anonymousClass277, iA03);
                AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
                c1287564uA0K.A07(anonymousClass2772, 2.0f);
                c1287564uA0K.A08(anonymousClass2772, iA03);
                AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
                c1287564uA0K.A07(anonymousClass2773, 2.0f);
                c1287564uA0K.A08(anonymousClass2773, iA03);
                AnonymousClass277 anonymousClass2774 = AnonymousClass277.END;
                c1287564uA0K.A07(anonymousClass2774, 2.0f);
                c1287564uA0K.A08(anonymousClass2774, iA03);
                c1287564uA0K.A02(fFloatValue / 2.0f);
                AbstractC165627oS.A1H(new C38594IRl(null, null, null, scaleType, new C42431K7h(i, 0, c2h4A0V4, this), c53v, interfaceC162197iLA01, null, c29xA0N.A00(C61692qy.A01(AbstractC36439HSu.A0U(null, C0RG.A05, new HU7(10)), C0RG.A01, c1287564uA0K.A01(), 1)), "MetaAISearchSourceComponent", 0, false, true), c41681s64, c2h4A0V4, c2h4A0V3, c29xA0H);
                i = i2;
            }
            AbstractC22353AkE.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA0O);
        }
        if (c40949JZe == null || (strA08 = c40949JZe.A05) == null) {
            strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026683);
        }
        if (c40949JZe == null || (enumC40028Iys = c40949JZe.A03) == null) {
            enumC40028Iys = EnumC40028Iys.A06;
        }
        if (c40949JZe == null || (enumC40033Iyx = c40949JZe.A02) == null) {
            enumC40033Iyx = EnumC40033Iyx.A2w;
        }
        AnonymousClass271 anonymousClass271A0J = AbstractC165617oR.A0J(new IQY(null, C61682qx.A00(C61692qy.A01(null, num, C28u.CENTER, 1), C0RG.A1G, 0, z ? AbstractC165627oS.A0F() : AbstractC165617oR.A04()), EnumC65342xb.CENTER, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, strA08, null, null, null, 1, 0, false), c41681s62, c2h4A0V2, c29xA00);
        Integer num3 = C0RG.A01;
        return AbstractC165607oQ.A0Y(AbstractC36435HSq.A16(anonymousClass271A0J, c29y2, new KKZ(num3, num3, num3), C43763Kkl.A00(c2h4A0V, this, 2), null), c41681s6, c2h4A0V, c29xA0Y);
    }
}
