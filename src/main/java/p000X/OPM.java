package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OPM extends C0RQ implements Function1 {
    public static final OPM A00 = new OPM();

    public OPM() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C101824pG c101824pG = (C101824pG) obj;
        C24750yX.A0G(c101824pG, 0);
        return c101824pG.A06 != 0 ? "Periodic" : "OneTime";
    }
}
