package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ANk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21456ANk implements InterfaceC22078AfE {
    public final ThreadKey A00;
    public final InterfaceC90084Ig A01;
    public final InterfaceC22078AfE A02;
    public final String A03;

    public C21456ANk(ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22078AfE interfaceC22078AfE, String str) {
        C18Q.A0W(interfaceC90084Ig, threadKey, str);
        this.A01 = interfaceC90084Ig;
        this.A00 = threadKey;
        this.A03 = str;
        this.A02 = interfaceC22078AfE;
    }

    @Override // p000X.InterfaceC22078AfE
    public boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, interfaceC1519178w);
        C186248pg c186248pg = (C186248pg) c113955Wf.B09(C6E3.A00);
        if (c186248pg == null || c186248pg.A00) {
            return this.A02.Buz(view, interfaceC1519178w, c113955Wf);
        }
        AbstractC272018e.A05(68575);
        InterfaceC90084Ig interfaceC90084Ig = this.A01;
        ThreadKey threadKey = this.A00;
        String str = this.A03;
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            C157627aL.A00(c0x0BjJ, threadKey, str);
        }
        return true;
    }
}
