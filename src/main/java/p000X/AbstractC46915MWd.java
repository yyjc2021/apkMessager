package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: X.MWd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46915MWd {
    public InterfaceC12750aj A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Fragment A00(Bundle bundle, String str) {
        Fragment llg;
        Fragment lln;
        if (!(this instanceof M7D)) {
            C24750yX.A0G(str, 0);
            int iHashCode = str.hashCode();
            if (iHashCode == -1133036289) {
                if (str.equals("web_view_fragment")) {
                    llg = new LLG();
                    llg.setArguments(bundle);
                    return llg;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("{ECPFragmentFactory} Fragment is not found for identifier => ");
                sbA0k.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k);
            }
            if (iHashCode == 1056651425) {
                if (str.equals("paypal_consent_fragment")) {
                    llg = new LLJ();
                    llg.setArguments(bundle);
                    return llg;
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("{ECPFragmentFactory} Fragment is not found for identifier => ");
                sbA0k2.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k2);
            }
            if (iHashCode == 1606386969 && str.equals("blank_bottom_sheet_fragment")) {
                if (bundle == null) {
                    throw AnonymousClass001.A0O();
                }
                llg = new MDS();
                llg.setArguments(bundle);
                return llg;
            }
            StringBuilder sbA0k22 = AnonymousClass001.A0k();
            sbA0k22.append("{ECPFragmentFactory} Fragment is not found for identifier => ");
            sbA0k22.append(str);
            throw AnonymousClass002.A05(bundle, " with args => ", sbA0k22);
        }
        switch (str.hashCode()) {
            case -1551779224:
                if (str.equals("AUTH_THREE_DS_WEB_VIEW")) {
                    lln = new LLG();
                    break;
                }
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k3.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k3);
            case -1328154499:
                if (str.equals("PIN_RESET_BY_CVV_PAYPAL")) {
                    lln = new LLM();
                    break;
                }
                StringBuilder sbA0k32 = AnonymousClass001.A0k();
                sbA0k32.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k32.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k32);
            case -1209059961:
                if (str.equals("AUTH_WEB_VIEW")) {
                    lln = new LLL();
                    break;
                }
                StringBuilder sbA0k322 = AnonymousClass001.A0k();
                sbA0k322.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k322.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k322);
            case -829105116:
                if (str.equals("PIN_BIO_SETTINGS")) {
                    lln = new LLE();
                    break;
                }
                StringBuilder sbA0k3222 = AnonymousClass001.A0k();
                sbA0k3222.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k3222.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k3222);
            case -210415936:
                if (str.equals("AUTH_EDIT_TEXT_SCREEN")) {
                    lln = new LLI();
                    break;
                }
                StringBuilder sbA0k32222 = AnonymousClass001.A0k();
                sbA0k32222.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k32222.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k32222);
            case -17886736:
                if (str.equals("AUTH_USUP")) {
                    LLD lld = new LLD();
                    LLD.A00 = lld;
                    lld.setArguments(bundle);
                    LLD lld2 = LLD.A00;
                    if (lld2 != null) {
                        return lld2;
                    }
                    C24750yX.A0O("fragment");
                    throw C0RU.createAndThrow();
                }
                StringBuilder sbA0k322222 = AnonymousClass001.A0k();
                sbA0k322222.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k322222.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k322222);
            case 642267786:
                if (str.equals("AUTH_CONTAINER")) {
                    lln = new LLC();
                    break;
                }
                StringBuilder sbA0k3222222 = AnonymousClass001.A0k();
                sbA0k3222222.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k3222222.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k3222222);
            case 953556903:
                if (str.equals("AUTH_THREE_DS")) {
                    lln = new LLN();
                    break;
                }
                StringBuilder sbA0k32222222 = AnonymousClass001.A0k();
                sbA0k32222222.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k32222222.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k32222222);
            default:
                StringBuilder sbA0k322222222 = AnonymousClass001.A0k();
                sbA0k322222222.append("{FBPayAuthFragmentFactory} Fragment is not found for identifier => ");
                sbA0k322222222.append(str);
                throw AnonymousClass002.A05(bundle, " with args => ", sbA0k322222222);
        }
        lln.setArguments(bundle);
        return lln;
    }
}
