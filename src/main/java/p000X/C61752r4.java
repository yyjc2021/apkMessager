package p000X;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2r4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61752r4 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f106$t;
    public final int A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61752r4(int i, int i2) {
        super(0);
        this.f106$t = i2;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f106$t != 0) {
            Integer num = C0RG.A15;
            Pattern patternCompile = Pattern.compile("");
            C24750yX.A0C(patternCompile);
            return new C54312bV(C54312bV.A07, new C3VW(this.A00, 0), num, patternCompile, true, true, true);
        }
        Integer num2 = C0RG.A1G;
        Pattern patternCompile2 = Pattern.compile("(?<=[\\s*_~'\"(]|^)(`)(\\S(?:.*?\\S)??)(`)(?=[\\s\\w*_~,.;:!?'\")]|$)");
        C24750yX.A0C(patternCompile2);
        return new C54312bV(C54312bV.A07, new C54402be(this.A00), num2, patternCompile2, false, true, true);
    }
}
