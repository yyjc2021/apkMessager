package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AH5 implements InterfaceC22232AiA {
    public final int A00;
    public final C2JG A01;
    public final C2ZY A02;
    public final Function0 A03;
    public final /* synthetic */ C196529Nv A04;

    public AH5(C2JG c2jg, C2ZY c2zy, C196529Nv c196529Nv, Function0 function0, int i) {
        C24750yX.A0G(c2zy, 4);
        this.A04 = c196529Nv;
        this.A00 = i;
        this.A01 = c2jg;
        this.A02 = c2zy;
        this.A03 = function0;
    }

    @Override // p000X.InterfaceC22232AiA
    public void BrY(EnumC105054wK enumC105054wK) {
    }

    @Override // p000X.InterfaceC22232AiA
    public void BrZ() {
        this.A01.A01();
    }

    @Override // p000X.InterfaceC22232AiA
    public void C3E(FbUserSession fbUserSession, C6IJ c6ij) {
    }

    @Override // p000X.InterfaceC22232AiA
    public void C6F() {
    }

    @Override // p000X.InterfaceC22232AiA
    public void CKH(long j) {
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("playback", 69811720);
        interfaceC09250JqACl.A8c("send_status", this.A02.name());
        interfaceC09250JqACl.A8a(AbstractC76793hO.A00(233), this.A00);
        interfaceC09250JqACl.report();
    }

    @Override // p000X.InterfaceC22232AiA
    public void CXI(C6IQ c6iq) {
        C24750yX.A0G(c6iq, 0);
        int i = this.A00;
        if (i > 0) {
            if (Math.abs(i - c6iq.A00) < 2000) {
                this.A03.invoke();
            }
            this.A01.A02();
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void CdJ() {
    }
}
