package p000X;

/* renamed from: X.LCg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44916LCg {
    public static final int A00(EnumC125695vq enumC125695vq) {
        switch (enumC125695vq) {
            case MQTT:
                return 4;
            case PUSHKIT:
            case DATA:
            case PULL:
                throw AnonymousClass002.A05(enumC125695vq, "Unsupported message source=", AnonymousClass001.A0k());
            case GCM:
                return 2;
            case IRIS:
                return 3;
            case ADM:
                return 6;
            case NNA:
                return 7;
            case MQTT_PUSH:
                return 8;
            case FBNS:
                return 9;
            case MMS:
                return 10;
            case FBNS_LITE:
                return 11;
            case INTEGRATION_TEST:
                return 12;
            case SMS_DEFAULT_APP:
                return 13;
            case SMS_READONLY_MODE:
                return 14;
            case TINCAN:
                return 15;
            case ZP:
                return 16;
            case GRAPH_API:
                return 17;
            case UNSENT_MESSAGE_DELTA:
                return 18;
            case INTERNAL_TEST:
                return 19;
            case REQUEST_STREAM:
                return 23;
            case CHAT_D:
                return 21;
            case DGW:
                return 25;
            default:
                throw AnonymousClass002.A05(enumC125695vq, "Unsupported message source=", AnonymousClass001.A0k());
        }
    }
}
