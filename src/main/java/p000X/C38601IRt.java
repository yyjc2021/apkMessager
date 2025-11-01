package p000X;

import android.text.TextUtils;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.android.maps.model.LatLng;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.IRt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38601IRt extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    public C38601IRt() {
        super("NTFBStaticMapComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ?? EmptyList;
        String strSubstring;
        L02 l02 = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, l02);
        StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = new StaticMapView$StaticMapOptions(L02.A08(l02, "nt_static_map", 86));
        staticMapView$StaticMapOptions.A04 = "NTFBStaticMapComponentSpec.java";
        LatLng latLng = new LatLng(l02.Ap7(57, 0.0f), l02.Ap7(58, 0.0f));
        List listA00 = JG7.A00(l02, 59);
        List listA002 = JG7.A00(l02, 61);
        if (listA00 == null || listA002 == null || listA00.size() != listA002.size()) {
            EmptyList = Collections.emptyList();
            C24750yX.A0C(EmptyList);
        } else {
            EmptyList = C18O.A0r(listA00);
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                EmptyList.add(new LatLng(Double.parseDouble(C18N.A0w(listA00, i)), Double.parseDouble(C18N.A0w(listA002, i))));
            }
        }
        staticMapView$StaticMapOptions.A01(latLng);
        if (EmptyList.isEmpty()) {
            strSubstring = null;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (!TextUtils.isEmpty("")) {
                sbA0k.append("|color:");
                sbA0k.append("");
            }
            for (LatLng latLng2 : EmptyList) {
                sbA0k.append('|');
                sbA0k.append(latLng2.A00);
                sbA0k.append(',');
                sbA0k.append(latLng2.A01);
            }
            strSubstring = sbA0k.toString().substring(zA0Q ? 1 : 0);
        }
        staticMapView$StaticMapOptions.A06 = strSubstring;
        float fAp7 = l02.Ap7(63, -1.0f);
        if (fAp7 >= 0.0f) {
            staticMapView$StaticMapOptions.A0B = String.valueOf((int) fAp7);
        }
        int iAp7 = (int) l02.Ap7(55, 0.0f);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("color:0x");
        Locale locale = Locale.US;
        sbA0k2.append(String.format(locale, "%08X", AnonymousClass001.A1Z(65535)).toUpperCase(locale));
        sbA0k2.append('|');
        sbA0k2.append(latLng.A00);
        sbA0k2.append(',');
        sbA0k2.append(latLng.A01);
        sbA0k2.append('|');
        sbA0k2.append(iAp7);
        staticMapView$StaticMapOptions.A03 = AnonymousClass001.A0g(sbA0k2, 'm');
        ITU itu = new ITU();
        C38319IGu c38319IGu = new C38319IGu(itu, c41681s6, 0, 0);
        c38319IGu.A03 = new String[]{"staticMapOptions"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(zA0Q ? 1 : 0);
        c38319IGu.A02 = bitSetA1D;
        c38319IGu.A01 = itu;
        c38319IGu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itu.A02 = staticMapView$StaticMapOptions;
        bitSetA1D.set(0);
        c38319IGu.A01.A01 = L02.A00(l02, 0.0f, 62);
        c38319IGu.A01.A00 = L02.A00(l02, 0.0f, 56);
        c38319IGu.A01.A03 = l02.getBoolean(79, false);
        AbstractC88894Cm.A05(c38319IGu.A02, c38319IGu.A03, zA0Q ? 1 : 0);
        c38319IGu.A0D();
        ITU itu2 = c38319IGu.A01;
        C24750yX.A0C(itu2);
        return itu2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
