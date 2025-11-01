package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Deprecated;

@Deprecated(message = "use {@link AutofillLogger}")
/* renamed from: X.Mxl */
/* loaded from: classes9.dex */
public final class C48243Mxl {
    public WeakReference A00;

    /* JADX WARN: Removed duplicated region for block: B:56:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C48389N2c A00(C48243Mxl c48243Mxl, String str) {
        LinkedHashMap linkedHashMapA00;
        String str2;
        NG9 ng9 = (NG9) c48243Mxl.A00.get();
        if (ng9 == null) {
            return C48389N2c.A00("", str);
        }
        C48213Mw2 c48213Mw2 = ng9.A07;
        C46081Lpi c46081Lpi = c48213Mw2.A03;
        C48389N2c c48389N2cA00 = C48389N2c.A00(c46081Lpi.A03, str);
        c48389N2cA00.A0D = "CONTACT_AUTOFILL";
        c48389N2cA00.A0A = EnumC99524kr.A03.value;
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC44810L6p.A1O("is_bloks_screen", mapA0w, false);
        String strA00 = XplatRemoteAsset.UNKNOWN;
        try {
            Context context = c48213Mw2.A0P;
            if (context != null) {
                strA00 = BlueDeviceInfoProvider.A00(context).A00();
            }
        } catch (Exception unused) {
        }
        mapA0w.put("family_device_id", strA00);
        int iHashCode = str.hashCode();
        if (iHashCode != -1993895147) {
            if (iHashCode != -1824420039) {
                str2 = iHashCode == -1796214034 ? "DECLINED_SAVE" : "ACCEPTED_SAVE";
            } else if (str.equals("PROMPTED_SAVE")) {
                mapA0w.put("presented_end_of_session", String.valueOf(c46081Lpi.A07));
            }
            c48389N2cA00.A0G = mapA0w;
            List listA00 = C48213Mw2.A00(c48213Mw2);
            C24750yX.A0G(listA00, 0);
            c48389N2cA00.A0F = !NQC.A03(listA00).isEmpty() ? "credit_card_nux" : "credit_card_pux";
            C46082Lpj c46082Lpj = c48213Mw2.A05;
            MHL mhl = c46082Lpj.A02;
            MHL mhl2 = MHL.A03;
            c48389N2cA00.A0I = C18O.A1W(mhl, mhl2);
            c48389N2cA00.A0J = C18O.A1W(c46082Lpj.A04, mhl2);
            c48389N2cA00.A06 = c48213Mw2.A02.A07;
            c48389N2cA00.A0H = AbstractC48418N4g.A01(ng9.A0D);
            linkedHashMapA00 = AbstractC47060Mbe.A00(c48213Mw2);
            if (linkedHashMapA00 != null) {
                c48389N2cA00.A02("suppress_strategy", linkedHashMapA00.toString());
            }
            c48389N2cA00.A02("has_ads_context", String.valueOf(c46081Lpi.A05));
            return c48389N2cA00;
        }
        if (str.equals(str2)) {
        }
        c48389N2cA00.A0G = mapA0w;
        List listA002 = C48213Mw2.A00(c48213Mw2);
        C24750yX.A0G(listA002, 0);
        c48389N2cA00.A0F = !NQC.A03(listA002).isEmpty() ? "credit_card_nux" : "credit_card_pux";
        C46082Lpj c46082Lpj2 = c48213Mw2.A05;
        MHL mhl3 = c46082Lpj2.A02;
        MHL mhl22 = MHL.A03;
        c48389N2cA00.A0I = C18O.A1W(mhl3, mhl22);
        c48389N2cA00.A0J = C18O.A1W(c46082Lpj2.A04, mhl22);
        c48389N2cA00.A06 = c48213Mw2.A02.A07;
        c48389N2cA00.A0H = AbstractC48418N4g.A01(ng9.A0D);
        linkedHashMapA00 = AbstractC47060Mbe.A00(c48213Mw2);
        if (linkedHashMapA00 != null) {
        }
        c48389N2cA00.A02("has_ads_context", String.valueOf(c46081Lpi.A05));
        return c48389N2cA00;
    }

    public final void A01(C48389N2c c48389N2c) {
        NG9 ng9 = (NG9) this.A00.get();
        if (ng9 != null) {
            C48213Mw2 c48213Mw2 = ng9.A07;
            C46103LqF c46103LqF = c48213Mw2.A04;
            String str = c46103LqF.A03;
            if (str != null) {
                c48389N2c.A0C = str;
            }
            Set set = c46103LqF.A0C;
            if (set != null) {
                TreeSet treeSet = new TreeSet(AbstractC12100Xa.A0w(set));
                treeSet.removeAll(Mb7.A00());
                String strJoin = TextUtils.join(", ", treeSet);
                C24750yX.A0C(strJoin);
                c48389N2c.A0B = strJoin;
                c48389N2c.A03 = strJoin;
            }
            c48389N2c.A04 = AbstractC48725NNn.A00(c48213Mw2);
            c48389N2c.A05 = c48213Mw2.A0O.A01;
        }
    }
}
