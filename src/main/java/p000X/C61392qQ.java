package p000X;

import com.facebook.http.internal.tigonengine.FlowObserverRequestInfo;
import com.facebook.http.internal.tigonengine.TigonHttpClientAdapterImpl;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.TigonRequestToken;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.iface.TigonErrorCode;
import com.facebook.tigon.iface.TigonRequest;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.2qQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61392qQ {
    public byte A00 = 0;
    public byte A01 = 10;
    public int A02 = 0;
    public C61192q1 A03;
    public TigonRequestToken A04;
    public C85983zP A05;
    public Object A06;
    public Throwable A07;
    public final int A08;
    public final SettableFuture A09;
    public final String A0A;
    public final FlowObserverRequestInfo A0B;
    public final TigonXplatService A0C;
    public final ResponseHandler A0D;

    public C61392qQ(FlowObserverRequestInfo flowObserverRequestInfo, TigonXplatService tigonXplatService, SettableFuture settableFuture, String str, ResponseHandler responseHandler, int i) {
        this.A0A = str;
        this.A08 = i;
        this.A0D = responseHandler;
        this.A0B = flowObserverRequestInfo;
        this.A09 = settableFuture;
        this.A0C = tigonXplatService;
        this.A03 = new C61192q1(tigonXplatService);
    }

    public static void A00(TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl, C61392qQ c61392qQ, Object obj, int i) throws NumberFormatException {
        SettableFuture settableFuture = c61392qQ.A09;
        settableFuture.set(obj);
        if (i == c61392qQ.A02) {
            c61392qQ.A0B.onEOM(c61392qQ.A05);
        }
        boolean zIsDone = settableFuture.isDone();
        if (zIsDone) {
            tigonHttpClientAdapterImpl.cleanup(c61392qQ.A08);
        } else {
            Preconditions.checkState(zIsDone);
            throw C0RU.createAndThrow();
        }
    }

    public static void A01(TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl, C61392qQ c61392qQ, Throwable th, int i) throws NumberFormatException {
        boolean z = false;
        if ((th instanceof TigonErrorException) && ((TigonErrorException) th).tigonError.category == TigonErrorCode.CANCEL) {
            z = true;
        }
        SettableFuture settableFuture = c61392qQ.A09;
        if (z) {
            settableFuture.cancel(false);
        } else {
            settableFuture.setException(th);
        }
        if (i == c61392qQ.A02) {
            c61392qQ.A0B.onError(c61392qQ.A05, th instanceof IOException ? (IOException) th : new IOException(th));
        }
        boolean zIsDone = settableFuture.isDone();
        if (zIsDone) {
            tigonHttpClientAdapterImpl.cleanup(c61392qQ.A08);
        } else {
            Preconditions.checkState(zIsDone);
            throw C0RU.createAndThrow();
        }
    }

    public Object A02(HttpResponse httpResponse) {
        boolean z;
        synchronized (this) {
            z = this.A00 == 1;
        }
        if (z) {
            return this.A0D.handleResponse(httpResponse);
        }
        Preconditions.checkState(z);
        throw C0RU.createAndThrow();
    }

    public synchronized HttpResponse A03(C85823z9 c85823z9) {
        HttpResponse httpResponseA01;
        httpResponseA01 = AbstractC85833zA.A01(c85823z9);
        FlowObserverRequestInfo flowObserverRequestInfo = this.A0B;
        flowObserverRequestInfo.onResponse(httpResponseA01);
        C61192q1 c61192q1 = this.A03;
        flowObserverRequestInfo.interceptResponseStream(c61192q1);
        httpResponseA01.setEntity(AbstractC85833zA.A00(c85823z9, c61192q1));
        return httpResponseA01;
    }

    @NeverInline
    public synchronized void A04(TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl, Exception exc, int i) {
        if (i == this.A02) {
            this.A00 = (byte) 3;
            byte b = this.A01;
            if (b == 11 || b == 12) {
                A01(tigonHttpClientAdapterImpl, this, exc, i);
            } else {
                this.A06 = null;
                this.A07 = exc;
            }
        }
    }

    public synchronized void A05(TigonError tigonError, C85983zP c85983zP) {
        this.A0B.onWillRetry(tigonError, c85983zP, this.A02);
        this.A00 = (byte) 0;
        this.A01 = (byte) 10;
        this.A06 = null;
        this.A07 = null;
        this.A02++;
        this.A03.A01();
        this.A03 = new C61192q1(this.A0C);
    }

    public synchronized void A06(TigonRequest tigonRequest) {
        this.A0B.onStarted(tigonRequest);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TigonRequestState{mHandlerState=");
        sbA0k.append((int) this.A00);
        sbA0k.append(", mRequestState=");
        sbA0k.append((int) this.A01);
        sbA0k.append(", mTicket=");
        sbA0k.append(this.A02);
        sbA0k.append(", mName='");
        String str = this.A0A;
        sbA0k.append(str);
        sbA0k.append('\'');
        sbA0k.append(", mSequence=");
        sbA0k.append(this.A08);
        sbA0k.append(", mResponseHandler=");
        sbA0k.append(this.A0D);
        sbA0k.append(", mFuture=");
        sbA0k.append(this.A09);
        sbA0k.append(", mResult=");
        sbA0k.append(this.A06);
        sbA0k.append(", mException=");
        sbA0k.append(this.A07);
        sbA0k.append(", mTerminalSummary=");
        sbA0k.append(this.A05);
        sbA0k.append(", mBodyBuffer=");
        sbA0k.append(this.A03);
        sbA0k.append(", requestToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", name='");
        sbA0k.append(str);
        return AnonymousClass001.A0f(sbA0k);
    }
}
