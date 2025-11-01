package p000X;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U4h, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C60021U4h extends C0RQ implements Function2 {
    public static final C60021U4h A00 = new C60021U4h();

    public C60021U4h() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        BTR btr = (BTR) obj;
        BTR btr2 = (BTR) obj2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (btr != null) {
            arrayListA0t.addAll((Collection) btr.A00);
        }
        if (btr2 != null) {
            arrayListA0t.addAll((Collection) btr2.A00);
        }
        return new BTR(arrayListA0t, 2);
    }
}
