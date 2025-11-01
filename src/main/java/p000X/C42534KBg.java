package p000X;

import com.facebook.messaging.nativepagereply.plugins.savedreplies.keyboard.BusinessInboxSavedRepliesComposerKeyboardImplementation;

/* renamed from: X.KBg */
/* loaded from: classes8.dex */
public final class C42534KBg implements InterfaceC44273Ktu {

    /* renamed from: $t */
    public final int f2386$t;
    public final Object A00;

    public C42534KBg(Object obj, int i) {
        this.f2386$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44273Ktu
    public final void D4n(int i) {
        EBB ebb;
        switch (this.f2386$t) {
            case 0:
                ebb = ((C15) this.A00).A04;
                break;
            case 1:
                ebb = ((BusinessInboxSavedRepliesComposerKeyboardImplementation) this.A00).A03;
                break;
            case 2:
                ebb = ((SIN) this.A00).A09;
                break;
            default:
                InterfaceC44465Kx7 interfaceC44465Kx7 = ((C42674KGs) this.A00).A00.A0O;
                if (interfaceC44465Kx7 != null) {
                    interfaceC44465Kx7.D4n(i);
                    return;
                }
                return;
        }
        ebb.D4n(i);
    }
}
