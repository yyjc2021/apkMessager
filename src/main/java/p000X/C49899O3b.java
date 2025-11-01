package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.O3b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49899O3b implements OVU {
    public final /* synthetic */ ND9 A00;
    public final /* synthetic */ C48037MsX A01;

    @NeverInline
    public C49899O3b(ND9 nd9, C48037MsX c48037MsX) {
        this.A01 = c48037MsX;
        this.A00 = nd9;
    }

    @Override // p000X.OVU
    public final void onFailure(Exception exc) {
        ((L8B) C273418w.A0D(this.A00.A00)).A0B("SMS retriever startup failed");
    }
}
