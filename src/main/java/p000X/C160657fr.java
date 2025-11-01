package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160657fr extends C0RQ implements Function1 {
    public static final C160657fr A00 = new C160657fr();

    public C160657fr() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        return Boolean.valueOf(C24750yX.areEqual(entry.getValue(), "__x"));
    }
}
