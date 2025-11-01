package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ax8 */
/* loaded from: classes6.dex */
public final class C23101Ax8 extends AndroidViewModel {
    public static final ViewModelProvider.Factory A02 = AbstractC22362AkN.A08(C23101Ax8.class, C18N.A10(), E0E.A00);
    public final C273418w A00;
    public final C4c A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23101Ax8(Application application) {
        super(application);
        C24750yX.A0G(application, 1);
        this.A00 = C273318u.A00(114748);
        C4c c4c = new C4c();
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        c4c.A00 = c0vwA00;
        c4c.A01 = AbstractC22352AkD.A0z(c0vwA00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c4c;
    }
}
