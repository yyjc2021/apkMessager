package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.5Aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109055Aa implements InterfaceC163557ke {
    public C27009CnL A00;
    public MigColorScheme A01;
    public MediaResource A02;
    public boolean A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C109055Aa)) {
            return false;
        }
        C109055Aa c109055Aa = (C109055Aa) interfaceC163557ke;
        return C24750yX.areEqual(this.A02, c109055Aa.A02) && C24750yX.areEqual(this.A01, c109055Aa.A01);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A02.A09;
    }
}
