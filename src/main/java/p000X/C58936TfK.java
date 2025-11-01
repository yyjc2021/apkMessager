package p000X;

import android.graphics.Path;

/* renamed from: X.TfK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58936TfK implements U6Z {
    public Path A00;

    public boolean equals(Object obj) {
        return (obj instanceof C58936TfK) && C24750yX.areEqual(this.A00, ((C58936TfK) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        Path path = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CustomPath(path=");
        return AnonymousClass001.A0a(path, sbA0k);
    }
}
