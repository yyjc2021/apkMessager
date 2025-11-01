package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24787BlQ extends C1H4 {
    public FbUserSession A00;
    public BTS A01;
    public InterfaceC44599KzJ A02;
    public MigColorScheme A03;
    public String A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24609BiY c24609BiY;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(132786);
        if (!this.A08 || C18N.A1X(C1CO.A08(), 36313544766397765L)) {
            c271918dA00.get();
            FbUserSession fbUserSession = this.A00;
            if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36317474656039490L)) {
                C2JG c2jgA00 = C2JB.A00(c479229a, C29317Dqg.A00);
                boolean zA1X = C18N.A1X(C1CO.A08(), 36321868407654811L);
                if (zA1X && !AbstractC165627oS.A1Y(c2jgA00) && this.A06) {
                    Integer num = C0RG.A00;
                    MigColorScheme migColorScheme = this.A03;
                    CEE cee = new CEE(c2jgA00, this, 0);
                    C18P.A1I(num, migColorScheme);
                    C24235BcW c24235BcW = new C24235BcW();
                    c24235BcW.A02 = num;
                    c24235BcW.A00 = migColorScheme;
                    c24235BcW.A01 = cee;
                    c24609BiY = c24235BcW;
                } else {
                    if (C18N.A1X(C1CO.A08(), 36313544766397765L)) {
                        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
                        if (C1CO.A0C(36313544766397765L) && !zA1Y && this.A07) {
                            return new C24888Bn3(fbUserSession, new C29102DnB(c2jgA00, 20));
                        }
                    }
                    BTS bts = this.A01;
                    if (bts == null) {
                        return new C24910BnP(fbUserSession, this.A03, this.A05);
                    }
                    MigColorScheme migColorScheme2 = this.A03;
                    String str = this.A04;
                    boolean z = this.A09;
                    C22431AlV c22431AlV = new C22431AlV(12, c479229a, this, zA1X);
                    C18P.A1I(migColorScheme2, str);
                    C24609BiY c24609BiY2 = new C24609BiY();
                    c24609BiY2.A02 = migColorScheme2;
                    c24609BiY2.A03 = str;
                    c24609BiY2.A05 = z;
                    c24609BiY2.A00 = fbUserSession;
                    c24609BiY2.A01 = bts;
                    c24609BiY2.A04 = c22431AlV;
                    c24609BiY = c24609BiY2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24609BiY;
            }
        }
        return C2H5.A00(c479229a.A06);
    }
}
