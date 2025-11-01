package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bpk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25055Bpk extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("MemoryViewerPostSendComponent");
    public FbUserSession A00;
    public LithoView A01;
    public C120065lK A02;
    public MemoryViewModel A03;
    public InterfaceC30075E7m A04;
    public D9D A05;
    public MigColorScheme A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0)), C0RG.A00, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        Object objA05 = AbstractC272018e.A05(69109);
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        LithoView lithoView = this.A01;
        MigColorScheme migColorScheme = this.A06;
        D9D d9d = this.A05;
        MemoryViewModel memoryViewModel = this.A03;
        InterfaceC30075E7m interfaceC30075E7m = this.A04;
        C22496Ama c22496AmaA00 = C22496Ama.A00(objA05, this, fbUserSession, 44);
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(lithoView, migColorScheme, d9d, memoryViewModel, interfaceC30075E7m);
        C24680Bjh c24680Bjh = new C24680Bjh();
        c24680Bjh.A00 = fbUserSession;
        c24680Bjh.A01 = lithoView;
        c24680Bjh.A05 = migColorScheme;
        c24680Bjh.A04 = d9d;
        c24680Bjh.A02 = memoryViewModel;
        c24680Bjh.A03 = interfaceC30075E7m;
        c24680Bjh.A06 = c22496AmaA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24680Bjh, c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
