package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Aaa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21799Aaa extends C0RQ implements Function1 {
    public static final C21799Aaa A00 = new C21799Aaa();

    public C21799Aaa() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        return Integer.valueOf(str.hashCode());
    }
}
