package p000X;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U4O extends C0RQ implements Function2 {
    public static final U4O A00 = new U4O();

    public U4O() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Collection collection = (Collection) obj;
        Collection collection2 = (Collection) obj2;
        if (collection == null) {
            return collection2;
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(collection);
        arrayListA0v.addAll(collection2);
        return arrayListA0v;
    }
}
