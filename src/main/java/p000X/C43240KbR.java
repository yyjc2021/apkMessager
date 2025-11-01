package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.KbR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43240KbR implements Function3 {
    public final C76933hh A00;

    public boolean equals(Object obj) {
        return (obj instanceof C43240KbR) && C24750yX.areEqual(this.A00, ((C43240KbR) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // kotlin.jvm.functions.Function3
    public Object invoke(Object obj, Object obj2, Object obj3) {
        C76933hh c76933hh = this.A00;
        AbstractC42311tU.A00();
        return ((Function3) c76933hh.A00).invoke(obj, obj2, obj3);
    }

    public String toString() {
        C76933hh c76933hh = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MemoizedCallback3(callbackHolder=");
        return AnonymousClass001.A0a(c76933hh, sbA0k);
    }
}
