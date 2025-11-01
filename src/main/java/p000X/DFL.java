package p000X;

import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DFL implements View.OnFocusChangeListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C27087Coe A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ HTZ A03;

    public DFL(FbUserSession fbUserSession, C27087Coe c27087Coe, C118825ig c118825ig, HTZ htz) {
        this.A01 = c27087Coe;
        this.A00 = fbUserSession;
        this.A02 = c118825ig;
        this.A03 = htz;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        EditText editText = (EditText) view;
        if (z) {
            C27087Coe c27087Coe = this.A01;
            if (!c27087Coe.A01) {
                C118825ig c118825ig = this.A02;
                N7M.A00(editText, c27087Coe, c118825ig, this.A03);
                N7M.A00.post(new RunnableC28689DfC(editText, c118825ig));
            }
        }
        C27087Coe c27087Coe2 = this.A01;
        if (c27087Coe2.A01) {
            N7M.A00.post(new RunnableC28689DfC(editText, this.A02));
            c27087Coe2.A01 = false;
        }
    }
}
