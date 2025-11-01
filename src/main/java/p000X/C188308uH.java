package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.8uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188308uH extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public C6BA A04;
    public MigColorScheme A05;
    public C199659cB A06;
    public InterfaceC22044Aeg A07;
    public InterfaceC22180Ah9 A08;
    public C46F A09;
    public InterfaceC22045Aeh A0A;
    public InterfaceC21904AcO A0B;
    public InterfaceC90084Ig A0C;
    public EnumC189228vn A0D;
    public InterfaceC22189AhI A0E;
    public C1727985d A0F;
    public InterfaceC22192AhL A0G;
    public Long A0H;
    public String A0I;
    public String A0J;
    public List A0K;
    public List A0L;
    public Function1 A0M;
    public Function2 A0N;
    public Function2 A0O;
    public C08Q A0P;
    public boolean A0Q;
    public boolean A0R;

    public C188308uH(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC21904AcO interfaceC21904AcO, InterfaceC90084Ig interfaceC90084Ig, EnumC189228vn enumC189228vn, InterfaceC22189AhI interfaceC22189AhI, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, Long l, String str, String str2, List list, Function1 function1, Function2 function2, C08Q c08q, int i, int i2, boolean z, boolean z2) {
        C18O.A1M(str, 2, list);
        C24750yX.A0G(interfaceC21904AcO, 15);
        this.A03 = fbUserSession;
        this.A0I = str;
        this.A0J = str2;
        this.A0K = list;
        this.A01 = i;
        this.A00 = i2;
        this.A0D = enumC189228vn;
        this.A05 = migColorScheme;
        this.A0O = function2;
        this.A0R = z;
        this.A0C = interfaceC90084Ig;
        this.A07 = interfaceC22044Aeg;
        this.A0M = function1;
        this.A09 = c46f;
        this.A0B = interfaceC21904AcO;
        this.A0E = interfaceC22189AhI;
        this.A0N = null;
        this.A0P = c08q;
        this.A04 = null;
        this.A0L = null;
        this.A06 = null;
        this.A02 = 0;
        this.A08 = interfaceC22180Ah9;
        this.A0A = interfaceC22045Aeh;
        this.A0F = c1727985d;
        this.A0G = interfaceC22192AhL;
        this.A0Q = z2;
        this.A0H = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c189378w3;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(68538);
        List list = this.A0K;
        List list2 = (List) C2J4.A00(c479229a, new C188018sx(21, c273418wA00, this), new Object[]{list});
        Map map = (Map) C187728sQ.A00(c479229a, this, new Object[]{list}, 19);
        C2JG c2jgA00 = C2JB.A00(c479229a, C189098va.A00);
        C2JI.A00(c479229a, new HU8(4, map, c2jgA00, this), new Object[]{map, this.A09});
        int size = list2.size();
        C273418w.A0G(c273418wA00);
        FbUserSession fbUserSession = this.A03;
        int iA00 = C1514072p.A00(fbUserSession);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC480029j.A03(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A0I;
        if (size >= iA00) {
            String str2 = this.A0J;
            int i = this.A00;
            MigColorScheme migColorScheme = this.A05;
            Function2 function2 = this.A0O;
            InterfaceC90084Ig interfaceC90084Ig = this.A0C;
            InterfaceC22044Aeg interfaceC22044Aeg = this.A07;
            boolean z = this.A0R;
            Function1 function1 = this.A0M;
            Map map2 = (Map) c2jgA00.A00();
            InterfaceC22189AhI interfaceC22189AhI = this.A0E;
            Function2 function22 = this.A0N;
            C08Q c08q = this.A0P;
            c189378w3 = new C190398xt(fbUserSession, migColorScheme, interfaceC22044Aeg, this.A08, this.A0A, interfaceC90084Ig, interfaceC22189AhI, this.A0F, this.A0G, this.A0H, str, str2, list2, map2, map, function1, function2, function22, c08q, i, z, this.A0Q);
        } else {
            String str3 = this.A0J;
            EnumC189228vn enumC189228vn = this.A0D;
            int i2 = this.A01;
            int i3 = this.A00;
            Function2 function23 = this.A0O;
            InterfaceC90084Ig interfaceC90084Ig2 = this.A0C;
            InterfaceC22044Aeg interfaceC22044Aeg2 = this.A07;
            boolean z2 = this.A0R;
            Function1 function12 = this.A0M;
            Map map3 = (Map) c2jgA00.A00();
            InterfaceC21904AcO interfaceC21904AcO = this.A0B;
            InterfaceC22189AhI interfaceC22189AhI2 = this.A0E;
            Function2 function24 = this.A0N;
            C08Q c08q2 = this.A0P;
            List list3 = this.A0L;
            C6BA c6ba = this.A04;
            C199659cB c199659cB = this.A06;
            int i4 = this.A02;
            c189378w3 = new C189378w3(fbUserSession, c6ba, c199659cB, interfaceC22044Aeg2, this.A08, this.A0A, interfaceC21904AcO, interfaceC90084Ig2, enumC189228vn, interfaceC22189AhI2, this.A0F, this.A0G, this.A0H, str, str3, list2, list3, map3, function12, function23, function24, c08q2, i2, i3, i4, z2, this.A0Q);
        }
        return AbstractC165617oR.A0J(c189378w3, c41681s6, c2h4A0V, c29xA00);
    }
}
