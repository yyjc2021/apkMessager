package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KDD implements InterfaceC44447Kwp {
    public Resources A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public boolean A04;

    @Override // p000X.InterfaceC44447Kwp
    public void BSC() {
    }

    @Override // p000X.InterfaceC44447Kwp
    public void D9M() {
        if (this.A04 || AbstractC36435HSq.A0I(this.A00) == 2) {
            return;
        }
        ((C470925g) C273418w.A0D(this.A03)).A01("editor_tools_magic_mod_sub_text_timeout", 2500L);
        this.A04 = true;
    }
}
