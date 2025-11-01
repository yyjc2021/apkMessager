package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.KnL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43911KnL extends C0RQ implements Function1 {
    public static final C43911KnL A00 = new C43911KnL();

    public C43911KnL() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        JWN jwn = (JWN) obj;
        StringBuilder sbA13 = ECI.A13(jwn);
        AbstractC36440HSv.A1D(sbA13, jwn.A00);
        sbA13.append(jwn.A01);
        return sbA13.toString();
    }
}
