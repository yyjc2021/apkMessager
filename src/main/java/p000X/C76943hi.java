package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.3hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C76943hi implements Function1 {
    public final C76933hh A00;

    public /* synthetic */ C76943hi(C76933hh c76933hh) {
        this.A00 = c76933hh;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C76943hi) && C24750yX.areEqual(this.A00, ((C76943hi) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        C76933hh c76933hh = this.A00;
        AbstractC42311tU.A00();
        return ((Function1) c76933hh.A00).invoke(obj);
    }

    public String toString() {
        C76933hh c76933hh = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MemoizedCallback1(callbackHolder=");
        return AnonymousClass001.A0a(c76933hh, sbA0k);
    }
}
