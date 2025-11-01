package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8AA */
/* loaded from: classes5.dex */
public final class C8AA extends C0RQ implements Function0 {
    public static final C8AA A00 = new C8AA();

    public C8AA() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        List list = C8A9.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(Pattern.compile(AnonymousClass001.A0h(it), 2));
        }
        return arrayListA1R;
    }
}
