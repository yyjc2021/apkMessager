package p000X;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Mb */
/* loaded from: classes2.dex */
public final class C2Mb extends C0RQ implements Function0 {
    public static final C2Mb A00 = new C2Mb();

    public C2Mb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumC50832Ma[] enumC50832MaArrValues = EnumC50832Ma.values();
        int iA00 = C03S.A00(enumC50832MaArrValues.length);
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (EnumC50832Ma enumC50832Ma : enumC50832MaArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC50832Ma.value), enumC50832Ma);
        }
        return linkedHashMap;
    }
}
