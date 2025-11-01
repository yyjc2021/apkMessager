package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.94L */
/* loaded from: classes5.dex */
public final class C94L implements InterfaceC22058Aeu {
    public static final C94L A00 = new C94L();

    @Override // p000X.InterfaceC22058Aeu
    public Drawable AWd(Context context, InterfaceC22208Ahj interfaceC22208Ahj, boolean z) {
        C24750yX.A0G(interfaceC22208Ahj, 2);
        Drawable drawable = context.getDrawable(C01903.multi_react_background);
        if (drawable == null) {
            C24750yX.A0K(drawable, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
            throw C0RU.createAndThrow();
        }
        AbstractC165617oR.A10(PorterDuff.Mode.SRC_ATOP, drawable, interfaceC22208Ahj.B8n(context, C0RG.A01, z));
        return drawable;
    }
}
