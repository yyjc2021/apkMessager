package p000X;

import android.content.Context;

/* renamed from: X.9gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201259gm {
    public BTJ A00() {
        if (this instanceof C9RW) {
            return null;
        }
        if (this instanceof C9RV) {
            return ((C9RV) this).A00;
        }
        if (this instanceof C9RX) {
            return null;
        }
        return ((C9RU) this).A00;
    }

    public final String A01(Context context) {
        if (!(this instanceof C9RU)) {
            return this instanceof C9RV ? C18N.A0t(context, 2132035455) : "";
        }
        String strA0f = C18O.A0f(context, AbstractC93744aC.A0k(context.getResources(), 2132026101), ((C9RU) this).A00.A02 ? 2132032175 : 2132035471);
        C24750yX.A0F(strA0f);
        return strA0f;
    }
}
