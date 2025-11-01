package p000X;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1DB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1DB extends C0RQ implements Function0 {
    public static final C1DB A00 = new C1DB();

    public C1DB() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return Pattern.compile("\\p{XDigit}{8}-\\p{XDigit}{4}-\\p{XDigit}{4}-\\p{XDigit}{4}-\\p{XDigit}{12}");
    }
}
