package p000X;

/* renamed from: X.Iox */
/* loaded from: classes8.dex */
public final class C39433Iox extends JGU {
    public final Object A00;

    public C39433Iox(Object obj) {
        this.A00 = obj;
    }

    public static C39433Iox A00(Object obj) {
        return new C39433Iox(obj);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39433Iox) && C24750yX.areEqual(this.A00, ((C39433Iox) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return AnonymousClass001.A0a(this.A00, AbstractC36440HSv.A0j());
    }
}
