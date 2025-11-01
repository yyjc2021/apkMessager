package p000X;

import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.AxD */
/* loaded from: classes6.dex */
public final class C23106AxD extends AndroidViewModel {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public CXm A03;
    public CV6 A04;
    public C26470Ce5 A05;
    public List A06;
    public List A07;
    public C0K4 A08;
    public C0WC A09;
    public C0WC A0A;

    public static final C22571Anq A00(C23106AxD c23106AxD) {
        List list = c23106AxD.A07;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            arrayListA1R.add(((BTS) ((D96) obj).A04.getValue()).A01);
            i = i2;
        }
        return new C22571Anq((List) arrayListA1R, 16);
    }

    public static final List A01(C23106AxD c23106AxD) {
        C0WC c0wc = c23106AxD.A0A;
        switch (((CLL) c0wc.getValue()).ordinal()) {
            case 0:
            case 1:
            case 2:
                return (List) ((C03R) c23106AxD.A09.getValue()).first;
            case 3:
            case 4:
            case 5:
            case 6:
                List list = (List) ((Map) ((C03R) c23106AxD.A09.getValue()).second).get(c0wc.getValue());
                return list == null ? C17700kr.A00 : list;
            default:
                throw C18N.A16();
        }
    }

    public final void A02() {
        D96 d96A00 = this.A03.A00((CLL) this.A0A.getValue());
        if (d96A00 instanceof C5K) {
            C5K c5k = (C5K) d96A00;
            ((C27559CxY) C273418w.A0D(c5k.A04)).A01(c5k.A00, AbstractC22356AkH.A13(c5k.A01), false);
        } else if ((d96A00 instanceof C5L) && BTS.A00(d96A00.A04).A06) {
            C29414DsF c29414DsF = C29414DsF.A00;
            C24750yX.A0G(c29414DsF, 0);
            d96A00.A06 = false;
            d96A00.A04(c29414DsF);
            d96A00.A03(new BSb(null, null, C17700kr.A00, 2044, true, false, false, false, false));
        }
        if (((C34841eo) C273418w.A0D(this.A01)).A06(this.A00)) {
            CV6 cv6 = this.A04;
            HP2 hp2 = (HP2) C273418w.A0D(cv6.A02);
            EnumC476227t enumC476227t = EnumC476227t.A02;
            hp2.DC7(cv6.A01, cv6.A03, enumC476227t);
        }
    }

    public final void A03(CLL cll) {
        C24750yX.A0G(cll, 0);
        D96 d96A00 = this.A03.A00(cll);
        synchronized (d96A00) {
            if (!d96A00.A05) {
                if (d96A00 instanceof C5J) {
                    C5J c5j = (C5J) d96A00;
                    C477828k c477828k = (C477828k) C273418w.A0D(c5j.A02);
                    DNG dng = c5j.A04;
                    C24750yX.A0G(dng, 0);
                    c477828k.A09.add(dng);
                } else if (d96A00 instanceof C5L) {
                    C5L c5l = (C5L) d96A00;
                    C22589Ao8.A09(c5l, AbstractC43061un.A00(c5l.A07, ((D96) c5l).A00), 32);
                }
                d96A00.A05 = true;
            }
        }
        C22490AmU c22490AmU = new C22490AmU(22, this, cll);
        d96A00.A06 = false;
        d96A00.A04(c22490AmU);
        while (!AbstractC22355AkG.A1a(cll, this.A0A)) {
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        for (D96 d96 : this.A07) {
            d96.A06 = true;
            if (!(d96 instanceof C5J)) {
                if (d96 instanceof C5L) {
                    C5L c5l = (C5L) d96;
                    c5l.A00 = null;
                    c5l.A03 = false;
                    c5l.A02 = false;
                    c5l.A0D.clear();
                    c5l.A0E.clear();
                    c5l.A03(new BSb(null, null, C17700kr.A00, 2044, true, false, false, false, false));
                } else {
                    d96.A03(new BSb(null, null, C17700kr.A00, 2044, true, false, false, false, false));
                }
            }
        }
    }
}
