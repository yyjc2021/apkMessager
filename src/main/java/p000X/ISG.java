package p000X;

import android.graphics.Typeface;
import android.text.Layout;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public ISG() {
        super("FBMessengerCallToActionButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            ISG isg = (ISG) c89744Gn.A00.A01;
            L02 l02 = isg.A00;
            C118825ig c118825ig = isg.A01;
            C18P.A1I(l02, c118825ig);
            L02 l02B0l = l02.B0l(41);
            if (l02B0l != null) {
                C36597Ha8.A0A(l02B0l, c118825ig);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C118825ig c118825ig = this.A01;
        L02 l02 = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(c118825ig, l02);
        boolean z = l02.getBoolean(61, false);
        String string = l02.getString(56);
        String string2 = l02.getString(51);
        Layout.Alignment alignment = "LEFT".equals(string2) ? Layout.Alignment.ALIGN_NORMAL : ("RIGHT".equals(string2) || !"CENTER".equals(string2)) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        c94094anA05.A00.A0G = StringLocaleUtil.toUpperCaseLocaleSafe(string);
        int iAf3 = z ? 1124073472 : l02.Af3(c118825ig, 57, 65, -16743169);
        C94084am c94084am = c94094anA05.A00;
        c94084am.A00 = iAf3;
        c94084am.A05 = AbstractC22352AkD.A01(c94094anA05, 14.0f);
        c94094anA05.A2M(!z);
        c94094anA05.A0a(44.0f);
        c94094anA05.A00.A0B = alignment;
        Typeface typefaceA00 = C43911wQ.A00(c41681s6.A0C, null, C0RG.A00, C0RG.A0C);
        C94084am c94084am2 = c94094anA05.A00;
        c94084am2.A08 = typefaceA00;
        c94084am2.A0E = C41181JdV.A00;
        AbstractC165607oQ.A1N(c94094anA05, c41681s6, ISG.class, "FBMessengerCallToActionButtonComponent");
        if (!z) {
            c94094anA05.A0I();
        }
        c94094anA05.A0D();
        C94084am c94084am3 = c94094anA05.A00;
        C24750yX.A0C(c94084am3);
        return c94084am3;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
