package p000X;

import android.R;
import android.app.Activity;
import android.view.View;
import com.google.common.base.Preconditions;

/* loaded from: classes6.dex */
public final class DI5 implements InterfaceC877446q {

    /* renamed from: $t */
    public final int f1224$t;
    public final Object A00;

    public DI5(Object obj, int i) {
        this.f1224$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC877446q
    public final View AVz() {
        int i = this.f1224$t;
        View viewFindViewById = ((Activity) this.A00).findViewById(R.id.content);
        switch (i) {
            case 0:
                if (viewFindViewById == null) {
                    throw C18N.A0j();
                }
                return viewFindViewById;
            case 1:
                if (viewFindViewById == null) {
                    throw C18N.A0j();
                }
                return viewFindViewById;
            default:
                Preconditions.checkNotNull(viewFindViewById);
                return viewFindViewById;
        }
    }
}
