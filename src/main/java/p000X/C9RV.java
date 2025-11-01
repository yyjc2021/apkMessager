package p000X;

/* renamed from: X.9RV */
/* loaded from: classes5.dex */
public final class C9RV extends AbstractC201259gm {
    public BTJ A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C9RV) && C24750yX.areEqual(this.A00, ((C9RV) obj).A00));
    }

    public int hashCode() {
        BTJ btj = this.A00;
        if (btj == null) {
            return 0;
        }
        return btj.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TransitionInProgress(callerInfo=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
