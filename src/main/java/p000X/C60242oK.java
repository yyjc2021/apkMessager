package p000X;

import android.util.SparseArray;
import com.facebook.http.internal.tigonengine.FlowObserverRequestInfo;
import com.facebook.tigon.TigonXplatService;
import com.google.common.util.concurrent.SettableFuture;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.2oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60242oK {
    public final SparseArray A00 = new SparseArray();

    public synchronized C61392qQ A00(int i) {
        return (C61392qQ) this.A00.get(i);
    }

    public synchronized C61392qQ A01(FlowObserverRequestInfo flowObserverRequestInfo, TigonXplatService tigonXplatService, SettableFuture settableFuture, String str, ResponseHandler responseHandler, int i) {
        C61392qQ c61392qQ;
        c61392qQ = new C61392qQ(flowObserverRequestInfo, tigonXplatService, settableFuture, str, responseHandler, i);
        this.A00.put(i, c61392qQ);
        return c61392qQ;
    }
}
