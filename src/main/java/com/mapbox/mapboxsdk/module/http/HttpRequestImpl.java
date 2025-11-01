package com.mapbox.mapboxsdk.module.http;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.http.interfaces.RequestPriority;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.http.HttpRequest;
import com.mapbox.mapboxsdk.http.HttpResponder;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC85703yw;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18M;
import p000X.C271818c;
import p000X.C2q2;
import p000X.C60192oE;
import p000X.C61402qR;
import p000X.C85723yy;

/* loaded from: classes9.dex */
public class HttpRequestImpl implements HttpRequest, ResponseHandler {
    public static final String TAG = "HttpRequestImpl";
    public static HttpRequest.UrlRewriter URL_REWRITER;
    public String USER_AGENT_STRING;
    public C0M4 mFbHttpRequestProcessor = C271818c.A00(16900);
    public C85723yy mHttpFutureWrapper;
    public HttpResponder mHttpResponder;

    private String convertForFBTile(Uri uri) {
        return AbstractC10760Rg.A0k(AbstractC85703yw.A00(Integer.valueOf(uri.getQueryParameter("x")).intValue(), Integer.valueOf(uri.getQueryParameter("y")).intValue(), Integer.valueOf(uri.getQueryParameter("z")).intValue()), "&", uri.getQuery());
    }

    private String getApplicationIdentifier() throws PackageManager.NameNotFoundException {
        try {
            Context applicationContext = Mapbox.getApplicationContext();
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0);
            return String.format("%s/%s (%s)", applicationContext.getPackageName(), packageInfo.versionName, Integer.valueOf(packageInfo.versionCode));
        } catch (Exception unused) {
            return "";
        }
    }

    private String getHeader(HttpResponse httpResponse, String str) {
        Header firstHeader = httpResponse.getFirstHeader(str);
        if (firstHeader == null) {
            return null;
        }
        return firstHeader.getValue();
    }

    private String getUserAgent() {
        String str = this.USER_AGENT_STRING;
        if (str != null) {
            return str;
        }
        String ascii = toAscii(String.format("%s %s (%s) Android/%s (%s)", getApplicationIdentifier(), BuildConfig.MAPBOX_VERSION_STRING, BuildConfig.GIT_REVISION_SHORT, Integer.valueOf(Build.VERSION.SDK_INT), Build.CPU_ABI));
        this.USER_AGENT_STRING = ascii;
        return ascii;
    }

    private void onFailure(Exception exc) {
        int i;
        if ((exc instanceof NoRouteToHostException) || (exc instanceof UnknownHostException) || (exc instanceof SocketException) || (exc instanceof ProtocolException) || (exc instanceof SSLException)) {
            i = 0;
        } else {
            i = 2;
            if (exc instanceof InterruptedIOException) {
                i = 1;
            }
        }
        this.mHttpResponder.handleFailure(i, exc.getMessage() != null ? exc.getMessage() : "Error processing the request");
    }

    public static void setUrlRewriter(HttpRequest.UrlRewriter urlRewriter) {
        URL_REWRITER = urlRewriter;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String toAscii(String str) {
        int i;
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt <= 31 || iCodePointAt >= 127) {
                StringBuilder sbA0l = AnonymousClass001.A0l(length);
                sbA0l.append(str.substring(0, iCharCount));
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (iCodePointAt2 > 31) {
                        i = iCodePointAt2;
                        if (iCodePointAt2 >= 127) {
                            i = 63;
                        }
                    }
                    sbA0l.append(i);
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return sbA0l.toString();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    @Override // com.mapbox.mapboxsdk.http.HttpRequest
    public void cancelRequest() {
        C85723yy c85723yy = this.mHttpFutureWrapper;
        if (c85723yy != null) {
            c85723yy.A00.A02(c85723yy.A01);
        }
    }

    @Override // com.mapbox.mapboxsdk.http.HttpRequest
    public void executeRequest(HttpResponder httpResponder, long j, String str, String str2, String str3, boolean z) {
        this.mHttpResponder = httpResponder;
        try {
            Uri uri = Uri.parse(str);
            String lowerCase = uri.getHost().toLowerCase(MapboxConstants.MAPBOX_LOCALE);
            if (lowerCase.equals("mapbox.com") || lowerCase.endsWith(".mapbox.com") || lowerCase.equals("mapbox.cn") || lowerCase.endsWith(".mapbox.cn")) {
                str = AbstractC10760Rg.A0Z(uri.getQuery() == null ? AbstractC10760Rg.A0Z(str, "?") : AbstractC10760Rg.A0Z(str, "&"), "events=true");
                if (z) {
                    str = AbstractC10760Rg.A0Z(str, "&offline=true");
                }
            } else if (uri.getEncodedPath().contains("map_tile.php")) {
                str = convertForFBTile(uri);
            }
            HttpRequest.UrlRewriter urlRewriter = URL_REWRITER;
            if (urlRewriter != null) {
                str = urlRewriter.rewrite(str);
            }
            HttpGet httpGet = new HttpGet(str);
            httpGet.addHeader("User-Agent", getUserAgent());
            if (str2.length() > 0) {
                httpGet.addHeader(C18M.A00(288), str2);
            } else if (str3.length() > 0) {
                httpGet.addHeader("If-Modified-Since", str3);
            }
            C2q2 c2q2A00 = C61402qR.A00("mapbox-gl-native", this, httpGet);
            c2q2A00.A07 = RequestPriority.INTERACTIVE;
            this.mHttpFutureWrapper = ((C60192oE) this.mFbHttpRequestProcessor.get()).A00(c2q2A00.A00());
        } catch (Exception e) {
            onFailure(e);
        }
    }

    @Override // org.apache.http.client.ResponseHandler
    public HttpResponse handleResponse(HttpResponse httpResponse) throws IOException {
        httpResponse.getStatusLine();
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        if (statusCode < 200 || statusCode > 300) {
            TextUtils.isEmpty(httpResponse.getStatusLine().getReasonPhrase());
        }
        try {
            this.mHttpResponder.onResponse(statusCode, getHeader(httpResponse, "ETag"), getHeader(httpResponse, "Last-Modified"), getHeader(httpResponse, C18M.A00(130)), getHeader(httpResponse, "Expires"), getHeader(httpResponse, AbstractC50862Ofx.A00(60)), getHeader(httpResponse, "x-rate-limit-reset"), EntityUtils.toByteArray(httpResponse.getEntity()));
            return httpResponse;
        } catch (IOException e) {
            onFailure(e);
            return httpResponse;
        }
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws IOException {
        handleResponse(httpResponse);
        return httpResponse;
    }
}
