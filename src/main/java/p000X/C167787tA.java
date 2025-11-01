package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.p116ui.emoji.model.Emoji;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7tA */
/* loaded from: classes5.dex */
public final class C167787tA {
    public Drawable A00;
    public Emoji A01;

    @NeverInline
    public C167787tA(InterfaceC22345Ak6 interfaceC22345Ak6) {
        if (interfaceC22345Ak6 instanceof C70C) {
            C70C c70c = (C70C) interfaceC22345Ak6;
            this.A01 = c70c.A01;
            this.A00 = c70c.A00;
            return;
        }
        C70C c70c2 = (C70C) interfaceC22345Ak6;
        this.A01 = c70c2.A01;
        Drawable drawable = c70c2.A00;
        this.A00 = drawable;
        if (drawable == null) {
            C2N6.A07(drawable, "icon");
            throw C0RU.createAndThrow();
        }
    }

    public C167787tA() {
    }
}
