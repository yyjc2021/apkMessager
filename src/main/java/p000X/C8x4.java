package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8x4, reason: invalid class name */
/* loaded from: classes5.dex */
public final /* synthetic */ class C8x4 extends C0L1 implements Function1 {
    public static final C8x4 A00 = new C8x4();

    public C8x4() {
        super(1, C8R2.class, "doesAnyConnectedPeerHaveVideoOn", "doesAnyConnectedPeerHaveVideoOn(Lcom/facebook/rsys/call/gen/CallModel;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        return Boolean.valueOf(C8R2.A0C(callModel));
    }
}
