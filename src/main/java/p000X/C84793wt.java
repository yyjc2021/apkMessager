package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.3wt */
/* loaded from: classes3.dex */
public final class C84793wt extends AbstractC91064Mx implements C4FP {
    public ViewerContext A00;
    public CallerContext A01;
    public InterfaceC84833wy A02;
    public C30261Mx A03;

    public static C84793wt A00(C84783ws c84783ws) {
        if (c84783ws instanceof C84803wu) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Trying to create a ", "GraphQLRequest", " from a ", "TypedGraphQLMutationString", ". Use createMutationRequest() instead."));
        }
        c84783ws.A05(Integer.valueOf((AbstractC84813wv.A00() * 40) / 160), "profile_image_small_size");
        c84783ws.A05(Integer.valueOf((AbstractC84813wv.A00() * 94) / 160), "profile_image_big_size");
        c84783ws.A05(AbstractC84813wv.A01(), "scale");
        C84793wt c84793wt = new C84793wt(c84783ws);
        c84793wt.A02 = InterfaceC84833wy.A00;
        c84783ws.A0G = true;
        C30261Mx c30261Mx = new C30261Mx();
        c30261Mx.A01 = null;
        c30261Mx.A00 = new AtomicReference(null);
        c84793wt.A03 = c30261Mx;
        return c84793wt;
    }

    @Override // p000X.AbstractC91064Mx
    public /* bridge */ /* synthetic */ void A04(int i) {
        super.A04(i);
    }

    @Override // p000X.AbstractC91064Mx
    public /* bridge */ /* synthetic */ void A05(C92254Sz c92254Sz) {
        super.A05(c92254Sz);
    }

    @Override // p000X.AbstractC91064Mx
    public /* bridge */ /* synthetic */ void A06(C92234Sw c92234Sw) {
        super.A06(c92234Sw);
    }

    @Override // p000X.AbstractC91064Mx
    public /* bridge */ /* synthetic */ void A08(boolean z) {
        super.A08(false);
    }

    @Deprecated
    public String A09(C120005lD c120005lD) {
        ArrayList arrayList = new ArrayList();
        C84783ws c84783ws = this.A0N;
        for (String str : C58482jf.A01(c84783ws.A07).getTransientParametersForQueryNameHash(c84783ws.A0C)) {
            arrayList.add(str);
        }
        return c120005lD.A00(c84783ws.A00, c84783ws, arrayList);
    }

    public void A0A(int i) {
        super.A04(i);
    }

    public void A0B(long j) {
        super.A03 = j * 1000;
    }

    public void A0C(long j) {
        this.A04 = j * 1000;
    }

    public void A0D(C92254Sz c92254Sz) {
        super.A05(c92254Sz);
    }

    public void A0E(C92234Sw c92234Sw) {
        super.A06(c92234Sw);
    }

    public void A0F(boolean z) {
        super.A08(z);
    }

    @Override // p000X.C4FP
    public ViewerContext BO7() {
        return this.A00;
    }

    @Override // p000X.AbstractC91064Mx, p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setAcsToken(C92254Sz c92254Sz) {
        super.A05(c92254Sz);
        return this;
    }

    @Override // p000X.AbstractC91064Mx, p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setEnsureCacheWrite(boolean z) {
        super.A08(false);
        return this;
    }

    @Override // p000X.AbstractC91064Mx, p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setNetworkTimeoutSeconds(int i) {
        super.A04(i);
        return this;
    }

    @Override // p000X.AbstractC91064Mx, p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setOhaiConfig(C92234Sw c92234Sw) {
        super.A06(c92234Sw);
        return this;
    }
}
