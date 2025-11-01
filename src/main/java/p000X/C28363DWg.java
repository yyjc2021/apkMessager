package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.DWg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28363DWg implements InterfaceC30099E8l {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC881248q A01;
    public final /* synthetic */ C23881BPi A02;
    public final /* synthetic */ InterfaceC30105E8r A03;
    public final /* synthetic */ InterfaceC30138E9y A04;
    public final /* synthetic */ boolean A05;

    public C28363DWg(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C23881BPi c23881BPi, InterfaceC30105E8r interfaceC30105E8r, InterfaceC30138E9y interfaceC30138E9y, boolean z) {
        this.A04 = interfaceC30138E9y;
        this.A01 = interfaceC881248q;
        this.A02 = c23881BPi;
        this.A03 = interfaceC30105E8r;
        this.A05 = z;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC30099E8l
    public void Bun(Emoji emoji, String str) {
        C24750yX.A0G(emoji, 0);
        InterfaceC30138E9y interfaceC30138E9y = this.A04;
        InterfaceC881248q interfaceC881248q = this.A01;
        interfaceC30138E9y.Cy3(AbstractC480329m.A00(interfaceC881248q), emoji, AbstractC22358AkJ.A0t(str));
        this.A02.A01.run();
        this.A03.C1D();
        if (this.A05) {
            ((EEN) AbstractC272018e.A05(99412)).A00(AbstractC480329m.A00(interfaceC881248q), 2132031283);
        }
    }
}
