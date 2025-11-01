package p000X;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Me */
/* loaded from: classes2.dex */
public final class C50852Me extends C0RQ implements Function0 {
    public static final C50852Me A00 = new C50852Me();

    public C50852Me() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumC50842Md[] enumC50842MdArrValues = EnumC50842Md.values();
        int iA00 = C03S.A00(enumC50842MdArrValues.length);
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (EnumC50842Md enumC50842Md : enumC50842MdArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC50842Md.value), enumC50842Md);
        }
        return linkedHashMap;
    }
}
