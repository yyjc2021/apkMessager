package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dmb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29066Dmb extends C0L1 implements Function1 {
    public static final C29066Dmb A00 = new C29066Dmb();

    public C29066Dmb() {
        super(1, C8R2.class, "isSelfInConnectedState", "isSelfInConnectedState(Lcom/facebook/rsys/call/gen/CallModel;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        return Boolean.valueOf(C8R2.A0G(callModel));
    }
}
