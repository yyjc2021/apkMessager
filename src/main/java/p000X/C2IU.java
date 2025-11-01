package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.2IU, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2IU {
    public static final AnonymousClass488 A00;
    public static final AnonymousClass488 A01;
    public static final AnonymousClass488 A02;
    public static final AnonymousClass488 A03;
    public static final AnonymousClass488 A04;
    public static final AnonymousClass488 A05;
    public static final AnonymousClass488 A06;
    public static final AnonymousClass488 A07;
    public static final AnonymousClass488 A08;
    public static final AnonymousClass488[] A09;

    static {
        C2IV c2iv = new C2IV();
        A07 = c2iv;
        C2IW c2iw = new C2IW();
        A08 = c2iw;
        C2IX c2ix = new C2IX();
        A06 = c2ix;
        C2IY c2iy = new C2IY();
        A01 = c2iy;
        A00 = new C2IZ();
        A03 = new C49962Ia();
        A04 = new C49972Ib();
        A05 = new C49982Ic();
        A02 = new C49992Id();
        A09 = new AnonymousClass488[]{c2iv, c2iw, c2ix, c2iy};
    }

    public static final float A00(View view, boolean z) {
        float x = 0.0f;
        while (view != null && (view.getParent() instanceof View) && (!(view instanceof AbstractC65272xU) || !(view instanceof InterfaceC75933eC))) {
            x += z ? view.getX() : view.getY();
            view = (View) view.getParent();
        }
        return x;
    }

    @NeverInline
    public static final View A01(Drawable drawable) {
        Object callback;
        while (true) {
            callback = drawable != null ? drawable.getCallback() : null;
            if (!(callback instanceof Drawable)) {
                break;
            }
            drawable = (Drawable) callback;
        }
        if (callback instanceof View) {
            return (View) callback;
        }
        return null;
    }

    public static final View A02(AnonymousClass488 anonymousClass488, Object obj) {
        if (obj instanceof View) {
            return (View) obj;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Animating '");
        sbA0k.append(anonymousClass488.getName());
        sbA0k.append("' is only supported on Views (got ");
        throw AnonymousClass001.A0T(AnonymousClass001.A0a(obj, sbA0k));
    }

    public static final ArrayList A03(AbstractC65272xU abstractC65272xU) {
        int iA0R = abstractC65272xU.A0R();
        ArrayList arrayList = null;
        for (int i = 0; i < iA0R; i++) {
            C50372Jt c50372JtA0S = abstractC65272xU.A0S(i);
            if ((c50372JtA0S.A04 instanceof Drawable) && (c50372JtA0S.A01.A07 instanceof AbstractC63602uL) && (((AbstractC63602uL) c50372JtA0S.A01.A07).A00 & 4) != 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c50372JtA0S.A04);
            }
        }
        return arrayList;
    }
}
