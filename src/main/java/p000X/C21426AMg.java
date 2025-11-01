package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMg */
/* loaded from: classes5.dex */
public final class C21426AMg implements InterfaceC22152Agc {
    public FbUserSession A00;
    public MigColorScheme A01;
    public AnonymousClass709 A02;
    public C199659cB A03;
    public InterfaceC22044Aeg A04;
    public C46F A05;
    public InterfaceC21904AcO A06;
    public InterfaceC22181AhA A07;
    public InterfaceC22290AjA A08;
    public InterfaceC90084Ig A09;
    public InterfaceC22189AhI A0A;
    public InterfaceC147926v3 A0B;
    public C08Q A0C;
    public boolean A0D;

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        boolean zA0U = C24750yX.A0U(c44101wk, c6ba);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        InterfaceC22290AjA interfaceC22290AjA = this.A08;
        Context contextA00 = C41681s6.A00(c44101wk);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        int iBMQ = interfaceC22290AjA.BMQ(contextA00, interfaceC164647mX);
        int iB5R = interfaceC22290AjA.B5R(contextA00);
        C7MC c7mc = (C7MC) interfaceC164647mX;
        boolean z = c7mc.A0F;
        C187128rE c187128rEA00 = C187128rE.A00(this, c7mc, 27);
        C272118f.A01(68538);
        FbUserSession fbUserSession = this.A00;
        C21843AbI c21843AbI = new C21843AbI(C1514072p.A00(fbUserSession), 2, this, c44101wk, interfaceC21908AcS, c7mc);
        String str = c7mc.A08;
        String str2 = c7mc.A0A;
        ImmutableList immutableList = c7mc.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Photo photoA08 = ((C5WZ) it.next()).A08();
            if (photoA08 != null) {
                arrayListA0t.add(photoA08);
            }
        }
        EnumC189228vn enumC189228vn = z ? EnumC189228vn.A03 : EnumC189228vn.A02;
        MigColorScheme migColorScheme = this.A01;
        InterfaceC90084Ig interfaceC90084Ig = this.A09;
        InterfaceC22044Aeg interfaceC22044Aeg = this.A04;
        boolean z2 = this.A0D;
        C46F c46f = this.A05;
        InterfaceC21904AcO interfaceC21904AcO = this.A06;
        InterfaceC22189AhI interfaceC22189AhI = this.A0A;
        C08Q c08q = this.A0C;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) it2.next();
            C24750yX.A0F(abstractC187088rA);
            arrayListA1R.add(new C131016Ek(abstractC187088rA, c131016Ek.A01));
        }
        C199659cB c199659cB = this.A03;
        int dimensionPixelSize = C18N.A0F(contextA00).getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        C21845AbK c21845AbK = C21845AbK.A00;
        C24750yX.A0G(str, 2);
        AbstractC165617oR.A1X(arrayListA0t, 4, interfaceC21904AcO);
        C188308uH c188308uH = new C188308uH();
        c188308uH.A03 = fbUserSession;
        c188308uH.A0I = str;
        c188308uH.A0J = str2;
        c188308uH.A0K = arrayListA0t;
        c188308uH.A01 = iBMQ;
        c188308uH.A00 = iB5R;
        c188308uH.A0D = enumC189228vn;
        c188308uH.A05 = migColorScheme;
        c188308uH.A0O = c21845AbK;
        c188308uH.A0R = z2;
        c188308uH.A0C = interfaceC90084Ig;
        c188308uH.A07 = interfaceC22044Aeg;
        c188308uH.A0M = c187128rEA00;
        c188308uH.A09 = c46f;
        c188308uH.A0B = interfaceC21904AcO;
        c188308uH.A0E = interfaceC22189AhI;
        c188308uH.A0N = c21843AbI;
        c188308uH.A0P = c08q;
        c188308uH.A04 = c6ba;
        c188308uH.A0L = arrayListA1R;
        c188308uH.A06 = c199659cB;
        c188308uH.A02 = dimensionPixelSize;
        c188308uH.A08 = null;
        c188308uH.A0A = null;
        c188308uH.A0F = null;
        c188308uH.A0G = null;
        c188308uH.A0Q = zA0U;
        c188308uH.A0H = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c188308uH;
    }
}
