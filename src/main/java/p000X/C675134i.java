package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msys.mcd.MqttNetworkSessionPlugin;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;

/* renamed from: X.34i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C675134i extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "MqttNetworkSessionPlugin$9";
    public final /* synthetic */ int A00;
    public final /* synthetic */ MqttNetworkSessionPlugin A01;
    public final /* synthetic */ String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C675134i(MqttNetworkSessionPlugin mqttNetworkSessionPlugin, String str, int i) {
        super("onMqttPubError");
        this.A01 = mqttNetworkSessionPlugin;
        this.A02 = str;
        this.A00 = i;
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE;
            case 2:
                return 2002;
            case 3:
                return SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE;
            case 4:
                return 3001;
            case 5:
                return 3002;
            case 6:
                return 3003;
            case 7:
                return 3004;
            case 8:
                return 3005;
            case 9:
                return 3006;
            case 10:
                return 3007;
            case 11:
                return 3008;
            case 12:
                return 3009;
            case 13:
                return 3010;
            case 14:
                return 3011;
            case 15:
                return 3012;
            default:
                return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r4 = p000X.C0RG.A03;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws NumberFormatException {
        Integer num;
        String str = this.A02;
        try {
            int i = Integer.parseInt(str);
            Integer[] numArrA00 = C0RG.A00(16);
            int length = numArrA00.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                num = numArrA00[i2];
                if (A00(num) == i) {
                    break;
                } else {
                    i2++;
                }
            }
        } catch (NumberFormatException unused) {
            num = C0RG.A03;
        }
        Integer num2 = C0RG.A03;
        MqttNetworkSessionPlugin mqttNetworkSessionPlugin = this.A01;
        int i3 = this.A00;
        if (num == num2) {
            int iOrdinal = C14V.A01(str).ordinal();
            switch (iOrdinal) {
                case 8:
                    num = C0RG.A1O;
                    break;
                case 9:
                case 11:
                    num = C0RG.A0C;
                    break;
                case 10:
                    num = C0RG.A00;
                    break;
                case 12:
                    num = C0RG.A0Y;
                    break;
                default:
                    switch (iOrdinal) {
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 31:
                            break;
                        case 17:
                        case 18:
                        case 19:
                            num = C0RG.A01;
                            break;
                        case 27:
                            break;
                        case 28:
                        case 29:
                        case 32:
                            num = C0RG.A1G;
                            break;
                        default:
                            switch (iOrdinal) {
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                case 34:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                case 45:
                                case 46:
                                case 49:
                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                case 52:
                                case 55:
                                case 57:
                                case 59:
                                case 61:
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                case 36:
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                    num = C0RG.A02;
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                    break;
                                case 44:
                                case 51:
                                case 60:
                                    break;
                                case 47:
                                case 53:
                                case 54:
                                    num = num2;
                                    break;
                                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                    break;
                                case 58:
                                    break;
                                default:
                                    switch (iOrdinal) {
                                    }
                            }
                    }
            }
        }
        mqttNetworkSessionPlugin.onMqttPubError(i3, str, A00(num));
    }
}
