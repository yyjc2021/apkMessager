package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.MbF */
/* loaded from: classes9.dex */
public abstract class AbstractC47035MbF {
    public static final C99544kt A00(NG9 ng9, Integer num, Integer num2, Integer num3, Integer num4) {
        C24750yX.A0G(num, 0);
        C18Q.A0W(num2, num3, num4);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C46081Lpi c46081Lpi = c48213Mw2.A03;
        C99544kt c99544kt = new C99544kt(num, num2, num3, num4, c46081Lpi.A03);
        c99544kt.A02 = c46081Lpi.A02;
        String str = c48213Mw2.A0O.A01;
        c99544kt.A06 = str;
        c99544kt.A05 = NQ1.A03(str);
        String strA00 = XplatRemoteAsset.UNKNOWN;
        try {
            Context context = c48213Mw2.A0P;
            if (context != null) {
                strA00 = BlueDeviceInfoProvider.A00(context).A00();
            }
        } catch (Exception unused) {
        }
        c99544kt.A03 = strA00;
        c99544kt.A0C = AbstractC48418N4g.A01(ng9.A0D);
        Map mapA08 = NQC.A08(C48213Mw2.A00(c48213Mw2));
        C24750yX.A0G(mapA08, 0);
        LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(mapA08);
        Iterator itA12 = AnonymousClass001.A12(mapA08);
        while (itA12.hasNext()) {
            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA12);
            Object key = entryA0z.getKey();
            LO5 lo5 = new LO5();
            lo5.A07("status", ((C46096Lq5) entryA0z.getValue()).A01);
            lo5.A07("bind_date", ((C46096Lq5) entryA0z.getValue()).A00);
            lo5.A07("updated_date", ((C46096Lq5) entryA0z.getValue()).A02);
            lo5.A03("cvv_stored", Boolean.valueOf(((C46096Lq5) entryA0z.getValue()).A03));
            lo5.A03("is_expired", Boolean.valueOf(((C46096Lq5) entryA0z.getValue()).A04));
            linkedHashMapA10.put(key, lo5);
        }
        c99544kt.A0B = linkedHashMapA10;
        return c99544kt;
    }
}
