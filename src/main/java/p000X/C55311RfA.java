package p000X;

import java.time.format.DateTimeFormatterBuilder;
import kotlin.jvm.functions.Function0;

/* renamed from: X.RfA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55311RfA extends C0RQ implements Function0 {
    public static final C55311RfA A00 = new C55311RfA();

    public C55311RfA() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHmmss", "Z").toFormatter();
    }
}
