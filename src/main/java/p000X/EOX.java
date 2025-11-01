package p000X;

import android.content.Context;
import android.view.View;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class EOX extends JY9 {
    public Context A00;

    public EOX(Context context, View view) {
        super(context, view, 0);
        this.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C37365Hoo A02() {
        Context context = this.A00;
        C37365Hoo c37365Hoo = new C37365Hoo(context);
        c37365Hoo.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37365Hoo;
    }
}
