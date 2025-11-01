package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8x7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C189938x7 extends C0L1 implements Function1 {
    public static final C189938x7 A00 = new C189938x7();

    public C189938x7() {
        super(1, C8R2.class, "isAnyParticipantConnectedOrConnecting", "isAnyParticipantConnectedOrConnecting(Lcom/facebook/rsys/call/gen/CallModel;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        return Boolean.valueOf(C8R2.A0E(callModel));
    }
}
