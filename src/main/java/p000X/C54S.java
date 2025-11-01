package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.54S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54S implements InterfaceC162187iK {
    public final InterfaceC162187iK[] A00;

    @NeverInline
    public C54S(InterfaceC162187iK... interfaceC162187iKArr) {
        C24750yX.A0G(interfaceC162187iKArr, 1);
        this.A00 = interfaceC162187iKArr;
    }

    @Override // p000X.InterfaceC162187iK
    public Drawable AKA(Resources resources, C53F c53f, C4LQ c4lq) {
        C24750yX.A0G(c4lq, 1);
        for (InterfaceC162187iK interfaceC162187iK : this.A00) {
            Drawable drawableAKA = interfaceC162187iK.AKA(resources, c53f, c4lq);
            if (drawableAKA != null) {
                return drawableAKA;
            }
        }
        return null;
    }
}
