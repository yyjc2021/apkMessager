package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8Ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C175648Ht extends C0L1 implements Function1 {
    public static final C175648Ht A00 = new C175648Ht();

    public C175648Ht() {
        super(1, C8R2.class, "getEffectivelyConnectedParticipants", "getEffectivelyConnectedParticipants(Lcom/facebook/rsys/call/gen/CallModel;)Ljava/util/List;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        return C8R2.A08(callModel);
    }
}
