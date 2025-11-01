package p000X;

import java.time.format.DateTimeFormatterBuilder;
import kotlin.jvm.functions.Function0;

/* renamed from: X.RfB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55312RfB extends C0RQ implements Function0 {
    public static final C55312RfB A00 = new C55312RfB();

    public C55312RfB() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffsetId().toFormatter();
    }
}
