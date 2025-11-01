package p000X;

import java.util.UUID;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kft, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43464Kft extends C0RQ implements Function0 {
    public static final C43464Kft A00 = new C43464Kft();

    public C43464Kft() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        UUID uuidRandomUUID = UUID.randomUUID();
        C24750yX.A0C(uuidRandomUUID);
        C24750yX.A0G(interfaceC12540aGA0K, 1);
        C41877Jqx c41877Jqx = new C41877Jqx();
        c41877Jqx.A00 = interfaceC12540aGA0K;
        c41877Jqx.A01 = uuidRandomUUID;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41877Jqx;
    }
}
