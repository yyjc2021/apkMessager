package p000X;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rE */
/* loaded from: classes2.dex */
public final class C61842rE extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f116$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61842rE(C54212bL c54212bL, int i, int i2, int i3, int i4) {
        super(0);
        this.f116$t = i4;
        this.A03 = c54212bL;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f116$t != 0) {
            Integer num = C0RG.A03;
            Pattern patternCompile = Pattern.compile("(^>>> ?)((.|(\\r\\n)|\\r|\\n)*?\\S(.|(\\r\\n)|\\r|\\n)*?)(^<<<)\\s*?", 8);
            C24750yX.A0C(patternCompile);
            return new C54312bV(C54312bV.A07, new HV3(((C54212bL) this.A03).A02, this.A02, this.A01, this.A00), num, patternCompile, true, true, true);
        }
        Integer num2 = C0RG.A02;
        Pattern patternCompile2 = Pattern.compile("((^> )(.*\\S.*)((\\r\\n)|\\r|\\n)?)(^> ?(.*)((\\r\\n)|\\r|\\n)?)*", 8);
        C24750yX.A0C(patternCompile2);
        return new C54312bV(new C64572wD(2), new HV3(((C54212bL) this.A03).A02, this.A02, this.A01, this.A00), num2, patternCompile2, true, false, true);
    }
}
