package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.92H, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C92H extends C0RQ implements Function0 {
    public final /* synthetic */ C176178Kg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C92H(C176178Kg c176178Kg) {
        super(0);
        this.this$0 = c176178Kg;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C273418w.A0G(C273318u.A01(this.this$0.A01, 147973));
        C176178Kg c176178Kg = this.this$0;
        FbUserSession fbUserSession = c176178Kg.A02;
        Context context = c176178Kg.A01;
        C189968xA c189968xAA0j = AbstractC165607oQ.A0j(c176178Kg.A0a);
        C189658wZ c189658wZ = (C189658wZ) this.this$0.A0b.getValue();
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, c189968xAA0j, c189658wZ);
        return new C189978xB(context, fbUserSession, c189968xAA0j, c189658wZ);
    }
}
