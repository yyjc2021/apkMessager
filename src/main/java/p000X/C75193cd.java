package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75193cd extends C0RQ implements Function1 {
    public static final C75193cd A00 = new C75193cd();

    public C75193cd() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        Object key = entry.getKey();
        C24750yX.A0C(key);
        Object value = entry.getValue();
        C24750yX.A0C(value);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Key: ");
        sbA0k.append((String) key);
        return AnonymousClass001.A0Z(value, ", Value: ", sbA0k);
    }
}
