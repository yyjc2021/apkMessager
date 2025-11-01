package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class CZK {
    public FbUserSession A00;
    public C23J A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public CKL A09;
    public List A0A;

    public final EnumC26000CMu A00() {
        EnumC22467Am7 enumC22467Am7A00 = C22465Am5.A00(this.A06);
        switch (((CKL) this.A01.getValue()).ordinal()) {
            case 0:
                return EnumC26000CMu.A0r;
            case 1:
                return EnumC26000CMu.A0o;
            case 2:
                return enumC22467Am7A00.isHighFrictionRestore ? EnumC26000CMu.A0W : EnumC26000CMu.A0F;
            case 3:
                return EnumC26000CMu.A0v;
            case 4:
                C273418w.A0G(this.A07);
                return EnumC26000CMu.A0F;
            case 5:
                return EnumC26000CMu.A0j;
            case 6:
                return EnumC26000CMu.A0p;
            case 7:
                return EnumC26000CMu.A0n;
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0lm] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public final Set A01() {
        ?? A0t;
        CKL ckl;
        Set setA06 = AbstractC23750vr.A06(CKL.A09);
        if (C18O.A1Y(AbstractC22357AkI.A0U(this.A08).A00(), true) && AbstractC22357AkI.A0V(this.A03).A0C()) {
            setA06.add(CKL.A05);
        }
        Set setA01 = AbstractC22357AkI.A0U(this.A08).A01();
        if (setA01 != null) {
            A0t = AnonymousClass001.A0t();
            Iterator it = setA01.iterator();
            while (it.hasNext()) {
                int iOrdinal = ((CLS) it.next()).ordinal();
                if (iOrdinal == 0) {
                    ckl = CKL.A02;
                } else if (iOrdinal == 1) {
                    ckl = CKL.A07;
                } else if (iOrdinal != 5) {
                    if (iOrdinal == 8) {
                        ckl = CKL.A06;
                    } else if (iOrdinal == 12) {
                        C273418w.A0G(this.A02);
                    }
                } else if (!AbstractC22357AkI.A0V(this.A03).A0D()) {
                    ckl = CKL.A03;
                }
                A0t.add(ckl);
            }
        } else {
            A0t = C18170lm.A00;
        }
        setA06.addAll((Collection) A0t);
        return setA06;
    }

    public final void A02() {
        DMR dmrA0T;
        String str;
        switch (((CKL) this.A01.getValue()).ordinal()) {
            case 0:
                dmrA0T = AbstractC22356AkH.A0T(this.A05);
                str = "RESTORE_OPTIONS_SCREEN_ACTION_PIN";
                break;
            case 1:
                dmrA0T = AbstractC22356AkH.A0T(this.A05);
                str = "RESTORE_OPTIONS_SCREEN_ACTION_OTC";
                break;
            case 2:
                AbstractC22356AkH.A0T(this.A05).A01(this.A00, "RESTORE_OPTIONS_SCREEN_ACTION_SKIP");
                return;
            case 3:
                dmrA0T = AbstractC22356AkH.A0T(this.A05);
                str = "RESTORE_OPTIONS_SCREEN_ACTION_RECOVERY_CODE";
                break;
            case 4:
                C273418w.A0G(this.A07);
                return;
            case 5:
                dmrA0T = AbstractC22356AkH.A0T(this.A05);
                str = "RESTORE_OPTIONS_SCREEN_ACTION_GDRIVE";
                break;
            case 6:
                dmrA0T = AbstractC22356AkH.A0T(this.A05);
                str = "RESTORE_OPTIONS_SCREEN_ACTION_PASSKEY";
                break;
            case 7:
                return;
            default:
                throw C18N.A16();
        }
        dmrA0T.A08(str);
    }
}
