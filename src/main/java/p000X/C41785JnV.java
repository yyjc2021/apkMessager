package p000X;

import android.os.Build;
import java.util.HashSet;

/* renamed from: X.JnV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41785JnV {
    public static String A00(String str) {
        char c = '\uffff';
        switch (str.hashCode()) {
            case -2062386608:
                if (str.equals(AnonymousClass000.A00(61))) {
                    c = 0;
                    break;
                }
                break;
            case -1928411001:
                if (str.equals(AnonymousClass000.A00(39))) {
                    c = 1;
                    break;
                }
                break;
            case -1921431796:
                if (str.equals("android.permission.READ_CALL_LOG")) {
                    c = 2;
                    break;
                }
                break;
            case -1888586689:
                if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                    c = 3;
                    break;
                }
                break;
            case -1674700861:
                if (str.equals("android.permission.ANSWER_PHONE_CALLS")) {
                    c = 4;
                    break;
                }
                break;
            case -1479758289:
                if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                    c = 5;
                    break;
                }
                break;
            case -1238066820:
                if (str.equals("android.permission.BODY_SENSORS")) {
                    c = 6;
                    break;
                }
                break;
            case -1164582768:
                if (str.equals(AbstractC44809L6o.A00(42))) {
                    c = 7;
                    break;
                }
                break;
            case -1142799244:
                if (str.equals(AbstractC22351AkC.A00(0))) {
                    c = '\b';
                    break;
                }
                break;
            case -895673731:
                if (str.equals("android.permission.RECEIVE_SMS")) {
                    c = '\t';
                    break;
                }
                break;
            case -406040016:
                if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                    c = '\n';
                    break;
                }
                break;
            case -63024214:
                if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                    c = 11;
                    break;
                }
                break;
            case -5573545:
                if (str.equals(AnonymousClass000.A00(41))) {
                    c = '\f';
                    break;
                }
                break;
            case 52602690:
                if (str.equals("android.permission.SEND_SMS")) {
                    c = '\r';
                    break;
                }
                break;
            case 112197485:
                if (str.equals("android.permission.CALL_PHONE")) {
                    c = 14;
                    break;
                }
                break;
            case 175802396:
                if (str.equals(AbstractC93724aA.A00(5))) {
                    c = 15;
                    break;
                }
                break;
            case 214526995:
                if (str.equals(AnonymousClass000.A00(25))) {
                    c = 16;
                    break;
                }
                break;
            case 463403621:
                if (str.equals("android.permission.CAMERA")) {
                    c = 17;
                    break;
                }
                break;
            case 603653886:
                if (str.equals(AnonymousClass000.A00(18))) {
                    c = 18;
                    break;
                }
                break;
            case 610633091:
                if (str.equals("android.permission.WRITE_CALL_LOG")) {
                    c = 19;
                    break;
                }
                break;
            case 691260818:
                if (str.equals(AbstractC93724aA.A00(28))) {
                    c = 20;
                    break;
                }
                break;
            case 710297143:
                if (str.equals(AbstractC93724aA.A00(1))) {
                    c = 21;
                    break;
                }
                break;
            case 784519842:
                if (str.equals("android.permission.USE_SIP")) {
                    c = 22;
                    break;
                }
                break;
            case 952819282:
                if (str.equals("android.permission.PROCESS_OUTGOING_CALLS")) {
                    c = 23;
                    break;
                }
                break;
            case 1043796146:
                if (str.equals("horizonos.permission.CODEC_AVATAR_CAMERA")) {
                    c = 24;
                    break;
                }
                break;
            case 1271781903:
                if (str.equals("android.permission.GET_ACCOUNTS")) {
                    c = 25;
                    break;
                }
                break;
            case 1365911975:
                if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    c = 26;
                    break;
                }
                break;
            case 1831139720:
                if (str.equals("android.permission.RECORD_AUDIO")) {
                    c = 27;
                    break;
                }
                break;
            case 1977429404:
                if (str.equals(AnonymousClass000.A00(0))) {
                    c = 28;
                    break;
                }
                break;
            case 2024715147:
                if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    c = 29;
                    break;
                }
                break;
            case 2083127867:
                if (str.equals("com.oculus.permission.CODEC_AVATAR_CAMERA")) {
                    c = 30;
                    break;
                }
                break;
            case 2114579147:
                if (str.equals(ECE.A00(48))) {
                    c = 31;
                    break;
                }
                break;
            case 2133799037:
                if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                    c = ' ';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
            case '\t':
            case '\r':
                return "android.permission-group.SMS";
            case 1:
            case 18:
                return "android.permission-group.CALENDAR";
            case 2:
            case 4:
            case 7:
            case '\f':
            case 14:
            case 19:
            case 22:
            case 23:
            case ' ':
                return "android.permission-group.PHONE";
            case 3:
            case 11:
            case 29:
                return "android.permission-group.LOCATION";
            case 6:
                return "android.permission-group.SENSORS";
            case '\b':
            case 15:
            case 21:
            case 31:
                return "android.permission-group.READ_MEDIA_VISUAL";
            case '\n':
            case 26:
                return "android.permission-group.STORAGE";
            case 16:
            case 25:
            case 28:
                return "android.permission-group.CONTACTS";
            case 17:
                return "android.permission-group.CAMERA";
            case 20:
                return "android.permission-group.READ_MEDIA_AURAL";
            case 24:
            case 30:
                return "horizonos.permission_group.CODEC_AVATAR_CAMERA";
            case 27:
                return "android.permission-group.MICROPHONE";
            default:
                return (Build.VERSION.SDK_INT < 31 || !str.equals("android.permission.BLUETOOTH_CONNECT")) ? "" : "android.permission-group.NEARBY_DEVICES";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0008 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01(String str) {
        String strA00;
        String strA002;
        String str2;
        String strA003;
        String strA004;
        int i;
        String strA005;
        switch (str.hashCode()) {
            case -2062386608:
                strA005 = AnonymousClass000.A00(61);
                return !str.equals(strA005) ? 2132032524 : 0;
            case -1928411001:
                i = 39;
                if (!str.equals(AnonymousClass000.A00(i))) {
                    return 2132032485;
                }
                break;
            case -1921431796:
                strA00 = "android.permission.READ_CALL_LOG";
                if (str.equals(strA00)) {
                    return 2132032520;
                }
                break;
            case -1888586689:
                str2 = "android.permission.ACCESS_FINE_LOCATION";
                if (str.equals(str2)) {
                    return 2132032511;
                }
                break;
            case -1674700861:
                strA00 = "android.permission.ANSWER_PHONE_CALLS";
                if (str.equals(strA00)) {
                }
                break;
            case -1479758289:
                strA005 = "android.permission.RECEIVE_WAP_PUSH";
                if (!str.equals(strA005)) {
                }
                break;
            case -1238066820:
                if (str.equals("android.permission.BODY_SENSORS")) {
                    return 2132032522;
                }
                break;
            case -1164582768:
                strA00 = AbstractC44809L6o.A00(42);
                if (str.equals(strA00)) {
                }
                break;
            case -1142799244:
                strA002 = AbstractC22351AkC.A00(0);
                if (!str.equals(strA002)) {
                    return 2132032489;
                }
                break;
            case -895673731:
                strA005 = "android.permission.RECEIVE_SMS";
                if (!str.equals(strA005)) {
                }
                break;
            case -406040016:
                strA004 = "android.permission.READ_EXTERNAL_STORAGE";
                if (str.equals(strA004)) {
                    return 2132032526;
                }
                break;
            case -63024214:
                str2 = "android.permission.ACCESS_COARSE_LOCATION";
                if (str.equals(str2)) {
                }
                break;
            case -5573545:
                strA00 = AnonymousClass000.A00(41);
                if (str.equals(strA00)) {
                }
                break;
            case 52602690:
                strA005 = "android.permission.SEND_SMS";
                if (!str.equals(strA005)) {
                }
                break;
            case 112197485:
                strA00 = "android.permission.CALL_PHONE";
                if (str.equals(strA00)) {
                }
                break;
            case 175802396:
                strA002 = AbstractC93724aA.A00(5);
                if (!str.equals(strA002)) {
                }
                break;
            case 214526995:
                strA003 = AnonymousClass000.A00(25);
                if (str.equals(strA003)) {
                    return 2132032492;
                }
                break;
            case 463403621:
                if (str.equals("android.permission.CAMERA")) {
                    return 2132032487;
                }
                break;
            case 603653886:
                i = 18;
                if (!str.equals(AnonymousClass000.A00(i))) {
                }
                break;
            case 610633091:
                strA00 = "android.permission.WRITE_CALL_LOG";
                if (str.equals(strA00)) {
                }
                break;
            case 691260818:
                strA004 = AbstractC93724aA.A00(28);
                if (str.equals(strA004)) {
                }
                break;
            case 710297143:
                strA002 = AbstractC93724aA.A00(1);
                if (!str.equals(strA002)) {
                }
                break;
            case 784519842:
                strA00 = "android.permission.USE_SIP";
                if (str.equals(strA00)) {
                }
                break;
            case 952819282:
                strA00 = "android.permission.PROCESS_OUTGOING_CALLS";
                if (str.equals(strA00)) {
                }
                break;
            case 1271781903:
                strA003 = "android.permission.GET_ACCOUNTS";
                if (str.equals(strA003)) {
                }
                break;
            case 1365911975:
                strA004 = "android.permission.WRITE_EXTERNAL_STORAGE";
                if (str.equals(strA004)) {
                }
                break;
            case 1831139720:
                if (str.equals("android.permission.RECORD_AUDIO")) {
                    return 2132032514;
                }
                break;
            case 1977429404:
                strA003 = AnonymousClass000.A00(0);
                if (str.equals(strA003)) {
                }
                break;
            case 2024715147:
                str2 = "android.permission.ACCESS_BACKGROUND_LOCATION";
                if (str.equals(str2)) {
                }
                break;
            case 2114579147:
                strA002 = ECE.A00(48);
                if (!str.equals(strA002)) {
                }
                break;
            case 2133799037:
                strA00 = "com.android.voicemail.permission.ADD_VOICEMAIL";
                if (str.equals(strA00)) {
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0008 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A02(String str) {
        String strA00;
        String strA002;
        String str2;
        String strA003;
        String strA004;
        int i;
        String strA005;
        switch (str.hashCode()) {
            case -2062386608:
                strA005 = AnonymousClass000.A00(61);
                return !str.equals(strA005) ? 2132032525 : 0;
            case -1928411001:
                i = 39;
                if (!str.equals(AnonymousClass000.A00(i))) {
                    return 2132032486;
                }
                break;
            case -1921431796:
                strA00 = "android.permission.READ_CALL_LOG";
                if (str.equals(strA00)) {
                    return 2132032521;
                }
                break;
            case -1888586689:
                str2 = "android.permission.ACCESS_FINE_LOCATION";
                if (str.equals(str2)) {
                    return 2132032513;
                }
                break;
            case -1674700861:
                strA00 = "android.permission.ANSWER_PHONE_CALLS";
                if (str.equals(strA00)) {
                }
                break;
            case -1479758289:
                strA005 = "android.permission.RECEIVE_WAP_PUSH";
                if (!str.equals(strA005)) {
                }
                break;
            case -1238066820:
                if (str.equals("android.permission.BODY_SENSORS")) {
                    return 2132032523;
                }
                break;
            case -1164582768:
                strA00 = AbstractC44809L6o.A00(42);
                if (str.equals(strA00)) {
                }
                break;
            case -1142799244:
                strA002 = AbstractC22351AkC.A00(0);
                if (!str.equals(strA002)) {
                    return 2132032490;
                }
                break;
            case -895673731:
                strA005 = "android.permission.RECEIVE_SMS";
                if (!str.equals(strA005)) {
                }
                break;
            case -406040016:
                strA004 = "android.permission.READ_EXTERNAL_STORAGE";
                if (str.equals(strA004)) {
                    return 2132032527;
                }
                break;
            case -63024214:
                str2 = "android.permission.ACCESS_COARSE_LOCATION";
                if (str.equals(str2)) {
                }
                break;
            case -5573545:
                strA00 = AnonymousClass000.A00(41);
                if (str.equals(strA00)) {
                }
                break;
            case 52602690:
                strA005 = "android.permission.SEND_SMS";
                if (!str.equals(strA005)) {
                }
                break;
            case 112197485:
                strA00 = "android.permission.CALL_PHONE";
                if (str.equals(strA00)) {
                }
                break;
            case 175802396:
                strA002 = AbstractC93724aA.A00(5);
                if (!str.equals(strA002)) {
                }
                break;
            case 214526995:
                strA003 = AnonymousClass000.A00(25);
                if (str.equals(strA003)) {
                    return 2132032494;
                }
                break;
            case 463403621:
                if (str.equals("android.permission.CAMERA")) {
                    return 2132032488;
                }
                break;
            case 603653886:
                i = 18;
                if (!str.equals(AnonymousClass000.A00(i))) {
                }
                break;
            case 610633091:
                strA00 = "android.permission.WRITE_CALL_LOG";
                if (str.equals(strA00)) {
                }
                break;
            case 691260818:
                strA004 = AbstractC93724aA.A00(28);
                if (str.equals(strA004)) {
                }
                break;
            case 710297143:
                strA002 = AbstractC93724aA.A00(1);
                if (!str.equals(strA002)) {
                }
                break;
            case 784519842:
                strA00 = "android.permission.USE_SIP";
                if (str.equals(strA00)) {
                }
                break;
            case 952819282:
                strA00 = "android.permission.PROCESS_OUTGOING_CALLS";
                if (str.equals(strA00)) {
                }
                break;
            case 1271781903:
                strA003 = "android.permission.GET_ACCOUNTS";
                if (str.equals(strA003)) {
                }
                break;
            case 1365911975:
                strA004 = "android.permission.WRITE_EXTERNAL_STORAGE";
                if (str.equals(strA004)) {
                }
                break;
            case 1831139720:
                if (str.equals("android.permission.RECORD_AUDIO")) {
                    return 2132032515;
                }
                break;
            case 1977429404:
                strA003 = AnonymousClass000.A00(0);
                if (str.equals(strA003)) {
                }
                break;
            case 2024715147:
                str2 = "android.permission.ACCESS_BACKGROUND_LOCATION";
                if (str.equals(str2)) {
                }
                break;
            case 2114579147:
                strA002 = ECE.A00(48);
                if (!str.equals(strA002)) {
                }
                break;
            case 2133799037:
                strA00 = "com.android.voicemail.permission.ADD_VOICEMAIL";
                if (str.equals(strA00)) {
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0008 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A03(String str) {
        switch (str.hashCode()) {
            case -1639857183:
                return str.equals("android.permission-group.CONTACTS") ? 2132032503 : 0;
            case -1410061184:
                if (str.equals("android.permission-group.PHONE")) {
                    return 2132032506;
                }
                break;
            case -1250730292:
                if (str.equals("android.permission-group.CALENDAR")) {
                    return 2132032499;
                }
                break;
            case -1140935117:
                if (str.equals("android.permission-group.CAMERA")) {
                    return 2132032500;
                }
                break;
            case -746978218:
                if (str.equals("android.permission-group.READ_MEDIA_VISUAL")) {
                    return 2132032501;
                }
                break;
            case -43134093:
                if (str.equals("android.permission-group.READ_MEDIA_AURAL")) {
                    return 2132032498;
                }
                break;
            case 421761675:
                if (str.equals("android.permission-group.SENSORS")) {
                    return 2132032507;
                }
                break;
            case 828638019:
                if (str.equals("android.permission-group.LOCATION")) {
                    return 2132032504;
                }
                break;
            case 852078861:
                if (str.equals("android.permission-group.STORAGE")) {
                    return 2132032509;
                }
                break;
            case 1581272376:
                if (str.equals("android.permission-group.MICROPHONE")) {
                    return 2132032505;
                }
                break;
            case 1631267762:
                if (str.equals("horizonos.permission_group.CODEC_AVATAR_CAMERA")) {
                    return 2132032502;
                }
                break;
            case 1720655883:
                if (str.equals("android.permission-group.NEARBY_DEVICES")) {
                    return 2132032518;
                }
                break;
            case 1795181803:
                if (str.equals("android.permission-group.SMS")) {
                    return 2132032508;
                }
                break;
        }
    }

    public HashSet A04(String[] strArr) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (String str : strArr) {
            hashSetA0x.add(A00(str));
        }
        return hashSetA0x;
    }
}
