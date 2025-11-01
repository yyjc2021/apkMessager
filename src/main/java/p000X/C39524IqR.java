package p000X;

import com.meta.metaai.imagine.model.MediaEditParams;

/* renamed from: X.IqR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39524IqR extends AbstractC40110J0z {
    public final MediaEditParams A00;
    public final boolean A01;

    public C39524IqR(MediaEditParams mediaEditParams, boolean z) {
        this.A00 = mediaEditParams;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39524IqR) {
                C39524IqR c39524IqR = (C39524IqR) obj;
                if (!C24750yX.areEqual(this.A00, c39524IqR.A00) || this.A01 != c39524IqR.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A00(this.A00) * 31, this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Edit(mediaEditParams=");
        sbA0k.append(this.A00);
        sbA0k.append(", primaryActionIsSave=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }

    public C39524IqR() {
        this(null, false);
    }
}
