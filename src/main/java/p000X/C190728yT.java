package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C190728yT extends C0L1 implements Function1 {
    public static final C190728yT A00 = new C190728yT();

    public C190728yT() {
        super(1, C8R2.class, "isVideoCall", "isVideoCall(Lcom/facebook/rsys/call/gen/CallModel;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        return Boolean.valueOf(C8R2.A0K(callModel));
    }
}
