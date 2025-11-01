package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24792BlV extends C1H4 {
    public FbUserSession A00;
    public C45441zC A01;
    public C44811xz A02;
    public C27155Cpm A03;
    public DrawerFolderKey A04;
    public InterfaceC30085E7w A05;
    public InterfaceC30086E7x A06;
    public InterfaceC30087E7y A07;
    public MigColorScheme A08;
    public List A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float fA00 = AbstractC22358AkJ.A00(c479229a, C22415AlF.A00(c479229a, 14), AbstractC22352AkD.A1b(c479229a));
        Object objA00 = C2J4.A00(c479229a, C29397Dry.A00, new Object[0]);
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, C22415AlF.A00(c479229a, 15), new Object[0]));
        C45441zC c45441zC = this.A01;
        C45441zC c45441zCA00 = AbstractC120625mK.A00(c479229a, c45441zC, new C29704Dwx(fA00, zA1U));
        C45441zC c45441zCA002 = AbstractC120625mK.A00(c479229a, c45441zC, new C29697Dwq(fA00, 4));
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29396Drx.A00);
        InterfaceC30086E7x interfaceC30086E7x = this.A06;
        C2JI.A00(c479229a, new C22368AkU(45, c1075453gA00, c479229a, this, objA00), new Object[]{interfaceC30086E7x, this.A07});
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C22415AlF.A00(this, 13));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (interfaceC30086E7x.BbF()) {
            MigColorScheme migColorScheme = this.A08;
            AbstractC22360AkL.A0x(1, 2, c45441zCA002, migColorScheme, function0A00);
            C24255Bcq c24255Bcq = new C24255Bcq();
            c24255Bcq.A00 = c45441zCA002;
            c24255Bcq.A01 = migColorScheme;
            c24255Bcq.A02 = function0A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24255Bcq);
            C27155Cpm c27155Cpm = this.A03;
            FbUserSession fbUserSession = this.A00;
            InterfaceC30085E7w interfaceC30085E7w = this.A05;
            List list = this.A09;
            DrawerFolderKey drawerFolderKey = this.A04;
            C44811xz c44811xz = this.A02;
            C22994Av5 c22994Av5 = C22994Av5.$redex_init_class;
            AbstractC22363AkO.A1U(c45441zCA00, c27155Cpm, migColorScheme, fbUserSession);
            AbstractC165617oR.A1U(list, 6, c44811xz);
            C22994Av5 c22994Av52 = new C22994Av5();
            c22994Av52.A01 = c45441zCA00;
            c22994Av52.A04 = c27155Cpm;
            c22994Av52.A08 = migColorScheme;
            c22994Av52.A00 = fbUserSession;
            c22994Av52.A07 = interfaceC30085E7w;
            c22994Av52.A09 = list;
            c22994Av52.A06 = drawerFolderKey;
            c22994Av52.A03 = c44811xz;
            c22994Av52.A0A = false;
            c22994Av52.A05 = null;
            c22994Av52.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c22994Av52);
        }
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
