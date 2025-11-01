package p000X;

import android.net.Uri;
import com.facebook.http.internal.tigonengine.FlowObserverRequestInfo;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.tigon.TigonCallbacks;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.TigonRequestToken;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.iface.HttpPriorityContext;
import com.facebook.tigon.iface.TigonRequest;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import org.apache.http.HttpResponse;
import p000X.AbstractC85833zA;
import p000X.AbstractC86003zR;
import p000X.AnonymousClass066;
import p000X.C0C4;
import p000X.C0RU;
import p000X.C139546g4;
import p000X.C141986kb;
import p000X.C141996kc;
import p000X.C61192q1;
import p000X.C85823z9;
import p000X.C85943zL;
import p000X.C85973zO;
import p000X.C85983zP;
import p000X.InterfaceC161377h1;

/* renamed from: X.6kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141986kb {
    public Uri A01;
    public C85943zL A02;
    public C85973zO A03;
    public FlowObserverRequestInfo A04;
    public final C61192q1 A05;
    public final TigonRequestToken A06;
    public final HttpPriorityContext A07;
    public final C141996kc A08 = new C141996kc();
    public int A00 = 0;

    public C141986kb(final InterfaceC161377h1 interfaceC161377h1, FlowObserverRequestInfo flowObserverRequestInfo, final LigerSamplePolicy ligerSamplePolicy, TigonXplatService tigonXplatService, TigonRequest tigonRequest, ByteBuffer byteBuffer, Executor executor, int i) {
        ByteBuffer[] byteBufferArr;
        int iRemaining = 0;
        this.A07 = tigonRequest.httpPriorityContext();
        this.A05 = new C61192q1(tigonXplatService);
        this.A04 = flowObserverRequestInfo;
        flowObserverRequestInfo.onAdded(tigonRequest, i);
        if (byteBuffer == null) {
            byteBufferArr = null;
        } else {
            byteBufferArr = new ByteBuffer[]{byteBuffer};
            iRemaining = byteBuffer.remaining();
        }
        this.A06 = tigonXplatService.sendRequest(tigonRequest, byteBufferArr, iRemaining, new TigonCallbacks(interfaceC161377h1, ligerSamplePolicy) { // from class: com.facebook.tigon.video.TigonAttempt$TigonAttemptCallback
            public final InterfaceC161377h1 mRequestStartListener;
            public boolean mResponseSet = false;

            {
                this.mRequestStartListener = interfaceC161377h1;
            }

            @Override // com.facebook.tigon.TigonCallbacks
            public void onBody(ByteBuffer byteBuffer2) {
                this.this$0.A05.A03(byteBuffer2);
            }

            @Override // com.facebook.tigon.TigonCallbacks
            public void onEOM(C85983zP c85983zP) throws NumberFormatException {
                this.this$0.A05.A01();
                this.this$0.A03 = (C85973zO) c85983zP.A00(AbstractC86003zR.A09);
                this.this$0.A02 = (C85943zL) c85983zP.A00(AbstractC86003zR.A03);
                this.this$0.A04.onEOM(c85983zP);
            }

            @Override // com.facebook.tigon.TigonCallbacks
            public void onError(TigonError tigonError, C85983zP c85983zP) throws NumberFormatException {
                TigonErrorException tigonErrorException = new TigonErrorException(tigonError);
                this.this$0.A05.A02(tigonErrorException);
                if (!this.mResponseSet) {
                    C141996kc c141996kc = this.this$0.A08;
                    synchronized (c141996kc) {
                        boolean z = !c141996kc.A02;
                        if (!z) {
                            AnonymousClass066.A05(z);
                            throw C0RU.createAndThrow();
                        }
                        c141996kc.A00 = tigonErrorException;
                        c141996kc.A02 = true;
                        c141996kc.notifyAll();
                    }
                }
                this.this$0.A04.onError(c85983zP, tigonErrorException);
            }

            @Override // com.facebook.tigon.TigonCallbacks
            public void onResponse(C85823z9 c85823z9) {
                this.mResponseSet = true;
                C141996kc c141996kc = this.this$0.A08;
                synchronized (c141996kc) {
                    boolean z = !c141996kc.A02;
                    if (!z) {
                        AnonymousClass066.A05(z);
                        throw C0RU.createAndThrow();
                    }
                    c141996kc.A01 = c85823z9;
                    c141996kc.A02 = true;
                    c141996kc.notifyAll();
                }
                HttpResponse httpResponseA01 = AbstractC85833zA.A01(c85823z9);
                C141986kb c141986kb = this.this$0;
                FlowObserverRequestInfo flowObserverRequestInfo2 = c141986kb.A04;
                C61192q1 c61192q1 = c141986kb.A05;
                flowObserverRequestInfo2.interceptResponseStream(c61192q1);
                httpResponseA01.setEntity(AbstractC85833zA.A00(c85823z9, c61192q1));
                this.this$0.A04.onResponse(httpResponseA01);
            }

            @Override // com.facebook.tigon.TigonCallbacks
            public void onStarted(TigonRequest tigonRequest2) {
                InterfaceC161377h1 interfaceC161377h12 = this.mRequestStartListener;
                if (interfaceC161377h12 != null) {
                    ((C139546g4) interfaceC161377h12).A00.CPp();
                }
                C141986kb c141986kb = this.this$0;
                Uri uriA04 = C0C4.A04(tigonRequest2.url());
                synchronized (c141986kb) {
                    c141986kb.A01 = uriA04;
                }
                this.this$0.A04.onStarted(tigonRequest2);
            }

            @Override // com.facebook.tigon.TigonCallbacks
            public void onWillRetry(TigonError tigonError, C85983zP c85983zP) throws NumberFormatException {
                Preconditions.checkState(!this.mResponseSet);
                C141986kb c141986kb = this.this$0;
                c141986kb.A04.onWillRetry(tigonError, c85983zP, c141986kb.A00);
                this.this$0.A00++;
            }
        }, executor);
        this.A01 = C0C4.A04(tigonRequest.url());
    }
}
