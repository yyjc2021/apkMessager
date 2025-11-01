package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$drawable.C01925;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class IOR extends C1H4 {
    public final ContactEntryModel A00;
    public final NG9 A01;

    public IOR(ContactEntryModel contactEntryModel, NG9 ng9, Integer num) {
        C18Q.A0W(ng9, contactEntryModel, num);
        this.A01 = ng9;
        this.A00 = contactEntryModel;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C03R c03r;
        C49302Fg c49302FgA03;
        int i;
        Object objA0t;
        Object objA0N;
        String strA0j;
        C24750yX.A0G(c479229a, 0);
        NG9 ng9 = this.A01;
        ContactEntryModel contactEntryModel = this.A00;
        ContactValuesModel contactValuesModel = contactEntryModel.A00;
        boolean zA0Q = C24750yX.A0Q(0, ng9, contactValuesModel);
        EnumC39715Itk[] enumC39715ItkArrValues = EnumC39715Itk.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (EnumC39715Itk enumC39715Itk : enumC39715ItkArrValues) {
            if (enumC39715Itk instanceof C37800Hxh) {
                strA0j = contactValuesModel.A0F;
            } else if (enumC39715Itk instanceof C37799Hxg) {
                strA0j = contactValuesModel.A02;
            } else if (enumC39715Itk instanceof C37798Hxf) {
                strA0j = contactValuesModel.A0C;
            } else {
                if (enumC39715Itk instanceof C37797Hxe) {
                    String str = contactValuesModel.A04;
                    List listA1E = AbstractC93734aB.A1E(new String[]{contactValuesModel.A03, contactValuesModel.A0D});
                    List listA1E2 = AbstractC93734aB.A1E(new String[]{str, !listA1E.isEmpty() ? C18O.A0j(" ", listA1E, null) : null});
                    if (!listA1E2.isEmpty()) {
                        strA0j = C18O.A0j(", ", listA1E2, null);
                    }
                } else {
                    List listA1E3 = AbstractC93734aB.A1E(new String[]{contactValuesModel.A07, contactValuesModel.A08});
                    if (!listA1E3.isEmpty()) {
                        strA0j = C18O.A0j(" ", listA1E3, null);
                    }
                }
            }
            if (strA0j != null) {
                AbstractC22356AkH.A1V(enumC39715Itk, strA0j, arrayListA0t);
            }
        }
        Map mapA08 = C05A.A08(arrayListA0t);
        int size = mapA08.size();
        if (size != 0) {
            if (size != zA0Q) {
                objA0t = AbstractC12100Xa.A0N(mapA08.values());
                objA0N = AbstractC93744aC.A0r(C18O.A0j("\n", AbstractC12100Xa.A0o(mapA08.values(), zA0Q ? 1 : 0), null));
            } else {
                EnumC39715Itk enumC39715Itk2 = (EnumC39715Itk) AbstractC12100Xa.A0N(mapA08.keySet());
                Context context = ng9.A00;
                if (enumC39715Itk2 instanceof C37800Hxh) {
                    C24750yX.A0G(context, 0);
                    objA0t = C18N.A0t(context, R.string._name_removed__res_0x7f1401bf);
                } else if (enumC39715Itk2 instanceof C37799Hxg) {
                    C24750yX.A0G(context, 0);
                    objA0t = C18N.A0t(context, R.string._name_removed__res_0x7f1400f3);
                } else if (enumC39715Itk2 instanceof C37798Hxf) {
                    C24750yX.A0G(context, 0);
                    objA0t = C18N.A0t(context, R.string._name_removed__res_0x7f1400a5);
                } else {
                    C24750yX.A0G(context, 0);
                    objA0t = C18N.A0t(context, R.string._name_removed__res_0x7f140006);
                }
                objA0N = AbstractC12100Xa.A0N(mapA08.values());
            }
            c03r = C18N.A17(objA0t, objA0N);
        } else {
            c03r = new C03R("", "");
        }
        String str2 = (String) c03r.first;
        String str3 = (String) c03r.second;
        List list = (List) ng9.A07.A0K.A01;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ContactEntryModel) it.next()).A02 == EnumC99904lX.A02) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            C41681s6 c41681s6 = c479229a.A06;
            int iOrdinal = contactEntryModel.A02.ordinal();
            if (iOrdinal == 0) {
                i = C01903.company_brand_meta_symbol_primary_32;
            } else {
                if (iOrdinal != zA0Q) {
                    throw C18N.A16();
                }
                i = C01925.paypal_offer_icons_old_paypal_glyph;
            }
            long jA08 = AbstractC22358AkJ.A08();
            c49302FgA03 = AbstractC41926Jrr.A03(ng9, c41681s6, null, null, 0.0f, i, jA08, jA08);
        } else {
            c49302FgA03 = null;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A02, zA0Q ? 1 : 0, AbstractC165617oR.A05());
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (c49302FgA03 != null) {
            c2h4A0V.A00(c49302FgA03);
        }
        C28u c28u = C28u.STRETCH;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, zA0Q ? 1 : 0);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C28u c28u2 = C28u.FLEX_START;
        C29X c29xA012 = C61692qy.A01(null, num, c28u2, zA0Q ? 1 : 0);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        JV7 jv7 = ng9.A0G;
        int iA02 = C41601rw.A02.A02(jv7.A00);
        C41681s6 c41681s65 = c2h4A0V3.A00;
        Typeface typefaceA01 = jv7.A01(c41681s65);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s65, str2, 0, iA02);
        AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, Float.floatToRawIntBits(15.0f) | 9221683186994511872L);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V3, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A16(c2imA0Y, zA0Q ? 1 : 0, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y, jA04), zA0Q, false);
        AbstractC165627oS.A1H(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s64, c2h4A0V3, c2h4A0V2, c29xA012);
        C29X c29xA013 = C61692qy.A01(null, num, c28u2, zA0Q ? 1 : 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        Iterator it2 = C18O.A0w(str3, "\n", 0).iterator();
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            long jA042 = AbstractC22363AkO.A04(14.0f);
            int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
            C41681s6 c41681s66 = c2h4A0V4.A00;
            Typeface typefaceA00 = C41966Jsb.A00(jv7.A00, C41922Jrn.A05, c41681s66);
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s66, strA0h, 0, iA00);
            AbstractC165637oT.A1D(c2h4A0V4, c2imA0Y2, 0, jA042);
            AbstractC165647oU.A0r(typefaceA00, c2h4A0V4, c2imA0Y2, jA04);
            c2imA0Y2.A30(null);
            AbstractC165647oU.A16(c2imA0Y2, zA0Q ? 1 : 0, false);
            AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V4, c2imA0Y2, jA04), zA0Q, false);
            AbstractC165627oS.A1K(c2h4A0V4, c2imA0Y2);
        }
        AbstractC22354AkF.A1J(c41681s64, c2h4A0V4, c2h4A0V2, c29xA013);
        return AbstractC165617oR.A0J(C2H5.A0E(c41681s63, c2h4A0V2, c29xA01), c41681s62, c2h4A0V, c29xA00);
    }
}
