package p000X;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2bN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54232bN extends C0RQ implements Function0 {
    public static final C54232bN A00 = new C54232bN();

    public C54232bN() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Integer num = C0RG.A0u;
        Pattern patternCompile = Pattern.compile("(?<=[\\s*_'\"(]|^)(```)(\\S(?:.*?\\S)??)(```)(?=[\\s*_,.;:!?'\")]|$)");
        C24750yX.A0C(patternCompile);
        return new C54312bV(C54312bV.A07, C54382bc.A00, num, patternCompile, true, true, true);
    }
}
