package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bpl */
/* loaded from: classes6.dex */
public final class C25056Bpl extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("MemoryViewerPreSendComponent");
    public FbUserSession A00;
    public C120065lK A01;
    public MemoryViewModel A02;
    public InterfaceC30075E7m A03;
    public D9D A04;
    public MigColorScheme A05;
    public boolean A06;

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
        MigColorScheme migColorScheme = this.A05;
        D9D d9d = this.A04;
        MemoryViewModel memoryViewModel = this.A02;
        boolean z = this.A06;
        InterfaceC30075E7m interfaceC30075E7m = this.A03;
        C22496Ama c22496AmaA00 = C22496Ama.A00(objA05, this, fbUserSession, 45);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, d9d, memoryViewModel);
        C24750yX.A0G(interfaceC30075E7m, 6);
        C24681Bji c24681Bji = new C24681Bji();
        c24681Bji.A00 = fbUserSession;
        c24681Bji.A04 = migColorScheme;
        c24681Bji.A03 = d9d;
        c24681Bji.A01 = memoryViewModel;
        c24681Bji.A06 = z;
        c24681Bji.A02 = interfaceC30075E7m;
        c24681Bji.A05 = c22496AmaA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24681Bji, c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
