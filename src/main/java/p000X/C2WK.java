package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2WK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2WK extends C0RQ implements Function0 {
    public static final C2WK A00 = new C2WK();

    public C2WK() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumC81503qO[] enumC81503qOArrValues = EnumC81503qO.values();
        ArrayList arrayList = new ArrayList(enumC81503qOArrValues.length);
        for (EnumC81503qO enumC81503qO : enumC81503qOArrValues) {
            arrayList.add(enumC81503qO.callerName);
        }
        return AbstractC12100Xa.A0x(arrayList);
    }
}
