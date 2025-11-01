package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.5jG */
/* loaded from: classes4.dex */
public final class C119155jG extends C0RQ implements Function2 {
    public static final C119155jG A00 = new C119155jG();

    public C119155jG() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return Integer.valueOf((((C119195jf) obj).A00.priority > ((C119195jf) obj2).A00.priority ? 1 : (((C119195jf) obj).A00.priority == ((C119195jf) obj2).A00.priority ? 0 : -1)));
    }
}
