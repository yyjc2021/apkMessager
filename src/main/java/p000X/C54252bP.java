package p000X;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2bP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54252bP extends C0RQ implements Function0 {
    public static final C54252bP A00 = new C54252bP();

    public C54252bP() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Integer num = C0RG.A1O;
        Pattern patternCompile = Pattern.compile("(^``` ?)((.|(\\r\\n)|\\r|\\n)*?\\S(.|(\\r\\n)|\\r|\\n)*?)(^```)\\s*?", 8);
        C24750yX.A0C(patternCompile);
        return new C54312bV(C54312bV.A07, C54392bd.A00, num, patternCompile, false, true, true);
    }
}
