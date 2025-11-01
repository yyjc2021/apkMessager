package p000X;

/* renamed from: X.KbT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43242KbT implements C08R {
    public final C76933hh A00;

    public boolean equals(Object obj) {
        return (obj instanceof C43242KbT) && C24750yX.areEqual(this.A00, ((C43242KbT) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.C08R
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        C76933hh c76933hh = this.A00;
        AbstractC42311tU.A00();
        return ((C08R) c76933hh.A00).invoke(obj, obj2, obj3, obj4, obj5);
    }

    public String toString() {
        C76933hh c76933hh = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MemoizedCallback5(callbackHolder=");
        return AnonymousClass001.A0a(c76933hh, sbA0k);
    }
}
