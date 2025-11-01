package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ans, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C22573Ans extends AnonymousClass110 implements Function1 {
    public static final C22573Ans A00 = new C22573Ans();

    public C22573Ans() {
        super(1, C0MS.NO_RECEIVER, C8R2.class, "getConnectedParticipants", "getConnectedParticipants(Lcom/facebook/rsys/call/gen/CallModel;Z)Ljava/util/List;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        return C8R2.A0A(callModel, true);
    }
}
