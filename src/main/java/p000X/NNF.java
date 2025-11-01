package p000X;

import android.credentials.PrepareGetCredentialResponse;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class NNF {
    public PrepareGetCredentialResponse A00;
    public C48240Mxh A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;

    @NeverInline
    public static final /* synthetic */ boolean A00(NNF nnf) {
        PrepareGetCredentialResponse prepareGetCredentialResponse = nnf.A00;
        C24750yX.A0F(prepareGetCredentialResponse);
        return prepareGetCredentialResponse.hasAuthenticationResults();
    }

    @NeverInline
    public static final /* synthetic */ boolean A01(NNF nnf) {
        PrepareGetCredentialResponse prepareGetCredentialResponse = nnf.A00;
        C24750yX.A0F(prepareGetCredentialResponse);
        return prepareGetCredentialResponse.hasRemoteResults();
    }

    public static final /* synthetic */ boolean A02(NNF nnf, String str) {
        PrepareGetCredentialResponse prepareGetCredentialResponse = nnf.A00;
        C24750yX.A0F(prepareGetCredentialResponse);
        return prepareGetCredentialResponse.hasCredentialResults(str);
    }

    public final void A03(PrepareGetCredentialResponse prepareGetCredentialResponse) {
        this.A00 = prepareGetCredentialResponse;
        this.A04 = new LDK(this, 0);
        this.A02 = new C44873L9n(this, 0);
        this.A03 = new C44873L9n(this, 1);
    }
}
