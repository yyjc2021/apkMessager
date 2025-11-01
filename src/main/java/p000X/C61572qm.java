package p000X;

import com.facebook.proxygen.TraceFieldType;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.RequestWrapper;

/* renamed from: X.2qm */
/* loaded from: classes2.dex */
public final class C61572qm {
    public final C0M4 A01 = new C271818c(65870);
    public final C0M4 A02 = new C271818c(67652);
    public final C0M4 A03 = new C271818c(68605);
    public final C0M4 A00 = new C271818c(16856);
    public final C0M4 A04 = new C271818c(16907);

    public RequestWrapper A00(C61402qR c61402qR) {
        HttpUriRequest httpUriRequestA02 = c61402qR.A02();
        AbstractC066106z.A00().toString();
        long j = c61402qR.A04;
        Integer num = c61402qR.A0D;
        AbstractC61332qI.A00(httpUriRequestA02, j);
        httpUriRequestA02.getParams().setBooleanParameter(TraceFieldType.ReplaySafe, num == C0RG.A01);
        this.A01.get();
        ((C61282qC) this.A02.get()).A00(httpUriRequestA02);
        C0M4 c0m4 = this.A00;
        httpUriRequestA02.addHeader("x-fb-net-hni", ((C59202lr) c0m4.get()).A03());
        httpUriRequestA02.addHeader("x-fb-sim-hni", ((C59202lr) c0m4.get()).A05());
        httpUriRequestA02.addHeader("x-fb-net-sid", ((C59202lr) c0m4.get()).A04());
        ((C61452qX) this.A03.get()).A00(httpUriRequestA02);
        return ((C61102pq) this.A04.get()).A00(c61402qR);
    }
}
