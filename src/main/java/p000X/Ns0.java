package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.sdk.mca.MailboxSDKJNI;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class Ns0 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C877146l A02;
    public final /* synthetic */ String A03;

    @NeverInline
    public Ns0(C1070751e c1070751e, C877146l c877146l, String str, int i) {
        this.A02 = c877146l;
        this.A00 = i;
        this.A03 = str;
        this.A01 = c1070751e;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        MailboxSDKJNI.dispatchVOO(24, obj, this.A03);
        this.A01.setResult(null);
    }
}
