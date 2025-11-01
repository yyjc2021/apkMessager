package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.KlY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43800KlY extends C0RQ implements Function1 {
    public static final C43800KlY A00 = new C43800KlY();

    public C43800KlY() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C24750yX.A0G(obj, 0);
        JKB jkb = JK1.A03;
        if (jkb == null) {
            C24750yX.A0O("photoViewModel");
            throw C0RU.createAndThrow();
        }
        jkb.A00.postValue(obj);
        return C0Es.A00;
    }
}
