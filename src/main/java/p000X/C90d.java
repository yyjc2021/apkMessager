package p000X;

import com.facebook.rsys.callmanager.gen.Call;
import kotlin.jvm.functions.Function1;

/* renamed from: X.90d, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90d extends C0RQ implements Function1 {
    public static final C90d A00 = new C90d();

    public C90d() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Call call = (Call) obj;
        C24750yX.A0G(call, 0);
        return call.getApis().getCall();
    }
}
