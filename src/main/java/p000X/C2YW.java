package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2YW */
/* loaded from: classes2.dex */
public final class C2YW implements InterfaceC90214Iw {
    public boolean A01;
    public final C06A A02 = new C06A(0);
    public C0K4 A00 = new C0DF(C17700kr.A00);

    public final void A00(Class cls, Function0 function0) {
        C24750yX.A0G(cls, 0);
        C06A c06a = this.A02;
        if (!c06a.containsKey(cls)) {
            c06a.put(cls, AnonymousClass016.A00(C0RG.A01, new C61762r5(function0, 16)));
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(cls);
            throw AnonymousClass001.A0Q(" was already registered previously", sbA0k);
        }
    }

    public final void A01(Function0 function0) {
        if (this.A01) {
            throw AnonymousClass001.A0P("withDefault was already called previously");
        }
        this.A01 = true;
        this.A00 = AnonymousClass016.A00(C0RG.A01, new C61762r5(function0, 17));
    }

    @Override // p000X.InterfaceC90214Iw
    public /* bridge */ /* synthetic */ Object ACT() {
        return new C2Yf(this);
    }
}
