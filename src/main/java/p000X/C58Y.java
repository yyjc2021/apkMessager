package p000X;

import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58Y implements InterfaceC163557ke {
    public int A00;
    public EAY A01;
    public E80 A02;
    public PollingDraftOption A03;
    public MigColorScheme A04;
    public boolean A05;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke != null && C24750yX.areEqual(interfaceC163557ke.getClass(), C58S.class)) {
            if (this != interfaceC163557ke) {
                C58S c58s = (C58S) interfaceC163557ke;
                if (this.A00 != c58s.A00 || !C24750yX.areEqual(this.A03, c58s.A02) || !C24750yX.areEqual(this.A04, c58s.A03) || this.A05 != c58s.A04) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A00(C58Y.class, this.A03.A04);
    }
}
