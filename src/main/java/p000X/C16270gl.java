package p000X;

import android.os.Binder;
import com.facebook.common.binderhooker.BinderHook;
import redex.C$StoreFenceHelper;

/* renamed from: X.0gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16270gl {
    public final Binder A00;
    public final C16280gm A01;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("[CurrentHookedData ");
        sbA0o.append("Hooked Binder: ");
        sbA0o.append(BinderHook.hookBinderToString(this.A00));
        sbA0o.append("Hooked Data: ");
        C16280gm c16280gm = this.A01;
        sbA0o.append(c16280gm != null ? "Have" : "Don't have - ");
        sbA0o.append(c16280gm);
        return AnonymousClass001.A0e(" ]", sbA0o);
    }

    public /* synthetic */ C16270gl(Binder binder, long j) {
        C16280gm c16280gm;
        this.A00 = binder;
        if (j != 0) {
            c16280gm = new C16280gm();
            c16280gm.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c16280gm = null;
        }
        this.A01 = c16280gm;
    }
}
