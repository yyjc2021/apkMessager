package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.KbP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43238KbP implements Function2 {
    public C76933hh A00;

    public boolean equals(Object obj) {
        return (obj instanceof C43238KbP) && C24750yX.areEqual(this.A00, ((C43238KbP) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        C76933hh c76933hh = this.A00;
        AbstractC42311tU.A00();
        return ((Function2) c76933hh.A00).invoke(obj, obj2);
    }

    public String toString() {
        C76933hh c76933hh = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MemoizedCallback2(callbackHolder=");
        return AnonymousClass001.A0a(c76933hh, sbA0k);
    }
}
