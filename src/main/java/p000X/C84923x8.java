package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84923x8 extends C0RQ implements Function0 {
    public static final C84923x8 A00 = new C84923x8();

    public C84923x8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ArrayList arrayList;
        C0K4 c0k4 = AbstractC84913x7.A00;
        EnumC84963xC enumC84963xCA00 = ((C84933x9) C272118f.A01(114730)).A00();
        if (enumC84963xCA00 == null || enumC84963xCA00 == EnumC84963xC.A0R) {
            ArrayList arrayListA00 = AbstractC84953xB.A00();
            arrayList = new ArrayList(AnonymousClass177.A1Q(arrayListA00, 10));
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                arrayList.add(((EnumC84963xC) it.next()).name());
            }
        } else {
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(AbstractC84953xB.A00(), C24750yX.A07(enumC84963xCA00));
            arrayList = AnonymousClass001.A0u(AnonymousClass177.A1Q(arrayListA0e, 10));
            Iterator it2 = arrayListA0e.iterator();
            while (it2.hasNext()) {
                arrayList.add(((EnumC84963xC) it2.next()).name());
            }
        }
        return arrayList;
    }
}
