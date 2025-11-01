package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4YT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4YT extends C0RQ implements Function1 {
    public static final C4YT A00 = new C4YT();

    public C4YT() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("|    ");
        sbA0k.append(AnonymousClass001.A0j(entry));
        sbA0k.append(" = ");
        return AnonymousClass001.A0b(entry.getValue(), sbA0k);
    }
}
