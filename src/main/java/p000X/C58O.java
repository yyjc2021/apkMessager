package p000X;

import com.facebook.messaging.polling.datamodels.PollingPublishedOption;

/* renamed from: X.58O, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58O implements InterfaceC163557ke {
    public int A00;
    public InterfaceC187048r6 A01;
    public PollingPublishedOption A02;
    public String A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke != null && C24750yX.areEqual(interfaceC163557ke.getClass(), C58O.class)) {
            if (this != interfaceC163557ke) {
                C58O c58o = (C58O) interfaceC163557ke;
                if (!C24750yX.areEqual(this.A03, c58o.A03) || !C24750yX.areEqual(this.A02, c58o.A02) || !C24750yX.areEqual(this.A01, c58o.A01) || this.A00 != c58o.A00) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A00(C58O.class, this.A03);
    }
}
