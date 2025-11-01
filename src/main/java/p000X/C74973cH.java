package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3cH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74973cH extends C0RQ implements Function1 {
    public static final C74973cH A00 = new C74973cH();

    public C74973cH() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0F(entry);
        return C18N.A17(entry.getKey(), ((AbstractC38141kx) entry.getValue()).A0L());
    }
}
