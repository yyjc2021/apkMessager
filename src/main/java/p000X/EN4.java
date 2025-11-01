package p000X;

import android.app.Activity;
import android.view.View;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public final class EN4 implements InterfaceC877446q {

    /* renamed from: $t */
    public final int f1694$t;
    public final Object A00;

    public EN4(Object obj, int i) {
        this.f1694$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC877446q
    public final View AVz() {
        switch (this.f1694$t) {
            case 0:
                return ((View) this.A00).requireViewById(R.id._name_removed__res_0x7f0b058d);
            case 1:
                View viewRequireViewById = ((View) this.A00).requireViewById(R.id._name_removed__res_0x7f0b058d);
                C24750yX.A0C(viewRequireViewById);
                return viewRequireViewById;
            case 2:
                View viewA0B = ECF.A0B((Activity) this.A00);
                if (viewA0B == null) {
                    throw AnonymousClass001.A0O();
                }
                return viewA0B;
            case 3:
                View viewFindViewById = ((View) this.A00).findViewById(R.id._name_removed__res_0x7f0b08f6);
                if (viewFindViewById == null) {
                    throw AnonymousClass001.A0O();
                }
                return viewFindViewById;
            case 4:
            case 5:
            case 8:
                return ((Activity) this.A00).requireViewById(android.R.id.content);
            case 6:
                View viewA0B2 = ECF.A0B((Activity) this.A00);
                if (viewA0B2 == null) {
                    throw C18N.A0j();
                }
                return viewA0B2;
            case 7:
                View viewA0B3 = ECF.A0B((Activity) this.A00);
                if (viewA0B3 == null) {
                    throw C18N.A0j();
                }
                return viewA0B3;
            default:
                return null;
        }
    }
}
