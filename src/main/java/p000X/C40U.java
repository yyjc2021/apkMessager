package p000X;

import com.facebook.analytics2.logger.interfaces.DefaultFFDBProvider;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import java.util.Iterator;

/* renamed from: X.40U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C40U {
    public final Iterator A00;
    public final C4Z7 A01;
    public final InterfaceC89934Hl A02;
    public final C4JX A03;
    public final SamplingPolicyConfig A04;
    public final Integer A05;

    public C40U(C4Z7 c4z7, InterfaceC89934Hl interfaceC89934Hl, C4JX c4jx, SamplingPolicyConfig samplingPolicyConfig, Integer num, Iterator it) {
        this.A02 = interfaceC89934Hl;
        this.A05 = num;
        this.A00 = it;
        this.A01 = c4z7;
        this.A04 = samplingPolicyConfig;
        this.A03 = c4jx == null ? new DefaultFFDBProvider() : c4jx;
        if (it == null) {
            throw AnonymousClass001.A0L("mBatchPayloadIterator is null");
        }
    }

    public void A00() {
        Iterator it = this.A00;
        if (!it.hasNext()) {
            throw AnonymousClass001.A0P("No more batches to upload");
        }
        InterfaceC93714a9 interfaceC93714a9 = (InterfaceC93714a9) it.next();
        C863540g c863540g = new C863540g(interfaceC93714a9, this.A05, C0RG.A00);
        InterfaceC89934Hl interfaceC89934Hl = this.A02;
        SamplingPolicyConfig samplingPolicyConfig = this.A04;
        interfaceC89934Hl.DJl(new C863640h(interfaceC93714a9, this.A01, this.A03, samplingPolicyConfig), c863540g);
    }
}
