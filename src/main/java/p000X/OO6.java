package p000X;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class OO6 extends C0RQ implements Function0 {
    public static final OO6 A00 = new OO6();

    public OO6() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        MH9[] mh9ArrValues = MH9.values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(mh9ArrValues.length));
        for (MH9 mh9 : mh9ArrValues) {
            linkedHashMapA0s.put(mh9.httpRepresentation, mh9);
        }
        return linkedHashMapA0s;
    }
}
