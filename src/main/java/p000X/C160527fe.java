package p000X;

import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160527fe extends C0RQ implements Function1 {
    public static final C160527fe A00 = new C160527fe();

    public C160527fe() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        String strA0j = AnonymousClass001.A0j(entry);
        Object value = entry.getValue();
        StringBuilder sbA0n = AnonymousClass001.A0n(strA0j);
        sbA0n.append(" : ");
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            C24750yX.A0C(value);
        }
        return AnonymousClass001.A0b(value, sbA0n);
    }
}
