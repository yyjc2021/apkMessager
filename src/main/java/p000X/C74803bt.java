package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C74803bt extends C0L1 implements Function1 {
    public static final C74803bt A00 = new C74803bt();

    public C74803bt() {
        super(1, C3D4.class, "create", "create(Lcom/facebook/analytics/structuredlogger/base/Logger;)Lcom/facebook/analytics/structuredlogger/events/QpDeliveryReliability;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NeverInline
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new C56332fO(C18O.A0A((InterfaceC12540aG) obj, "qp_delivery_reliability"), 195);
    }
}
