package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55274ReZ extends C0RQ implements Function0 {
    public static final C55274ReZ A00 = new C55274ReZ();

    public C55274ReZ() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        PhU[] phUArrValues = PhU.values();
        ArrayList arrayListA0u = AnonymousClass001.A0u(phUArrValues.length);
        for (PhU phU : phUArrValues) {
            AbstractC22356AkH.A1V(phU.name(), phU, arrayListA0u);
        }
        return C05A.A08(arrayListA0u);
    }
}
