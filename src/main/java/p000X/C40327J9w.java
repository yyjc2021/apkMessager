package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.J9w, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40327J9w {
    public Drawable A00;
    public InterfaceC162197iL A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40327J9w) {
                C40327J9w c40327J9w = (C40327J9w) obj;
                if (!C24750yX.areEqual(this.A01, c40327J9w.A01) || !C24750yX.areEqual(this.A00, c40327J9w.A00) || this.A02 != c40327J9w.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, C18N.A06(this.A01)), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ConversationStarterItemImageSource(imageSource=");
        sbA0k.append(this.A01);
        sbA0k.append(", placeholderDrawable=");
        Drawable drawable = this.A00;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("CachedDrawable(wrappedDrawable=");
        sbA0k2.append(drawable);
        sbA0k.append((Object) AnonymousClass001.A0g(sbA0k2, ')'));
        sbA0k.append(", isIcon=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
