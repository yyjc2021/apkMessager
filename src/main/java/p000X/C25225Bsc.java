package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bsc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25225Bsc extends C1H4 {
    public static final CallerContext A0J = CallerContext.A0B("AiBotPickerLargeHScrollItemComponent");
    public int A00;
    public int A01;
    public long A02;
    public Uri A03;
    public EnumC25989CMj A04;
    public C2ON A05;
    public CNF A06;
    public FbUserSession A07;
    public C273418w A08;
    public CZN A09;
    public MigColorScheme A0A;
    public Integer A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public boolean A0I;

    public static final C2H9 A05(InterfaceC881248q interfaceC881248q, C25225Bsc c25225Bsc) {
        String str = c25225Bsc.A0D;
        if (str == null) {
            return null;
        }
        C2HE c2heA0X = AbstractC22364AkP.A0X(interfaceC881248q);
        c2heA0X.A2p(c25225Bsc.A0A);
        c2heA0X.A2q(str);
        AbstractC22355AkG.A1G(c2heA0X, EnumC45451zD.A04, AnonymousClass277.START);
        c2heA0X.A13(AbstractC165607oQ.A02(EnumC45451zD.A07));
        c2heA0X.A2d();
        c2heA0X.A2g(1);
        c2heA0X.A2R();
        c2heA0X.A2T();
        return c2heA0X.A2N();
    }

    public static final C2H9 A06(InterfaceC881248q interfaceC881248q, C25225Bsc c25225Bsc, String str) {
        C2HE c2heA0X = AbstractC22364AkP.A0X(interfaceC881248q);
        c2heA0X.A2p(c25225Bsc.A0A);
        c2heA0X.A2q(str);
        AbstractC22355AkG.A1G(c2heA0X, EnumC45451zD.A04, AnonymousClass277.START);
        c2heA0X.A13(AbstractC165607oQ.A02(EnumC45451zD.A07));
        c2heA0X.A2W();
        c2heA0X.A2g(1);
        c2heA0X.A2R();
        c2heA0X.A2n(C29V.A0A);
        return c2heA0X.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22424AlO(this, 14));
        Object objA05 = AbstractC272018e.A05(82349);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29972E3n c29972E3n = new C29972E3n(37, objA05, c2jgA00, this);
        C22594AoD c22594AoDA05 = C22593AoC.A05(c2h4A0V.A00);
        C22594AoD.A07(c22594AoDA05, this.A0A);
        c22594AoDA05.A2P();
        c22594AoDA05.A2R(18.0f);
        return AbstractC22355AkG.A0K(C22594AoD.A06(c22594AoDA05, (C1GB) c29972E3n.invoke(c2h4A0V)), c41681s6, c2h4A0V);
    }
}
