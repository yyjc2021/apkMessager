package p000X;

import android.os.SystemClock;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Absent;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.message.BasicHeader;

/* renamed from: X.41B, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C41B {
    public static C61402qR A00(CallerContext callerContext, RequestPriority requestPriority, C863740i c863740i, EnumC61472qa enumC61472qa, Integer num, String str, ResponseHandler responseHandler, HttpUriRequest httpUriRequest, long j) {
        int i = 0;
        boolean z = true;
        Map map = null;
        C48S c48s = null;
        int iIncrementAndGet = C2q2.A0H.incrementAndGet();
        C61242q8 c61242q8 = new C61242q8();
        EnumC61312qG enumC61312qG = EnumC61312qG.A04;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(enumC61472qa, 0);
        InterfaceC75683dS interfaceC75683dS = c863740i.A02;
        if (interfaceC75683dS != null && (interfaceC75683dS instanceof C48S)) {
            c48s = (C48S) interfaceC75683dS;
        }
        C4M1 c4m1 = c863740i.A04;
        C4M1 c4m12 = c4m1 != null ? c4m1 : null;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (requestPriority != null) {
            c61242q8.A00 = requestPriority;
        }
        Absent absent = Absent.INSTANCE;
        C24750yX.A0C(absent);
        return new C61402qR(callerContext, c61242q8, c48s, enumC61472qa, enumC61312qG, c4m12, absent, num, str, map, map, responseHandler, httpUriRequest, iIncrementAndGet, i, i, -1, jUptimeMillis, j, z);
    }

    public static HttpEntity A01(final HttpEntity httpEntity) {
        Header contentType = httpEntity.getContentType();
        if (contentType != null) {
            return "application/x-www-form-urlencoded".equals(contentType.getValue()) ? new AbstractC100614mw(httpEntity) { // from class: X.43g
                @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
                public Header getContentEncoding() {
                    return new BasicHeader("Content-Encoding", "gzip");
                }

                @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
                public long getContentLength() {
                    return -1L;
                }

                @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
                public boolean isChunked() {
                    return true;
                }

                @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
                public void writeTo(OutputStream outputStream) throws IOException {
                    if (outputStream == null) {
                        throw AnonymousClass001.A0L("Output stream may not be null");
                    }
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    try {
                        this.wrappedEntity.writeTo(gZIPOutputStream);
                    } finally {
                        gZIPOutputStream.close();
                    }
                }
            } : httpEntity;
        }
        Preconditions.checkNotNull(contentType, "Unexpected entity with no Content-Type defined");
        throw C0RU.createAndThrow();
    }

    public static void A02(HttpUriRequest httpUriRequest) {
        if (httpUriRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntity entity = ((HttpEntityEnclosingRequest) httpUriRequest).getEntity();
            while (entity instanceof AbstractC100614mw) {
                entity = ((AbstractC100614mw) entity).A00();
            }
            if (entity instanceof InterfaceC93324Ys) {
                ((InterfaceC93324Ys) entity).release();
            }
        }
    }
}
