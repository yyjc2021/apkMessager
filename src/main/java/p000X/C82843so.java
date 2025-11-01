package p000X;

import kotlin.jvm.functions.Function0;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.3so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82843so extends C0RQ implements Function0 {
    public static final C82843so A00 = new C82843so();

    public C82843so() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new ResponseHandler() { // from class: X.4YG
            @Override // org.apache.http.client.ResponseHandler
            public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
                return httpResponse.getStatusLine().getStatusCode() == 204 ? EnumC82853sp.A03 : EnumC82853sp.A02;
            }
        };
    }
}
