package p000X;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6G2 */
/* loaded from: classes4.dex */
public final class C6G2 {
    public final List A00 = new ArrayList();
    public final List A01 = new ArrayList();
    public final List A02 = new ArrayList();
    public final List A03 = new ArrayList();

    public final void A00() {
        this.A00.clear();
        this.A01.clear();
        this.A02.clear();
        this.A03.clear();
    }

    public final void A01(C6G2 c6g2) {
        List list = this.A00;
        C24750yX.A0G(list, 0);
        c6g2.A00.addAll(list);
        List list2 = this.A01;
        C24750yX.A0G(list2, 0);
        c6g2.A01.addAll(list2);
        List list3 = this.A02;
        C24750yX.A0G(list3, 0);
        c6g2.A02.addAll(list3);
        List list4 = this.A03;
        C24750yX.A0G(list4, 0);
        c6g2.A03.addAll(list4);
    }

    public final void A02(Integer num, String str) {
        C24750yX.A0G(num, 0);
        List list = this.A01;
        C7QO c7qo = new C7QO();
        c7qo.A00 = num;
        switch (num.intValue()) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 24:
            case 25:
            case 29:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
            case 53:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 76:
            case 82:
                if (str == null) {
                    str = StrictModeDI.empty;
                    break;
                }
                break;
        }
        c7qo.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c7qo);
    }

    public final void A03(String str, Integer num) {
        C24750yX.A0G(num, 1);
        List list = this.A00;
        C7QN c7qn = new C7QN();
        c7qn.A01 = str;
        c7qn.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c7qn);
    }

    public final void A04(String str, String str2) {
        List list = this.A03;
        C7Sx c7Sx = new C7Sx();
        c7Sx.A01 = str;
        c7Sx.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c7Sx);
    }

    public final void A05(String str, String str2, String str3) {
        C24750yX.A0I(str, str2);
        List list = this.A02;
        if (str3 == null) {
            str3 = "";
        }
        list.add(new C53539QNe(str, str2, str3));
    }
}
