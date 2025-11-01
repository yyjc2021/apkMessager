package p000X;

import java.io.File;
import java.util.Locale;

/* renamed from: X.2dN */
/* loaded from: classes2.dex */
public final class C55162dN {
    public File A00;
    public String A01;
    public Locale A02;
    public final C0M4 A09 = new C271818c(65599);
    public final C0M4 A03 = new C271818c(16880);
    public final C0M4 A04 = new C271818c(16422);
    public final C0M4 A05 = new C271818c(67276);
    public final C0M4 A08 = new C271818c(164023);
    public final C0M4 A06 = new C271818c(68427);
    public final C0M4 A07 = new C271818c(164022);

    public File A00(Locale locale) {
        if (!locale.equals(this.A02)) {
            this.A02 = locale;
            this.A01 = null;
            this.A00 = null;
        }
        File fileA01 = this.A00;
        if (fileA01 == null) {
            fileA01 = ((C02I) this.A09.get()).A01(A02(locale));
            this.A00 = fileA01;
        }
        if (fileA01 == null || !fileA01.exists()) {
            return null;
        }
        return this.A00;
    }

    public File A01(Locale locale, int i, boolean z, boolean z2) throws Exception {
        Exception exc;
        String strA02 = A02(locale);
        if (z || !z2) {
            C2pS c2pS = new C2pS((C60842pM) this.A03.get(), EnumC60882pR.A04);
            c2pS.A01(strA02);
            C60942pY c60942pYA00 = c2pS.A00();
            c60942pYA00.A06(new InterfaceC75983eJ() { // from class: X.3U1
                @Override // p000X.InterfaceC75983eJ
                public void Bwb(C60942pY c60942pY) {
                    C18960nH.A0E("i18n_VoltronFbtLanguagePackClient", (c60942pY.A09() && c60942pY.A04() != null && ((C60962pa) c60942pY.A04()).A04) ? "downloadModule success" : "downloadModule failed");
                }
            }, C18N.A14(this.A04));
            try {
                AnonymousClass517.A01(c60942pYA00, i * 1000);
                if (!c60942pYA00.A08()) {
                    throw AnonymousClass001.A0T("Time out when downloading the voltron module");
                }
                if (c60942pYA00.A03() != null) {
                    throw c60942pYA00.A03();
                }
                C60962pa c60962pa = (C60962pa) c60942pYA00.A04();
                if (c60962pa != null) {
                    Throwable th = c60962pa.A02;
                    if (th != null) {
                        throw AnonymousClass001.A0U(th);
                    }
                    if (!c60962pa.A04) {
                        throw AbstractC10760Rg.A06("The result of executing downloading voltron module task is unsuccessful. Voltron Download Code is ", String.valueOf(c60962pa.A00));
                    }
                }
            } catch (InterruptedException e) {
                C18960nH.A0H("i18n_VoltronFbtLanguagePackClient", "InterruptedException happened when executing download module task", e);
                throw e;
            }
        } else {
            C3BA c3ba = (C3BA) this.A08.get();
            C24750yX.A0G(strA02, 0);
            if (!AbstractC066707j.A1W(strA02)) {
                throw new C682239b(AbstractC10760Rg.A0Z("Unknown i18n module name received: ", strA02));
            }
            C60942pY c60942pYA04 = c3ba.A00.A04(new C3L3(EnumC60882pR.A04, C18N.A13(strA02)));
            c60942pYA04.A06(new InterfaceC75983eJ() { // from class: X.3U7
                @Override // p000X.InterfaceC75983eJ
                public final void Bwb(C60942pY c60942pY) {
                    C24750yX.A0G(c60942pY, 0);
                    C3JS c3js = (C3JS) c60942pY.A04();
                    C18960nH.A0E("i18n_VoltronFbtLanguagePackSideLoader", (c60942pY.A09() && c3js != null && c3js.A00 == 1) ? "voltron sideload success" : "voltron sideload failed");
                }
            }, c3ba.A01);
            try {
                AnonymousClass517.A01(c60942pYA04, i * 1000);
                if (!c60942pYA04.A08()) {
                    throw AnonymousClass001.A0T("Time out when downloading the voltron module");
                }
                if (c60942pYA04.A03() != null) {
                    throw new C682239b(c60942pYA04.A03());
                }
                C3JS c3js = (C3JS) c60942pYA04.A04();
                if (c3js != null && (exc = c3js.A01) != null) {
                    throw new C682239b(exc);
                }
            } catch (InterruptedException e2) {
                C18960nH.A0H("i18n_VoltronFbtLanguagePackSideLoader", "InterruptedException happened when executing download module task", e2);
                throw new C682239b(e2);
            }
        }
        File fileA00 = A00(locale);
        if (fileA00 != null) {
            ((C55182dP) this.A06.get()).A00(locale.toString(), AbstractC55172dO.A00(fileA00), false);
            return fileA00;
        }
        C55182dP c55182dP = (C55182dP) this.A06.get();
        String string = locale.toString();
        C24750yX.A0G(string, 0);
        C28051Cd c28051CdA0K = C18O.A0K(c55182dP.A01, string);
        C48c c48cA0A = C273418w.A0A(c55182dP.A00);
        c48cA0A.Co4(c28051CdA0K);
        c48cA0A.commit();
        throw AnonymousClass001.A0T("The voltron module file doesn't actually exist locally after downloading.");
    }

    public String A02(Locale locale) {
        if (!locale.equals(this.A02)) {
            this.A02 = locale;
            this.A01 = null;
            this.A00 = null;
        }
        String str = this.A01;
        if (str != null) {
            return str;
        }
        String strA0Z = AbstractC10760Rg.A0Z("i18n_", AbstractC33061bF.A02(locale));
        this.A01 = strA0Z;
        return strA0Z;
    }
}
