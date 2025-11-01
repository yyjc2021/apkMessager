package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Layout;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IUH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A00;

    public IUH() {
        super("PaymentInvoiceBannerButtonsComponent");
    }

    public static IIO A05(C41681s6 c41681s6) {
        IUH iuh = new IUH();
        IIO iio = new IIO(iuh, c41681s6, 0, 0);
        iio.A03 = new String[]{"fbUserSession", "paymentInvoiceBanner"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        iio.A02 = bitSetA1D;
        iio.A01 = iuh;
        iio.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iio;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1321154314) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            HT4 ht4 = (HT4) AbstractC22354AkF.A0v(c89744Gn);
            JQT jqt = (JQT) C272118f.A01(115069);
            String strA0o = ht4.A0o();
            if (strA0o != null) {
                Context context = c41681s6.A0C;
                Uri uriA04 = C0C4.A04(strA0o);
                Intent intentA07 = jqt.A01.A07(context, uriA04);
                if (intentA07 == null) {
                    intentA07 = NPS.A01(context, uriA04);
                    intentA07.addCategory(AbstractC93724aA.A00(122));
                }
                intentA07.addFlags(268435456);
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && intentA07.resolveActivity(packageManager) != null) {
                    AbstractC36435HSq.A10(jqt.A00).A03().A0B(context, intentA07);
                    return null;
                }
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C58462jc c58462jc = this.A00;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        ImmutableList immutableListA0c = c58462jc.A0c(-1161803523, C58462jc.class, -1586336358);
        int i = 0;
        while (i < immutableListA0c.size()) {
            HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListA0c, i);
            C94094an c94094anA05 = C94084am.A05(c41681s6);
            String strA0q = ht4A0G.A0q();
            C94084am c94084am = c94094anA05.A00;
            c94084am.A0G = strA0q;
            c94084am.A05 = AbstractC22352AkD.A01(c94094anA05, 15.0f);
            c94094anA05.A0z(10.0f);
            c94094anA05.A0w(i == 0 ? 0.0f : 12.0f);
            c94094anA05.A2P(R.attr._name_removed__res_0x7f0404f3);
            c94094anA05.A1a(c41681s6.A0G(IUH.class, "PaymentInvoiceBannerButtonsComponent", new Object[]{ht4A0G}, -1321154314));
            Typeface typefaceCreate = Typeface.create((String) null, 1);
            C94084am c94084am2 = c94094anA05.A00;
            c94084am2.A08 = typefaceCreate;
            c94094anA05.A0J();
            c94084am2.A0B = Layout.Alignment.ALIGN_CENTER;
            Context context = c41681s6.A0C;
            C24750yX.A0G(context, 0);
            C7QV c7qv = new C7QV();
            c7qv.A02 = android.R.attr.state_pressed;
            c7qv.A00 = JCC.A00(context, 10.0f);
            boolean zEquals = "PRIMARY".equals(ht4A0G.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(22), 109780401));
            int i2 = C01872._name_removed__res_0x7f18013c;
            if (zEquals) {
                i2 = C01872._name_removed__res_0x7f1802bc;
            }
            c7qv.A01 = context.getColor(i2);
            c94094anA05.A2R(c7qv);
            C7QV c7qv2 = new C7QV();
            c7qv2.A02 = android.R.attr.state_pressed;
            c7qv2.A02 = -16842919;
            c7qv2.A00 = JCC.A00(context, 10.0f);
            int i3 = C01872._name_removed__res_0x7f180140;
            if (zEquals) {
                i3 = C01872._name_removed__res_0x7f18004f;
            }
            c7qv2.A01 = context.getColor(i3);
            c94094anA05.A2R(c7qv2);
            c94094anA05.A0D();
            anonymousClass273A01.A2P(c94094anA05.A00);
            i++;
        }
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00};
    }
}
