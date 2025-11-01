package p000X;

import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58W implements InterfaceC163557ke {
    public int A00;
    public E80 A01;
    public PollingPublishedOption A02;
    public C58345TAt A03;
    public MigColorScheme A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke != null && C24750yX.areEqual(interfaceC163557ke.getClass(), C58W.class)) {
            if (this != interfaceC163557ke) {
                C58W c58w = (C58W) interfaceC163557ke;
                if (this.A00 != c58w.A00 || !C24750yX.areEqual(this.A02, c58w.A02) || this.A05 != c58w.A05 || !C24750yX.areEqual(this.A04, c58w.A04)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A02(C58W.class, Integer.valueOf(this.A00), Boolean.valueOf(this.A05), this.A02.A04);
    }
}
