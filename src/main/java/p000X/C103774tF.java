package p000X;

/* renamed from: X.4tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103774tF extends C43251vD {
    public final Throwable A00;

    public C103774tF(Throwable th) {
        this.A00 = th;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C103774tF) && C24750yX.areEqual(this.A00, ((C103774tF) obj).A00);
    }

    public int hashCode() {
        Throwable th = this.A00;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p000X.C43251vD
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Closed(");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
