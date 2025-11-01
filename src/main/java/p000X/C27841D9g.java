package p000X;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* renamed from: X.D9g */
/* loaded from: classes6.dex */
public final class C27841D9g {
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0043, code lost:
    
        r1 = p000X.AbstractC18130li.A0H(r1, ":", r1);
        r2 = p000X.AbstractC93744aC.A0r(p000X.AbstractC18140lj.A0Y(p000X.AbstractC18130li.A0I(r1, com.facebook.traffic.knob.InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, r1), "\"", ""));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0061, code lost:
    
        r4.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C26203CYk c26203CYk, String str) {
        String strA0r;
        HttpURLConnection httpURLConnectionA12 = AbstractC22362AkN.A12(AbstractC10760Rg.A0k("https://www.googleapis.com/drive/v3/files?q=name%3D'", str, "'&spaces=appDataFolder"));
        httpURLConnectionA12.setRequestMethod("GET");
        httpURLConnectionA12.setUseCaches(false);
        httpURLConnectionA12.setDoInput(true);
        AbstractC26371CcN.A00(c26203CYk, httpURLConnectionA12, false);
        int responseCode = httpURLConnectionA12.getResponseCode();
        if (responseCode != 200) {
            InputStream errorStream = httpURLConnectionA12.getErrorStream();
            C24750yX.A0C(errorStream);
            C18960nH.A0F("GoogleDriveIntegration", AbstractC10760Rg.A0F(responseCode, "Bad request: ", " with error message: ", A01(errorStream)));
            throw new IOException(AbstractC10760Rg.A0V("Bad request: ", responseCode));
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(C0F9.A00(httpURLConnectionA12, 1939458693)));
        try {
            String line = bufferedReader.readLine();
            while (true) {
                if (line == null) {
                    bufferedReader.close();
                    strA0r = "";
                    break;
                }
                if (AbstractC18130li.A0V(line, "id", false)) {
                    break;
                }
                line = bufferedReader.readLine();
            }
            C18960nH.A0F("GoogleDriveIntegration", AbstractC10760Rg.A0Z("response data for getting file id :", strA0r));
            httpURLConnectionA12.disconnect();
            return strA0r;
        } finally {
        }
    }

    public static final String A01(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            StringBuffer stringBuffer = new StringBuffer();
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                stringBuffer.append(line);
            }
            String string = stringBuffer.toString();
            bufferedReader.close();
            return string;
        } finally {
        }
    }

    public static final String A02(HttpURLConnection httpURLConnection, int i) {
        boolean z;
        InputStream errorStream;
        if (i == 200) {
            z = true;
            errorStream = C0F9.A00(httpURLConnection, -1778398725);
        } else {
            z = false;
            errorStream = httpURLConnection.getErrorStream();
        }
        C24750yX.A0F(errorStream);
        String strA01 = A01(errorStream);
        if (z) {
            return strA01;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i);
        sbA0k.append(":(");
        throw new IOException(AbstractC22360AkL.A0t(strA01, sbA0k));
    }

    public void A03(C26203CYk c26203CYk, String str) {
        boolean zA0Q = C24750yX.A0Q(0, c26203CYk, str);
        String strA00 = A00(c26203CYk, str);
        if (strA00.length() > 0) {
            HttpURLConnection httpURLConnectionA12 = AbstractC22362AkN.A12(AbstractC10760Rg.A0Z("https://www.googleapis.com/drive/v3/files/", strA00));
            httpURLConnectionA12.setRequestMethod("DELETE");
            httpURLConnectionA12.setUseCaches(false);
            httpURLConnectionA12.setDoInput(zA0Q);
            AbstractC26371CcN.A00(c26203CYk, httpURLConnectionA12, false);
            C18960nH.A0F("GoogleDriveIntegration", AbstractC10760Rg.A0V("response code for deleting :", httpURLConnectionA12.getResponseCode()));
            httpURLConnectionA12.disconnect();
        }
    }
}
