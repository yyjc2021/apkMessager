package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DFP implements View.OnLongClickListener {
    public final /* synthetic */ InterfaceC881248q A00;
    public final /* synthetic */ GGx A01;
    public final /* synthetic */ User A02;

    @NeverInline
    public DFP(InterfaceC881248q interfaceC881248q, GGx gGx, User user) {
        this.A01 = gGx;
        this.A00 = interfaceC881248q;
        this.A02 = user;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Context contextA00 = AbstractC480329m.A00(this.A00);
        String str = this.A02.A17;
        C24750yX.A0C(str);
        Cf2.A00(contextA00, str);
        return true;
    }
}
