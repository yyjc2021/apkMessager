package p000X;

import com.facebook.privacy.acs.VoprfRistretto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;

/* renamed from: X.42V, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42V {
    public C42Y A00;
    public final AbstractC57295Ski A01;
    public final C4Z0 A02;
    public final AbstractC56250Ryz A03;

    public C42V(final InterfaceC056402f interfaceC056402f, AbstractC57295Ski abstractC57295Ski, C4Z0 c4z0, final String str) {
        AbstractC56250Ryz abstractC56250Ryz;
        C24750yX.A0G(c4z0, 3);
        if (interfaceC056402f == null) {
            C91734Qb c91734Qb = new C91734Qb(str);
            c91734Qb.A00 = AnonymousClass001.A0w();
            abstractC56250Ryz = c91734Qb;
        } else {
            abstractC56250Ryz = new AbstractC56250Ryz(interfaceC056402f, str) { // from class: X.42W
                public final InterfaceC056402f A00;

                {
                    super(str);
                    this.A00 = interfaceC056402f;
                }

                @Override // p000X.AbstractC56250Ryz
                public String A04(String str2) {
                    return this.A00.getString(str2, "");
                }

                @Override // p000X.AbstractC56250Ryz
                public void A05() {
                    C06F c06fAQD = this.A00.AQD();
                    c06fAQD.A07(super.A00);
                    c06fAQD.A07(this.A01);
                    c06fAQD.A0E(1);
                }

                @Override // p000X.AbstractC56250Ryz
                public void A07(String str2, String str3) {
                    C06F c06fAQD = this.A00.AQD();
                    c06fAQD.A0A(str2, str3);
                    c06fAQD.A0E(1);
                }
            };
        }
        this.A03 = abstractC56250Ryz;
        this.A02 = c4z0;
        this.A01 = abstractC57295Ski;
        C42X c42x = new C42X(this);
        C42Y c42y = new C42Y();
        c42y.A04 = str;
        c42y.A03 = "";
        c42y.A01 = c42x;
        c42y.A02 = abstractC56250Ryz;
        c42y.A00 = new VoprfRistretto();
        this.A00 = c42y;
    }

    public final void A00(final InterfaceC60124U9c interfaceC60124U9c, byte[] bArr) throws C56843SYg {
        ArrayList arrayListA0t;
        C24750yX.A0G(bArr, 0);
        C42Y c42y = this.A00;
        C56313S0h c56313S0h = new C56313S0h(c42y, new InterfaceC60124U9c() { // from class: X.4Nc
            @Override // p000X.InterfaceC60124U9c
            public void CXw(C4T1 c4t1) {
                interfaceC60124U9c.CXw(c4t1);
            }

            @Override // p000X.InterfaceC60124U9c
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                this.A03.A05();
                interfaceC60124U9c.onFailure(th);
            }
        }, bArr);
        AbstractC56250Ryz abstractC56250Ryz = c42y.A02;
        synchronized (abstractC56250Ryz) {
            try {
                arrayListA0t = new ArrayList(AbstractC56250Ryz.A00(abstractC56250Ryz).values());
            } catch (JSONException unused) {
                arrayListA0t = AnonymousClass001.A0t();
            }
        }
        Iterator it = arrayListA0t.iterator();
        C57190SiM c57190SiM = null;
        while (it.hasNext()) {
            C57190SiM c57190SiM2 = (C57190SiM) it.next();
            if (System.currentTimeMillis() > c57190SiM2.A03) {
                String str = c57190SiM2.A05;
                synchronized (abstractC56250Ryz) {
                    C24750yX.A0G(str, 0);
                    try {
                        HashMap mapA00 = AbstractC56250Ryz.A00(abstractC56250Ryz);
                        mapA00.remove(str);
                        AbstractC56250Ryz.A02(abstractC56250Ryz, mapA00);
                    } catch (JSONException unused2) {
                        abstractC56250Ryz.A05();
                    }
                }
            } else if (c57190SiM == null) {
                c57190SiM = c57190SiM2;
            }
        }
        if (c57190SiM != null) {
            c56313S0h.A00(c57190SiM);
            return;
        }
        System.currentTimeMillis();
        C42X c42x = c42y.A01;
        String str2 = c42y.A04;
        String str3 = c42y.A03;
        C59132Tik c59132Tik = new C59132Tik(c56313S0h, c42y);
        C18O.A1K(str2, 0, str3);
        c42x.A00.A02.B89(c59132Tik, str2);
    }
}
