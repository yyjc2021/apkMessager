package p000X;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C113155Sl extends C0RQ implements Function0 {
    public static final C113155Sl A00 = new C113155Sl();

    public C113155Sl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumC113145Sj[] enumC113145SjArrValues = EnumC113145Sj.values();
        int iA00 = C03S.A00(enumC113145SjArrValues.length);
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (EnumC113145Sj enumC113145Sj : enumC113145SjArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC113145Sj.serverConstant), enumC113145Sj);
        }
        return linkedHashMap;
    }
}
