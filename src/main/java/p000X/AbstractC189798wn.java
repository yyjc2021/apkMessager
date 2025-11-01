package p000X;

import android.content.Context;

/* renamed from: X.8wn */
/* loaded from: classes5.dex */
public abstract class AbstractC189798wn {
    public static final AbstractC189798wn A00 = new C8H3(0);

    public final int A00(Context context) {
        if (this instanceof C8H3) {
            return ((C8H3) this).A00;
        }
        if (this instanceof C189738wh) {
            return context.getResources().getDimensionPixelSize(((C189738wh) this).A00);
        }
        if (!(this instanceof C190068xL)) {
            throw C18N.A16();
        }
        C190068xL c190068xL = (C190068xL) this;
        return c190068xL.A00.A00(context) + c190068xL.A01.A00(context);
    }

    public String toString() {
        StringBuilder sbA0k;
        int i;
        if (this instanceof C8H3) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Raw: ");
            i = ((C8H3) this).A00;
        } else {
            if (!(this instanceof C189738wh)) {
                if (!(this instanceof C190068xL)) {
                    throw C18N.A16();
                }
                sbA0k = AnonymousClass001.A0k();
                C190068xL c190068xL = (C190068xL) this;
                sbA0k.append(c190068xL.A00);
                sbA0k.append(" + ");
                sbA0k.append(c190068xL.A01);
                return sbA0k.toString();
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Dimen: (res) ");
            i = ((C189738wh) this).A00;
        }
        sbA0k.append(i);
        return sbA0k.toString();
    }
}
