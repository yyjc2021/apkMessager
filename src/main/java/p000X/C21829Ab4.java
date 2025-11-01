package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Ab4, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21829Ab4 extends C0RQ implements Function1 {
    public static final C21829Ab4 A00 = new C21829Ab4();

    public C21829Ab4() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        return str.equals("card_1_transition_key") ? "card_2_transition_key" : "card_1_transition_key";
    }
}
