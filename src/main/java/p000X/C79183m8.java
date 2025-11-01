package p000X;

import com.facebook.http.protocol.ApiErrorResult;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.3m8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C79183m8 extends IOException implements OWK, InterfaceC75633dN {
    public String batchOperationName;
    public Map responseHeaders;
    public ApiErrorResult result;
    public int statusCode;

    public C79183m8(ApiErrorResult apiErrorResult) {
        StringBuilder sb = new StringBuilder();
        sb.append("[code] ");
        sb.append(apiErrorResult.A00());
        sb.append(" [message]: ");
        sb.append(apiErrorResult.A03());
        sb.append(" [extra]: ");
        sb.append(apiErrorResult.A02());
        super(sb.toString());
        this.statusCode = 0;
        this.responseHeaders = Collections.emptyMap();
        this.result = apiErrorResult;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object object = objectInputStream.readObject();
        AnonymousClass066.A00(object);
        this.result = (ApiErrorResult) object;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.result);
    }

    @Override // p000X.InterfaceC75633dN
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public ApiErrorResult AnZ() {
        return this.result;
    }

    @Override // p000X.OWK
    public Map BAo() {
        return this.responseHeaders;
    }

    @Override // p000X.OWK
    public int getStatusCode() {
        return this.statusCode;
    }
}
