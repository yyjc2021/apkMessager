package p000X;

import android.content.ContentResolver;
import android.os.Bundle;
import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D4v {
    public ContentResolver A00;
    public C60342oW A01;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bundle A00(Bundle bundle, D4v d4v, String str) {
        String str2;
        String strGroup;
        String str3;
        String str4;
        Bundle bundleCall = d4v.A00.call(C3FR.A00, str, (String) null, bundle);
        if (bundleCall == null) {
            throw new OxInstallSdkException(ErrorType.UNKNOWN, "api response is null");
        }
        Bundle bundle2 = bundleCall.getBundle("exception");
        if (bundle2 == null) {
            return bundleCall;
        }
        D3O d3oA00 = d4v.A01.A00(bundle2);
        Throwable thA00 = D3O.A00(d3oA00);
        if (thA00 instanceof OxInstallSdkException) {
            throw thA00;
        }
        if (d3oA00.A02 == C0RG.A0C && (str2 = d3oA00.A03) != null) {
            Throwable thA002 = D3O.A00(d3oA00);
            if (str2.contains("api blocked")) {
                throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, thA002);
            }
            Matcher matcher = Pattern.compile("com\\.facebook\\.oxygen\\.sdk\\.app\\.installapi\\.contract\\.OxInstallSdkException: (.*?):").matcher(str2);
            if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                switch (strGroup.hashCode()) {
                    case -2010664371:
                        str3 = "java.io.IOException";
                        if (strGroup.equals(str3)) {
                            throw new OxInstallSdkException(ErrorType.NETWORK_CONNECTION, thA002);
                        }
                        break;
                    case -1994959494:
                        str3 = "java.net.UnknownHostException";
                        if (strGroup.equals(str3)) {
                        }
                        break;
                    case -1955027166:
                        str3 = "java.net.ConnectException";
                        if (strGroup.equals(str3)) {
                        }
                        break;
                    case -1802221002:
                        str4 = "javax.net.ssl.SSLProtocolException";
                        if (strGroup.equals(str4)) {
                            throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, thA002);
                        }
                        break;
                    case -1612915474:
                        str4 = "javax.net.ssl.SSLException";
                        if (strGroup.equals(str4)) {
                        }
                        break;
                    case -1567772193:
                        str3 = "java.net.SocketException";
                        if (strGroup.equals(str3)) {
                        }
                        break;
                    case -1207346082:
                        str3 = "java.net.SocketTimeoutException";
                        if (strGroup.equals(str3)) {
                        }
                        break;
                    case 192191115:
                        str4 = "javax.net.ssl.SSLPeerUnverifiedException";
                        if (strGroup.equals(str4)) {
                        }
                        break;
                    case 478329329:
                        str3 = "sun.net.ConnectionResetException";
                        if (strGroup.equals(str3)) {
                        }
                        break;
                    case 914337881:
                        str4 = "javax.net.ssl.SSLHandshakeException";
                        if (strGroup.equals(str4)) {
                        }
                        break;
                    case 1715444097:
                        str3 = "java.net.NoRouteToHostException";
                        if (strGroup.equals(str3)) {
                        }
                        break;
                }
            }
            if (str2.contains("GetInstallDataMethod")) {
                throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, thA002);
            }
        }
        throw new OxInstallSdkException(ErrorType.UNKNOWN, thA00);
    }

    public static Object A01(Bundle bundle, Class cls, String str) {
        if (!bundle.containsKey(str)) {
            throw AnonymousClass001.A0P(String.format(null, AbstractC44809L6o.A00(454), str));
        }
        Object obj = bundle.get(str);
        if (!cls.isInstance(obj)) {
            throw AnonymousClass001.A0P(String.format(null, "value for required key %s is not of type $s", str, cls.getSimpleName()));
        }
        Object objCast = cls.cast(obj);
        if (objCast != null) {
            return objCast;
        }
        throw AnonymousClass001.A0P(String.format(null, AbstractC44809L6o.A00(575), str));
    }

    public C26130CTb A02(String str) throws OxInstallSdkException {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("package_name", str);
            Bundle bundleA00 = A00(bundleA0G, this, "get_install_data");
            String str2 = (String) A01(bundleA00, String.class, "version_name");
            int iIntValue = ((Integer) A01(bundleA00, Integer.class, "version_code")).intValue();
            long jLongValue = ((Long) A01(bundleA00, Long.class, "total_download_size_bytes")).longValue();
            C26130CTb c26130CTb = new C26130CTb();
            c26130CTb.A02 = str2;
            c26130CTb.A00 = iIntValue;
            c26130CTb.A01 = jLongValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c26130CTb;
        } catch (OxInstallSdkException e) {
            throw e;
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, e2);
        } catch (IllegalStateException e3) {
            throw new OxInstallSdkException(ErrorType.UNKNOWN, e3);
        } catch (Exception e4) {
            throw new OxInstallSdkException(ErrorType.UNKNOWN, e4);
        }
    }

    public C26160CUq A03(String str) throws OxInstallSdkException {
        Integer num;
        C26195CYa c26195CYa;
        int i;
        int i2;
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("package_name", str);
            Bundle bundleA00 = A00(bundleA0G, this, "get_install_state");
            int iIntValue = ((Long) A01(bundleA00, Long.class, "state")).intValue();
            Integer[] numArrA00 = C0RG.A00(9);
            int length = numArrA00.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    num = numArrA00[i3];
                    switch (num.intValue()) {
                        case 1:
                            i2 = 1;
                            break;
                        case 2:
                            i2 = 2;
                            break;
                        case 3:
                            i2 = 3;
                            break;
                        case 4:
                            i2 = 4;
                            break;
                        case 5:
                            i2 = 5;
                            break;
                        case 6:
                            i2 = 6;
                            break;
                        case 7:
                            i2 = 7;
                            break;
                        case 8:
                            i2 = 8;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    if (iIntValue != i2) {
                        i3++;
                    }
                } else {
                    num = C0RG.A00;
                }
            }
            ErrorType errorTypeFromId = ErrorType.fromId(((Long) A01(bundleA00, Long.class, "error_type")).intValue());
            Bundle bundle = bundleA00.getBundle("referrer_details");
            if (bundle == null) {
                C34415GQg c34415GQgA01 = C34415GQg.A01("appmanager_missing_referrer_details_bundle");
                i = 0;
                c26195CYa = new C26195CYa();
                c26195CYa.A03 = 0L;
                c26195CYa.A02 = 0L;
                c26195CYa.A01 = 0L;
                c26195CYa.A00 = 0;
                c26195CYa.A07 = "";
                c26195CYa.A05 = "";
                c26195CYa.A06 = "";
                c26195CYa.A04 = c34415GQgA01;
            } else {
                long j = bundle.getLong("referrer_click_timestamp_seconds");
                long j2 = bundle.getLong("install_begin_timestamp_seconds");
                long j3 = bundle.getLong(C18M.A00(433));
                int i4 = bundle.getInt("installed_version_code");
                String string = bundle.getString("installed_version_name", "");
                String string2 = bundle.getString("installation_method_type", "");
                String string3 = bundle.getString("installation_uuid", "");
                C34415GQg c34415GQgA00 = C34415GQg.A00(bundle.getBundle("utm"));
                c26195CYa = new C26195CYa();
                c26195CYa.A03 = j;
                c26195CYa.A02 = j2;
                c26195CYa.A01 = j3;
                c26195CYa.A00 = i4;
                c26195CYa.A07 = string;
                c26195CYa.A05 = string2;
                c26195CYa.A06 = string3;
                c26195CYa.A04 = c34415GQgA00;
                i = 0;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = i;
            C26160CUq c26160CUq = new C26160CUq();
            c26160CUq.A04 = num;
            c26160CUq.A02 = errorTypeFromId;
            c26160CUq.A00 = 0L;
            c26160CUq.A01 = 0L;
            c26160CUq.A03 = c26195CYa;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26160CUq.A00 = bundleA00.getLong("downloaded_size_bytes", 0L);
            c26160CUq.A01 = bundleA00.getLong("total_download_size_bytes", 0L);
            return c26160CUq;
        } catch (OxInstallSdkException e) {
            throw e;
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, e2);
        } catch (IllegalStateException e3) {
            throw new OxInstallSdkException(ErrorType.UNKNOWN, e3);
        } catch (Exception e4) {
            throw new OxInstallSdkException(ErrorType.UNKNOWN, e4);
        }
    }
}
