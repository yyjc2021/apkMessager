package p000X;

import androidx.activity.result.ActivityResult;
import com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3NI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3NI implements C0NP {

    /* renamed from: $t */
    public final int f303$t;
    public final Object A00;

    @NeverInline
    public C3NI(Object obj, int i) {
        this.f303$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0NP
    public final void Bnz(Object obj) {
        if (this.f303$t != 0) {
            ActivityResult activityResult = (ActivityResult) obj;
            C34251de c34251de = (C34251de) this.A00;
            C24750yX.A0F(activityResult);
            c34251de.A1Y(new OnActivityResult(activityResult));
            return;
        }
        ActivityResult activityResult2 = (ActivityResult) obj;
        InterfaceC875945w interfaceC875945w = ((C34491e2) this.A00).A0V;
        if (interfaceC875945w != null) {
            interfaceC875945w.Cjl(new OnActivityResult(activityResult2));
        }
    }
}
