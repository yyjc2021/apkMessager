package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.4Nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91274Nw implements Function0 {
    public final C76933hh A00;

    public /* synthetic */ C91274Nw(C76933hh c76933hh) {
        this.A00 = c76933hh;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C91274Nw) && C24750yX.areEqual(this.A00, ((C91274Nw) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        C76933hh c76933hh = this.A00;
        AbstractC42311tU.A00();
        return ((Function0) c76933hh.A00).invoke();
    }

    public String toString() {
        C76933hh c76933hh = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MemoizedCallback0(callbackHolder=");
        return AnonymousClass001.A0a(c76933hh, sbA0k);
    }
}
