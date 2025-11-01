package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C175638Hs extends C0L1 implements Function1 {
    public static final C175638Hs A00 = new C175638Hs();

    public C175638Hs() {
        super(1, C8R2.class, "getAllParticipants", "getAllParticipants(Lcom/facebook/rsys/call/gen/CallModel;)Ljava/util/List;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CallModel callModel = (CallModel) obj;
        C24750yX.A0G(callModel, 0);
        return C8R2.A05(callModel);
    }
}
