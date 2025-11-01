package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.ProtocolException;
import org.apache.http.client.methods.AbortableHttpRequest;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.EntityEnclosingRequestWrapper;
import org.apache.http.impl.client.RequestWrapper;

/* renamed from: X.2pq */
/* loaded from: classes2.dex */
public final class C61102pq {
    public final ImmutableList A00;

    public C61102pq() {
        Set setA02 = C272118f.A02(78);
        Set setA0A = AbstractC272018e.A0A(16452);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(setA02);
        arrayList.addAll(setA0A);
        Collections.sort(arrayList, new C2qY());
        this.A00 = ImmutableList.copyOf((Collection) arrayList);
    }

    public RequestWrapper A00(C61402qR c61402qR) {
        HttpUriRequest httpUriRequestA02 = c61402qR.A02();
        try {
            RequestWrapper c85533yd = httpUriRequestA02 instanceof HttpEntityEnclosingRequest ? httpUriRequestA02 instanceof AbortableHttpRequest ? new C85533yd((HttpEntityEnclosingRequest) httpUriRequestA02, (AbortableHttpRequest) httpUriRequestA02) : new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest) httpUriRequestA02) : httpUriRequestA02 instanceof AbortableHttpRequest ? new C868142d((AbortableHttpRequest) httpUriRequestA02, httpUriRequestA02) : new RequestWrapper(httpUriRequestA02);
            c85533yd.resetHeaders();
            C4GG it = this.A00.iterator();
            while (it.hasNext()) {
                ((C61382qP) it.next()).A00(c85533yd);
            }
            return c85533yd;
        } catch (ProtocolException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
