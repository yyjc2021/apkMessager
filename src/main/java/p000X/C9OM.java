package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OM */
/* loaded from: classes5.dex */
public final class C9OM extends C1H4 {
    public static final CallerContext A09 = CallerContext.A0B(C9OM.class.getName());
    public final float A00;
    public final float A01;
    public final FbUserSession A02;
    public final MemoryViewModel A03;
    public final EnumC198219Yb A04;
    public final MigColorScheme A05;
    public final long A06;
    public final C89744Gn A07;
    public final C23144Axv A08;

    public C9OM(FbUserSession fbUserSession, C89744Gn c89744Gn, MemoryViewModel memoryViewModel, EnumC198219Yb enumC198219Yb, C23144Axv c23144Axv, MigColorScheme migColorScheme, float f, float f2, long j) {
        C18O.A1M(enumC198219Yb, 3, c23144Axv);
        C24750yX.A0G(migColorScheme, 6);
        this.A02 = fbUserSession;
        this.A03 = memoryViewModel;
        this.A04 = enumC198219Yb;
        this.A08 = c23144Axv;
        this.A07 = c89744Gn;
        this.A05 = migColorScheme;
        this.A06 = j;
        this.A00 = f;
        this.A01 = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C195799La c195799La;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A01, 100.0f, zA1b ? 1 : 0), C0RG.A00, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A02;
        MemoryViewModel memoryViewModel = this.A03;
        MigColorScheme migColorScheme = this.A05;
        float f = this.A00;
        float f2 = this.A01;
        EnumC198219Yb enumC198219Yb = this.A04;
        c2h4A0V.A00(new C9OF(fbUserSession, memoryViewModel, enumC198219Yb, migColorScheme, f, f2));
        int iOrdinal = enumC198219Yb.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 1) {
                int i = C196559Ny.A01;
                C24750yX.A0G(memoryViewModel, 1);
                C196559Ny c196559Ny = new C196559Ny();
                c196559Ny.A00 = memoryViewModel;
                c195799La = c196559Ny;
            }
            return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
        }
        C23144Axv c23144Axv = this.A08;
        C89744Gn c89744Gn = this.A07;
        long j = this.A06;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1L(memoryViewModel, 2, c23144Axv);
        C24750yX.A0G(migColorScheme, 5);
        C195799La c195799La2 = new C195799La();
        c195799La2.A01 = fbUserSession;
        c195799La2.A03 = memoryViewModel;
        c195799La2.A04 = c23144Axv;
        c195799La2.A02 = c89744Gn;
        c195799La2.A05 = migColorScheme;
        c195799La2.A00 = j;
        c195799La = c195799La2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c195799La);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
