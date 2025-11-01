package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.IoU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39404IoU extends AbstractC40096J0k {
    public int A00;
    public Drawable A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39404IoU) {
                C39404IoU c39404IoU = (C39404IoU) obj;
                if (!C24750yX.areEqual(this.A01, c39404IoU.A01) || this.A00 != c39404IoU.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WithDrawableShadow(drawable=");
        sbA0k.append(this.A01);
        sbA0k.append(", shadowInsetPx=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
