package p000X;

import com.facebook.msys.mci.DataTask;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.NetworkUtils;
import com.facebook.msys.mci.UrlRequest;
import com.facebook.msys.mci.UrlResponse;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.base.Preconditions;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.3yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85513yb implements ResponseHandler {
    public final C0M4 A00;
    public final DataTask A01;
    public final NetworkSession A02;
    public final UrlRequest A03;
    public final ByteArrayOutputStream A04;
    public final File A05;
    public final String A06;
    public final boolean A07;
    public final String A08;

    public C85513yb(DataTask dataTask, NetworkSession networkSession, UrlRequest urlRequest, ByteArrayOutputStream byteArrayOutputStream, File file, String str, boolean z) {
        this(null, dataTask, networkSession, urlRequest, byteArrayOutputStream, file, str, C33091bI.__redex_internal_original_name, z);
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws IOException {
        C0M4 c0m4;
        C0M4 c0m42;
        C02M.A05("HTTP.handleResponse", 261760912);
        HttpEntity entity = httpResponse.getEntity();
        if (entity != null) {
            StatusLine statusLine = httpResponse.getStatusLine();
            if (statusLine != null) {
                int statusCode = statusLine.getStatusCode();
                BufferedInputStream bufferedInputStream = new BufferedInputStream(entity.getContent());
                DataTask dataTask = this.A01;
                C5RQ c5rqA01 = C33091bI.A01(dataTask.mUrlRequest);
                ByteArrayOutputStream byteArrayOutputStream = this.A04;
                File fileCreateTempFile = null;
                OutputStream fileOutputStream = byteArrayOutputStream;
                if (byteArrayOutputStream == null) {
                    fileCreateTempFile = File.createTempFile("NetworkSessionDownload", null, this.A05);
                    fileOutputStream = new FileOutputStream(fileCreateTempFile);
                }
                UrlResponse urlResponse = UrlResponse.$redex_init_class;
                UrlRequest urlRequest = this.A03;
                Header[] allHeaders = httpResponse.getAllHeaders();
                if (allHeaders != null) {
                    UrlResponse urlResponse2 = new UrlResponse(urlRequest, statusCode, NetworkUtils.A01(allHeaders));
                    try {
                        try {
                            final long contentLength = entity.getContentLength();
                            byte[] bArr = new byte[10240];
                            final int i = 0;
                            while (true) {
                                final int i2 = bufferedInputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                                i += i2;
                                if (this.A07) {
                                    Execution.executeOnNetworkContext(new AbstractRunnableC50869Og6() { // from class: X.4QZ
                                        public static final String __redex_internal_original_name = "DataTaskResponseHandler$1";

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super("updateDataTaskDownloadProgressCallback");
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            C02M.A05("HTTP.handleResponse.callback", 1390273496);
                                            C85513yb c85513yb = this.A03;
                                            c85513yb.A02.updateDataTaskDownloadProgress(c85513yb.A08, i2, i, contentLength);
                                            C02M.A00(1510651828);
                                        }
                                    }, 0, 0L, false);
                                }
                            }
                        } catch (IOException e) {
                            String strValueOf = String.valueOf(statusCode);
                            String message = e.getMessage();
                            if (c5rqA01 != null && (c0m4 = this.A00) != null) {
                                PointEditor pointEditorMarkPointWithEditor = ((UserFlowLogger) c0m4.get()).markPointWithEditor(((UserFlowLogger) c0m4.get()).generateFlowId(c5rqA01.A01, c5rqA01.A00), "http_result");
                                pointEditorMarkPointWithEditor.addPointData(TraceFieldType.StatusCode, strValueOf);
                                pointEditorMarkPointWithEditor.addPointData("error", message);
                                pointEditorMarkPointWithEditor.markerEditingCompleted();
                            }
                            C33091bI.A08(httpResponse);
                        }
                        bufferedInputStream.close();
                        fileOutputStream.close();
                        String str = this.A06;
                        String strValueOf2 = String.valueOf(statusCode);
                        if (c5rqA01 != null && (c0m42 = this.A00) != null) {
                            PointEditor pointEditorMarkPointWithEditor2 = ((UserFlowLogger) c0m42.get()).markPointWithEditor(((UserFlowLogger) c0m42.get()).generateFlowId(c5rqA01.A01, c5rqA01.A00), "http_result");
                            pointEditorMarkPointWithEditor2.addPointData(TraceFieldType.StatusCode, strValueOf2);
                            pointEditorMarkPointWithEditor2.markerEditingCompleted();
                        }
                        if (byteArrayOutputStream != null) {
                            NetworkUtils.A02(dataTask, this.A02, urlResponse2, null, null, str, byteArrayOutputStream.toByteArray());
                        } else if (fileCreateTempFile != null) {
                            NetworkUtils.A02(dataTask, this.A02, urlResponse2, fileCreateTempFile, null, str, null);
                        }
                        C02M.A00(-1570481919);
                        return urlResponse2;
                    } catch (Throwable th) {
                        bufferedInputStream.close();
                        fileOutputStream.close();
                        throw th;
                    }
                }
                Preconditions.checkNotNull(allHeaders);
            } else {
                Preconditions.checkNotNull(statusLine);
            }
        } else {
            Preconditions.checkNotNull(entity);
        }
        throw C0RU.createAndThrow();
    }

    public C85513yb(C0M4 c0m4, DataTask dataTask, NetworkSession networkSession, UrlRequest urlRequest, ByteArrayOutputStream byteArrayOutputStream, File file, String str, String str2, boolean z) {
        if (file == null && byteArrayOutputStream == null) {
            throw AnonymousClass001.A0P("Both downloadResponseDirectory and outputStream cannot but null");
        }
        this.A01 = dataTask;
        this.A07 = z;
        this.A08 = str;
        this.A02 = networkSession;
        this.A03 = urlRequest;
        this.A06 = str2;
        this.A05 = file;
        this.A04 = byteArrayOutputStream;
        this.A00 = c0m4;
    }
}
