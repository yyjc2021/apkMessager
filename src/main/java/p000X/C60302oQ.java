package p000X;

import com.facebook.http.internal.tigonengine.FlowObserverRequestInfo;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.iface.TigonRequest;
import com.facebook.tigon.iface.TigonSamplingPolicy;
import com.facebook.tigon.tigonobserver.TigonObserverData;
import com.facebook.tigon.tigonobserver.interfaces.TigonBodyObservation;
import com.facebook.tigon.tigonobserver.interfaces.TigonRequestAdded;
import com.facebook.tigon.tigonobserver.interfaces.TigonRequestErrored;
import com.facebook.tigon.tigonobserver.interfaces.TigonRequestResponse;
import com.facebook.tigon.tigonobserver.interfaces.TigonRequestStarted;
import com.facebook.tigon.tigonobserver.interfaces.TigonRequestSucceeded;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpVersion;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;

/* renamed from: X.2oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60302oQ implements InterfaceC76483fP, InterfaceC76253eq {
    public C60252oL A00;
    public TigonSamplingPolicy A01;
    public final Map A02 = Collections.synchronizedMap(new HashMap());

    public C60302oQ(C60252oL c60252oL, TigonSamplingPolicy tigonSamplingPolicy) {
        this.A00 = c60252oL;
        this.A01 = tigonSamplingPolicy;
    }

    private C94404bN A00(long j, boolean z) {
        Map map = this.A02;
        Long lValueOf = Long.valueOf(j);
        C94404bN c94404bN = (C94404bN) (z ? map.remove(lValueOf) : map.get(lValueOf));
        if (c94404bN == null) {
            C18960nH.A0O("TigonNativeObserverAdapter", "Request was not found for id %d", lValueOf);
        }
        return c94404bN;
    }

    @Override // p000X.InterfaceC76483fP
    public void BoN(TigonRequestAdded tigonRequestAdded) {
        String str;
        Object[] objArr;
        String str2;
        HttpUriRequest httpHead;
        TigonRequest tigonRequestSubmittedRequest = tigonRequestAdded.submittedRequest();
        if (tigonRequestSubmittedRequest != null) {
            if ("GET".equalsIgnoreCase(tigonRequestSubmittedRequest.method())) {
                httpHead = new HttpGet(tigonRequestSubmittedRequest.url());
                HttpClientParams.setRedirecting(httpHead.getParams(), true);
            } else if ("POST".equalsIgnoreCase(tigonRequestSubmittedRequest.method())) {
                httpHead = new HttpPost(tigonRequestSubmittedRequest.url());
            } else if ("HEAD".equalsIgnoreCase(tigonRequestSubmittedRequest.method())) {
                httpHead = new HttpHead(tigonRequestSubmittedRequest.url());
            } else {
                str = "TigonNativeObserverAdapter";
                objArr = new Object[]{tigonRequestSubmittedRequest.method()};
                str2 = "Unsupported HTTP method %s";
                C18960nH.A0O(str, str2, objArr);
            }
            if (httpHead.getURI().getHost() != null) {
                Map mapHeaders = tigonRequestSubmittedRequest.headers();
                ArrayList arrayListA00 = AbstractC29301Ir.A00(mapHeaders.size());
                for (Map.Entry entry : mapHeaders.entrySet()) {
                    arrayListA00.add(entry.getKey());
                    arrayListA00.add(entry.getValue());
                }
                int size = arrayListA00.size();
                if ((size & 1) != 0) {
                    throw AnonymousClass001.A0L("Received odd number of strings; keys and vals unmatched");
                }
                ArrayList arrayListA002 = AbstractC29301Ir.A00(size / 2);
                for (int i = 0; i < size; i += 2) {
                    arrayListA002.add(new BasicHeader((String) arrayListA00.get(i), (String) arrayListA00.get(i + 1)));
                }
                httpHead.setHeaders((Header[]) arrayListA002.toArray(new Header[arrayListA002.size()]));
                AbstractC61332qI.A00(httpHead, tigonRequestAdded.creationTime());
                this.A02.put(Long.valueOf(tigonRequestAdded.requestId()), new C94404bN(new FlowObserverRequestInfo(this.A00, httpHead, this.A01, null, null)));
                return;
            }
            str = "TigonNativeObserverAdapter";
            objArr = new Object[]{tigonRequestSubmittedRequest.url()};
            str2 = "Error parsing host from URI: %s";
            C18960nH.A0O(str, str2, objArr);
        }
        C18960nH.A0F("TigonNativeObserverAdapter", "Failed to create RequestInfo. Events from this request will be ignored");
    }

    @Override // p000X.InterfaceC76253eq
    public void C1U(TigonBodyObservation tigonBodyObservation) {
        ByteBuffer byteBufferBody;
        C94404bN c94404bNA00 = A00(tigonBodyObservation.mRequestId, false);
        if (c94404bNA00 == null || (byteBufferBody = tigonBodyObservation.body()) == null) {
            return;
        }
        C38S c38s = new C38S();
        c38s.A00 = byteBufferBody;
        c94404bNA00.A00.interceptResponseStream(c38s);
        AbstractC27591Ad.A01(c38s);
    }

    @Override // p000X.InterfaceC76483fP
    public void C2J(TigonRequestSucceeded tigonRequestSucceeded) throws NumberFormatException {
        C94404bN c94404bNA00 = A00(tigonRequestSucceeded.requestId(), true);
        C85983zP c85983zPSummary = tigonRequestSucceeded.summary();
        if (c94404bNA00 == null || c85983zPSummary == null) {
            return;
        }
        c94404bNA00.A00.onEOM(c85983zPSummary);
    }

    @Override // p000X.InterfaceC76483fP
    public void C3J(TigonRequestErrored tigonRequestErrored) throws NumberFormatException {
        C94404bN c94404bNA00 = A00(tigonRequestErrored.requestId(), true);
        TigonError tigonErrorError = tigonRequestErrored.error();
        if (c94404bNA00 == null || tigonErrorError == null) {
            return;
        }
        int iRequestId = (int) tigonRequestErrored.requestId();
        TigonRequest tigonRequestSubmittedRequest = tigonRequestErrored.submittedRequest();
        if (!c94404bNA00.A01) {
            c94404bNA00.A00.onAdded(tigonRequestSubmittedRequest, iRequestId);
            c94404bNA00.A01 = true;
        }
        c94404bNA00.A00.onError(tigonRequestErrored.summary(), new TigonErrorException(tigonErrorError));
    }

    @Override // p000X.InterfaceC76483fP
    public void CQ3(TigonRequestResponse tigonRequestResponse) {
        C94404bN c94404bNA00 = A00(tigonRequestResponse.requestId(), false);
        C85823z9 c85823z9Response = tigonRequestResponse.response();
        if (c94404bNA00 == null || c85823z9Response == null) {
            return;
        }
        FlowObserverRequestInfo flowObserverRequestInfo = c94404bNA00.A00;
        int i = c85823z9Response.A00;
        String string = (String) AbstractC85843zB.A00.get(i);
        if (string == null) {
            string = Integer.toString(i);
        }
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(HttpVersion.HTTP_1_1, i, string);
        for (Map.Entry entry : c85823z9Response.A01.entrySet()) {
            basicHttpResponse.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        flowObserverRequestInfo.onResponse(basicHttpResponse);
    }

    @Override // p000X.InterfaceC76483fP
    public void CWD(TigonRequestStarted tigonRequestStarted) {
        C94404bN c94404bNA00 = A00(tigonRequestStarted.requestId(), false);
        TigonRequest tigonRequest = ((TigonObserverData) tigonRequestStarted).mSentRequest;
        if (c94404bNA00 == null || tigonRequest == null) {
            return;
        }
        int iRequestId = (int) tigonRequestStarted.requestId();
        TigonRequest tigonRequestSubmittedRequest = tigonRequestStarted.submittedRequest();
        if (!c94404bNA00.A01) {
            c94404bNA00.A00.onAdded(tigonRequestSubmittedRequest, iRequestId);
            c94404bNA00.A01 = true;
        }
        c94404bNA00.A00.onStarted(tigonRequest);
    }

    @Override // p000X.InterfaceC76253eq
    public void CcX(TigonBodyObservation tigonBodyObservation) {
        C94404bN c94404bNA00;
        HttpUriRequest request;
        ByteBuffer byteBufferBody;
        if (!tigonBodyObservation.mHasBody || (c94404bNA00 = A00(tigonBodyObservation.mRequestId, false)) == null || (request = c94404bNA00.A00.getRequest()) == null || !(request instanceof HttpEntityEnclosingRequestBase) || (byteBufferBody = tigonBodyObservation.body()) == null) {
            return;
        }
        byte[] bArr = new byte[byteBufferBody.remaining()];
        byteBufferBody.get(bArr, 0, byteBufferBody.remaining());
        ByteArrayEntity byteArrayEntity = new ByteArrayEntity(bArr);
        Header firstHeader = request.getFirstHeader(AbstractC76793hO.A00(2));
        if (firstHeader != null) {
            byteArrayEntity.setContentEncoding(firstHeader);
            request.removeHeader(firstHeader);
        }
        ((HttpEntityEnclosingRequestBase) request).setEntity(byteArrayEntity);
    }

    @Override // p000X.InterfaceC76483fP
    public void Ces(TigonRequestErrored tigonRequestErrored) throws NumberFormatException {
        C94404bN c94404bNA00 = A00(tigonRequestErrored.requestId(), false);
        C85983zP c85983zPSummary = tigonRequestErrored.summary();
        TigonError tigonErrorError = tigonRequestErrored.error();
        if (c94404bNA00 == null || c85983zPSummary == null || tigonErrorError == null) {
            return;
        }
        int iRequestId = (int) tigonRequestErrored.requestId();
        TigonRequest tigonRequestSubmittedRequest = tigonRequestErrored.submittedRequest();
        if (!c94404bNA00.A01) {
            c94404bNA00.A00.onAdded(tigonRequestSubmittedRequest, iRequestId);
            c94404bNA00.A01 = true;
        }
        c94404bNA00.A00.onWillRetry(tigonErrorError, c85983zPSummary, tigonRequestErrored.attempts() - 1);
    }
}
