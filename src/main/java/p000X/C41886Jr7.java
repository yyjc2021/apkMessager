package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;

/* renamed from: X.Jr7 */
/* loaded from: classes8.dex */
public final class C41886Jr7 {
    public InterfaceC165107nL A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Context A04;
    public final Fragment A05;
    public final C51p A06;
    public static final String[] A08 = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    public static final String[] A07 = {"android.permission.ACCESS_COARSE_LOCATION"};

    public C41886Jr7(Context context, Fragment fragment) {
        this.A04 = context;
        this.A05 = fragment;
        this.A03 = AbstractC36436HSr.A0f(context);
        C51p c51p = (C51p) AbstractC272018e.A05(49243);
        this.A06 = c51p;
        this.A01 = C273518x.A00(65570);
        this.A02 = C273518x.A00(114698);
        this.A00 = fragment != null ? c51p.A01(fragment) : c51p.A00(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C41886Jr7 c41886Jr7, String str, String str2, String str3, String str4, Map map) {
        String str5;
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A03, C18M.A00(1283));
        double dA00 = AbstractC36437HSs.A00(((InterfaceC17960lN) C272118f.A01(131160)).now());
        String strA04 = ((C30841Pv) C273418w.A0D(c41886Jr7.A01)).A04(C1QL.A2T);
        if (strA04 == null) {
            strA04 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        map.put("family_device_id", strA04);
        map.put(ECE.A00(50), AbstractC22361AkM.A0s(c41886Jr7.A02));
        String str6 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        if (str3 != null) {
            str5 = str3;
            if (str3.length() == 0) {
                str5 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
        }
        map.put(Property.SYMBOL_Z_ORDER_SOURCE, str5);
        int length = str4.length();
        if (length != 0) {
            str6 = str4;
        }
        map.put("entry_point", str6);
        if (c62112rgA00.isSampled()) {
            String strA00 = AbstractC53004Pxg.A00(C0RG.A0E);
            if (str3 == null || str3.length() == 0) {
                str3 = strA00;
            }
            if (length == 0) {
                str4 = strA00;
            }
            c62112rgA00.A7f(AbstractC93724aA.A00(443), AbstractC10760Rg.A0b(str3, str4, '.'));
            c62112rgA00.A7f("event", str);
            c62112rgA00.A5g(ECE.A00(140), Double.valueOf(dA00));
            c62112rgA00.A7f("access_level", str2);
            c62112rgA00.A6Z("extra", map);
            c62112rgA00.Beo();
        }
    }

    public final void A01(RequestPermissionsConfig requestPermissionsConfig, InterfaceC44533KyF interfaceC44533KyF, String str, MJh mJh, String[] strArr) {
        C24750yX.A0I(strArr, requestPermissionsConfig);
        String str2 = mJh.callerName;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A03);
        A00(fbUserSessionA04, this, "os_prompt_impression", "precise", str2, str, AnonymousClass001.A0w());
        C24750yX.A0G(fbUserSessionA04, 0);
        this.A00.AHe(requestPermissionsConfig, new C42660KGe(fbUserSessionA04, this, interfaceC44533KyF, str2, str), strArr);
    }
}
