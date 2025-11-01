package p000X;

import android.net.Uri;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5lm */
/* loaded from: classes4.dex */
public final class C120335lm {
    public final C100044lm A00 = (C100044lm) C272118f.A01(132571);

    public static final AbstractC89774Gq A00(String str) {
        String str2;
        switch (str.hashCode()) {
            case 10084:
                str2 = "\u2764";
                break;
            case 377643:
                str2 = "\u2764\ufe0f";
                break;
            case 1772464:
                if (str.equals("\u1f44d")) {
                    return AbstractC1285864c.A0J;
                }
                return null;
            case 1772515:
                if (str.equals("\u1f480")) {
                    return AbstractC1285864c.A0H;
                }
                return null;
            case 1772562:
                if (str.equals("\u1f4af")) {
                    return AbstractC1285864c.A0E;
                }
                return null;
            case 1772680:
                if (str.equals("\u1f525")) {
                    return AbstractC1285864c.A06;
                }
                return null;
            case 1772719:
                if (str.equals("\u1f92d")) {
                    return AbstractC1285864c.A01;
                }
                return null;
            case 1772901:
                if (str.equals("\u1f602")) {
                    return AbstractC1285864c.A05;
                }
                return null;
            case 1772905:
                if (str.equals("\u1f606")) {
                    return AbstractC1285864c.A0D;
                }
                return null;
            case 1772912:
                if (str.equals("\u1f60d")) {
                    return AbstractC1285864c.A0I;
                }
                return null;
            case 1772923:
                if (str.equals("\u1f618")) {
                    return AbstractC1285864c.A03;
                }
                return null;
            case 1772932:
                if (str.equals("\u1f621")) {
                    return AbstractC1285864c.A00;
                }
                return null;
            case 1772933:
                if (str.equals("\u1f622")) {
                    return AbstractC1285864c.A02;
                }
                return null;
            case 1772940:
                if (str.equals("\u1f629")) {
                    return AbstractC1285864c.A0P;
                }
                return null;
            case 1772944:
                if (str.equals("\u1f62d")) {
                    return AbstractC1285864c.A0F;
                }
                return null;
            case 1772945:
                if (str.equals("\u1f62e")) {
                    return AbstractC1285864c.A04;
                }
                return null;
            case 1772978:
                if (str.equals("\u1f64f")) {
                    return AbstractC1285864c.A07;
                }
                return null;
            case 1705111279:
                if (str.equals("\u1f44d\u1f3fb")) {
                    return AbstractC1285864c.A0K;
                }
                return null;
            case 1705111280:
                if (str.equals("\u1f44d\u1f3fc")) {
                    return AbstractC1285864c.A0L;
                }
                return null;
            case 1705111281:
                if (str.equals("\u1f44d\u1f3fd")) {
                    return AbstractC1285864c.A0M;
                }
                return null;
            case 1705111282:
                if (str.equals("\u1f44d\u1f3fe")) {
                    return AbstractC1285864c.A0N;
                }
                return null;
            case 1705111283:
                if (str.equals("\u1f44d\u1f3ff")) {
                    return AbstractC1285864c.A0O;
                }
                return null;
            case 1705605233:
                if (str.equals("\u1f64f\u1f3fb")) {
                    return AbstractC1285864c.A08;
                }
                return null;
            case 1705605234:
                if (str.equals("\u1f64f\u1f3fc")) {
                    return AbstractC1285864c.A09;
                }
                return null;
            case 1705605235:
                if (str.equals("\u1f64f\u1f3fd")) {
                    return AbstractC1285864c.A0A;
                }
                return null;
            case 1705605236:
                if (str.equals("\u1f64f\u1f3fe")) {
                    return AbstractC1285864c.A0B;
                }
                return null;
            case 1705605237:
                if (str.equals("\u1f64f\u1f3ff")) {
                    return AbstractC1285864c.A0C;
                }
                return null;
            default:
                return null;
        }
        if (str.equals(str2)) {
            return AbstractC1285864c.A0G;
        }
        return null;
    }

    public final Uri A01(String str, final Function1 function1) {
        File file;
        C24750yX.A0G(str, 1);
        AbstractC89774Gq abstractC89774GqA00 = A00(str);
        if (abstractC89774GqA00 == null || (file = (File) this.A00.A00(abstractC89774GqA00, C4G4.A01, new InterfaceC50455OTl() { // from class: X.6Fi
            @Override // p000X.InterfaceC50455OTl
            public /* bridge */ /* synthetic */ void C5Z(Object obj) {
                File file2 = (File) obj;
                C24750yX.A0G(file2, 0);
                Function1 function12 = function1;
                if (function12 != null) {
                    Uri uriFromFile = Uri.fromFile(file2);
                    C24750yX.A0C(uriFromFile);
                    function12.invoke(uriFromFile);
                }
            }
        }).A00()) == null) {
            return null;
        }
        return Uri.fromFile(file);
    }
}
