package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1Fl */
/* loaded from: classes2.dex */
public final class C28601Fl {
    public C1G8 A00;
    public Long A01;
    public C65592y4 A02;
    public Boolean A03;
    public Boolean A04;
    public Boolean A05;
    public final Context A06;
    public final InterfaceC056402f A07;
    public final C273418w A08;
    public final C273418w A09 = C273318u.A00(65569);
    public final C273418w A0A;
    public final Object A0B;
    public final Set A0C;
    public final Object A0D;
    public final Object A0E;

    public C28601Fl() {
        Set setA02 = C272118f.A02(69);
        C24750yX.A0C(setA02);
        this.A0C = setA02;
        this.A0A = C273518x.A00(114698);
        this.A0B = new Object();
        this.A0D = new Object();
        this.A0E = new Object();
        this.A08 = C273518x.A00(65663);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = contextA00;
        this.A07 = ((C056302e) C272118f.A01(66309)).A00("default_phone_id");
    }

    public C1G8 A00() {
        C1G8 c1g8;
        C1G8 c1g82;
        synchronized (this) {
            c1g8 = this.A00;
            if (c1g8 == null) {
                InterfaceC056402f interfaceC056402f = this.A07;
                c1g8 = null;
                String string = interfaceC056402f.getString("phone_id", null);
                long j = interfaceC056402f.getLong("phone_id_ts", 0L);
                String string2 = interfaceC056402f.getString("origin", null);
                if (string != null && j != 0) {
                    c1g8 = new C1G8(string, j, string2);
                    this.A00 = c1g8;
                }
            }
        }
        if (c1g8 != null) {
            return c1g8;
        }
        if (!A07()) {
            return null;
        }
        C1G8 c1g83 = C1G8.A03;
        C24750yX.A0D(c1g83);
        A04(c1g83);
        synchronized (this) {
            c1g82 = this.A00;
        }
        return c1g82;
    }

    public final C65592y4 A01() {
        if (!A09()) {
            return null;
        }
        C0M4 c0m4 = this.A08.A00;
        String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(C1QN.A03);
        long jAxM = ((FbSharedPreferences) c0m4.get()).AxM(C1QN.A04, Long.MAX_VALUE);
        String strBGH2 = ((FbSharedPreferences) c0m4.get()).BGH(C1QN.A06);
        String strBGH3 = ((FbSharedPreferences) c0m4.get()).BGH(C1QN.A05);
        if (strBGH == null || strBGH.length() == 0 || strBGH2 == null || strBGH2.length() == 0 || strBGH3 == null || strBGH3.length() == 0 || jAxM == Long.MAX_VALUE) {
            return null;
        }
        return new C65592y4(strBGH, jAxM, strBGH2, strBGH3);
    }

    public synchronized C65592y4 A02() {
        C65592y4 c65592y4A01;
        c65592y4A01 = this.A02;
        if (c65592y4A01 == null) {
            C1BN.A09();
            c65592y4A01 = A01();
            this.A02 = c65592y4A01;
        }
        return c65592y4A01;
    }

    public String A03() {
        synchronized (this.A0B) {
            C1G8 c1g8A00 = A00();
            if (c1g8A00 == null) {
                return null;
            }
            return c1g8A00.A02;
        }
    }

    public void A04(C1G8 c1g8) {
        C24750yX.A0G(c1g8, 0);
        Integer num = C0RG.A01;
        synchronized (this) {
            if (C1G8.A03 == c1g8) {
                if (this.A00 != null) {
                    return;
                }
                C1QO c1qoA00 = C30851Pw.A00((C30851Pw) C273418w.A0D(this.A0A));
                String str = c1qoA00.A01;
                long j = c1qoA00.A00;
                String packageName = this.A06.getPackageName();
                if (TKT.A00().containsKey(packageName)) {
                    packageName = AnonymousClass001.A0c(packageName, TKT.A00());
                }
                c1g8 = new C1G8(str, j, packageName);
                num = C0RG.A00;
            }
            C06F c06fAQD = this.A07.AQD();
            c06fAQD.A0A("phone_id", c1g8.A01);
            c06fAQD.A09("phone_id_ts", c1g8.A00);
            c06fAQD.A0A("origin", c1g8.A02);
            c06fAQD.A05();
            C1G8 c1g82 = this.A00;
            this.A00 = c1g8;
            C1BN.A09();
            if (num == C0RG.A00) {
                ((C46D) C273418w.A0D(this.A09)).CcT(c1g82, c1g8, num, this.A06.getPackageName());
            }
            Iterator it = this.A0C.iterator();
            while (it.hasNext()) {
                ((C46D) it.next()).CcT(c1g82, c1g8, num, this.A06.getPackageName());
            }
        }
    }

    public synchronized void A05(C65592y4 c65592y4) {
        C24750yX.A0G(c65592y4, 0);
        this.A02 = c65592y4;
        C48c c48cEdit = ((FbSharedPreferences) this.A08.A00.get()).edit();
        c48cEdit.CkB(C1QN.A04, c65592y4.A00);
        c48cEdit.CkF(C1QN.A03, c65592y4.A03);
        c48cEdit.CkF(C1QN.A06, c65592y4.A02);
        c48cEdit.CkF(C1QN.A05, c65592y4.A01);
        c48cEdit.commit();
    }

    @NeverInline
    public void A06(boolean z) {
        synchronized (this.A0B) {
            this.A03 = Boolean.valueOf(z);
            C06F c06fAQD = this.A07.AQD();
            c06fAQD.A0C("phone_id_synced", z);
            c06fAQD.A05();
        }
    }

    public boolean A07() {
        boolean zBooleanValue;
        synchronized (this.A0B) {
            Boolean boolValueOf = this.A03;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(this.A07.getBoolean("phone_id_synced", false));
                this.A03 = boolValueOf;
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    public boolean A08() {
        boolean zBooleanValue;
        synchronized (this.A0D) {
            Boolean boolValueOf = this.A04;
            if (boolValueOf == null) {
                C1BN.A0C();
                boolean z = true;
                boolean zAc5 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342153358518911246L, true);
                boolean zA1P = C18P.A1P(66751);
                if (!zAc5 || !zA1P) {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
                this.A04 = boolValueOf;
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    public boolean A09() {
        boolean zBooleanValue;
        synchronized (this.A0E) {
            Boolean boolValueOf = this.A05;
            if (boolValueOf == null) {
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                boolValueOf = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342153358519107855L, true));
                this.A05 = boolValueOf;
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }
}
