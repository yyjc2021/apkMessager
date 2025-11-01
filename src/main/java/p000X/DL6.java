package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DL6 implements E9J {
    public final /* synthetic */ C25664C0w A00;

    public DL6(C25664C0w c25664C0w) {
        this.A00 = c25664C0w;
    }

    @Override // p000X.E9J
    public void BQ8() {
        String str;
        C25664C0w c25664C0w = this.A00;
        int i = B4N.A09;
        ThreadKey threadKey = c25664C0w.A03;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            String strA0g = C18O.A0g(threadKey);
            Pi7 pi7 = c25664C0w.A01;
            if (pi7 != null) {
                c25664C0w.A1Y(pi7, strA0g);
                return;
            }
            str = "eventCreationEntrypoint";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.E9J
    public void D5a(String str) {
        if (str != null) {
            C25664C0w c25664C0w = this.A00;
            int i = B4N.A09;
            InterfaceC44599KzJ interfaceC44599KzJ = c25664C0w.A02;
            if (interfaceC44599KzJ != null) {
                interfaceC44599KzJ.D5a(str);
            }
        }
    }
}
