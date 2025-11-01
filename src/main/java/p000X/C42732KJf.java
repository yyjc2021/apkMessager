package p000X;

import com.mapbox.mapboxsdk.C0424R;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.KJf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42732KJf implements InterfaceC163337kH {
    @Override // p000X.InterfaceC163337kH
    public Object BlL(L02 l02, C118825ig c118825ig) {
        String strA07;
        Object objBGC;
        J2G j2g;
        AbstractC42032JuC.A01(c118825ig);
        C24750yX.A0G(c118825ig.A00, 1);
        int iBGX = l02.BGX();
        switch (iBGX) {
            case 36:
                return new C40787JSh();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new JO3();
            case 88:
                return AbstractC272018e.A05(115288);
            case 49842:
            case 49843:
            case 50978:
                return new C40789JSj();
            case 50162:
                return new C187058r7();
            case 50225:
            case 50890:
                return new C41672JlW();
            default:
                if (!C41967Jsc.A01(iBGX)) {
                    return null;
                }
                switch (iBGX) {
                    case 62:
                        strA07 = l02.getString(58);
                        objBGC = l02.BGC(65, "on");
                        J2G j2g2 = new J2G();
                        j2g2.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 69:
                        strA07 = l02.getString(55);
                        C0CO.A02(strA07);
                        objBGC = l02.BGC(56, "");
                        J2G j2g22 = new J2G();
                        j2g22.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g22;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 80:
                        strA07 = l02.getString(55);
                        objBGC = Boolean.valueOf(l02.getBoolean(57, false));
                        J2G j2g222 = new J2G();
                        j2g222.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 49856:
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("currentIndex", 0);
                        mapA0w.put("numItems", AbstractC36437HSs.A0y(L02.A09(l02)));
                        String string = l02.getString(88);
                        C38947Icr c38947Icr = new C38947Icr();
                        ((J2G) c38947Icr).A00 = new Object[]{string, mapA0w};
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c38947Icr.A01 = new C40770JRp();
                        c38947Icr.A00 = new C52082Sn();
                        j2g = c38947Icr;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 49894:
                    case 49909:
                    case 49914:
                        strA07 = l02.getString(56);
                        objBGC = Boolean.valueOf(l02.getBoolean(53, false));
                        J2G j2g2222 = new J2G();
                        j2g2222.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g2222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 50033:
                        strA07 = l02.getString(63);
                        objBGC = l02.BGC(69, "");
                        J2G j2g22222 = new J2G();
                        j2g22222.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g22222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 50272:
                        strA07 = l02.getString(52);
                        objBGC = 0;
                        J2G j2g222222 = new J2G();
                        j2g222222.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g222222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 50314:
                        strA07 = l02.getString(56);
                        objBGC = Integer.valueOf(l02.getInt(53, -1));
                        J2G j2g2222222 = new J2G();
                        j2g2222222.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g2222222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    case 50616:
                        strA07 = L02.A07(l02);
                        objBGC = l02.BGC(35, null);
                        J2G j2g22222222 = new J2G();
                        j2g22222222.A00 = new Object[]{strA07, objBGC};
                        j2g = j2g22222222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return j2g;
                    default:
                        throw AbstractC22362AkN.A0v(iBGX);
                }
        }
    }
}
