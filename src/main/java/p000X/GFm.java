package p000X;

/* loaded from: classes7.dex */
public abstract class GFm {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 900;
            case 2:
                return 901;
            case 3:
                return 902;
            case 4:
                return 903;
            case 5:
                return 904;
            case 6:
                return 905;
            case 7:
                return 906;
            case 8:
                return 907;
            case 9:
                return 909;
            case 10:
                return 910;
            case 11:
                return 911;
            case 12:
                return 912;
            case 13:
                return 913;
            case 14:
                return 914;
            case 15:
                return 915;
            case 16:
                return 916;
            case 17:
                return 917;
            case 18:
                return 918;
            case 19:
                return 919;
            case 20:
                return 920;
            case 21:
                return 922;
            case 22:
                return 923;
            case 23:
                return 924;
            case 24:
                return 925;
            default:
                return 926;
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "none";
            case 1:
                return "mqtt exception";
            case 2:
                return "mqtt remote exception";
            case 3:
                return "mqtt io exception";
            case 4:
                return "message is a broadcast";
            case 5:
                return "message is a fb story share";
            case 6:
                return "message is a payment message";
            case 7:
                return "message has app attribution";
            case 8:
                return "message has location share";
            case 9:
                return "media upload failed";
            case 10:
                return "dynamic message pricing is enabled";
            case 11:
                return "MQTT not connected";
            case 12:
                return "timed out after publish";
            case 13:
                return "timed out waiting for response";
            case 14:
                return "server returned failure";
            case 15:
                return "publish failed";
            case 16:
                return "Failed to send via MQTT (%1$s)";
            case 17:
                return "Failure, no retry";
            case 18:
                return "thrift serialize failed";
            case 19:
                return "publish failed with exception";
            case 20:
                return "message has event message";
            case 21:
                return "message has platform metadata";
            case 22:
                return "message has XMA attachment";
            case 23:
                return "message has montage reply id";
            case 24:
                return "message is a live location";
            case 25:
                return "failed to create JSON object";
            case 26:
                return "message is a lightweight action";
            case 27:
                return "publish failed with timeout";
            default:
                return "message is montage";
        }
    }
}
