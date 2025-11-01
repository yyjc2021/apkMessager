package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class NPK {
    public C48141MuT A00;
    public boolean A01;
    public final C0M4 A02 = AbstractC36436HSr.A0Y();
    public final C0M4 A03;

    public NPK() {
        C271818c c271818cA0F = AbstractC93744aC.A0F();
        this.A03 = c271818cA0F;
        this.A00 = new C48141MuT();
        this.A01 = C18N.A1W((FbSharedPreferences) c271818cA0F.get(), AbstractC37941kT.A0A);
    }

    public static C62112rg A00(NPK npk) {
        return C1NF.A00((C1NF) ((InterfaceC12540aG) npk.A02.get()), C1OD.A04, "msgr_account_login_flow");
    }

    public static C62112rg A01(NPK npk) {
        return C1NF.A00((C1NF) ((InterfaceC12540aG) npk.A02.get()), C1OD.A02, "msgr_account_login_flow");
    }

    public static HashMap A02(CharSequence charSequence) {
        HashMap map = new HashMap();
        if (!AbstractC29281Ij.A0A(charSequence)) {
            map.put(NHM.A00(C0RG.A15), charSequence);
        }
        return map;
    }

    public static void A03(AbstractC46194Lt4 abstractC46194Lt4, EnumC46611MHt enumC46611MHt, NPK npk) {
        npk.A0N(enumC46611MHt, abstractC46194Lt4.A01, abstractC46194Lt4.A00, abstractC46194Lt4.A03, abstractC46194Lt4.A02);
    }

    public static void A04(C46178Lso c46178Lso, EnumC46611MHt enumC46611MHt, NPK npk, String str) {
        c46178Lso.requireContext();
        FbUserSession fbUserSession = c46178Lso.A00;
        AnonymousClass066.A00(fbUserSession);
        npk.A06(fbUserSession, enumC46611MHt, str);
    }

    public static void A05(NPK npk, AbstractMap abstractMap) {
        if (npk.A01) {
            abstractMap.put(NHM.A00(C0RG.A0D), ConstantsKt.CAMERA_ID_BACK);
        }
    }

    public void A06(FbUserSession fbUserSession, EnumC46611MHt enumC46611MHt, String str) throws InterruptedException {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            HashMap mapA02 = A02(str);
            C36264HLp c36264HLp = (C36264HLp) C1C7.A04(fbUserSession, 99082);
            CallerContext.A0B("AcccountLoginLogger");
            c36264HLp.A01();
            try {
                TimeUnit.SECONDS.sleep(1L);
            } catch (InterruptedException unused) {
            }
            CallerContext.A0B("AcccountLoginLogger");
            mapA02.put(NHM.A00(C0RG.A1G), HTX.A00(((AbstractC30205ECy) c36264HLp).A01 ? C0RG.A0u : C0RG.A15));
            AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, mapA02);
        }
    }

    public void A07(EnumC46611MHt enumC46611MHt) {
        C62112rg c62112rgA01 = A01(this);
        if (c62112rgA01.isSampled()) {
            if (this.A01) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put(NHM.A00(C0RG.A0D), ConstantsKt.CAMERA_ID_BACK);
                AbstractC22352AkD.A1D(c62112rgA01, enumC46611MHt.name);
                c62112rgA01.A6Z("extra", mapA0w);
            } else {
                AbstractC22352AkD.A1D(c62112rgA01, enumC46611MHt.name);
            }
            c62112rgA01.Beo();
        }
    }

    public void A08(EnumC46611MHt enumC46611MHt) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, enumC46611MHt.name);
        }
    }

    public void A09(EnumC46611MHt enumC46611MHt) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            C0M4 c0m4 = this.A03;
            String strBGI = C18N.A0Q(c0m4).BGI(AbstractC37941kT.A04, "");
            if (!AbstractC29281Ij.A0A(strBGI)) {
                NHM.A01(C0RG.A1O, strBGI, mapA0w);
            }
            String strBGI2 = C18N.A0Q(c0m4).BGI(AbstractC37941kT.A06, "");
            if (!AbstractC29281Ij.A0A(strBGI2)) {
                NHM.A01(C0RG.A02, strBGI2, mapA0w);
            }
            String strA0Z = enumC46611MHt.name;
            String strBGI3 = C18N.A0Q(c0m4).BGI(AbstractC37941kT.A05, "");
            if (!strBGI3.equals("") && (strBGI3.equals("switcher_first_impression") || strBGI3.equals("switcher_second_impression"))) {
                strA0Z = AbstractC10760Rg.A0Z("non_password_saved_", strA0Z);
            }
            AbstractC44813L6s.A0z(c62112rgA00, strA0Z, mapA0w);
        }
    }

    public void A0A(EnumC46611MHt enumC46611MHt) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, enumC46611MHt.name);
        }
    }

    public void A0B(EnumC46611MHt enumC46611MHt) {
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, AbstractC93734aB.A0J(this.A02), "msgr_account_login_flow");
        if (c62112rgA0K.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA0K, enumC46611MHt.name);
        }
    }

    public void A0C(EnumC46611MHt enumC46611MHt) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, enumC46611MHt.name);
        }
    }

    public void A0D(EnumC46611MHt enumC46611MHt, String str) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, A02(str));
        }
    }

    public void A0E(EnumC46611MHt enumC46611MHt, String str) {
        C62112rg c62112rgA01 = A01(this);
        if (c62112rgA01.isSampled()) {
            String strA0Z = enumC46611MHt.name;
            if (str != null) {
                strA0Z = AbstractC10760Rg.A0Z(str, strA0Z);
            }
            if (this.A01) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put(NHM.A00(C0RG.A0D), ConstantsKt.CAMERA_ID_BACK);
                AbstractC22352AkD.A1D(c62112rgA01, strA0Z);
                c62112rgA01.A6Z("extra", mapA0w);
            } else {
                AbstractC22352AkD.A1D(c62112rgA01, strA0Z);
            }
            c62112rgA01.Beo();
        }
    }

    public void A0F(EnumC46611MHt enumC46611MHt, String str) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            if (str == null) {
                str = "";
            }
            AbstractC44811L6q.A0x(c62112rgA00, AbstractC10760Rg.A0Z(str, enumC46611MHt.name));
        }
    }

    public void A0G(EnumC46611MHt enumC46611MHt, String str) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            if (str != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                NHM.A01(C0RG.A15, str, mapA0w);
                c62112rgA00.A6Z("extra", mapA0w);
            }
            AbstractC44811L6q.A0x(c62112rgA00, enumC46611MHt.name);
        }
    }

    public void A0H(EnumC46611MHt enumC46611MHt, String str) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, A02(str));
        }
    }

    public void A0I(EnumC46611MHt enumC46611MHt, String str) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, AbstractC10760Rg.A0Z(str, enumC46611MHt.name));
        }
    }

    public void A0J(EnumC46611MHt enumC46611MHt, String str) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, A02(str));
        }
    }

    public void A0K(EnumC46611MHt enumC46611MHt, String str, int i, boolean z) {
        C62112rg c62112rgA01 = A01(this);
        if (c62112rgA01.isSampled()) {
            String strA0Z = enumC46611MHt.name;
            if (str != null) {
                strA0Z = AbstractC10760Rg.A0Z(str, strA0Z);
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC44810L6p.A1O(NHM.A00(C0RG.A0P), mapA0w, z);
            NHM.A02(C0RG.A0Q, mapA0w, i);
            A05(this, mapA0w);
            AbstractC44813L6s.A0z(c62112rgA01, strA0Z, mapA0w);
        }
    }

    public void A0L(EnumC46611MHt enumC46611MHt, String str, String str2) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            HashMap mapA02 = A02(str2);
            String strA0Z = enumC46611MHt.name;
            if (str != null) {
                strA0Z = AbstractC10760Rg.A0Z(str, strA0Z);
            }
            AbstractC44813L6s.A0z(c62112rgA00, strA0Z, mapA02);
        }
    }

    public void A0M(EnumC46611MHt enumC46611MHt, String str, String str2) {
        C62112rg c62112rgA01 = A01(this);
        if (c62112rgA01.isSampled()) {
            String strA0Z = enumC46611MHt.name;
            if (str2 != null) {
                strA0Z = AbstractC10760Rg.A0Z(str2, strA0Z);
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            String strA00 = NHM.A00(C0RG.A0R);
            if (str == null) {
                str = "";
            }
            mapA0w.put(strA00, str);
            A05(this, mapA0w);
            AbstractC44813L6s.A0z(c62112rgA01, strA0Z, mapA0w);
        }
    }

    public void A0N(EnumC46611MHt enumC46611MHt, String str, String str2, String str3, String str4) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            if (!AbstractC29281Ij.A0A(str)) {
                mapA0w.put(NHM.A00(C0RG.A0G), str.toLowerCase(Locale.ENGLISH));
            }
            if (!AbstractC29281Ij.A0A(str4)) {
                NHM.A01(C0RG.A0H, str4, mapA0w);
            }
            if (!AbstractC29281Ij.A0A(str3)) {
                NHM.A01(C0RG.A03, str3, mapA0w);
            }
            if (!AbstractC29281Ij.A0A(str2)) {
                mapA0w.put(NHM.A00(C0RG.A0F), str2.toLowerCase(Locale.ENGLISH));
            }
            A05(this, mapA0w);
            AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, mapA0w);
        }
    }

    public void A0O(EnumC46611MHt enumC46611MHt, Map map) {
        C62112rg c62112rgA00 = A00(this);
        if (this.A01) {
            map.put(NHM.A00(C0RG.A0D), ConstantsKt.CAMERA_ID_BACK);
        }
        if (c62112rgA00.isSampled()) {
            boolean zIsEmpty = map.isEmpty();
            AbstractC22352AkD.A1D(c62112rgA00, enumC46611MHt.name);
            if (!zIsEmpty) {
                c62112rgA00.A6Z("extra", map);
            }
            c62112rgA00.Beo();
        }
    }

    public void A0P(String str, int i, int i2) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            NHM.A02(C0RG.A00, mapA0w, i);
            NHM.A02(C0RG.A0M, mapA0w, i2);
            if (!str.equals("")) {
                NHM.A01(C0RG.A0O, str, mapA0w);
            }
            AbstractC44813L6s.A0z(c62112rgA00, EnumC46611MHt.A31.name, mapA0w);
        }
    }

    public void A0Q(String str, String str2, int i) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            NHM.A01(C0RG.A0g, str, mapA0w);
            AbstractC44810L6p.A1O(NHM.A00(C0RG.A0h), mapA0w, true);
            NHM.A01(C0RG.A0k, str2, mapA0w);
            NHM.A02(C0RG.A0i, mapA0w, i);
            AbstractC44813L6s.A0z(c62112rgA00, EnumC46611MHt.A2p.name, mapA0w);
        }
    }

    public void A0R(boolean z) {
        C62112rg c62112rgA00 = A00(this);
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC44810L6p.A1O(C18M.A00(90), mapA0w, z);
            String strA00 = NHM.A00(C0RG.A00);
            C48141MuT c48141MuT = this.A00;
            AbstractC44810L6p.A1M(strA00, mapA0w, c48141MuT.A01);
            AbstractC44810L6p.A1M(NHM.A00(C0RG.A0L), mapA0w, c48141MuT.A00);
            HashSet hashSet = c48141MuT.A03;
            HashSet hashSet2 = c48141MuT.A04;
            hashSet.removeAll(hashSet2);
            hashSet.remove(c48141MuT.A02);
            hashSet2.remove(c48141MuT.A02);
            AbstractC44810L6p.A1M(NHM.A00(C0RG.A0a), mapA0w, c48141MuT.A02 == null ? 0 : 1);
            AbstractC44810L6p.A1M(NHM.A00(C0RG.A0c), mapA0w, hashSet.size());
            AbstractC44810L6p.A1M(NHM.A00(C0RG.A0b), mapA0w, hashSet2.size());
            String strA002 = NHM.A00(C0RG.A0d);
            String str = c48141MuT.A02;
            String strReplaceAll = StrictModeDI.empty;
            if (str == null) {
                str = StrictModeDI.empty;
            }
            mapA0w.put(strA002, str);
            mapA0w.put(NHM.A00(C0RG.A0f), hashSet.isEmpty() ? StrictModeDI.empty : hashSet.toString().replaceAll("\\[|\\]|\\s", ""));
            String strA003 = NHM.A00(C0RG.A0e);
            if (!hashSet2.isEmpty()) {
                strReplaceAll = hashSet2.toString().replaceAll("\\[|\\]|\\s", "");
            }
            mapA0w.put(strA003, strReplaceAll);
            AbstractC44813L6s.A0z(c62112rgA00, EnumC46611MHt.A33.name, mapA0w);
        }
    }
}
