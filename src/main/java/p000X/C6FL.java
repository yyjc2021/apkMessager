package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.CQLResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.6FL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6FL implements InterfaceC165077nI {
    public final List A00;
    public final FbUserSession A01;
    public final Map A02;

    public C6FL(FbUserSession fbUserSession, SJQ sjq, SJQ sjq2) throws Throwable {
        Map mapA0E;
        this.A01 = fbUserSession;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iA04 = C18N.A04(sjq);
        for (int i = 0; i < iA04; i++) {
            byte[] blob = sjq.mResultSet.getBlob(i, 4);
            PT4 pt4 = PT4.A00;
            C24750yX.A0C(AbstractC51992PRh.A02(pt4, blob));
            CQLResultSet childResultSet = sjq.mResultSet.getChildResultSet(i, 5);
            C24750yX.A0C(AbstractC93734aB.A16(sjq, i, 0));
            String strA16 = AbstractC93734aB.A16(sjq, i, 1);
            C24750yX.A0C(strA16);
            String strA162 = AbstractC93734aB.A16(sjq, i, 2);
            C24750yX.A0C(strA162);
            long j = sjq.mResultSet.getLong(i, 3);
            RKS rks = RKS.A00;
            byte[] bArrA04 = rks.A04();
            PT2 pt2 = PT2.A00;
            AbstractC51992PRh.A02(pt2, bArrA04);
            C52025PSz c52025PSz = C52025PSz.A00;
            PT1 pt1 = PT1.A00;
            C52019PSt c52019PSt = (C52019PSt) AbstractC51992PRh.A01(PT5.A01.A00, C52019PSt.A00);
            C52009PSj c52009PSj = C52009PSj.A00;
            C52001PSb c52001PSb = C52001PSb.A00;
            PTB ptb = PTB.A03;
            int count = childResultSet.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                AbstractC51992PRh.A02(pt4, childResultSet.getBlob(i2, 5));
                AbstractC51992PRh.A02(pt2, rks.A04());
                C18960nH.A0F("ProtobufMessage", AbstractC10760Rg.A0Z("Unsupported supplement: ", "SUBPROTOCOL_NOT_SET"));
            }
            PT8 pt8 = PT8.A01;
            C24750yX.A0C(pt8);
            PT3 pt3 = PT3.A00;
            C24750yX.A0C(pt3);
            C52024PSy c52024PSy = C52024PSy.A00;
            A01(c52019PSt);
            C24750yX.A0G(c52019PSt, 1);
            C7JG c7jg = new C7JG();
            c7jg.A01 = c52019PSt;
            c7jg.A02 = pt8;
            c7jg.A03 = pt3;
            c7jg.A06 = strA16;
            c7jg.A04 = strA162;
            c7jg.A00 = j;
            c7jg.A05 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(c7jg);
        }
        this.A00 = arrayListA0t;
        if (sjq2 != null) {
            mapA0E = C18N.A10();
            int iA042 = C18N.A04(sjq2);
            for (int i3 = 0; i3 < iA042; i3++) {
                C24750yX.A0C(AbstractC51992PRh.A02(PT4.A00, sjq2.mResultSet.getBlob(i3, 4)));
                C24750yX.A0C(sjq2.mResultSet.getString(i3, 0));
                String strA163 = AbstractC93734aB.A16(sjq2, i3, 1);
                C24750yX.A0C(strA163);
                String strA164 = AbstractC93734aB.A16(sjq2, i3, 2);
                C24750yX.A0C(strA164);
                long j2 = sjq2.mResultSet.getLong(i3, 3);
                AbstractC51992PRh.A02(PT2.A00, RKS.A00.A04());
                C52025PSz c52025PSz2 = C52025PSz.A00;
                PT1 pt12 = PT1.A00;
                C52019PSt c52019PSt2 = (C52019PSt) AbstractC51992PRh.A01(PT5.A01.A00, C52019PSt.A00);
                C24750yX.A0F(c52019PSt2);
                PT8 pt82 = PT8.A01;
                C24750yX.A0C(pt82);
                PT3 pt32 = PT3.A00;
                C24750yX.A0C(pt32);
                C52024PSy c52024PSy2 = C52024PSy.A00;
                A01(c52019PSt2);
                C24750yX.A0G(c52019PSt2, 1);
                C7JG c7jg2 = new C7JG();
                c7jg2.A01 = c52019PSt2;
                c7jg2.A02 = pt82;
                c7jg2.A03 = pt32;
                c7jg2.A06 = strA163;
                c7jg2.A04 = strA164;
                c7jg2.A00 = j2;
                c7jg2.A05 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA0E.put(strA163, c7jg2);
            }
        } else {
            mapA0E = C05A.A0E();
        }
        this.A02 = mapA0E;
    }

    public static C7JG A00(C6FL c6fl, int i) {
        return (C7JG) c6fl.A00.get(i);
    }

    public static final void A01(C52019PSt c52019PSt) {
        C24750yX.A0G(c52019PSt, 0);
        C52009PSj c52009PSj = C52009PSj.A00;
        C52001PSb c52001PSb = C52001PSb.A00;
    }

    @Override // p000X.InterfaceC165077nI
    public String AXK(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer AYD(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer AYE(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long AYF(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String AYG(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String AYH(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String AYI(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String AYJ(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public int AaK(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public String AcG(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public int Akz(int i) {
        this.A00.get(i);
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Apd(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Ape(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Apf(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long Aq9(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Aqg(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Aqj(int i) {
        return 2;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Arr(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long Awl(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long Awn(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Axe(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Axf(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Ayr(int i) {
        this.A00.get(i);
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Ays(int i) {
        this.A00.get(i);
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Ayt(int i) {
        this.A00.get(i);
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String Ayv(int i) {
        this.A00.get(i);
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public int AzB(int i) {
        return BcD(i) ? 1 : 0;
    }

    @Override // p000X.InterfaceC165077nI
    public int AzC(int i) {
        BcD(i);
        C24750yX.A0G(A00(this, i).A01, 0);
        C52009PSj c52009PSj = C52009PSj.A00;
        C52001PSb c52001PSb = C52001PSb.A00;
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public int AzH(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public int AzI(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public Long AzK(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String AzS(int i) {
        return A00(this, i).A06;
    }

    @Override // p000X.InterfaceC165077nI
    public int Aza(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public int Azp(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public int Azs(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Azt(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String B31(int i) {
        return A00(this, i).A04;
    }

    @Override // p000X.InterfaceC165077nI
    public Long B5k(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public int B6m(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public long B7R(int i) {
        return A00(this, i).A00;
    }

    @Override // p000X.InterfaceC165077nI
    public InterfaceC113135Si B8u(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String B9v(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long B9w(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer B9x(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long B9y(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer B9z(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BA0(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BA1(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BA2(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BA3(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BA4(int i) {
        Map map = this.A02;
        String strBA8 = BA8(i);
        if (strBA8 == null) {
            strBA8 = "";
        }
        C7JG c7jg = (C7JG) map.get(strBA8);
        if (c7jg != null) {
            A01(c7jg.A01);
        }
        this.A00.get(i);
        C52009PSj c52009PSj = C52009PSj.A00;
        C52001PSb c52001PSb = C52001PSb.A00;
        return AbstractC10760Rg.A0Z("unsupported content case: ", "CONTENT_NOT_SET");
    }

    @Override // p000X.InterfaceC165077nI
    public int BA5(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC165077nI
    public String BA6(int i) {
        if (A00(this, i).A05 != null) {
            return "[UserA] replied to [UserB]";
        }
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long BA7(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BA8(int i) {
        String str = A00(this, i).A05;
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BA9(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BAA(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BAB(int i) {
        return A00(this, i).A05 != null ? 1 : null;
    }

    @Override // p000X.InterfaceC165077nI
    public Long BAC(int i) {
        if (A00(this, i).A05 == null) {
            return null;
        }
        Map map = this.A02;
        String strBA8 = BA8(i);
        if (strBA8 == null) {
            strBA8 = "";
        }
        C7JG c7jg = (C7JG) map.get(strBA8);
        if (c7jg == null || c7jg.A03 == null) {
            return null;
        }
        return C18O.A0c("");
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BAD(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public int BAE(int i) {
        return A00(this, i).A05 != null ? 1 : 0;
    }

    @Override // p000X.InterfaceC165077nI
    public Long BCS(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public int BCy(int i) {
        return 2;
    }

    @Override // p000X.InterfaceC165077nI
    public long BCz(int i) {
        this.A00.get(i);
        return Long.parseLong("");
    }

    @Override // p000X.InterfaceC165077nI
    public Long BFk(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BGf(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BIV(int i) {
        BcD(i);
        List list = this.A00;
        list.get(i);
        A01(((C7JG) list.get(i)).A01);
        C18960nH.A0F("ReverbMessageList", AbstractC10760Rg.A0V("No text for row: ", i));
        list.get(i);
        C52009PSj c52009PSj = C52009PSj.A00;
        C52001PSb c52001PSb = C52001PSb.A00;
        return AbstractC10760Rg.A0Z("unsupported content case: ", "CONTENT_NOT_SET");
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BIf(int i) {
        return AbstractC93734aB.A10();
    }

    @Override // p000X.InterfaceC165077nI
    public long BJp(int i) {
        return A00(this, i).A00;
    }

    @Override // p000X.InterfaceC165077nI
    public String BKu(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public String BKv(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BON(int i) {
        return null;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BV5(int i) {
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BWJ(int i) {
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BWK(int i) {
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BXo(int i) {
        this.A00.get(i);
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BZy(int i) {
        return BcD(i);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean Baa(int i) {
        Long lBAC = BAC(i);
        return lBAC != null && lBAC.longValue() == BCz(i);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BcD(int i) {
        this.A00.get(i);
        C52009PSj c52009PSj = C52009PSj.A00;
        PSY psy = PSY.A00;
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BcE(int i) {
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean D7u(int i) {
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean D7w(int i) {
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public boolean DLC(int i) {
        return false;
    }

    @Override // p000X.InterfaceC165077nI
    public int getCount() {
        return this.A00.size();
    }

    @Override // p000X.InterfaceC165077nI
    public String getName(int i) {
        return "dummy name";
    }
}
