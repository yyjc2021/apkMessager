package p000X;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55270ReV extends C0RQ implements Function0 {
    public static final C55270ReV A00 = new C55270ReV();

    public C55270ReV() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (Pj0 pj0 : Pj0.values()) {
            linkedHashMapA10.put(Long.valueOf(pj0.mValue), pj0);
        }
        return linkedHashMapA10;
    }
}
