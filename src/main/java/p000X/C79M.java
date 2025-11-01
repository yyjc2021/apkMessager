package p000X;

import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.facebook.zero.protocol.params.ZeroRequestBaseParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.79M, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C79M {
    public static ArrayList A01(ZeroRequestBaseParams zeroRequestBaseParams) {
        CarrierAndSimMccMnc carrierAndSimMccMnc = zeroRequestBaseParams.A00;
        String str = zeroRequestBaseParams.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        CarrierAndSimMccMnc.MccMncPair mccMncPair = carrierAndSimMccMnc.A00;
        arrayListA0t.add(new BasicNameValuePair("carrier_mcc", mccMncPair.A00));
        arrayListA0t.add(new BasicNameValuePair("carrier_mnc", mccMncPair.A01));
        CarrierAndSimMccMnc.MccMncPair mccMncPair2 = carrierAndSimMccMnc.A01;
        arrayListA0t.add(new BasicNameValuePair("sim_mcc", mccMncPair2.A00));
        arrayListA0t.add(new BasicNameValuePair("sim_mnc", mccMncPair2.A01));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("interface", str));
        return arrayListA0t;
    }
}
