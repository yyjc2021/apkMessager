package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.E4z, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C30010E4z extends C0RQ implements Function3 {
    public static final C30010E4z A00 = new C30010E4z();

    public C30010E4z() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C23045Avy c23045Avy = (C23045Avy) obj2;
        BTS bts = (BTS) obj3;
        C18P.A1I(c23045Avy, bts);
        if (!C24750yX.areEqual(c23045Avy.A00, bts)) {
            c23045Avy.A00 = bts;
            c23045Avy.invalidate();
        }
        return new C2K7(new C22464Am4(c23045Avy, 24));
    }
}
