package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.91Z, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C91Z implements InterfaceC55903Rs5 {
    public int A00;
    public ImmutableMap A01;
    public ImmutableMap A02;
    public String A03;
    public String A04;
    public final Handler A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final AbstractC1919993c A0B;
    public final AbstractC191298zS A0C;
    public final Set A0D;

    public C91Z(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A07 = AbstractC165607oQ.A0S(fbUserSession);
        this.A0A = AbstractC165607oQ.A0T(fbUserSession);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66438);
        this.A02 = RegularImmutableMap.A03;
        this.A0D = new C0SN(0);
        this.A05 = AnonymousClass001.A09();
        this.A0C = new C1917191o(this, 0);
        this.A0B = new C193749Cl(this, 2);
    }

    public static final void A00(InterfaceC22164Ags interfaceC22164Ags, C91Z c91z, String str) {
        HT4 ht4;
        String strA0k;
        C53433QHc c53433QHc;
        c91z.A04 = str;
        ImmutableMap immutableMap = c91z.A01;
        if (((immutableMap == null || (c53433QHc = (C53433QHc) immutableMap.get(str)) == null || (strA0k = c53433QHc.A01) == null) && ((ht4 = (HT4) c91z.A02.get(str)) == null || (strA0k = ht4.A0k()) == null)) || strA0k.length() == 0) {
            return;
        }
        c91z.A01(interfaceC22164Ags, strA0k);
    }

    private final void A01(InterfaceC22164Ags interfaceC22164Ags, String str) {
        this.A00++;
        boolean z = ((C175558Hj) C273418w.A0D(this.A09)).A04() && !((C8Q7) C273418w.A0D(AbstractC29061Hl.A02(this.A06, 66476))).A00;
        if (interfaceC22164Ags != null) {
            interfaceC22164Ags.DAE(str, z);
            return;
        }
        Set set = this.A0D;
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22164Ags) it.next()).DAE(str, z);
            arrayListA1R.add(C0Es.A00);
        }
    }

    public void A02(InterfaceC22164Ags interfaceC22164Ags) {
        C24750yX.A0G(interfaceC22164Ags, 0);
        Set set = this.A0D;
        set.add(interfaceC22164Ags);
        if (set.size() == 1) {
            AbstractC165617oR.A0V(this.A07).A7U(this.A0C);
            AbstractC165627oS.A0O(this.A08).A09(this.A0B);
        }
        String str = this.A04;
        if (str != null) {
            this.A05.post(new ATV(interfaceC22164Ags, this, str));
        }
    }

    public void A03(InterfaceC22164Ags interfaceC22164Ags) {
        C24750yX.A0G(interfaceC22164Ags, 0);
        Set set = this.A0D;
        set.remove(interfaceC22164Ags);
        if (set.isEmpty()) {
            AbstractC165617oR.A0V(this.A07).CpX(this.A0C);
            AbstractC165627oS.A0O(this.A08).A0A(this.A0B);
        }
    }

    @Override // p000X.InterfaceC55903Rs5
    public void BSS() {
        this.A04 = null;
        Set set = this.A0D;
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22164Ags) it.next()).BSS();
            arrayListA1R.add(C0Es.A00);
        }
    }

    @Override // p000X.InterfaceC55903Rs5
    public void D6j(PfZ pfZ, List list) {
        boolean z;
        String str;
        C24750yX.A0G(pfZ, 0);
        if (pfZ == PfZ.None) {
            z = true;
            str = this.A03;
        } else {
            z = false;
            str = null;
        }
        Set set = this.A0D;
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22164Ags) it.next()).D6i(pfZ, str);
            arrayListA1R.add(C0Es.A00);
        }
        if (z) {
            this.A03 = null;
        }
    }

    @Override // p000X.InterfaceC55903Rs5
    public void DAF(String str) {
        C24750yX.A0G(str, 0);
        A00(null, this, str);
    }

    @Override // p000X.InterfaceC55903Rs5
    public void DAG(String str) {
        C24750yX.A0G(str, 0);
        A01(null, str);
    }
}
