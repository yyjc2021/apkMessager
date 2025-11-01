package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.p116ui.emoji.model.Emoji;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70C, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70C implements InterfaceC22345Ak6 {
    public final Drawable A00;
    public final Emoji A01;

    @NeverInline
    public C70C(C167787tA c167787tA) {
        this.A01 = c167787tA.A01;
        Drawable drawable = c167787tA.A00;
        if (drawable != null) {
            this.A00 = drawable;
        } else {
            C2N6.A07(drawable, "icon");
            throw C0RU.createAndThrow();
        }
    }

    public C70C(Drawable drawable, Emoji emoji) {
        this.A01 = emoji;
        this.A00 = drawable;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70C) {
                C70C c70c = (C70C) obj;
                if (!C24750yX.areEqual(this.A01, c70c.A01) || !C24750yX.areEqual(this.A00, c70c.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }
}
