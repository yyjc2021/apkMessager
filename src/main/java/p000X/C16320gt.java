package p000X;

import android.content.Context;
import android.util.Log;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* renamed from: X.0gt */
/* loaded from: classes.dex */
public final class C16320gt {
    public static String A00;
    public static final C16320gt A01 = new C16320gt();
    public static volatile C16390h0 A02;

    private final synchronized void A05(String str, Object... objArr) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 2);
        String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C24750yX.A0C(str2);
        Log.e("FbColdStartExperimentsLoader", str2);
        if (A00 == null) {
            A00 = str2;
        }
    }

    public static C16390h0 A00() {
        C16390h0 c16390h0 = new C16390h0();
        c16390h0.A8C = false;
        c16390h0.A30 = "";
        c16390h0.A1K = 0;
        c16390h0.A1L = 5;
        c16390h0.A2y = "";
        c16390h0.A8F = false;
        c16390h0.A4s = false;
        c16390h0.A3Q = false;
        c16390h0.A0O = 0;
        c16390h0.A0N = 0;
        c16390h0.A1t = 0L;
        c16390h0.A5Q = false;
        c16390h0.A8M = false;
        c16390h0.A1T = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        c16390h0.A8e = false;
        c16390h0.A1W = 0;
        c16390h0.A1V = 0;
        c16390h0.A8d = false;
        c16390h0.A29 = 0L;
        c16390h0.A2A = 0L;
        c16390h0.A2B = 0L;
        c16390h0.A57 = true;
        c16390h0.A56 = true;
        c16390h0.A58 = false;
        c16390h0.A5C = false;
        c16390h0.A0S = 1;
        c16390h0.A54 = false;
        c16390h0.A55 = true;
        c16390h0.A5B = true;
        c16390h0.A5A = true;
        c16390h0.A59 = true;
        c16390h0.A5D = true;
        c16390h0.A53 = false;
        c16390h0.A2L = "";
        c16390h0.A3P = false;
        c16390h0.A4D = false;
        c16390h0.A4t = false;
        c16390h0.A4p = false;
        c16390h0.A5d = true;
        c16390h0.A8G = false;
        c16390h0.A8H = false;
        c16390h0.A1M = 0;
        c16390h0.A1N = 15;
        c16390h0.A1A = 0;
        c16390h0.A5S = false;
        c16390h0.A5T = false;
        c16390h0.A19 = 0;
        c16390h0.A5U = false;
        c16390h0.A2z = "";
        c16390h0.A8D = false;
        c16390h0.A8E = false;
        c16390h0.A8A = false;
        c16390h0.A12 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        c16390h0.A0z = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        c16390h0.A10 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        c16390h0.A11 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        c16390h0.A5z = false;
        c16390h0.A6P = false;
        c16390h0.A7d = false;
        c16390h0.A23 = 0L;
        c16390h0.A24 = 0L;
        c16390h0.A25 = 0L;
        c16390h0.A26 = 0L;
        c16390h0.A27 = 0L;
        c16390h0.A28 = 0L;
        c16390h0.A1k = 0;
        c16390h0.A1m = 15;
        c16390h0.A1j = 100;
        c16390h0.A00 = 1.5d;
        c16390h0.A9O = false;
        c16390h0.A3h = false;
        c16390h0.A4d = false;
        c16390h0.A2C = 0L;
        c16390h0.A4X = false;
        c16390h0.A4Y = false;
        c16390h0.A1R = -1;
        c16390h0.A4Z = false;
        c16390h0.A4j = false;
        c16390h0.A5P = false;
        c16390h0.ABA = false;
        c16390h0.AAz = false;
        c16390h0.A8g = false;
        c16390h0.A0R = 10;
        c16390h0.A1O = 20;
        c16390h0.A1l = 4;
        c16390h0.A4c = false;
        c16390h0.A3z = false;
        c16390h0.A2v = "";
        c16390h0.A3D = false;
        c16390h0.A0E = 0;
        c16390h0.A2K = "";
        c16390h0.A51 = false;
        c16390h0.A6Q = false;
        c16390h0.A87 = false;
        c16390h0.A52 = false;
        c16390h0.AAx = false;
        c16390h0.A4y = false;
        c16390h0.A5M = false;
        c16390h0.A4J = false;
        c16390h0.A8S = false;
        c16390h0.A8Q = false;
        c16390h0.A8U = false;
        c16390h0.A4L = false;
        c16390h0.AAt = false;
        c16390h0.AA3 = false;
        c16390h0.A6b = true;
        c16390h0.ABO = false;
        c16390h0.A44 = true;
        c16390h0.A4l = true;
        c16390h0.A4A = false;
        c16390h0.A4R = false;
        c16390h0.A4q = false;
        c16390h0.A4z = true;
        c16390h0.A50 = true;
        c16390h0.A80 = true;
        c16390h0.A8V = true;
        c16390h0.AB4 = true;
        c16390h0.ABi = true;
        c16390h0.A6a = false;
        c16390h0.A7a = false;
        c16390h0.A76 = false;
        c16390h0.A2Y = "";
        c16390h0.A2T = "";
        c16390h0.A2U = "";
        c16390h0.A6X = false;
        c16390h0.A1z = -1L;
        c16390h0.A15 = 3;
        c16390h0.A5E = false;
        c16390h0.A38 = false;
        c16390h0.A8N = false;
        c16390h0.A5O = false;
        c16390h0.A41 = false;
        c16390h0.A7w = false;
        c16390h0.A43 = false;
        c16390h0.A8k = false;
        c16390h0.ABd = false;
        c16390h0.ABG = false;
        c16390h0.ABL = false;
        c16390h0.AB0 = false;
        c16390h0.A5N = false;
        c16390h0.A4n = false;
        c16390h0.A3A = false;
        c16390h0.A3j = false;
        c16390h0.A5Z = false;
        c16390h0.A3p = false;
        c16390h0.A9s = false;
        c16390h0.A4m = false;
        c16390h0.A46 = false;
        c16390h0.A6g = false;
        c16390h0.A3y = false;
        c16390h0.A9D = false;
        c16390h0.A9M = false;
        c16390h0.A3e = false;
        c16390h0.A5X = false;
        c16390h0.A7q = false;
        c16390h0.A7v = false;
        c16390h0.AAv = false;
        c16390h0.A7y = false;
        c16390h0.A7z = false;
        c16390h0.ABe = false;
        c16390h0.AAO = false;
        c16390h0.ABQ = false;
        c16390h0.A82 = false;
        c16390h0.A84 = false;
        c16390h0.A9f = false;
        c16390h0.A3l = false;
        c16390h0.ABJ = false;
        c16390h0.A49 = false;
        c16390h0.A3d = true;
        c16390h0.A9m = false;
        c16390h0.A3v = false;
        c16390h0.A48 = false;
        c16390h0.A4M = true;
        c16390h0.A47 = true;
        c16390h0.A4b = true;
        c16390h0.A4f = true;
        c16390h0.A4G = false;
        c16390h0.A4H = false;
        c16390h0.A4I = false;
        c16390h0.A33 = "video_upload_android:ta";
        c16390h0.AAC = false;
        c16390h0.ABC = false;
        c16390h0.A1s = 2592000L;
        c16390h0.A45 = true;
        c16390h0.A8R = true;
        c16390h0.A8P = true;
        c16390h0.A8T = true;
        c16390h0.A4K = false;
        c16390h0.AAf = false;
        c16390h0.AA2 = false;
        c16390h0.A2S = "";
        c16390h0.A6p = true;
        c16390h0.A3f = false;
        c16390h0.A7m = false;
        c16390h0.A7o = false;
        c16390h0.A1C = 0;
        c16390h0.A1E = 0;
        c16390h0.A1G = 3;
        c16390h0.A7r = false;
        c16390h0.A7t = false;
        c16390h0.A99 = true;
        c16390h0.A8t = false;
        c16390h0.A0B = 0;
        c16390h0.A91 = true;
        c16390h0.A0F = 0;
        c16390h0.A95 = true;
        c16390h0.A0I = 0;
        c16390h0.A3r = false;
        c16390h0.A8l = true;
        c16390h0.A8p = false;
        c16390h0.A05 = 0;
        c16390h0.A8w = false;
        c16390h0.A08 = 0;
        c16390h0.A9J = false;
        c16390h0.A1Y = 0;
        c16390h0.A75 = false;
        c16390h0.A77 = false;
        c16390h0.A78 = true;
        c16390h0.A7D = true;
        c16390h0.A5i = false;
        c16390h0.A5u = false;
        c16390h0.A5m = false;
        c16390h0.A5e = false;
        c16390h0.A5q = false;
        c16390h0.A7g = true;
        c16390h0.A7c = false;
        c16390h0.A7F = false;
        c16390h0.A6s = false;
        c16390h0.A3G = false;
        c16390h0.AAk = false;
        c16390h0.A9l = false;
        c16390h0.A6R = false;
        c16390h0.A7Q = false;
        c16390h0.A61 = false;
        c16390h0.A65 = false;
        c16390h0.A6L = false;
        c16390h0.A6F = true;
        c16390h0.A6B = false;
        c16390h0.A6G = false;
        c16390h0.A68 = false;
        c16390h0.A6K = false;
        c16390h0.A9k = false;
        c16390h0.A6j = false;
        c16390h0.AA5 = false;
        c16390h0.AA4 = false;
        c16390h0.A9o = false;
        c16390h0.A7M = false;
        c16390h0.A1b = 25;
        c16390h0.A1f = 5;
        c16390h0.AA8 = false;
        c16390h0.AAU = false;
        c16390h0.A7G = false;
        c16390h0.A6o = false;
        c16390h0.A6Z = false;
        c16390h0.A9S = false;
        c16390h0.A0f = 2;
        c16390h0.A0j = 5;
        c16390h0.A0n = 10;
        c16390h0.A6V = false;
        c16390h0.A0Y = 120000;
        c16390h0.A3R = true;
        c16390h0.A20 = 0L;
        c16390h0.A6n = false;
        c16390h0.A6m = false;
        c16390h0.A6h = true;
        c16390h0.A0u = 0;
        c16390h0.A7U = false;
        c16390h0.A2f = "";
        c16390h0.A2b = "";
        c16390h0.A2j = "";
        c16390h0.A2n = "";
        c16390h0.A2Z = "";
        c16390h0.A1I = 0;
        c16390h0.A9Z = false;
        c16390h0.A8W = true;
        c16390h0.A8X = false;
        c16390h0.A3N = false;
        c16390h0.A04 = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
        c16390h0.A71 = true;
        c16390h0.A73 = false;
        c16390h0.A1x = 1000L;
        c16390h0.A13 = 500;
        c16390h0.A03 = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
        c16390h0.ABW = false;
        c16390h0.A9e = false;
        c16390h0.A1P = 30;
        c16390h0.A1X = 100;
        c16390h0.A9c = false;
        c16390h0.A9b = false;
        c16390h0.A3H = false;
        c16390h0.A3J = false;
        c16390h0.A3O = false;
        c16390h0.A9w = false;
        c16390h0.A6w = false;
        c16390h0.A0L = -4;
        c16390h0.A3C = false;
        c16390h0.A89 = false;
        c16390h0.A1v = 15L;
        c16390h0.A9d = false;
        c16390h0.A2N = "";
        c16390h0.AAF = true;
        c16390h0.A9z = false;
        c16390h0.A0W = 0;
        c16390h0.A0e = 0;
        c16390h0.A3K = false;
        c16390h0.A14 = 0;
        c16390h0.AAD = false;
        c16390h0.A9I = false;
        c16390h0.AAs = false;
        c16390h0.AAK = false;
        c16390h0.A0c = 0;
        c16390h0.AAL = false;
        c16390h0.AAP = false;
        c16390h0.AAR = false;
        c16390h0.ABB = false;
        c16390h0.ABM = false;
        c16390h0.A3L = false;
        c16390h0.A9i = false;
        c16390h0.A0s = 0;
        c16390h0.AAl = false;
        c16390h0.A0w = 0;
        c16390h0.AAN = false;
        c16390h0.A0U = 0;
        c16390h0.A1q = 2;
        c16390h0.A4S = false;
        c16390h0.AAY = false;
        c16390h0.A9g = false;
        c16390h0.A1o = 0;
        c16390h0.ABa = false;
        c16390h0.ABj = false;
        c16390h0.AAS = false;
        c16390h0.A3w = false;
        c16390h0.ABP = false;
        c16390h0.A5V = false;
        c16390h0.A5R = false;
        c16390h0.AAM = false;
        c16390h0.AAp = false;
        c16390h0.AAb = false;
        c16390h0.A0d = 0;
        c16390h0.ABI = false;
        c16390h0.A81 = false;
        c16390h0.AB6 = false;
        c16390h0.AB8 = false;
        c16390h0.A9E = false;
        c16390h0.A9G = false;
        c16390h0.AB1 = false;
        c16390h0.AAn = false;
        c16390h0.A4P = false;
        c16390h0.A4g = false;
        c16390h0.AB3 = false;
        c16390h0.AB2 = false;
        c16390h0.A2E = 0L;
        c16390h0.A2D = 0L;
        c16390h0.A4e = false;
        c16390h0.A4h = false;
        c16390h0.A2u = "";
        c16390h0.A0T = 0;
        c16390h0.AAa = false;
        c16390h0.A1a = 0;
        c16390h0.A1r = 0;
        c16390h0.A2t = "";
        c16390h0.ABZ = false;
        c16390h0.A2Q = "MQTT_SUBSCRIPTION";
        c16390h0.A2R = "MQTT_SUBSCRIPTION";
        c16390h0.A2P = "MQTT_SUBSCRIPTION";
        c16390h0.A4i = false;
        c16390h0.A2F = 1L;
        c16390h0.A2G = 300L;
        c16390h0.A7L = false;
        c16390h0.AAh = false;
        c16390h0.AAi = false;
        c16390h0.AAg = false;
        c16390h0.A7f = false;
        c16390h0.A6r = true;
        c16390h0.A3g = false;
        c16390h0.A7n = false;
        c16390h0.A7p = false;
        c16390h0.A1D = 0;
        c16390h0.A1F = 0;
        c16390h0.AAE = false;
        c16390h0.A9C = true;
        c16390h0.A94 = true;
        c16390h0.A0H = 0;
        c16390h0.A98 = true;
        c16390h0.A0K = 0;
        c16390h0.A8o = false;
        c16390h0.A8s = false;
        c16390h0.A07 = 0;
        c16390h0.A8z = false;
        c16390h0.A0A = 0;
        c16390h0.A9K = false;
        c16390h0.A1Z = 0;
        c16390h0.A90 = false;
        c16390h0.A0D = 0;
        c16390h0.A3u = false;
        c16390h0.A0y = 0;
        c16390h0.A7B = false;
        c16390h0.A0x = 0;
        c16390h0.A7E = false;
        c16390h0.A7C = false;
        c16390h0.A6Y = false;
        c16390h0.A5l = false;
        c16390h0.A5x = false;
        c16390h0.A5p = false;
        c16390h0.A5h = false;
        c16390h0.A5t = false;
        c16390h0.A64 = false;
        c16390h0.A67 = false;
        c16390h0.A6O = false;
        c16390h0.A6E = false;
        c16390h0.A6J = false;
        c16390h0.A7j = true;
        c16390h0.A6v = false;
        c16390h0.A6U = false;
        c16390h0.A7T = false;
        c16390h0.A9r = false;
        c16390h0.A7P = false;
        c16390h0.A1e = 25;
        c16390h0.A1i = 5;
        c16390h0.AAB = false;
        c16390h0.AAX = true;
        c16390h0.A7J = false;
        c16390h0.A9T = false;
        c16390h0.A0i = 2;
        c16390h0.A0m = 5;
        c16390h0.A0q = 10;
        c16390h0.A5F = false;
        c16390h0.A0b = 0;
        c16390h0.A3U = false;
        c16390h0.AA7 = false;
        c16390h0.A6i = false;
        c16390h0.A7X = false;
        c16390h0.A2i = "";
        c16390h0.A2e = "";
        c16390h0.A2m = "";
        c16390h0.A2q = "";
        c16390h0.A2s = "";
        c16390h0.A9v = false;
        c16390h0.A72 = true;
        c16390h0.A74 = false;
        c16390h0.A1y = 1000L;
        c16390h0.A0v = 0;
        c16390h0.A1J = 0;
        c16390h0.A1Q = 30;
        c16390h0.A8Y = true;
        c16390h0.A4N = false;
        c16390h0.A8K = false;
        c16390h0.A3I = false;
        c16390h0.A3B = false;
        c16390h0.A3M = false;
        c16390h0.A9j = false;
        c16390h0.A0V = 0;
        c16390h0.AAZ = false;
        c16390h0.A4T = false;
        c16390h0.A1p = 0;
        c16390h0.AAT = false;
        c16390h0.A9h = false;
        c16390h0.ABb = false;
        c16390h0.A7s = false;
        c16390h0.A7u = false;
        c16390h0.A1H = 3;
        c16390h0.A0t = 0;
        c16390h0.AAm = false;
        c16390h0.A4O = false;
        c16390h0.A40 = false;
        c16390h0.AB7 = false;
        c16390h0.AB9 = false;
        c16390h0.A9F = false;
        c16390h0.A9H = false;
        c16390h0.A3x = false;
        c16390h0.AAo = false;
        c16390h0.A6A = false;
        c16390h0.ABc = false;
        c16390h0.ABf = false;
        c16390h0.A3Y = false;
        c16390h0.A3Z = false;
        c16390h0.A7l = false;
        c16390h0.A2J = "Set-Cookie";
        c16390h0.A4w = false;
        c16390h0.A4x = false;
        c16390h0.A8I = false;
        c16390h0.A3a = false;
        c16390h0.A9Y = false;
        c16390h0.A3b = false;
        c16390h0.A8h = false;
        c16390h0.A3o = false;
        c16390h0.A31 = "https://lookaside.facebook.com/ras/v2/?id=";
        c16390h0.A7Y = false;
        c16390h0.A9W = false;
        c16390h0.A9X = false;
        c16390h0.A4W = false;
        c16390h0.A3q = false;
        c16390h0.A37 = false;
        c16390h0.A3c = false;
        c16390h0.A9Q = false;
        c16390h0.A9U = false;
        c16390h0.A9P = false;
        c16390h0.A3k = false;
        c16390h0.A1B = 3;
        c16390h0.A7x = false;
        c16390h0.A8f = false;
        c16390h0.ABV = false;
        c16390h0.A8a = false;
        c16390h0.A8b = false;
        c16390h0.A8c = false;
        c16390h0.AAq = false;
        c16390h0.AAu = false;
        c16390h0.AAQ = false;
        c16390h0.AA1 = false;
        c16390h0.ABR = false;
        c16390h0.A8J = false;
        c16390h0.AAw = false;
        c16390h0.A9R = false;
        c16390h0.A4B = false;
        c16390h0.A5W = false;
        c16390h0.ABD = false;
        c16390h0.ABh = false;
        c16390h0.AAy = false;
        c16390h0.A3F = false;
        c16390h0.A3E = false;
        c16390h0.A5Y = false;
        c16390h0.A34 = false;
        c16390h0.A6d = false;
        c16390h0.A6e = false;
        c16390h0.A6f = false;
        c16390h0.A2X = "";
        c16390h0.A32 = "\"[]\"";
        c16390h0.A9a = false;
        c16390h0.A4E = true;
        c16390h0.A4V = false;
        c16390h0.A9N = false;
        c16390h0.A5G = false;
        c16390h0.A2V = "";
        c16390h0.A4C = false;
        c16390h0.A3i = false;
        c16390h0.A9V = false;
        c16390h0.ABF = true;
        c16390h0.A8Z = false;
        c16390h0.A1U = 19;
        c16390h0.ABX = false;
        c16390h0.A8B = true;
        c16390h0.A21 = OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED;
        c16390h0.A22 = OdexSchemeArtXdex.STATE_PGO_NEEDED;
        c16390h0.A4k = false;
        c16390h0.A9t = false;
        c16390h0.AAc = false;
        c16390h0.AAd = false;
        c16390h0.AAe = false;
        c16390h0.A9n = false;
        c16390h0.A6q = false;
        c16390h0.A9A = false;
        c16390h0.A92 = false;
        c16390h0.A96 = false;
        c16390h0.A8m = false;
        c16390h0.A8q = false;
        c16390h0.A8x = false;
        c16390h0.A8u = false;
        c16390h0.A3s = false;
        c16390h0.A79 = false;
        c16390h0.A5j = false;
        c16390h0.A5v = false;
        c16390h0.A5n = false;
        c16390h0.A5f = false;
        c16390h0.A5r = false;
        c16390h0.A62 = false;
        c16390h0.A6M = false;
        c16390h0.A6C = false;
        c16390h0.A6H = false;
        c16390h0.A7h = false;
        c16390h0.A6t = false;
        c16390h0.A6S = false;
        c16390h0.A7R = false;
        c16390h0.A9p = false;
        c16390h0.A7N = false;
        c16390h0.A1c = 25;
        c16390h0.A1g = 5;
        c16390h0.AA9 = false;
        c16390h0.AAV = true;
        c16390h0.A7H = false;
        c16390h0.A0g = 2;
        c16390h0.A0k = 5;
        c16390h0.A0o = 10;
        c16390h0.A0Z = 0;
        c16390h0.A3S = false;
        c16390h0.A7V = false;
        c16390h0.A2g = "";
        c16390h0.A2c = "";
        c16390h0.A2k = "";
        c16390h0.A2o = "";
        c16390h0.A2r = "";
        c16390h0.A1S = 100;
        c16390h0.A0M = 20;
        c16390h0.A5a = false;
        c16390h0.A5b = false;
        c16390h0.A83 = false;
        c16390h0.A85 = false;
        c16390h0.A86 = false;
        c16390h0.A88 = false;
        c16390h0.A4u = false;
        c16390h0.A1u = 10000L;
        c16390h0.A7k = false;
        c16390h0.A6c = false;
        c16390h0.A8i = false;
        c16390h0.A0P = 0;
        c16390h0.A3W = false;
        c16390h0.A3V = false;
        c16390h0.A35 = false;
        c16390h0.ABE = false;
        c16390h0.A36 = false;
        c16390h0.A01 = 0;
        c16390h0.A2H = "";
        c16390h0.A02 = 60000;
        c16390h0.ABY = false;
        c16390h0.AAj = true;
        c16390h0.A6W = false;
        c16390h0.A42 = false;
        c16390h0.A5K = false;
        c16390h0.A5J = false;
        c16390h0.A5I = false;
        c16390h0.A5L = false;
        c16390h0.A5H = false;
        c16390h0.A1n = MapboxConstants.ANIMATION_DURATION;
        c16390h0.ABU = false;
        c16390h0.A1w = 60000L;
        c16390h0.A0r = 3;
        c16390h0.AAr = false;
        c16390h0.AA0 = true;
        c16390h0.A17 = 5;
        c16390h0.AAJ = false;
        c16390h0.A9u = false;
        c16390h0.AAH = false;
        c16390h0.AAI = false;
        c16390h0.A9y = false;
        c16390h0.A8L = false;
        c16390h0.A9x = false;
        c16390h0.A4a = false;
        c16390h0.A3X = false;
        c16390h0.A0Q = 0;
        c16390h0.A2M = "";
        c16390h0.A7b = false;
        c16390h0.ABS = false;
        c16390h0.A4Q = false;
        c16390h0.A4r = false;
        c16390h0.A4o = false;
        c16390h0.ABg = false;
        c16390h0.A9B = false;
        c16390h0.A93 = false;
        c16390h0.A0G = 0;
        c16390h0.A97 = false;
        c16390h0.A0J = 0;
        c16390h0.A8n = false;
        c16390h0.A8r = false;
        c16390h0.A06 = 0;
        c16390h0.A8y = false;
        c16390h0.A09 = 0;
        c16390h0.A8v = false;
        c16390h0.A0C = 0;
        c16390h0.A3t = false;
        c16390h0.A16 = 1;
        c16390h0.A7A = false;
        c16390h0.A5k = false;
        c16390h0.A5w = false;
        c16390h0.A5o = false;
        c16390h0.A5g = false;
        c16390h0.A5s = false;
        c16390h0.A63 = false;
        c16390h0.A66 = false;
        c16390h0.A6N = false;
        c16390h0.A6D = false;
        c16390h0.A6I = false;
        c16390h0.A7i = false;
        c16390h0.A6u = false;
        c16390h0.A6T = false;
        c16390h0.A6y = false;
        c16390h0.A7Z = false;
        c16390h0.A7S = false;
        c16390h0.A9q = false;
        c16390h0.A7O = false;
        c16390h0.A1d = 25;
        c16390h0.A1h = 5;
        c16390h0.AAA = false;
        c16390h0.AA6 = false;
        c16390h0.AAW = true;
        c16390h0.A7I = false;
        c16390h0.A0h = 2;
        c16390h0.A0l = 5;
        c16390h0.A0p = 10;
        c16390h0.A0a = 0;
        c16390h0.A3T = false;
        c16390h0.A7W = false;
        c16390h0.A2h = "";
        c16390h0.A2d = "";
        c16390h0.A2l = "";
        c16390h0.A2p = "";
        c16390h0.A2a = "";
        c16390h0.A2O = "";
        c16390h0.A0X = 0;
        c16390h0.A69 = false;
        c16390h0.A8O = false;
        c16390h0.ABK = false;
        c16390h0.A2w = "";
        c16390h0.A2x = "";
        c16390h0.A4F = false;
        c16390h0.A4v = true;
        c16390h0.A70 = false;
        c16390h0.A5y = true;
        c16390h0.A5c = false;
        c16390h0.A9L = false;
        c16390h0.A6x = false;
        c16390h0.A4U = false;
        c16390h0.A18 = 0;
        c16390h0.A7e = false;
        c16390h0.A6l = false;
        c16390h0.A7K = false;
        c16390h0.A60 = false;
        c16390h0.A6k = false;
        c16390h0.ABN = false;
        c16390h0.A2W = "facebook.com";
        c16390h0.A6z = true;
        c16390h0.AAG = true;
        c16390h0.A3n = false;
        c16390h0.A3m = false;
        c16390h0.ABT = false;
        c16390h0.A39 = true;
        c16390h0.A8j = true;
        c16390h0.A2I = "facebook.com,workplace.com,fbpigeon.com,checkout.com";
        c16390h0.AB5 = true;
        c16390h0.ABH = false;
        return c16390h0;
    }

    public static final C16390h0 A01(Context context) {
        C16390h0 c16390h0A00;
        FileInputStream fileInputStream;
        byte[] bArr;
        int i;
        C16320gt c16320gt = A01;
        if (A02 != null) {
            return A02;
        }
        synchronized (C16320gt.class) {
            if (A02 != null) {
                c16390h0A00 = A02;
            } else {
                File fileStreamPath = context.getFileStreamPath("startup_experiments");
                if (fileStreamPath == null || !fileStreamPath.exists()) {
                    c16390h0A00 = A00();
                    A02 = c16390h0A00;
                } else {
                    if (fileStreamPath.length() > 2147483647L) {
                        c16320gt.A05("File too large: %d %s", Long.valueOf(fileStreamPath.length()), "startup_experiments");
                    } else {
                        int length = (int) fileStreamPath.length();
                        try {
                            fileInputStream = new FileInputStream(fileStreamPath);
                            try {
                                bArr = new byte[length];
                                int iMin = Math.min(length, length);
                                i = 0;
                                while (true) {
                                    if (i >= iMin) {
                                        break;
                                    }
                                    int i2 = fileInputStream.read(bArr, i, iMin - i);
                                    if (i2 >= 0) {
                                        i += i2;
                                    } else {
                                        if (i2 != -1 || i != 0) {
                                            break;
                                        }
                                        i = -1;
                                    }
                                }
                            } finally {
                            }
                        } catch (Exception e) {
                            String message = e.getMessage();
                            C24750yX.A0F(message);
                            Object[] objArr = {message, "startup_experiments"};
                            synchronized (c16320gt) {
                                Object[] objArrCopyOf = Arrays.copyOf(objArr, 2);
                                String str = String.format("Cannot read file: %s %s", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                                C24750yX.A0C(str);
                                Log.e("FbColdStartExperimentsLoader", str, e);
                                if (A00 == null) {
                                    A00 = str;
                                }
                            }
                        }
                        if (i > 0) {
                            c16390h0A00 = A03(ByteBuffer.wrap(bArr, 0, i));
                            fileInputStream.close();
                            if (c16390h0A00 != null) {
                            }
                            A02 = c16390h0A00;
                        } else {
                            c16320gt.A05("Unable to slurp file: %d %s", Integer.valueOf(i), "startup_experiments");
                            fileInputStream.close();
                        }
                    }
                    c16390h0A00 = A00();
                    A02 = c16390h0A00;
                }
            }
        }
        return c16390h0A00;
    }

    public static String A04(ByteBuffer byteBuffer, Charset charset) {
        int i = byteBuffer.getInt();
        if (byteBuffer.hasArray()) {
            String str = new String(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), i, charset);
            byteBuffer.position(byteBuffer.position() + i);
            return str;
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new String(bArr, charset);
    }

    public static void A06(ByteBuffer byteBuffer) {
        byteBuffer.position(byteBuffer.position() + byteBuffer.getInt());
    }

    public static C16390h0 A02(C16390h0 c16390h0, ByteBuffer byteBuffer, Charset charset, long[] jArr, int i) {
        while (true) {
            short s = byteBuffer.getShort();
            if (s != -1) {
                long j = jArr[s];
                if (j == -231487980506734777L) {
                    while (true) {
                        short s2 = byteBuffer.getShort();
                        if (s2 != -1) {
                            if (s2 == 3) {
                                c16390h0.A1K = byteBuffer.getInt();
                            } else if (s2 != 6) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1L = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -210475169871049954L) {
                    while (true) {
                        short s3 = byteBuffer.getShort();
                        if (s3 != -1) {
                            if (s3 == 2) {
                                c16390h0.A0O = byteBuffer.getInt();
                            } else if (s3 != 3) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A0N = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 823911319156274940L) {
                    while (true) {
                        short s4 = byteBuffer.getShort();
                        if (s4 != -1) {
                            if (s4 != 2) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1T = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 5478524062589969846L) {
                    while (true) {
                        short s5 = byteBuffer.getShort();
                        if (s5 != -1) {
                            if (s5 == 5) {
                                c16390h0.A1W = byteBuffer.getInt();
                            } else if (s5 != 19) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1V = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 7077860196793471229L) {
                    while (true) {
                        short s6 = byteBuffer.getShort();
                        if (s6 != -1) {
                            if (s6 != 7) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A0S = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -8021241856784655000L) {
                    while (true) {
                        short s7 = byteBuffer.getShort();
                        if (s7 != -1) {
                            if (s7 == 1) {
                                c16390h0.A1M = byteBuffer.getInt();
                            } else if (s7 == 3) {
                                c16390h0.A1N = byteBuffer.getInt();
                            } else if (s7 == 5) {
                                c16390h0.A19 = byteBuffer.getInt();
                            } else if (s7 != 8) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1A = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 6688413800631501113L) {
                    while (true) {
                        short s8 = byteBuffer.getShort();
                        if (s8 != -1) {
                            if (s8 == 1) {
                                c16390h0.A12 = byteBuffer.getInt();
                            } else if (s8 == 2) {
                                c16390h0.A0z = byteBuffer.getInt();
                            } else if (s8 == 3) {
                                c16390h0.A10 = byteBuffer.getInt();
                            } else if (s8 != 4) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A11 = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 8252203198974731712L) {
                    while (true) {
                        short s9 = byteBuffer.getShort();
                        if (s9 != -1) {
                            if (s9 == 7) {
                                c16390h0.A1k = byteBuffer.getInt();
                            } else if (s9 == 12) {
                                c16390h0.A1j = byteBuffer.getInt();
                            } else if (s9 != 27) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1m = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 3667787223719726744L) {
                    while (true) {
                        short s10 = byteBuffer.getShort();
                        if (s10 != -1) {
                            if (s10 != 12) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1R = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 3466665905104686251L) {
                    while (true) {
                        short s11 = byteBuffer.getShort();
                        if (s11 != -1) {
                            if (s11 == 5) {
                                c16390h0.A0R = byteBuffer.getInt();
                            } else if (s11 == 18) {
                                c16390h0.A0E = byteBuffer.getInt();
                            } else if (s11 == 8) {
                                c16390h0.A1O = byteBuffer.getInt();
                            } else if (s11 != 9) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1l = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 2502824363035215693L) {
                    while (true) {
                        short s12 = byteBuffer.getShort();
                        if (s12 != -1) {
                            if (s12 != 20) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A15 = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -137829240979293785L) {
                    while (true) {
                        short s13 = byteBuffer.getShort();
                        if (s13 != -1) {
                            switch (s13) {
                                case 17:
                                    c16390h0.A0Y = byteBuffer.getInt();
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                    c16390h0.A0f = byteBuffer.getInt();
                                    break;
                                case 34:
                                    c16390h0.A0j = byteBuffer.getInt();
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    c16390h0.A0n = byteBuffer.getInt();
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                    c16390h0.A0u = byteBuffer.getInt();
                                    break;
                                case 61:
                                    c16390h0.A1b = byteBuffer.getInt();
                                    break;
                                case 62:
                                    c16390h0.A1f = byteBuffer.getInt();
                                    break;
                                case 82:
                                    c16390h0.A1I = byteBuffer.getInt();
                                    break;
                                case 87:
                                    c16390h0.A04 = byteBuffer.getInt();
                                    break;
                                case 91:
                                    c16390h0.A13 = byteBuffer.getInt();
                                    break;
                                case 92:
                                    c16390h0.A03 = byteBuffer.getInt();
                                    break;
                                case 95:
                                    c16390h0.A1P = byteBuffer.getInt();
                                    break;
                                case 96:
                                    c16390h0.A1X = byteBuffer.getInt();
                                    break;
                                case 136:
                                    c16390h0.A0L = byteBuffer.getInt();
                                    break;
                                case 146:
                                    c16390h0.A0W = byteBuffer.getInt();
                                    break;
                                case 147:
                                    c16390h0.A0e = byteBuffer.getInt();
                                    break;
                                case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                                    c16390h0.A14 = byteBuffer.getInt();
                                    break;
                                case 155:
                                    c16390h0.A0c = byteBuffer.getInt();
                                    break;
                                case 162:
                                    c16390h0.A0s = byteBuffer.getInt();
                                    break;
                                case 164:
                                    c16390h0.A0w = byteBuffer.getInt();
                                    break;
                                case 167:
                                    c16390h0.A0U = byteBuffer.getInt();
                                    break;
                                case 169:
                                    c16390h0.A1q = byteBuffer.getInt();
                                    break;
                                case 181:
                                    c16390h0.A08 = byteBuffer.getInt();
                                    break;
                                case 183:
                                    c16390h0.A0B = byteBuffer.getInt();
                                    break;
                                case 185:
                                    c16390h0.A1Y = byteBuffer.getInt();
                                    break;
                                case 186:
                                    c16390h0.A05 = byteBuffer.getInt();
                                    break;
                                case 187:
                                    c16390h0.A0I = byteBuffer.getInt();
                                    break;
                                case 188:
                                    c16390h0.A0F = byteBuffer.getInt();
                                    break;
                                case 190:
                                    c16390h0.A1o = byteBuffer.getInt();
                                    break;
                                case 212:
                                    c16390h0.A1E = byteBuffer.getInt();
                                    break;
                                case 215:
                                    c16390h0.A1C = byteBuffer.getInt();
                                    break;
                                case 219:
                                    c16390h0.A1G = byteBuffer.getInt();
                                    break;
                                case 221:
                                    c16390h0.A0d = byteBuffer.getInt();
                                    break;
                                case 243:
                                    c16390h0.A0T = byteBuffer.getInt();
                                    break;
                                case 248:
                                    c16390h0.A1a = byteBuffer.getInt();
                                    break;
                                case 250:
                                    c16390h0.A1r = byteBuffer.getInt();
                                    break;
                                default:
                                    byteBuffer.getInt();
                                    break;
                            }
                        }
                    }
                } else if (j == 4306135787878922396L) {
                    while (true) {
                        short s14 = byteBuffer.getShort();
                        if (s14 != -1) {
                            if (s14 == 14) {
                                c16390h0.A0b = byteBuffer.getInt();
                            } else if (s14 == 29) {
                                c16390h0.A0x = byteBuffer.getInt();
                            } else if (s14 == 33) {
                                c16390h0.A0y = byteBuffer.getInt();
                            } else if (s14 == 101) {
                                c16390h0.A0V = byteBuffer.getInt();
                            } else if (s14 == 114) {
                                c16390h0.A1p = byteBuffer.getInt();
                            } else if (s14 == 127) {
                                c16390h0.A0t = byteBuffer.getInt();
                            } else if (s14 == 136) {
                                c16390h0.A1F = byteBuffer.getInt();
                            } else if (s14 == 138) {
                                c16390h0.A1D = byteBuffer.getInt();
                            } else if (s14 == 146) {
                                c16390h0.A1H = byteBuffer.getInt();
                            } else if (s14 == 46) {
                                c16390h0.A1e = byteBuffer.getInt();
                            } else if (s14 == 47) {
                                c16390h0.A1i = byteBuffer.getInt();
                            } else if (s14 == 110) {
                                c16390h0.A1Z = byteBuffer.getInt();
                            } else if (s14 != 111) {
                                switch (s14) {
                                    case 25:
                                        c16390h0.A0i = byteBuffer.getInt();
                                        break;
                                    case 26:
                                        c16390h0.A0m = byteBuffer.getInt();
                                        break;
                                    case 27:
                                        c16390h0.A0q = byteBuffer.getInt();
                                        break;
                                    default:
                                        switch (s14) {
                                            case 67:
                                                c16390h0.A0v = byteBuffer.getInt();
                                                break;
                                            case 68:
                                                c16390h0.A1J = byteBuffer.getInt();
                                                break;
                                            case 69:
                                                c16390h0.A1Q = byteBuffer.getInt();
                                                break;
                                            default:
                                                switch (s14) {
                                                    case 105:
                                                        c16390h0.A0K = byteBuffer.getInt();
                                                        break;
                                                    case 106:
                                                        c16390h0.A0A = byteBuffer.getInt();
                                                        break;
                                                    case 107:
                                                        c16390h0.A0D = byteBuffer.getInt();
                                                        break;
                                                    case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                                                        c16390h0.A0H = byteBuffer.getInt();
                                                        break;
                                                    default:
                                                        byteBuffer.getInt();
                                                        break;
                                                }
                                        }
                                }
                            } else {
                                c16390h0.A07 = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 1087049553174152345L) {
                    while (true) {
                        short s15 = byteBuffer.getShort();
                        if (s15 != -1) {
                            if (s15 != 34) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1B = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -8406697211419845291L) {
                    while (true) {
                        short s16 = byteBuffer.getShort();
                        if (s16 != -1) {
                            if (s16 != 7) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1U = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 362257796799702598L) {
                    while (true) {
                        short s17 = byteBuffer.getShort();
                        if (s17 != -1) {
                            if (s17 == 12) {
                                c16390h0.A0Z = byteBuffer.getInt();
                            } else if (s17 == 34) {
                                c16390h0.A1c = byteBuffer.getInt();
                            } else if (s17 != 35) {
                                switch (s17) {
                                    case 19:
                                        c16390h0.A0g = byteBuffer.getInt();
                                        break;
                                    case 20:
                                        c16390h0.A0k = byteBuffer.getInt();
                                        break;
                                    case 21:
                                        c16390h0.A0o = byteBuffer.getInt();
                                        break;
                                    default:
                                        byteBuffer.getInt();
                                        break;
                                }
                            } else {
                                c16390h0.A1g = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 1043707389201318357L) {
                    while (true) {
                        short s18 = byteBuffer.getShort();
                        if (s18 != -1) {
                            if (s18 == 0) {
                                c16390h0.A0M = byteBuffer.getInt();
                            } else if (s18 != 1) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A1S = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -6232548554280972551L) {
                    while (true) {
                        short s19 = byteBuffer.getShort();
                        if (s19 != -1) {
                            if (s19 == 20) {
                                c16390h0.A0P = byteBuffer.getInt();
                            } else if (s19 == 33) {
                                c16390h0.A01 = byteBuffer.getInt();
                            } else if (s19 != 36) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A02 = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -2091725282598161141L) {
                    while (true) {
                        short s20 = byteBuffer.getShort();
                        if (s20 != -1) {
                            if (s20 == 1) {
                                c16390h0.A1n = byteBuffer.getInt();
                            } else if (s20 == 3) {
                                c16390h0.A0r = byteBuffer.getInt();
                            } else if (s20 != 8) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A17 = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -3666007211457662433L) {
                    while (true) {
                        short s21 = byteBuffer.getShort();
                        if (s21 != -1) {
                            if (s21 != 21) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A0Q = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == 2912210205304751019L) {
                    while (true) {
                        short s22 = byteBuffer.getShort();
                        if (s22 != -1) {
                            if (s22 == 13) {
                                c16390h0.A0a = byteBuffer.getInt();
                            } else if (s22 == 53) {
                                c16390h0.A16 = byteBuffer.getInt();
                            } else if (s22 == 55) {
                                c16390h0.A0X = byteBuffer.getInt();
                            } else if (s22 == 34) {
                                c16390h0.A1d = byteBuffer.getInt();
                            } else if (s22 != 35) {
                                switch (s22) {
                                    case 19:
                                        c16390h0.A0h = byteBuffer.getInt();
                                        break;
                                    case 20:
                                        c16390h0.A0l = byteBuffer.getInt();
                                        break;
                                    case 21:
                                        c16390h0.A0p = byteBuffer.getInt();
                                        break;
                                    default:
                                        switch (s22) {
                                            case 58:
                                                c16390h0.A0J = byteBuffer.getInt();
                                                break;
                                            case 59:
                                                c16390h0.A09 = byteBuffer.getInt();
                                                break;
                                            case 60:
                                                c16390h0.A0C = byteBuffer.getInt();
                                                break;
                                            case 61:
                                                c16390h0.A0G = byteBuffer.getInt();
                                                break;
                                            case 62:
                                                c16390h0.A06 = byteBuffer.getInt();
                                                break;
                                            default:
                                                byteBuffer.getInt();
                                                break;
                                        }
                                }
                            } else {
                                c16390h0.A1h = byteBuffer.getInt();
                            }
                        }
                    }
                } else if (j == -1003524564100100971L) {
                    while (true) {
                        short s23 = byteBuffer.getShort();
                        if (s23 != -1) {
                            if (s23 != 1) {
                                byteBuffer.getInt();
                            } else {
                                c16390h0.A18 = byteBuffer.getInt();
                            }
                        }
                    }
                } else {
                    while (byteBuffer.getShort() != -1) {
                        byteBuffer.getInt();
                    }
                }
            } else {
                while (true) {
                    short s24 = byteBuffer.getShort();
                    if (s24 != -1) {
                        long j2 = jArr[s24];
                        if (j2 == -210475169871049954L) {
                            while (true) {
                                short s25 = byteBuffer.getShort();
                                if (s25 != -1) {
                                    if (s25 != 7) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A1t = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == 5478524062589969846L) {
                            while (true) {
                                short s26 = byteBuffer.getShort();
                                if (s26 != -1) {
                                    if (s26 == 14) {
                                        c16390h0.A29 = byteBuffer.getLong();
                                    } else if (s26 == 16) {
                                        c16390h0.A2A = byteBuffer.getLong();
                                    } else if (s26 != 20) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A2B = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == 4697116129133824366L) {
                            while (true) {
                                short s27 = byteBuffer.getShort();
                                if (s27 != -1) {
                                    switch (s27) {
                                        case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                            c16390h0.A23 = byteBuffer.getLong();
                                            break;
                                        case 64:
                                            c16390h0.A24 = byteBuffer.getLong();
                                            break;
                                        case 65:
                                            c16390h0.A25 = byteBuffer.getLong();
                                            break;
                                        case 66:
                                            c16390h0.A26 = byteBuffer.getLong();
                                            break;
                                        case 67:
                                            c16390h0.A27 = byteBuffer.getLong();
                                            break;
                                        case 68:
                                            c16390h0.A28 = byteBuffer.getLong();
                                            break;
                                        default:
                                            byteBuffer.getLong();
                                            break;
                                    }
                                }
                            }
                        } else if (j2 == 3667787223719726744L) {
                            while (true) {
                                short s28 = byteBuffer.getShort();
                                if (s28 != -1) {
                                    if (s28 != 5) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A2C = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == 2502824363035215693L) {
                            while (true) {
                                short s29 = byteBuffer.getShort();
                                if (s29 != -1) {
                                    if (s29 != 19) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A1z = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == -6055129609266657055L) {
                            while (true) {
                                short s30 = byteBuffer.getShort();
                                if (s30 != -1) {
                                    if (s30 != 1) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A1s = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == -137829240979293785L) {
                            while (true) {
                                short s31 = byteBuffer.getShort();
                                if (s31 != -1) {
                                    if (s31 == 51) {
                                        c16390h0.A20 = byteBuffer.getLong();
                                    } else if (s31 == 90) {
                                        c16390h0.A1x = byteBuffer.getLong();
                                    } else if (s31 == 140) {
                                        c16390h0.A1v = byteBuffer.getLong();
                                    } else if (s31 == 240) {
                                        c16390h0.A2E = byteBuffer.getLong();
                                    } else if (s31 != 241) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A2D = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == -5468848175129591919L) {
                            while (true) {
                                short s32 = byteBuffer.getShort();
                                if (s32 != -1) {
                                    if (s32 == 22) {
                                        c16390h0.A2F = byteBuffer.getLong();
                                    } else if (s32 != 23) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A2G = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == 4306135787878922396L) {
                            while (true) {
                                short s33 = byteBuffer.getShort();
                                if (s33 != -1) {
                                    if (s33 != 66) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A1y = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == -8406697211419845291L) {
                            while (true) {
                                short s34 = byteBuffer.getShort();
                                if (s34 != -1) {
                                    if (s34 == 25) {
                                        c16390h0.A21 = byteBuffer.getLong();
                                    } else if (s34 != 26) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A22 = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == -2688148380454997863L) {
                            while (true) {
                                short s35 = byteBuffer.getShort();
                                if (s35 != -1) {
                                    if (s35 != 16) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A1u = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else if (j2 == -2091725282598161141L) {
                            while (true) {
                                short s36 = byteBuffer.getShort();
                                if (s36 != -1) {
                                    if (s36 != 2) {
                                        byteBuffer.getLong();
                                    } else {
                                        c16390h0.A1w = byteBuffer.getLong();
                                    }
                                }
                            }
                        } else {
                            while (byteBuffer.getShort() != -1) {
                                byteBuffer.getLong();
                            }
                        }
                    } else {
                        while (true) {
                            short s37 = byteBuffer.getShort();
                            if (s37 == -1) {
                                if (i >= 2) {
                                    while (true) {
                                        short s38 = byteBuffer.getShort();
                                        if (s38 != -1) {
                                            long j3 = jArr[s38];
                                            if (j3 == -231487980506734777L) {
                                                while (true) {
                                                    short s39 = byteBuffer.getShort();
                                                    if (s39 != -1) {
                                                        if (s39 == 2) {
                                                            c16390h0.A30 = A04(byteBuffer, charset);
                                                        } else if (s39 != 7) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2y = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 8401887318822129211L) {
                                                while (true) {
                                                    short s40 = byteBuffer.getShort();
                                                    if (s40 != -1) {
                                                        if (s40 != 1) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2L = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -379462669228618725L) {
                                                while (true) {
                                                    short s41 = byteBuffer.getShort();
                                                    if (s41 != -1) {
                                                        if (s41 != 0) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2z = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 3466665905104686251L) {
                                                while (true) {
                                                    short s42 = byteBuffer.getShort();
                                                    if (s42 != -1) {
                                                        if (s42 == 10) {
                                                            c16390h0.A2v = A04(byteBuffer, charset);
                                                        } else if (s42 != 20) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2K = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 2502824363035215693L) {
                                                while (true) {
                                                    short s43 = byteBuffer.getShort();
                                                    if (s43 != -1) {
                                                        if (s43 == 7) {
                                                            c16390h0.A2Y = A04(byteBuffer, charset);
                                                        } else if (s43 == 11) {
                                                            c16390h0.A2T = A04(byteBuffer, charset);
                                                        } else if (s43 != 12) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2U = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -513711639781500031L) {
                                                while (true) {
                                                    short s44 = byteBuffer.getShort();
                                                    if (s44 != -1) {
                                                        if (s44 != 6) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A33 = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 2169649446685439159L) {
                                                while (true) {
                                                    short s45 = byteBuffer.getShort();
                                                    if (s45 != -1) {
                                                        if (s45 != 12) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2S = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -137829240979293785L) {
                                                while (true) {
                                                    short s46 = byteBuffer.getShort();
                                                    if (s46 != -1) {
                                                        if (s46 == 69) {
                                                            c16390h0.A2j = A04(byteBuffer, charset);
                                                        } else if (s46 == 70) {
                                                            c16390h0.A2n = A04(byteBuffer, charset);
                                                        } else if (s46 == 142) {
                                                            c16390h0.A2N = A04(byteBuffer, charset);
                                                        } else if (s46 == 242) {
                                                            c16390h0.A2u = A04(byteBuffer, charset);
                                                        } else if (s46 != 251) {
                                                            switch (s46) {
                                                                case 65:
                                                                    c16390h0.A2Z = A04(byteBuffer, charset);
                                                                    break;
                                                                case 66:
                                                                    c16390h0.A2b = A04(byteBuffer, charset);
                                                                    break;
                                                                case 67:
                                                                    c16390h0.A2f = A04(byteBuffer, charset);
                                                                    break;
                                                                default:
                                                                    A06(byteBuffer);
                                                                    break;
                                                            }
                                                        } else {
                                                            c16390h0.A2t = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -5468848175129591919L) {
                                                while (true) {
                                                    short s47 = byteBuffer.getShort();
                                                    if (s47 != -1) {
                                                        if (s47 == 13) {
                                                            c16390h0.A2R = A04(byteBuffer, charset);
                                                        } else if (s47 == 17) {
                                                            c16390h0.A2Q = A04(byteBuffer, charset);
                                                        } else if (s47 != 20) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2P = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 4306135787878922396L) {
                                                while (true) {
                                                    short s48 = byteBuffer.getShort();
                                                    if (s48 != -1) {
                                                        switch (s48) {
                                                            case 51:
                                                                c16390h0.A2s = A04(byteBuffer, charset);
                                                                break;
                                                            case 52:
                                                                c16390h0.A2e = A04(byteBuffer, charset);
                                                                break;
                                                            case 53:
                                                                c16390h0.A2i = A04(byteBuffer, charset);
                                                                break;
                                                            case 54:
                                                            default:
                                                                A06(byteBuffer);
                                                                break;
                                                            case 55:
                                                                c16390h0.A2m = A04(byteBuffer, charset);
                                                                break;
                                                            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                                                c16390h0.A2q = A04(byteBuffer, charset);
                                                                break;
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -1993978049231512059L) {
                                                while (true) {
                                                    short s49 = byteBuffer.getShort();
                                                    if (s49 != -1) {
                                                        if (s49 != 0) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2J = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -8526140210461159865L) {
                                                while (true) {
                                                    short s50 = byteBuffer.getShort();
                                                    if (s50 != -1) {
                                                        if (s50 != 46) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A31 = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -2481459193410666408L) {
                                                while (true) {
                                                    short s51 = byteBuffer.getShort();
                                                    if (s51 != -1) {
                                                        if (s51 != 0) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2X = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 7371491894232696642L) {
                                                while (true) {
                                                    short s52 = byteBuffer.getShort();
                                                    if (s52 != -1) {
                                                        if (s52 != 389) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A32 = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 454594160447485954L) {
                                                while (true) {
                                                    short s53 = byteBuffer.getShort();
                                                    if (s53 != -1) {
                                                        if (s53 != 6) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2V = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 362257796799702598L) {
                                                while (true) {
                                                    short s54 = byteBuffer.getShort();
                                                    if (s54 != -1) {
                                                        switch (s54) {
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                                c16390h0.A2r = A04(byteBuffer, charset);
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                                c16390h0.A2c = A04(byteBuffer, charset);
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                                c16390h0.A2g = A04(byteBuffer, charset);
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                                            default:
                                                                A06(byteBuffer);
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                                                c16390h0.A2k = A04(byteBuffer, charset);
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                                c16390h0.A2o = A04(byteBuffer, charset);
                                                                break;
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -6232548554280972551L) {
                                                while (true) {
                                                    short s55 = byteBuffer.getShort();
                                                    if (s55 != -1) {
                                                        if (s55 != 32) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2H = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == -3666007211457662433L) {
                                                while (true) {
                                                    short s56 = byteBuffer.getShort();
                                                    if (s56 != -1) {
                                                        if (s56 != 28) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2M = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 2912210205304751019L) {
                                                while (true) {
                                                    short s57 = byteBuffer.getShort();
                                                    if (s57 != -1) {
                                                        if (s57 == 41) {
                                                            c16390h0.A2l = A04(byteBuffer, charset);
                                                        } else if (s57 == 42) {
                                                            c16390h0.A2p = A04(byteBuffer, charset);
                                                        } else if (s57 != 56) {
                                                            switch (s57) {
                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                                    c16390h0.A2a = A04(byteBuffer, charset);
                                                                    break;
                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                                    c16390h0.A2d = A04(byteBuffer, charset);
                                                                    break;
                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                                    c16390h0.A2h = A04(byteBuffer, charset);
                                                                    break;
                                                                default:
                                                                    A06(byteBuffer);
                                                                    break;
                                                            }
                                                        } else {
                                                            c16390h0.A2O = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 3126033292632988757L) {
                                                while (true) {
                                                    short s58 = byteBuffer.getShort();
                                                    if (s58 != -1) {
                                                        if (s58 == 180) {
                                                            c16390h0.A2w = A04(byteBuffer, charset);
                                                        } else if (s58 != 181) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2x = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 4300598943501160260L) {
                                                while (true) {
                                                    short s59 = byteBuffer.getShort();
                                                    if (s59 != -1) {
                                                        if (s59 != 1) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2W = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else if (j3 == 168466351560652875L) {
                                                while (true) {
                                                    short s60 = byteBuffer.getShort();
                                                    if (s60 != -1) {
                                                        if (s60 != 1) {
                                                            A06(byteBuffer);
                                                        } else {
                                                            c16390h0.A2I = A04(byteBuffer, charset);
                                                        }
                                                    }
                                                }
                                            } else {
                                                while (byteBuffer.getShort() != -1) {
                                                    A06(byteBuffer);
                                                }
                                            }
                                        }
                                    }
                                }
                                return c16390h0;
                            }
                            if (jArr[s37] == 8252203198974731712L) {
                                while (true) {
                                    short s61 = byteBuffer.getShort();
                                    if (s61 != -1) {
                                        if (s61 != 28) {
                                            byteBuffer.getDouble();
                                        } else {
                                            c16390h0.A00 = byteBuffer.getDouble();
                                        }
                                    }
                                }
                            } else {
                                while (byteBuffer.getShort() != -1) {
                                    byteBuffer.getDouble();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static C16390h0 A03(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i >= 1 && i <= 3) {
            if (i >= 3) {
                byteBuffer.getInt();
            }
            Charset charsetForName = Charset.forName("UTF-8");
            int iPosition = byteBuffer.position();
            byteBuffer.position(byteBuffer.limit() - 2);
            int i2 = byteBuffer.getShort();
            byteBuffer.position((byteBuffer.limit() - 2) - (i2 * 8));
            long[] jArr = new long[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                jArr[i3] = byteBuffer.getLong();
            }
            byteBuffer.position(iPosition);
            C16390h0 c16390h0A00 = A00();
            while (true) {
                short s = byteBuffer.getShort();
                if (s == -1) {
                    return A02(c16390h0A00, byteBuffer, charsetForName, jArr, i);
                }
                long j = jArr[s];
                if (j == -231487980506734777L) {
                    while (true) {
                        short s2 = byteBuffer.getShort();
                        if (s2 != -1) {
                            if (s2 == 1) {
                                c16390h0A00.A8C = byteBuffer.get() != 0;
                            } else if (s2 != 8) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A8F = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 2725247580982725911L) {
                    while (true) {
                        short s3 = byteBuffer.getShort();
                        if (s3 != -1) {
                            if (s3 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4s = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -210475169871049954L) {
                    while (true) {
                        short s4 = byteBuffer.getShort();
                        if (s4 != -1) {
                            if (s4 == 1) {
                                c16390h0A00.A3Q = byteBuffer.get() != 0;
                            } else if (s4 != 48) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A5Q = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7688435236467249480L) {
                    while (true) {
                        short s5 = byteBuffer.getShort();
                        if (s5 != -1) {
                            if (s5 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A8M = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 5478524062589969846L) {
                    while (true) {
                        short s6 = byteBuffer.getShort();
                        if (s6 != -1) {
                            if (s6 == 4) {
                                c16390h0A00.A8e = byteBuffer.get() != 0;
                            } else if (s6 != 13) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A8d = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7077860196793471229L) {
                    while (true) {
                        short s7 = byteBuffer.getShort();
                        if (s7 != -1) {
                            if (s7 == 2) {
                                c16390h0A00.A56 = byteBuffer.get() != 0;
                            } else if (s7 == 3) {
                                c16390h0A00.A57 = byteBuffer.get() != 0;
                            } else if (s7 == 4) {
                                c16390h0A00.A58 = byteBuffer.get() != 0;
                            } else if (s7 != 5) {
                                switch (s7) {
                                    case 11:
                                        c16390h0A00.A53 = byteBuffer.get() != 0;
                                        break;
                                    case 12:
                                        c16390h0A00.A54 = byteBuffer.get() != 0;
                                        break;
                                    case 13:
                                        c16390h0A00.A55 = byteBuffer.get() != 0;
                                        break;
                                    case 14:
                                        c16390h0A00.A5B = byteBuffer.get() != 0;
                                        break;
                                    case 15:
                                        c16390h0A00.A5A = byteBuffer.get() != 0;
                                        break;
                                    case 16:
                                        c16390h0A00.A59 = byteBuffer.get() != 0;
                                        break;
                                    case 17:
                                        c16390h0A00.A5D = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        byteBuffer.get();
                                        break;
                                }
                            } else {
                                c16390h0A00.A5C = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 8401887318822129211L) {
                    while (true) {
                        short s8 = byteBuffer.getShort();
                        if (s8 != -1) {
                            if (s8 == 2) {
                                c16390h0A00.A3P = byteBuffer.get() != 0;
                            } else if (s8 == 5) {
                                c16390h0A00.A4D = byteBuffer.get() != 0;
                            } else if (s8 != 6) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4t = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 1869455696047825686L) {
                    while (true) {
                        short s9 = byteBuffer.getShort();
                        if (s9 != -1) {
                            if (s9 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4p = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 5403984863132467507L) {
                    while (true) {
                        short s10 = byteBuffer.getShort();
                        if (s10 != -1) {
                            if (s10 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A5d = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -8021241856784655000L) {
                    while (true) {
                        short s11 = byteBuffer.getShort();
                        if (s11 != -1) {
                            if (s11 == 0) {
                                c16390h0A00.A8H = byteBuffer.get() != 0;
                            } else if (s11 == 2) {
                                c16390h0A00.A8G = byteBuffer.get() != 0;
                            } else if (s11 == 9) {
                                c16390h0A00.A5U = byteBuffer.get() != 0;
                            } else if (s11 == 6) {
                                c16390h0A00.A5S = byteBuffer.get() != 0;
                            } else if (s11 != 7) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A5T = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -379462669228618725L) {
                    while (true) {
                        short s12 = byteBuffer.getShort();
                        if (s12 != -1) {
                            if (s12 == 1) {
                                c16390h0A00.A8D = byteBuffer.get() != 0;
                            } else if (s12 == 2) {
                                c16390h0A00.A8A = byteBuffer.get() != 0;
                            } else if (s12 != 9) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A8E = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 3175039823633197477L) {
                    while (true) {
                        short s13 = byteBuffer.getShort();
                        if (s13 != -1) {
                            if (s13 == 1) {
                                c16390h0A00.A5z = byteBuffer.get() != 0;
                            } else if (s13 == 4) {
                                c16390h0A00.A6P = byteBuffer.get() != 0;
                            } else if (s13 != 5) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A7d = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 8252203198974731712L) {
                    while (true) {
                        short s14 = byteBuffer.getShort();
                        if (s14 != -1) {
                            if (s14 == 33) {
                                c16390h0A00.A9O = byteBuffer.get() != 0;
                            } else if (s14 == 40) {
                                c16390h0A00.A3h = byteBuffer.get() != 0;
                            } else if (s14 != 41) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4d = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 3667787223719726744L) {
                    while (true) {
                        short s15 = byteBuffer.getShort();
                        if (s15 != -1) {
                            if (s15 == 10) {
                                c16390h0A00.A4X = byteBuffer.get() != 0;
                            } else if (s15 == 11) {
                                c16390h0A00.A4Y = byteBuffer.get() != 0;
                            } else if (s15 != 13) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4Z = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7699390826305606268L) {
                    while (true) {
                        short s16 = byteBuffer.getShort();
                        if (s16 != -1) {
                            if (s16 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4j = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 3466665905104686251L) {
                    while (true) {
                        short s17 = byteBuffer.getShort();
                        if (s17 != -1) {
                            if (s17 == 1) {
                                c16390h0A00.A5P = byteBuffer.get() != 0;
                            } else if (s17 == 2) {
                                c16390h0A00.ABA = byteBuffer.get() != 0;
                            } else if (s17 == 3) {
                                c16390h0A00.AAz = byteBuffer.get() != 0;
                            } else if (s17 == 4) {
                                c16390h0A00.A8g = byteBuffer.get() != 0;
                            } else if (s17 == 11) {
                                c16390h0A00.A4c = byteBuffer.get() != 0;
                            } else if (s17 == 12) {
                                c16390h0A00.A3z = byteBuffer.get() != 0;
                            } else if (s17 != 17) {
                                switch (s17) {
                                    case 21:
                                        c16390h0A00.A51 = byteBuffer.get() != 0;
                                        break;
                                    case 22:
                                        c16390h0A00.A6Q = byteBuffer.get() != 0;
                                        break;
                                    case 23:
                                        c16390h0A00.A87 = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        switch (s17) {
                                            case 25:
                                                c16390h0A00.A52 = byteBuffer.get() != 0;
                                                break;
                                            case 26:
                                                c16390h0A00.AAx = byteBuffer.get() != 0;
                                                break;
                                            case 27:
                                                c16390h0A00.A4y = byteBuffer.get() != 0;
                                                break;
                                            case 28:
                                                c16390h0A00.A5M = byteBuffer.get() != 0;
                                                break;
                                            default:
                                                byteBuffer.get();
                                                break;
                                        }
                                }
                            } else {
                                c16390h0A00.A3D = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 4643125208563547763L) {
                    while (true) {
                        short s18 = byteBuffer.getShort();
                        if (s18 != -1) {
                            if (s18 == 0) {
                                c16390h0A00.A4J = byteBuffer.get() != 0;
                            } else if (s18 == 1) {
                                c16390h0A00.A8S = byteBuffer.get() != 0;
                            } else if (s18 == 2) {
                                c16390h0A00.A8Q = byteBuffer.get() != 0;
                            } else if (s18 == 3) {
                                c16390h0A00.A8U = byteBuffer.get() != 0;
                            } else if (s18 == 9) {
                                c16390h0A00.A4L = byteBuffer.get() != 0;
                            } else if (s18 == 12) {
                                c16390h0A00.AAt = byteBuffer.get() != 0;
                            } else if (s18 != 17) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.AA3 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -8756007993374065902L) {
                    while (true) {
                        short s19 = byteBuffer.getShort();
                        if (s19 != -1) {
                            if (s19 == 1) {
                                c16390h0A00.A6b = byteBuffer.get() != 0;
                            } else if (s19 == 18) {
                                c16390h0A00.A44 = byteBuffer.get() != 0;
                            } else if (s19 == 70) {
                                c16390h0A00.A4q = byteBuffer.get() != 0;
                            } else if (s19 == 49) {
                                c16390h0A00.A4l = byteBuffer.get() != 0;
                            } else if (s19 == 50) {
                                c16390h0A00.ABO = byteBuffer.get() != 0;
                            } else if (s19 == 66) {
                                c16390h0A00.A4A = byteBuffer.get() != 0;
                            } else if (s19 != 67) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4R = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7905645201597302527L) {
                    while (true) {
                        short s20 = byteBuffer.getShort();
                        if (s20 != -1) {
                            if (s20 == 3) {
                                c16390h0A00.A4z = byteBuffer.get() != 0;
                            } else if (s20 == 4) {
                                c16390h0A00.A50 = byteBuffer.get() != 0;
                            } else if (s20 == 5) {
                                c16390h0A00.A80 = byteBuffer.get() != 0;
                            } else if (s20 == 6) {
                                c16390h0A00.A8V = byteBuffer.get() != 0;
                            } else if (s20 == 7) {
                                c16390h0A00.AB4 = byteBuffer.get() != 0;
                            } else if (s20 != 10) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABi = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -7335396686563872899L) {
                    while (true) {
                        short s21 = byteBuffer.getShort();
                        if (s21 != -1) {
                            if (s21 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6a = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 37841203749478277L) {
                    while (true) {
                        short s22 = byteBuffer.getShort();
                        if (s22 != -1) {
                            if (s22 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A7a = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 2502824363035215693L) {
                    while (true) {
                        short s23 = byteBuffer.getShort();
                        if (s23 != -1) {
                            if (s23 == 6) {
                                c16390h0A00.A76 = byteBuffer.get() != 0;
                            } else if (s23 == 23) {
                                c16390h0A00.A6X = byteBuffer.get() != 0;
                            } else if (s23 == 31) {
                                c16390h0A00.A5E = byteBuffer.get() != 0;
                            } else if (s23 == 33) {
                                c16390h0A00.A8N = byteBuffer.get() != 0;
                            } else if (s23 != 34) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A38 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -4926584315995591366L) {
                    while (true) {
                        short s24 = byteBuffer.getShort();
                        if (s24 != -1) {
                            if (s24 == 1) {
                                c16390h0A00.A5O = byteBuffer.get() != 0;
                            } else if (s24 == 12) {
                                c16390h0A00.A41 = byteBuffer.get() != 0;
                            } else if (s24 == 27) {
                                c16390h0A00.A7w = byteBuffer.get() != 0;
                            } else if (s24 == 29) {
                                c16390h0A00.A43 = byteBuffer.get() != 0;
                            } else if (s24 == 41) {
                                c16390h0A00.AB0 = byteBuffer.get() != 0;
                            } else if (s24 == 43) {
                                c16390h0A00.A3A = byteBuffer.get() != 0;
                            } else if (s24 == 37) {
                                c16390h0A00.A5N = byteBuffer.get() != 0;
                            } else if (s24 != 38) {
                                switch (s24) {
                                    case 31:
                                        c16390h0A00.A8k = byteBuffer.get() != 0;
                                        break;
                                    case 32:
                                        c16390h0A00.ABd = byteBuffer.get() != 0;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                        c16390h0A00.ABG = byteBuffer.get() != 0;
                                        break;
                                    case 34:
                                        c16390h0A00.ABL = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        switch (s24) {
                                            case 46:
                                                c16390h0A00.A3j = byteBuffer.get() != 0;
                                                break;
                                            case 47:
                                                c16390h0A00.A5Z = byteBuffer.get() != 0;
                                                break;
                                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                                c16390h0A00.A3p = byteBuffer.get() != 0;
                                                break;
                                            default:
                                                byteBuffer.get();
                                                break;
                                        }
                                }
                            } else {
                                c16390h0A00.A4n = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7922652166832625059L) {
                    while (true) {
                        short s25 = byteBuffer.getShort();
                        if (s25 != -1) {
                            if (s25 != 2) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A9s = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 1722325615657222641L) {
                    while (true) {
                        short s26 = byteBuffer.getShort();
                        if (s26 != -1) {
                            if (s26 == 148) {
                                c16390h0A00.A4m = byteBuffer.get() != 0;
                            } else if (s26 != 200) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A46 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 5969427746668099751L) {
                    while (true) {
                        short s27 = byteBuffer.getShort();
                        if (s27 != -1) {
                            if (s27 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6g = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7673243548262305634L) {
                    while (true) {
                        short s28 = byteBuffer.getShort();
                        if (s28 != -1) {
                            if (s28 != 27) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A3y = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 8433120198057474408L) {
                    while (true) {
                        short s29 = byteBuffer.getShort();
                        if (s29 != -1) {
                            if (s29 == 12) {
                                c16390h0A00.A9D = byteBuffer.get() != 0;
                            } else if (s29 == 61) {
                                c16390h0A00.AAv = byteBuffer.get() != 0;
                            } else if (s29 == 69) {
                                c16390h0A00.A7y = byteBuffer.get() != 0;
                            } else if (s29 == 72) {
                                c16390h0A00.A9M = byteBuffer.get() != 0;
                            } else if (s29 == 80) {
                                c16390h0A00.A7z = byteBuffer.get() != 0;
                            } else if (s29 == 95) {
                                c16390h0A00.AAO = byteBuffer.get() != 0;
                            } else if (s29 == 41) {
                                c16390h0A00.A3e = byteBuffer.get() != 0;
                            } else if (s29 != 42) {
                                switch (s29) {
                                    case 83:
                                        c16390h0A00.ABe = byteBuffer.get() != 0;
                                        break;
                                    case 84:
                                        c16390h0A00.A7v = byteBuffer.get() != 0;
                                        break;
                                    case 85:
                                        c16390h0A00.A7q = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        byteBuffer.get();
                                        break;
                                }
                            } else {
                                c16390h0A00.A5X = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 923079088710865767L) {
                    while (true) {
                        short s30 = byteBuffer.getShort();
                        if (s30 != -1) {
                            if (s30 == 0) {
                                c16390h0A00.ABQ = byteBuffer.get() != 0;
                            } else if (s30 == 1) {
                                c16390h0A00.A84 = byteBuffer.get() != 0;
                            } else if (s30 == 2) {
                                c16390h0A00.A82 = byteBuffer.get() != 0;
                            } else if (s30 == 8) {
                                c16390h0A00.A9f = byteBuffer.get() != 0;
                            } else if (s30 == 26) {
                                c16390h0A00.ABJ = byteBuffer.get() != 0;
                            } else if (s30 == 28) {
                                c16390h0A00.A3l = byteBuffer.get() != 0;
                            } else if (s30 == 41) {
                                c16390h0A00.A9m = byteBuffer.get() != 0;
                            } else if (s30 == 36) {
                                c16390h0A00.A3d = byteBuffer.get() != 0;
                            } else if (s30 != 37) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A49 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 963434059746326141L) {
                    while (true) {
                        short s31 = byteBuffer.getShort();
                        if (s31 != -1) {
                            if (s31 != 5) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A3v = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -513711639781500031L) {
                    while (true) {
                        short s32 = byteBuffer.getShort();
                        if (s32 != -1) {
                            if (s32 == 3) {
                                c16390h0A00.A4f = byteBuffer.get() != 0;
                            } else if (s32 == 4) {
                                c16390h0A00.A48 = byteBuffer.get() != 0;
                            } else if (s32 == 8) {
                                c16390h0A00.A47 = byteBuffer.get() != 0;
                            } else if (s32 == 9) {
                                c16390h0A00.A4M = byteBuffer.get() != 0;
                            } else if (s32 != 11) {
                                switch (s32) {
                                    case 16:
                                        c16390h0A00.A4G = byteBuffer.get() != 0;
                                        break;
                                    case 17:
                                        c16390h0A00.A4H = byteBuffer.get() != 0;
                                        break;
                                    case 18:
                                        c16390h0A00.A4I = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        byteBuffer.get();
                                        break;
                                }
                            } else {
                                c16390h0A00.A4b = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -1303528209822967014L) {
                    while (true) {
                        short s33 = byteBuffer.getShort();
                        if (s33 != -1) {
                            if (s33 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.AAC = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -8315665138187213855L) {
                    while (true) {
                        short s34 = byteBuffer.getShort();
                        if (s34 != -1) {
                            if (s34 != 8) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABC = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 1006598025138116476L) {
                    while (true) {
                        short s35 = byteBuffer.getShort();
                        if (s35 != -1) {
                            if (s35 == 1) {
                                c16390h0A00.A45 = byteBuffer.get() != 0;
                            } else if (s35 == 2) {
                                c16390h0A00.A8P = byteBuffer.get() != 0;
                            } else if (s35 == 4) {
                                c16390h0A00.A8R = byteBuffer.get() != 0;
                            } else if (s35 == 5) {
                                c16390h0A00.A8T = byteBuffer.get() != 0;
                            } else if (s35 == 18) {
                                c16390h0A00.A4K = byteBuffer.get() != 0;
                            } else if (s35 == 20) {
                                c16390h0A00.AAf = byteBuffer.get() != 0;
                            } else if (s35 != 25) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.AA2 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -137829240979293785L) {
                    while (true) {
                        short s36 = byteBuffer.getShort();
                        if (s36 != -1) {
                            if (s36 == 1) {
                                c16390h0A00.A5e = byteBuffer.get() != 0;
                            } else if (s36 == 2) {
                                c16390h0A00.A5i = byteBuffer.get() != 0;
                            } else if (s36 == 3) {
                                c16390h0A00.A5m = byteBuffer.get() != 0;
                            } else if (s36 == 4) {
                                c16390h0A00.A5q = byteBuffer.get() != 0;
                            } else if (s36 == 5) {
                                c16390h0A00.A5u = byteBuffer.get() != 0;
                            } else if (s36 != 6) {
                                if (s36 != 7) {
                                    if (s36 == 31) {
                                        c16390h0A00.A6p = byteBuffer.get() != 0;
                                    } else if (s36 == 32) {
                                        c16390h0A00.A6s = byteBuffer.get() != 0;
                                    } else if (s36 == 39) {
                                        c16390h0A00.A77 = byteBuffer.get() != 0;
                                    } else if (s36 == 40) {
                                        c16390h0A00.A78 = byteBuffer.get() != 0;
                                    } else if (s36 == 63) {
                                        c16390h0A00.A7Q = byteBuffer.get() != 0;
                                    } else if (s36 == 64) {
                                        c16390h0A00.A9S = byteBuffer.get() != 0;
                                    } else if (s36 == 79) {
                                        c16390h0A00.A7g = byteBuffer.get() != 0;
                                    } else if (s36 == 80) {
                                        c16390h0A00.A7c = byteBuffer.get() != 0;
                                    } else if (s36 == 83) {
                                        c16390h0A00.A9Z = byteBuffer.get() != 0;
                                    } else if (s36 != 84) {
                                        switch (s36) {
                                            case 7:
                                                break;
                                            case 8:
                                                c16390h0A00.A6B = byteBuffer.get() != 0;
                                                break;
                                            case 9:
                                                c16390h0A00.A6G = byteBuffer.get() != 0;
                                                break;
                                            case 10:
                                                c16390h0A00.A6L = byteBuffer.get() != 0;
                                                break;
                                            case 11:
                                                c16390h0A00.A68 = byteBuffer.get() != 0;
                                                break;
                                            case 12:
                                                c16390h0A00.A6K = byteBuffer.get() != 0;
                                                break;
                                            case 13:
                                                c16390h0A00.A9k = byteBuffer.get() != 0;
                                                break;
                                            case 14:
                                                c16390h0A00.A3R = byteBuffer.get() != 0;
                                                break;
                                            case 15:
                                                c16390h0A00.A6R = byteBuffer.get() != 0;
                                                break;
                                            case 16:
                                                c16390h0A00.A6V = byteBuffer.get() != 0;
                                                break;
                                            case 20:
                                                c16390h0A00.A3r = byteBuffer.get() != 0;
                                                break;
                                            case 68:
                                                c16390h0A00.A7U = byteBuffer.get() != 0;
                                                break;
                                            case 86:
                                                c16390h0A00.A3N = byteBuffer.get() != 0;
                                                break;
                                            case 88:
                                                c16390h0A00.A71 = byteBuffer.get() != 0;
                                                break;
                                            case 89:
                                                c16390h0A00.A73 = byteBuffer.get() != 0;
                                                break;
                                            case 93:
                                                c16390h0A00.ABW = byteBuffer.get() != 0;
                                                break;
                                            case 94:
                                                c16390h0A00.A9e = byteBuffer.get() != 0;
                                                break;
                                            case 98:
                                                c16390h0A00.A9c = byteBuffer.get() != 0;
                                                break;
                                            case 99:
                                                c16390h0A00.A9b = byteBuffer.get() != 0;
                                                break;
                                            case 101:
                                                c16390h0A00.A3H = byteBuffer.get() != 0;
                                                break;
                                            case 102:
                                                c16390h0A00.A3O = byteBuffer.get() != 0;
                                                break;
                                            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                                c16390h0A00.A9w = byteBuffer.get() != 0;
                                                break;
                                            case 134:
                                                c16390h0A00.A6w = byteBuffer.get() != 0;
                                                break;
                                            case 135:
                                                c16390h0A00.A3J = byteBuffer.get() != 0;
                                                break;
                                            case 137:
                                                c16390h0A00.A3C = byteBuffer.get() != 0;
                                                break;
                                            case 139:
                                                c16390h0A00.A89 = byteBuffer.get() != 0;
                                                break;
                                            case 141:
                                                c16390h0A00.A9d = byteBuffer.get() != 0;
                                                break;
                                            case 143:
                                                c16390h0A00.AAF = byteBuffer.get() != 0;
                                                break;
                                            case 144:
                                                c16390h0A00.A9z = byteBuffer.get() != 0;
                                                break;
                                            case 148:
                                                c16390h0A00.ABB = byteBuffer.get() != 0;
                                                break;
                                            case 149:
                                                c16390h0A00.A3K = byteBuffer.get() != 0;
                                                break;
                                            case 151:
                                                c16390h0A00.AAD = byteBuffer.get() != 0;
                                                break;
                                            case 152:
                                                c16390h0A00.A9I = byteBuffer.get() != 0;
                                                break;
                                            case 153:
                                                c16390h0A00.AAs = byteBuffer.get() != 0;
                                                break;
                                            case 154:
                                                c16390h0A00.AAK = byteBuffer.get() != 0;
                                                break;
                                            case 156:
                                                c16390h0A00.AAL = byteBuffer.get() != 0;
                                                break;
                                            case 157:
                                                c16390h0A00.AAP = byteBuffer.get() != 0;
                                                break;
                                            case 158:
                                                c16390h0A00.AAR = byteBuffer.get() != 0;
                                                break;
                                            case 159:
                                                c16390h0A00.ABM = byteBuffer.get() != 0;
                                                break;
                                            case 160:
                                                c16390h0A00.A3L = byteBuffer.get() != 0;
                                                break;
                                            case 161:
                                                c16390h0A00.A9i = byteBuffer.get() != 0;
                                                break;
                                            case 163:
                                                c16390h0A00.AAl = byteBuffer.get() != 0;
                                                break;
                                            case 165:
                                                c16390h0A00.AAN = byteBuffer.get() != 0;
                                                break;
                                            case 170:
                                                c16390h0A00.A4S = byteBuffer.get() != 0;
                                                break;
                                            case 171:
                                                c16390h0A00.A7m = byteBuffer.get() != 0;
                                                break;
                                            case 172:
                                                c16390h0A00.AAY = byteBuffer.get() != 0;
                                                break;
                                            case 174:
                                                c16390h0A00.A9J = byteBuffer.get() != 0;
                                                break;
                                            case 189:
                                                c16390h0A00.A9g = byteBuffer.get() != 0;
                                                break;
                                            case 192:
                                                c16390h0A00.ABa = byteBuffer.get() != 0;
                                                break;
                                            case 193:
                                                c16390h0A00.ABj = byteBuffer.get() != 0;
                                                break;
                                            case 199:
                                                c16390h0A00.A4h = byteBuffer.get() != 0;
                                                break;
                                            case 200:
                                                c16390h0A00.A3f = byteBuffer.get() != 0;
                                                break;
                                            case 201:
                                                c16390h0A00.AAS = byteBuffer.get() != 0;
                                                break;
                                            case 202:
                                                c16390h0A00.A6F = byteBuffer.get() != 0;
                                                break;
                                            case 203:
                                                c16390h0A00.A3w = byteBuffer.get() != 0;
                                                break;
                                            case 205:
                                                c16390h0A00.ABP = byteBuffer.get() != 0;
                                                break;
                                            case 206:
                                                c16390h0A00.A5V = byteBuffer.get() != 0;
                                                break;
                                            case 207:
                                                c16390h0A00.A5R = byteBuffer.get() != 0;
                                                break;
                                            case 208:
                                                c16390h0A00.AAM = byteBuffer.get() != 0;
                                                break;
                                            case 209:
                                                c16390h0A00.AAp = byteBuffer.get() != 0;
                                                break;
                                            case 211:
                                                c16390h0A00.A7o = byteBuffer.get() != 0;
                                                break;
                                            case 214:
                                                c16390h0A00.AA4 = byteBuffer.get() != 0;
                                                break;
                                            case 216:
                                                c16390h0A00.A4e = byteBuffer.get() != 0;
                                                break;
                                            case 220:
                                                c16390h0A00.AAb = byteBuffer.get() != 0;
                                                break;
                                            case 222:
                                                c16390h0A00.A7r = byteBuffer.get() != 0;
                                                break;
                                            case 223:
                                                c16390h0A00.A7t = byteBuffer.get() != 0;
                                                break;
                                            case 224:
                                                c16390h0A00.ABI = byteBuffer.get() != 0;
                                                break;
                                            case 225:
                                                c16390h0A00.A81 = byteBuffer.get() != 0;
                                                break;
                                            case 226:
                                                c16390h0A00.AB6 = byteBuffer.get() != 0;
                                                break;
                                            case 227:
                                                c16390h0A00.AB8 = byteBuffer.get() != 0;
                                                break;
                                            case 228:
                                                c16390h0A00.A9E = byteBuffer.get() != 0;
                                                break;
                                            case 229:
                                                c16390h0A00.A9G = byteBuffer.get() != 0;
                                                break;
                                            case 230:
                                                c16390h0A00.AB1 = byteBuffer.get() != 0;
                                                break;
                                            case 233:
                                                c16390h0A00.AAn = byteBuffer.get() != 0;
                                                break;
                                            case 236:
                                                c16390h0A00.A4P = byteBuffer.get() != 0;
                                                break;
                                            case 237:
                                                c16390h0A00.A4g = byteBuffer.get() != 0;
                                                break;
                                            case 238:
                                                c16390h0A00.AB3 = byteBuffer.get() != 0;
                                                break;
                                            case 239:
                                                c16390h0A00.AB2 = byteBuffer.get() != 0;
                                                break;
                                            case 244:
                                                c16390h0A00.AAa = byteBuffer.get() != 0;
                                                break;
                                            case 249:
                                                c16390h0A00.A8X = byteBuffer.get() != 0;
                                                break;
                                            default:
                                                switch (s36) {
                                                    case 22:
                                                        c16390h0A00.A6Z = byteBuffer.get() != 0;
                                                        break;
                                                    case 23:
                                                        c16390h0A00.A3G = byteBuffer.get() != 0;
                                                        break;
                                                    case 24:
                                                        c16390h0A00.A6h = byteBuffer.get() != 0;
                                                        break;
                                                    case 25:
                                                        c16390h0A00.A6j = byteBuffer.get() != 0;
                                                        break;
                                                    case 26:
                                                        c16390h0A00.AA5 = byteBuffer.get() != 0;
                                                        break;
                                                    case 27:
                                                        c16390h0A00.A6n = byteBuffer.get() != 0;
                                                        break;
                                                    case 28:
                                                        c16390h0A00.A6m = byteBuffer.get() != 0;
                                                        break;
                                                    case 29:
                                                        c16390h0A00.A6o = byteBuffer.get() != 0;
                                                        break;
                                                    default:
                                                        switch (s36) {
                                                            case 47:
                                                                c16390h0A00.A7D = byteBuffer.get() != 0;
                                                                break;
                                                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                                                c16390h0A00.A75 = byteBuffer.get() != 0;
                                                                break;
                                                            case 49:
                                                                c16390h0A00.A7F = byteBuffer.get() != 0;
                                                                break;
                                                            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                                                c16390h0A00.A7G = byteBuffer.get() != 0;
                                                                break;
                                                            default:
                                                                switch (s36) {
                                                                    case 52:
                                                                        c16390h0A00.A8l = byteBuffer.get() != 0;
                                                                        break;
                                                                    case 53:
                                                                        c16390h0A00.A8p = byteBuffer.get() != 0;
                                                                        break;
                                                                    case 54:
                                                                        c16390h0A00.A8w = byteBuffer.get() != 0;
                                                                        break;
                                                                    case 55:
                                                                        c16390h0A00.A8t = byteBuffer.get() != 0;
                                                                        break;
                                                                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                                                        c16390h0A00.A91 = byteBuffer.get() != 0;
                                                                        break;
                                                                    case 57:
                                                                        c16390h0A00.A95 = byteBuffer.get() != 0;
                                                                        break;
                                                                    case 58:
                                                                        c16390h0A00.AAU = byteBuffer.get() != 0;
                                                                        break;
                                                                    case 59:
                                                                        c16390h0A00.A99 = byteBuffer.get() != 0;
                                                                        break;
                                                                    case 60:
                                                                        c16390h0A00.A7M = byteBuffer.get() != 0;
                                                                        break;
                                                                    default:
                                                                        switch (s36) {
                                                                            case 72:
                                                                                c16390h0A00.A9l = byteBuffer.get() != 0;
                                                                                break;
                                                                            case 73:
                                                                                c16390h0A00.A9o = byteBuffer.get() != 0;
                                                                                break;
                                                                            case 74:
                                                                                c16390h0A00.AA8 = byteBuffer.get() != 0;
                                                                                break;
                                                                            case 75:
                                                                                c16390h0A00.AAk = byteBuffer.get() != 0;
                                                                                break;
                                                                            default:
                                                                                byteBuffer.get();
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                    } else {
                                        c16390h0A00.A8W = byteBuffer.get() != 0;
                                    }
                                }
                                c16390h0A00.A65 = byteBuffer.get() != 0;
                            } else {
                                c16390h0A00.A61 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -1477123172412093275L) {
                    while (true) {
                        short s37 = byteBuffer.getShort();
                        if (s37 != -1) {
                            if (s37 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABZ = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -5468848175129591919L) {
                    while (true) {
                        short s38 = byteBuffer.getShort();
                        if (s38 != -1) {
                            switch (s38) {
                                case 24:
                                    c16390h0A00.A4i = byteBuffer.get() != 0;
                                    break;
                                case 25:
                                    c16390h0A00.A7L = byteBuffer.get() != 0;
                                    break;
                                case 26:
                                default:
                                    byteBuffer.get();
                                    break;
                                case 27:
                                    c16390h0A00.AAh = byteBuffer.get() != 0;
                                    break;
                                case 28:
                                    c16390h0A00.AAi = byteBuffer.get() != 0;
                                    break;
                                case 29:
                                    c16390h0A00.AAg = byteBuffer.get() != 0;
                                    break;
                            }
                        }
                    }
                } else if (j == -6933452518549216388L) {
                    while (true) {
                        short s39 = byteBuffer.getShort();
                        if (s39 != -1) {
                            if (s39 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A7f = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 4306135787878922396L) {
                    while (true) {
                        short s40 = byteBuffer.getShort();
                        if (s40 != -1) {
                            if (s40 == 1) {
                                c16390h0A00.A5h = byteBuffer.get() != 0;
                            } else if (s40 == 2) {
                                c16390h0A00.A5l = byteBuffer.get() != 0;
                            } else if (s40 == 3) {
                                c16390h0A00.A5p = byteBuffer.get() != 0;
                            } else if (s40 == 4) {
                                c16390h0A00.A5t = byteBuffer.get() != 0;
                            } else if (s40 == 5) {
                                c16390h0A00.A5x = byteBuffer.get() != 0;
                            } else if (s40 == 23) {
                                c16390h0A00.A6r = byteBuffer.get() != 0;
                            } else if (s40 == 24) {
                                c16390h0A00.A6v = byteBuffer.get() != 0;
                            } else if (s40 == 57) {
                                c16390h0A00.A9r = byteBuffer.get() != 0;
                            } else if (s40 == 58) {
                                c16390h0A00.AAB = byteBuffer.get() != 0;
                            } else if (s40 == 60) {
                                c16390h0A00.A7j = byteBuffer.get() != 0;
                            } else if (s40 == 61) {
                                c16390h0A00.A9v = byteBuffer.get() != 0;
                            } else if (s40 == 64) {
                                c16390h0A00.A72 = byteBuffer.get() != 0;
                            } else if (s40 == 65) {
                                c16390h0A00.A74 = byteBuffer.get() != 0;
                            } else if (s40 == 70) {
                                c16390h0A00.A8Y = byteBuffer.get() != 0;
                            } else if (s40 == 71) {
                                c16390h0A00.A4N = byteBuffer.get() != 0;
                            } else if (s40 == 98) {
                                c16390h0A00.A3M = byteBuffer.get() != 0;
                            } else if (s40 != 99) {
                                switch (s40) {
                                    case 7:
                                        c16390h0A00.A64 = byteBuffer.get() != 0;
                                        break;
                                    case 8:
                                        c16390h0A00.A67 = byteBuffer.get() != 0;
                                        break;
                                    case 9:
                                        c16390h0A00.A6E = byteBuffer.get() != 0;
                                        break;
                                    case 10:
                                        c16390h0A00.A6J = byteBuffer.get() != 0;
                                        break;
                                    case 11:
                                        c16390h0A00.A6O = byteBuffer.get() != 0;
                                        break;
                                    case 12:
                                        c16390h0A00.A3U = byteBuffer.get() != 0;
                                        break;
                                    case 13:
                                        c16390h0A00.A6U = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        switch (s40) {
                                            case 17:
                                                c16390h0A00.A3u = byteBuffer.get() != 0;
                                                break;
                                            case 18:
                                                c16390h0A00.A6Y = byteBuffer.get() != 0;
                                                break;
                                            case 19:
                                                c16390h0A00.A5F = byteBuffer.get() != 0;
                                                break;
                                            case 20:
                                                c16390h0A00.A6i = byteBuffer.get() != 0;
                                                break;
                                            case 21:
                                                c16390h0A00.AA7 = byteBuffer.get() != 0;
                                                break;
                                            default:
                                                switch (s40) {
                                                    case 32:
                                                        c16390h0A00.A7B = byteBuffer.get() != 0;
                                                        break;
                                                    case 34:
                                                        c16390h0A00.A7C = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                                        c16390h0A00.A7E = byteBuffer.get() != 0;
                                                        break;
                                                    case 36:
                                                        c16390h0A00.A7J = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                        c16390h0A00.A8o = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                        c16390h0A00.A8s = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                        c16390h0A00.A8z = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                                        c16390h0A00.A90 = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                                        c16390h0A00.A94 = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                        c16390h0A00.A98 = byteBuffer.get() != 0;
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                                        c16390h0A00.AAX = byteBuffer.get() != 0;
                                                        break;
                                                    case 44:
                                                        c16390h0A00.A9C = byteBuffer.get() != 0;
                                                        break;
                                                    case 45:
                                                        c16390h0A00.A7P = byteBuffer.get() != 0;
                                                        break;
                                                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                                        c16390h0A00.A7T = byteBuffer.get() != 0;
                                                        break;
                                                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                                        c16390h0A00.A9T = byteBuffer.get() != 0;
                                                        break;
                                                    case 54:
                                                        c16390h0A00.A7X = byteBuffer.get() != 0;
                                                        break;
                                                    case 75:
                                                        c16390h0A00.A8K = byteBuffer.get() != 0;
                                                        break;
                                                    case 77:
                                                        c16390h0A00.A3I = byteBuffer.get() != 0;
                                                        break;
                                                    case 96:
                                                        c16390h0A00.A3B = byteBuffer.get() != 0;
                                                        break;
                                                    case 102:
                                                        c16390h0A00.AAZ = byteBuffer.get() != 0;
                                                        break;
                                                    case 103:
                                                        c16390h0A00.A4T = byteBuffer.get() != 0;
                                                        break;
                                                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                                        c16390h0A00.A7n = byteBuffer.get() != 0;
                                                        break;
                                                    case 109:
                                                        c16390h0A00.A9K = byteBuffer.get() != 0;
                                                        break;
                                                    case 112:
                                                        c16390h0A00.AAE = byteBuffer.get() != 0;
                                                        break;
                                                    case 121:
                                                        c16390h0A00.A3g = byteBuffer.get() != 0;
                                                        break;
                                                    case 123:
                                                        c16390h0A00.AAT = byteBuffer.get() != 0;
                                                        break;
                                                    case 124:
                                                        c16390h0A00.A9h = byteBuffer.get() != 0;
                                                        break;
                                                    case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                                                        c16390h0A00.ABb = byteBuffer.get() != 0;
                                                        break;
                                                    case 126:
                                                        c16390h0A00.AAm = byteBuffer.get() != 0;
                                                        break;
                                                    case 135:
                                                        c16390h0A00.A7p = byteBuffer.get() != 0;
                                                        break;
                                                    case 142:
                                                        c16390h0A00.A7s = byteBuffer.get() != 0;
                                                        break;
                                                    case 143:
                                                        c16390h0A00.A40 = byteBuffer.get() != 0;
                                                        break;
                                                    case 144:
                                                        c16390h0A00.A4O = byteBuffer.get() != 0;
                                                        break;
                                                    case 145:
                                                        c16390h0A00.A7u = byteBuffer.get() != 0;
                                                        break;
                                                    case 147:
                                                        c16390h0A00.AB7 = byteBuffer.get() != 0;
                                                        break;
                                                    case 148:
                                                        c16390h0A00.AB9 = byteBuffer.get() != 0;
                                                        break;
                                                    case 149:
                                                        c16390h0A00.A9F = byteBuffer.get() != 0;
                                                        break;
                                                    case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                                                        c16390h0A00.A9H = byteBuffer.get() != 0;
                                                        break;
                                                    case 154:
                                                        c16390h0A00.A3x = byteBuffer.get() != 0;
                                                        break;
                                                    case 155:
                                                        c16390h0A00.AAo = byteBuffer.get() != 0;
                                                        break;
                                                    case 156:
                                                        c16390h0A00.A6A = byteBuffer.get() != 0;
                                                        break;
                                                    default:
                                                        byteBuffer.get();
                                                        break;
                                                }
                                        }
                                }
                            } else {
                                c16390h0A00.A9j = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -6695329431846809172L) {
                    while (true) {
                        short s41 = byteBuffer.getShort();
                        if (s41 != -1) {
                            if (s41 == 6) {
                                c16390h0A00.A3Y = byteBuffer.get() != 0;
                            } else if (s41 == 7) {
                                c16390h0A00.ABc = byteBuffer.get() != 0;
                            } else if (s41 == 10) {
                                c16390h0A00.ABf = byteBuffer.get() != 0;
                            } else if (s41 != 18) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A3Z = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 3407549146826151466L) {
                    while (true) {
                        short s42 = byteBuffer.getShort();
                        if (s42 != -1) {
                            if (s42 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A7l = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -8526140210461159865L) {
                    while (true) {
                        short s43 = byteBuffer.getShort();
                        if (s43 != -1) {
                            switch (s43) {
                                case 8:
                                    c16390h0A00.A4w = byteBuffer.get() != 0;
                                    break;
                                case 10:
                                    c16390h0A00.A8h = byteBuffer.get() != 0;
                                    break;
                                case 25:
                                    c16390h0A00.A8I = byteBuffer.get() != 0;
                                    break;
                                case 32:
                                    c16390h0A00.A4x = byteBuffer.get() != 0;
                                    break;
                                case 36:
                                    c16390h0A00.A3o = byteBuffer.get() != 0;
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                    c16390h0A00.A7Y = byteBuffer.get() != 0;
                                    break;
                                case 47:
                                    c16390h0A00.A3a = byteBuffer.get() != 0;
                                    break;
                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                    c16390h0A00.A3b = byteBuffer.get() != 0;
                                    break;
                                case 59:
                                    c16390h0A00.A9Y = byteBuffer.get() != 0;
                                    break;
                                case 61:
                                    c16390h0A00.A9W = byteBuffer.get() != 0;
                                    break;
                                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                    c16390h0A00.A9X = byteBuffer.get() != 0;
                                    break;
                                default:
                                    byteBuffer.get();
                                    break;
                            }
                        }
                    }
                } else if (j == -1852141889462922943L) {
                    while (true) {
                        short s44 = byteBuffer.getShort();
                        if (s44 != -1) {
                            if (s44 != 53) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4W = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 4447257628074390407L) {
                    while (true) {
                        short s45 = byteBuffer.getShort();
                        if (s45 != -1) {
                            if (s45 != 4) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A3q = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 1087049553174152345L) {
                    while (true) {
                        short s46 = byteBuffer.getShort();
                        if (s46 != -1) {
                            if (s46 == 4) {
                                c16390h0A00.A37 = byteBuffer.get() != 0;
                            } else if (s46 == 6) {
                                c16390h0A00.A3c = byteBuffer.get() != 0;
                            } else if (s46 == 11) {
                                c16390h0A00.A9Q = byteBuffer.get() != 0;
                            } else if (s46 == 25) {
                                c16390h0A00.A9U = byteBuffer.get() != 0;
                            } else if (s46 == 28) {
                                c16390h0A00.A9P = byteBuffer.get() != 0;
                            } else if (s46 == 33) {
                                c16390h0A00.A3k = byteBuffer.get() != 0;
                            } else if (s46 == 43) {
                                c16390h0A00.A8f = byteBuffer.get() != 0;
                            } else if (s46 == 72) {
                                c16390h0A00.ABR = byteBuffer.get() != 0;
                            } else if (s46 == 78) {
                                c16390h0A00.A8J = byteBuffer.get() != 0;
                            } else if (s46 != 79) {
                                switch (s46) {
                                    case 53:
                                        c16390h0A00.A8a = byteBuffer.get() != 0;
                                        break;
                                    case 54:
                                        c16390h0A00.ABV = byteBuffer.get() != 0;
                                        break;
                                    case 55:
                                        c16390h0A00.A8c = byteBuffer.get() != 0;
                                        break;
                                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                        c16390h0A00.A8b = byteBuffer.get() != 0;
                                        break;
                                    case 57:
                                        c16390h0A00.A7x = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        switch (s46) {
                                            case 59:
                                                c16390h0A00.AAq = byteBuffer.get() != 0;
                                                break;
                                            case 60:
                                                c16390h0A00.AA1 = byteBuffer.get() != 0;
                                                break;
                                            case 61:
                                                c16390h0A00.AAu = byteBuffer.get() != 0;
                                                break;
                                            case 62:
                                                c16390h0A00.AAQ = byteBuffer.get() != 0;
                                                break;
                                            default:
                                                byteBuffer.get();
                                                break;
                                        }
                                }
                            } else {
                                c16390h0A00.AAw = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 5709382701583165076L) {
                    while (true) {
                        short s47 = byteBuffer.getShort();
                        if (s47 != -1) {
                            if (s47 == 0) {
                                c16390h0A00.A9R = byteBuffer.get() != 0;
                            } else if (s47 == 2) {
                                c16390h0A00.A4B = byteBuffer.get() != 0;
                            } else if (s47 == 6) {
                                c16390h0A00.A5W = byteBuffer.get() != 0;
                            } else if (s47 != 7) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABD = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7111078069183774173L) {
                    while (true) {
                        short s48 = byteBuffer.getShort();
                        if (s48 != -1) {
                            if (s48 != 17) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABh = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 1791048575969367842L) {
                    while (true) {
                        short s49 = byteBuffer.getShort();
                        if (s49 != -1) {
                            switch (s49) {
                                case 6:
                                    c16390h0A00.A3E = byteBuffer.get() != 0;
                                    break;
                                case 7:
                                    c16390h0A00.A3F = byteBuffer.get() != 0;
                                    break;
                                case 8:
                                    c16390h0A00.AAy = byteBuffer.get() != 0;
                                    break;
                                case 9:
                                    c16390h0A00.A5Y = byteBuffer.get() != 0;
                                    break;
                                default:
                                    byteBuffer.get();
                                    break;
                            }
                        }
                    }
                } else if (j == 7478036808954453456L) {
                    while (true) {
                        short s50 = byteBuffer.getShort();
                        if (s50 != -1) {
                            if (s50 != 10) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A34 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 4509415096358105696L) {
                    while (true) {
                        short s51 = byteBuffer.getShort();
                        if (s51 != -1) {
                            if (s51 == 1) {
                                c16390h0A00.A6d = byteBuffer.get() != 0;
                            } else if (s51 == 2) {
                                c16390h0A00.A6e = byteBuffer.get() != 0;
                            } else if (s51 != 3) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6f = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7371491894232696642L) {
                    while (true) {
                        short s52 = byteBuffer.getShort();
                        if (s52 != -1) {
                            if (s52 == 75) {
                                c16390h0A00.A9a = byteBuffer.get() != 0;
                            } else if (s52 == 350) {
                                c16390h0A00.A4E = byteBuffer.get() != 0;
                            } else if (s52 == 360) {
                                c16390h0A00.A4V = byteBuffer.get() != 0;
                            } else if (s52 != 380) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A9N = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 454594160447485954L) {
                    while (true) {
                        short s53 = byteBuffer.getShort();
                        if (s53 != -1) {
                            if (s53 != 4) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A5G = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 8436837968335811150L) {
                    while (true) {
                        short s54 = byteBuffer.getShort();
                        if (s54 != -1) {
                            if (s54 == 0) {
                                c16390h0A00.A4C = byteBuffer.get() != 0;
                            } else if (s54 == 1) {
                                c16390h0A00.A3i = byteBuffer.get() != 0;
                            } else if (s54 == 2) {
                                c16390h0A00.A9V = byteBuffer.get() != 0;
                            } else if (s54 == 3) {
                                c16390h0A00.ABF = byteBuffer.get() != 0;
                            } else if (s54 != 4) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A8Z = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -8406697211419845291L) {
                    while (true) {
                        short s55 = byteBuffer.getShort();
                        if (s55 != -1) {
                            if (s55 == 22) {
                                c16390h0A00.ABX = byteBuffer.get() != 0;
                            } else if (s55 == 23) {
                                c16390h0A00.A8B = byteBuffer.get() != 0;
                            } else if (s55 != 29) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4k = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -8208891444177755247L) {
                    while (true) {
                        short s56 = byteBuffer.getShort();
                        if (s56 != -1) {
                            if (s56 != 3) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A9t = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 1215856512040202465L) {
                    while (true) {
                        short s57 = byteBuffer.getShort();
                        if (s57 != -1) {
                            if (s57 == 2) {
                                c16390h0A00.AAc = byteBuffer.get() != 0;
                            } else if (s57 == 3) {
                                c16390h0A00.AAd = byteBuffer.get() != 0;
                            } else if (s57 == 4) {
                                c16390h0A00.AAe = byteBuffer.get() != 0;
                            } else if (s57 != 5) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A9n = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 362257796799702598L) {
                    while (true) {
                        short s58 = byteBuffer.getShort();
                        if (s58 != -1) {
                            if (s58 == 15) {
                                c16390h0A00.A3s = byteBuffer.get() != 0;
                            } else if (s58 == 22) {
                                c16390h0A00.A79 = byteBuffer.get() != 0;
                            } else if (s58 == 36) {
                                c16390h0A00.A7R = byteBuffer.get() != 0;
                            } else if (s58 == 40) {
                                c16390h0A00.A7V = byteBuffer.get() != 0;
                            } else if (s58 == 46) {
                                c16390h0A00.A7h = byteBuffer.get() != 0;
                            } else if (s58 == 17) {
                                c16390h0A00.A6q = byteBuffer.get() != 0;
                            } else if (s58 == 18) {
                                c16390h0A00.A6t = byteBuffer.get() != 0;
                            } else if (s58 == 43) {
                                c16390h0A00.A9p = byteBuffer.get() != 0;
                            } else if (s58 != 44) {
                                switch (s58) {
                                    case 1:
                                        c16390h0A00.A5f = byteBuffer.get() != 0;
                                        break;
                                    case 2:
                                        c16390h0A00.A5j = byteBuffer.get() != 0;
                                        break;
                                    case 3:
                                        c16390h0A00.A5n = byteBuffer.get() != 0;
                                        break;
                                    case 4:
                                        c16390h0A00.A5r = byteBuffer.get() != 0;
                                        break;
                                    case 5:
                                        c16390h0A00.A5v = byteBuffer.get() != 0;
                                        break;
                                    case 6:
                                        c16390h0A00.A62 = byteBuffer.get() != 0;
                                        break;
                                    case 7:
                                        c16390h0A00.A6C = byteBuffer.get() != 0;
                                        break;
                                    case 8:
                                        c16390h0A00.A6H = byteBuffer.get() != 0;
                                        break;
                                    case 9:
                                        c16390h0A00.A6M = byteBuffer.get() != 0;
                                        break;
                                    case 10:
                                        c16390h0A00.A3S = byteBuffer.get() != 0;
                                        break;
                                    case 11:
                                        c16390h0A00.A6S = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        switch (s58) {
                                            case 24:
                                                c16390h0A00.A7H = byteBuffer.get() != 0;
                                                break;
                                            case 25:
                                                c16390h0A00.A8m = byteBuffer.get() != 0;
                                                break;
                                            case 26:
                                                c16390h0A00.A8q = byteBuffer.get() != 0;
                                                break;
                                            case 27:
                                                c16390h0A00.A8x = byteBuffer.get() != 0;
                                                break;
                                            case 28:
                                                c16390h0A00.A8u = byteBuffer.get() != 0;
                                                break;
                                            case 29:
                                                c16390h0A00.A92 = byteBuffer.get() != 0;
                                                break;
                                            case 30:
                                                c16390h0A00.A96 = byteBuffer.get() != 0;
                                                break;
                                            case 31:
                                                c16390h0A00.AAV = byteBuffer.get() != 0;
                                                break;
                                            case 32:
                                                c16390h0A00.A9A = byteBuffer.get() != 0;
                                                break;
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                c16390h0A00.A7N = byteBuffer.get() != 0;
                                                break;
                                            default:
                                                byteBuffer.get();
                                                break;
                                        }
                                }
                            } else {
                                c16390h0A00.AA9 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 5010021789454716353L) {
                    while (true) {
                        short s59 = byteBuffer.getShort();
                        if (s59 != -1) {
                            if (s59 == 0) {
                                c16390h0A00.A5b = byteBuffer.get() != 0;
                            } else if (s59 == 1) {
                                c16390h0A00.A5a = byteBuffer.get() != 0;
                            } else if (s59 == 2) {
                                c16390h0A00.A86 = byteBuffer.get() != 0;
                            } else if (s59 == 3) {
                                c16390h0A00.A83 = byteBuffer.get() != 0;
                            } else if (s59 != 4) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A85 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -138942956339129109L) {
                    while (true) {
                        short s60 = byteBuffer.getShort();
                        if (s60 != -1) {
                            if (s60 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A88 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -2688148380454997863L) {
                    while (true) {
                        short s61 = byteBuffer.getShort();
                        if (s61 != -1) {
                            if (s61 == 7) {
                                c16390h0A00.A7k = byteBuffer.get() != 0;
                            } else if (s61 == 15) {
                                c16390h0A00.A4u = byteBuffer.get() != 0;
                            } else if (s61 != 22) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6c = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -6232548554280972551L) {
                    while (true) {
                        short s62 = byteBuffer.getShort();
                        if (s62 != -1) {
                            if (s62 == 0) {
                                c16390h0A00.A8i = byteBuffer.get() != 0;
                            } else if (s62 == 19) {
                                c16390h0A00.A3V = byteBuffer.get() != 0;
                            } else if (s62 == 21) {
                                c16390h0A00.A3W = byteBuffer.get() != 0;
                            } else if (s62 == 26) {
                                c16390h0A00.A35 = byteBuffer.get() != 0;
                            } else if (s62 == 30) {
                                c16390h0A00.ABE = byteBuffer.get() != 0;
                            } else if (s62 == 34) {
                                c16390h0A00.A36 = byteBuffer.get() != 0;
                            } else if (s62 != 37) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABY = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -3419306254743647499L) {
                    while (true) {
                        short s63 = byteBuffer.getShort();
                        if (s63 != -1) {
                            if (s63 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.AAj = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 6442496921193421486L) {
                    while (true) {
                        short s64 = byteBuffer.getShort();
                        if (s64 != -1) {
                            if (s64 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6W = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -8599235174849672351L) {
                    while (true) {
                        short s65 = byteBuffer.getShort();
                        if (s65 != -1) {
                            if (s65 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A42 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -597239132547705509L) {
                    while (true) {
                        short s66 = byteBuffer.getShort();
                        if (s66 != -1) {
                            if (s66 == 1) {
                                c16390h0A00.A5J = byteBuffer.get() != 0;
                            } else if (s66 == 2) {
                                c16390h0A00.A5I = byteBuffer.get() != 0;
                            } else if (s66 == 3) {
                                c16390h0A00.A5K = byteBuffer.get() != 0;
                            } else if (s66 == 4) {
                                c16390h0A00.A5L = byteBuffer.get() != 0;
                            } else if (s66 != 5) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A5H = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -2091725282598161141L) {
                    while (true) {
                        short s67 = byteBuffer.getShort();
                        if (s67 != -1) {
                            if (s67 == 5) {
                                c16390h0A00.ABU = byteBuffer.get() != 0;
                            } else if (s67 == 7) {
                                c16390h0A00.AAr = byteBuffer.get() != 0;
                            } else if (s67 == 9) {
                                c16390h0A00.AA0 = byteBuffer.get() != 0;
                            } else if (s67 == 11) {
                                c16390h0A00.AAJ = byteBuffer.get() != 0;
                            } else if (s67 != 15) {
                                switch (s67) {
                                    case 17:
                                        c16390h0A00.AAI = byteBuffer.get() != 0;
                                        break;
                                    case 18:
                                        c16390h0A00.AAH = byteBuffer.get() != 0;
                                        break;
                                    case 19:
                                        c16390h0A00.A9u = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        byteBuffer.get();
                                        break;
                                }
                            } else {
                                c16390h0A00.A9y = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -1195792052354081993L) {
                    while (true) {
                        short s68 = byteBuffer.getShort();
                        if (s68 != -1) {
                            if (s68 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A8L = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -3666007211457662433L) {
                    while (true) {
                        short s69 = byteBuffer.getShort();
                        if (s69 != -1) {
                            if (s69 == 12) {
                                c16390h0A00.A9x = byteBuffer.get() != 0;
                            } else if (s69 == 18) {
                                c16390h0A00.A4a = byteBuffer.get() != 0;
                            } else if (s69 != 22) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A3X = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 617187852622706769L) {
                    while (true) {
                        short s70 = byteBuffer.getShort();
                        if (s70 != -1) {
                            if (s70 == 3) {
                                c16390h0A00.A7b = byteBuffer.get() != 0;
                            } else if (s70 != 4) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABS = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 8107811979339767379L) {
                    while (true) {
                        short s71 = byteBuffer.getShort();
                        if (s71 != -1) {
                            if (s71 != 622) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4Q = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -4381163161397785068L) {
                    while (true) {
                        short s72 = byteBuffer.getShort();
                        if (s72 != -1) {
                            if (s72 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4r = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 2166252541612170206L) {
                    while (true) {
                        short s73 = byteBuffer.getShort();
                        if (s73 != -1) {
                            if (s73 == 0) {
                                c16390h0A00.A4o = byteBuffer.get() != 0;
                            } else if (s73 != 16) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABg = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 2912210205304751019L) {
                    while (true) {
                        short s74 = byteBuffer.getShort();
                        if (s74 != -1) {
                            if (s74 == 16) {
                                c16390h0A00.A3t = byteBuffer.get() != 0;
                            } else if (s74 == 18) {
                                c16390h0A00.A6u = byteBuffer.get() != 0;
                            } else if (s74 == 22) {
                                c16390h0A00.A7A = byteBuffer.get() != 0;
                            } else if (s74 == 36) {
                                c16390h0A00.A7S = byteBuffer.get() != 0;
                            } else if (s74 == 40) {
                                c16390h0A00.A7W = byteBuffer.get() != 0;
                            } else if (s74 == 57) {
                                c16390h0A00.A69 = byteBuffer.get() != 0;
                            } else if (s74 == 63) {
                                c16390h0A00.A6y = byteBuffer.get() != 0;
                            } else if (s74 != 65) {
                                switch (s74) {
                                    case 1:
                                        c16390h0A00.A5g = byteBuffer.get() != 0;
                                        break;
                                    case 2:
                                        c16390h0A00.A5k = byteBuffer.get() != 0;
                                        break;
                                    case 3:
                                        c16390h0A00.A5o = byteBuffer.get() != 0;
                                        break;
                                    case 4:
                                        c16390h0A00.A5s = byteBuffer.get() != 0;
                                        break;
                                    case 5:
                                        c16390h0A00.A5w = byteBuffer.get() != 0;
                                        break;
                                    case 6:
                                        c16390h0A00.A63 = byteBuffer.get() != 0;
                                        break;
                                    case 7:
                                        c16390h0A00.A66 = byteBuffer.get() != 0;
                                        break;
                                    case 8:
                                        c16390h0A00.A6D = byteBuffer.get() != 0;
                                        break;
                                    case 9:
                                        c16390h0A00.A6I = byteBuffer.get() != 0;
                                        break;
                                    case 10:
                                        c16390h0A00.A6N = byteBuffer.get() != 0;
                                        break;
                                    case 11:
                                        c16390h0A00.A3T = byteBuffer.get() != 0;
                                        break;
                                    case 12:
                                        c16390h0A00.A6T = byteBuffer.get() != 0;
                                        break;
                                    default:
                                        switch (s74) {
                                            case 24:
                                                c16390h0A00.A7I = byteBuffer.get() != 0;
                                                break;
                                            case 25:
                                                c16390h0A00.A8n = byteBuffer.get() != 0;
                                                break;
                                            case 26:
                                                c16390h0A00.A8r = byteBuffer.get() != 0;
                                                break;
                                            case 27:
                                                c16390h0A00.A8y = byteBuffer.get() != 0;
                                                break;
                                            case 28:
                                                c16390h0A00.A8v = byteBuffer.get() != 0;
                                                break;
                                            case 29:
                                                c16390h0A00.A93 = byteBuffer.get() != 0;
                                                break;
                                            case 30:
                                                c16390h0A00.A97 = byteBuffer.get() != 0;
                                                break;
                                            case 31:
                                                c16390h0A00.AAW = byteBuffer.get() != 0;
                                                break;
                                            case 32:
                                                c16390h0A00.A9B = byteBuffer.get() != 0;
                                                break;
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                c16390h0A00.A7O = byteBuffer.get() != 0;
                                                break;
                                            default:
                                                switch (s74) {
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                                        c16390h0A00.A9q = byteBuffer.get() != 0;
                                                        break;
                                                    case 44:
                                                        c16390h0A00.AAA = byteBuffer.get() != 0;
                                                        break;
                                                    case 45:
                                                        c16390h0A00.A7Z = byteBuffer.get() != 0;
                                                        break;
                                                    case 46:
                                                        c16390h0A00.A7i = byteBuffer.get() != 0;
                                                        break;
                                                    default:
                                                        byteBuffer.get();
                                                        break;
                                                }
                                        }
                                }
                            } else {
                                c16390h0A00.AA6 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 2806836656890544475L) {
                    while (true) {
                        short s75 = byteBuffer.getShort();
                        if (s75 != -1) {
                            if (s75 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A8O = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 3126033292632988757L) {
                    while (true) {
                        short s76 = byteBuffer.getShort();
                        if (s76 != -1) {
                            if (s76 == 157) {
                                c16390h0A00.A4F = byteBuffer.get() != 0;
                            } else if (s76 != 230) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABK = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -4383730066633986949L) {
                    while (true) {
                        short s77 = byteBuffer.getShort();
                        if (s77 != -1) {
                            if (s77 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4v = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -7634054336182311410L) {
                    while (true) {
                        short s78 = byteBuffer.getShort();
                        if (s78 != -1) {
                            if (s78 == 0) {
                                c16390h0A00.A70 = byteBuffer.get() != 0;
                            } else if (s78 == 1) {
                                c16390h0A00.A5y = byteBuffer.get() != 0;
                            } else if (s78 != 2) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A5c = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -2763298664258039798L) {
                    while (true) {
                        short s79 = byteBuffer.getShort();
                        if (s79 != -1) {
                            if (s79 != 16) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A9L = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -7269858254675699471L) {
                    while (true) {
                        short s80 = byteBuffer.getShort();
                        if (s80 != -1) {
                            if (s80 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6x = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -1003524564100100971L) {
                    while (true) {
                        short s81 = byteBuffer.getShort();
                        if (s81 != -1) {
                            if (s81 != 0) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A4U = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 7438635554202058358L) {
                    while (true) {
                        short s82 = byteBuffer.getShort();
                        if (s82 != -1) {
                            if (s82 == 0) {
                                c16390h0A00.A7e = byteBuffer.get() != 0;
                            } else if (s82 != 1) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6l = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -5244197141553652749L) {
                    while (true) {
                        short s83 = byteBuffer.getShort();
                        if (s83 != -1) {
                            if (s83 == 0) {
                                c16390h0A00.A7K = byteBuffer.get() != 0;
                            } else if (s83 == 1) {
                                c16390h0A00.ABN = byteBuffer.get() != 0;
                            } else if (s83 == 4) {
                                c16390h0A00.A60 = byteBuffer.get() != 0;
                            } else if (s83 != 5) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A6k = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 4300598943501160260L) {
                    while (true) {
                        short s84 = byteBuffer.getShort();
                        if (s84 != -1) {
                            if (s84 == 0) {
                                c16390h0A00.A6z = byteBuffer.get() != 0;
                            } else if (s84 != 2) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.AAG = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == -2932774146102555269L) {
                    while (true) {
                        short s85 = byteBuffer.getShort();
                        if (s85 != -1) {
                            if (s85 == 1) {
                                c16390h0A00.A3n = byteBuffer.get() != 0;
                            } else if (s85 == 10) {
                                c16390h0A00.A3m = byteBuffer.get() != 0;
                            } else if (s85 != 16) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABT = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 168466351560652875L) {
                    while (true) {
                        short s86 = byteBuffer.getShort();
                        if (s86 != -1) {
                            if (s86 == 5) {
                                c16390h0A00.A8j = byteBuffer.get() != 0;
                            } else if (s86 == 7) {
                                c16390h0A00.AB5 = byteBuffer.get() != 0;
                            } else if (s86 != 8) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.A39 = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else if (j == 9212957301116228287L) {
                    while (true) {
                        short s87 = byteBuffer.getShort();
                        if (s87 != -1) {
                            if (s87 != 117) {
                                byteBuffer.get();
                            } else {
                                c16390h0A00.ABH = byteBuffer.get() != 0;
                            }
                        }
                    }
                } else {
                    while (byteBuffer.getShort() != -1) {
                        byteBuffer.get();
                    }
                }
            }
        } else {
            throw AnonymousClass001.A0H(String.format("Version incorrect: %d not between 1 and 3", AnonymousClass001.A1Z(i)));
        }
    }
}
