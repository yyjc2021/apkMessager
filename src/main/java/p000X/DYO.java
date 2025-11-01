package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DYO implements InterfaceC164367m2 {
    public C0X0 A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002c  */
    @Override // p000X.InterfaceC164367m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s6, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        boolean z;
        C25251Bt6 c25251Bt6;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, interfaceC1518978u, abstractC89334Eq, c4h5);
        Integer numA00 = ((C72Y) AbstractC22361AkM.A0g(interfaceC1518978u, C72Y.class)).A00();
        C24750yX.A0C(numA00);
        if (((C72Y) AbstractC22361AkM.A0g(interfaceC1518978u, C72Y.class)).A03) {
            z = ((C72Y) AbstractC22361AkM.A0g(interfaceC1518978u, C72Y.class)).A04;
        }
        C46118Lqn c46118Lqn = ((C72Y) AbstractC22361AkM.A0g(interfaceC1518978u, C72Y.class)).A00;
        int iIntValue = numA00.intValue();
        if (iIntValue == 1 || iIntValue == 2) {
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A03;
            ThreadKey threadKey = this.A02;
            C0X0 c0x0 = this.A00;
            C27854DAh c27854DAh = new C27854DAh();
            c27854DAh.A0B = c41681s6;
            c27854DAh.A04 = fbUserSession;
            c27854DAh.A0E = migColorScheme;
            c27854DAh.A0D = threadKey;
            c27854DAh.A0G = c4h5;
            c27854DAh.A03 = c0x0;
            c27854DAh.A08 = C273518x.A00(100955);
            c27854DAh.A0A = AbstractC165607oQ.A0K();
            c27854DAh.A09 = AbstractC29061Hl.A02(fbUserSession, 83014);
            c27854DAh.A06 = C27791Ba.A00(C41681s6.A00(c41681s6), 49309);
            c27854DAh.A07 = AbstractC22354AkF.A0O();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C29Y c29y = C29X.A02;
            C29X c29xA0L = AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(migColorScheme));
            C25251Bt6 c25251Bt62 = new C25251Bt6();
            c25251Bt62.A02 = c27854DAh;
            c25251Bt62.A00 = c46118Lqn;
            c25251Bt62.A01 = c29xA0L;
            c25251Bt6 = c25251Bt62;
        } else {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            FbUserSession fbUserSession2 = this.A01;
            MigColorScheme migColorScheme2 = this.A03;
            ThreadKey threadKey2 = this.A02;
            C31969EwZ c31969EwZ = new C31969EwZ();
            c31969EwZ.A01 = fbUserSession2;
            c31969EwZ.A03 = migColorScheme2;
            c31969EwZ.A02 = threadKey2;
            c31969EwZ.A05 = z;
            c31969EwZ.A04 = c4h5;
            c31969EwZ.A00 = abstractC89334Eq;
            c25251Bt6 = c31969EwZ;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25251Bt6;
    }

    @Override // p000X.InterfaceC164367m2
    public C1GB AKY(C41681s6 c41681s6, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        int i;
        C24750yX.A0G(interfaceC1518978u, 1);
        C24750yX.A0G(c4h5, 3);
        Integer numA00 = ((C72Y) AbstractC22361AkM.A0g(interfaceC1518978u, C72Y.class)).A00();
        C24750yX.A0C(numA00);
        int iIntValue = numA00.intValue();
        if (iIntValue == 1) {
            i = 2132021136;
        } else if (iIntValue == 2) {
            i = 2132021929;
        } else {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            i = 2132023465;
        }
        FbUserSession fbUserSession = this.A01;
        boolean zA1W = C18O.A1W(numA00, C0RG.A00);
        MigColorScheme migColorScheme = this.A03;
        C24513Bh0 c24513Bh0 = new C24513Bh0();
        c24513Bh0.A01 = fbUserSession;
        c24513Bh0.A00 = i;
        c24513Bh0.A04 = zA1W;
        c24513Bh0.A02 = migColorScheme;
        c24513Bh0.A03 = c4h5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24513Bh0;
    }

    @Override // p000X.InterfaceC164367m2
    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        return ((C72Y) AbstractC22361AkM.A0g(interfaceC1518978u, C72Y.class)).A03;
    }
}
