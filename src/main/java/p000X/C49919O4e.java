package p000X;

import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import org.apache.http.client.HttpResponseException;

/* renamed from: X.O4e */
/* loaded from: classes9.dex */
public final class C49919O4e implements C4LW {
    public final /* synthetic */ MZe A00;
    public final /* synthetic */ C104044tm A01;
    public final /* synthetic */ ListenableFuture A02;

    public C49919O4e(MZe mZe, C104044tm c104044tm, ListenableFuture listenableFuture) {
        this.A01 = c104044tm;
        this.A02 = listenableFuture;
        this.A00 = mZe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0021  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) {
        boolean z;
        Map mapBAo;
        boolean z2;
        if (this.A02.isCancelled()) {
            this.A00.A00();
            return;
        }
        Exception exc = (Exception) th;
        if (exc instanceof HttpResponseException) {
            z = ((HttpResponseException) exc).getStatusCode() != 400;
        }
        if (exc instanceof OWK) {
            OWK owk = (OWK) exc;
            mapBAo = owk.BAo();
            int statusCode = owk.getStatusCode();
            z2 = statusCode != 400 ? 1 : 0;
            i = statusCode;
        } else {
            mapBAo = RegularImmutableMap.A03;
            z2 = z;
        }
        this.A00.A02(exc, mapBAo, i, z2);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C48021MsE c48021MsE = (C48021MsE) obj;
        if (this.A02.isCancelled()) {
            this.A00.A00();
            return;
        }
        MZe mZe = this.A00;
        if (c48021MsE != null) {
            mZe.A03(c48021MsE.A01, c48021MsE.A00, c48021MsE.A02);
        } else {
            mZe.A03(null, 0, RegularImmutableMap.A03);
        }
    }
}
