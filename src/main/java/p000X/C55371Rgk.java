package p000X;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Rgk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55371Rgk extends C0RQ implements Function2 {
    public static final C55371Rgk A00 = new C55371Rgk();

    public C55371Rgk() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C51764P1g c51764P1g = (C51764P1g) obj;
        C51764P1g c51764P1g2 = (C51764P1g) obj2;
        C24750yX.A0I(c51764P1g, c51764P1g2);
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        return Integer.valueOf(C24750yX.A01(c51764P1g.A02(timeUnit), c51764P1g2.A02(timeUnit)));
    }
}
