package p000X;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.quicklog.EventBuilder;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NNL {
    public final C273418w A00 = C273518x.A00(16831);
    public final C273418w A01 = C273318u.A00(132415);
    public final C273418w A02 = AbstractC165607oQ.A0L();

    public static final void A00(EnumC46610MHs enumC46610MHs, NNL nnl) {
        EnumC57652i8 enumC57652i8A06 = ((FbDataConnectionManager) C273418w.A0D(nnl.A00)).A06();
        C24750yX.A0C(enumC57652i8A06);
        String strName = (enumC57652i8A06 == EnumC57652i8.A03 || enumC57652i8A06 == EnumC57652i8.A04 || enumC57652i8A06 == EnumC57652i8.A05 || enumC57652i8A06 == EnumC57652i8.A06) ? enumC57652i8A06.name() : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        if (strName.length() <= 0) {
            throw C18N.A0k();
        }
        A02(nnl, AbstractC10760Rg.A0b(enumC46610MHs.name(), C24750yX.A04(strName), '_'), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(EnumC46610MHs enumC46610MHs, NNL nnl, Map map) {
        Enum r2;
        TelephonyManager telephonyManager;
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        String strName = enumC46610MHs.name();
        A02(nnl, strName, map);
        C0M4 c0m4 = nnl.A01.A00;
        Object systemService = ((C47675MmL) c0m4.get()).A00.getSystemService("connectivity");
        if (!(systemService instanceof ConnectivityManager) || (connectivityManager = (ConnectivityManager) systemService) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            r2 = MGC.A04;
        } else if (!activeNetworkInfo.isConnected()) {
            r2 = MGC.A03;
        } else if (activeNetworkInfo.getType() == 1) {
            r2 = MGC.A05;
        } else if (activeNetworkInfo.getType() == 0) {
            r2 = MGC.A02;
        }
        int iOrdinal = r2.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 3) {
            Object systemService2 = ((C47675MmL) c0m4.get()).A00.getSystemService("phone");
            if ((systemService2 instanceof TelephonyManager) && (telephonyManager = (TelephonyManager) systemService2) != null) {
                switch (telephonyManager.getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        r2 = MGD.A02;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        r2 = MGD.A03;
                        break;
                    case 13:
                        r2 = MGD.A04;
                        break;
                }
            } else {
                r2 = MGD.A05;
            }
        }
        String strName2 = r2.name();
        if (strName2.length() <= 0) {
            throw C18N.A0k();
        }
        A02(nnl, AbstractC10760Rg.A0b(strName, C24750yX.A04(strName2), '_'), map);
    }

    public static final void A02(NNL nnl, String str, Map map) {
        EventBuilder eventBuilderMarkEventBuilder = C273418w.A0C(nnl.A02).markEventBuilder(30540837, str);
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                eventBuilderMarkEventBuilder.annotate(AnonymousClass001.A0j(entryA13), entryA13.getValue().toString());
            }
        }
        eventBuilderMarkEventBuilder.report();
    }

    public final void A03(EnumC46610MHs enumC46610MHs) {
        A02(this, enumC46610MHs.name(), null);
    }

    public final void A04(EnumC46610MHs enumC46610MHs, String str, String str2, long j) {
        C06A c06aA0E = ECF.A0E(0);
        c06aA0E.put("bug_id", str2);
        c06aA0E.put("attachment_size", Long.valueOf(j));
        c06aA0E.put("attachment_name", str);
        A01(enumC46610MHs, this, c06aA0E);
    }
}
