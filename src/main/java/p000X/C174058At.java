package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8At, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174058At extends C0RQ implements Function1 {
    public static final C174058At A00 = new C174058At();

    public C174058At() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        StringBuilder sb = new StringBuilder();
        sb.append((String) entry.getKey());
        sb.append(':');
        sb.append(((Number) entry.getValue()).longValue());
        return sb.toString();
    }
}
