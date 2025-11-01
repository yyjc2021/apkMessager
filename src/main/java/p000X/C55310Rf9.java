package p000X;

import java.time.format.DateTimeFormatterBuilder;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rf9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55310Rf9 extends C0RQ implements Function0 {
    public static final C55310Rf9 A00 = new C55310Rf9();

    public C55310Rf9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHMM", "+0000").toFormatter();
    }
}
