package p000X;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.7qB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7qB extends C0RQ implements Function0 {
    public static final C7qB A00 = new C7qB();

    public C7qB() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        int iA00 = C8t6.A00(C0RG.A01);
        linkedHashMapA10.remove(anonymousClass277);
        linkedHashMapA10.put(anonymousClass277, new C2ZJ(iA00));
        AND and = new AND();
        and.A00 = EnumC149266xR.A0j;
        and.A01 = linkedHashMapA10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return and;
    }
}
