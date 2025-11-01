package p000X;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2MU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2MU extends C0RQ implements Function0 {
    public static final C2MU A00 = new C2MU();

    public C2MU() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C2MT[] c2mtArrValues = C2MT.values();
        int iA00 = C03S.A00(c2mtArrValues.length);
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (C2MT c2mt : c2mtArrValues) {
            C18N.A1M(c2mt, linkedHashMap, c2mt.value);
        }
        return linkedHashMap;
    }
}
