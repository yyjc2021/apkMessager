package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.1fn */
/* loaded from: classes2.dex */
public final class C35331fn {
    public static final Set A05 = AbstractC061004r.A0G(new EnumC28201Db[]{EnumC28201Db.A0P, EnumC28201Db.A0L, EnumC28201Db.A06, EnumC28201Db.A0B, EnumC28201Db.A05, EnumC28201Db.A03, EnumC28201Db.A0C, EnumC28201Db.A04, EnumC28201Db.A0F, EnumC28201Db.A0G, EnumC28201Db.A0H, EnumC28201Db.A0E});
    public EnumC28201Db A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;

    public C35331fn(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A04 = C273318u.A00(68092);
        this.A03 = C273318u.A00(99214);
        this.A00 = EnumC28201Db.A02;
    }

    public final void A00(EnumC28201Db enumC28201Db) {
        C24750yX.A0G(enumC28201Db, 0);
        boolean zA1O = C18P.A1O();
        if (!zA1O && !((C120585mG) AbstractC29061Hl.A06(this.A02, 69566)).A00(null).contains(enumC28201Db)) {
            enumC28201Db = EnumC28201Db.A02;
        }
        this.A00 = enumC28201Db;
        C1OF c1of = (C1OF) C272118f.A01(16587);
        Intent intent = new Intent();
        intent.setAction(zA1O ? "page_inbox_filter_updated" : "inbox_filter_updated");
        C1OF.A02(intent, c1of);
    }

    public final boolean A01() {
        return A05.contains(this.A00) && ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0038 A[PHI: r4
      0x0038: PHI (r4v4 boolean) = (r4v0 boolean), (r4v0 boolean), (r4v5 boolean) binds: [B:72:0x0058, B:74:0x0064, B:64:0x0036] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fa A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(EnumC28201Db enumC28201Db, String str) {
        boolean z;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        C24750yX.A0G(enumC28201Db, 0);
        if (str.equals("tab_toolbar_button")) {
            int iOrdinal = enumC28201Db.ordinal();
            z = true;
            if (iOrdinal == 8 || iOrdinal == 10) {
                return ((C36711iD) C273418w.A0D(this.A04)).A00(this.A02);
            }
            if (iOrdinal == 4) {
                C273418w c273418w = this.A04;
                C36711iD c36711iD = (C36711iD) C273418w.A0D(c273418w);
                FbUserSession fbUserSession = this.A02;
                if (c36711iD.A04(fbUserSession) && !((C36711iD) C273418w.A0D(c273418w)).A06(fbUserSession)) {
                    return z;
                }
            }
            return false;
        }
        if (str.equals("inbox_segmented_control")) {
            z = false;
            switch (enumC28201Db.ordinal()) {
                case 4:
                    C273418w c273418w2 = this.A04;
                    C36711iD c36711iD2 = (C36711iD) C273418w.A0D(c273418w2);
                    FbUserSession fbUserSession2 = this.A02;
                    if (c36711iD2.A04(fbUserSession2) && ((C36711iD) C273418w.A0D(c273418w2)).A06(fbUserSession2)) {
                        return true;
                    }
                    break;
                case 5:
                    if (((C36711iD) C273418w.A0D(this.A04)).A00(this.A02)) {
                        interfaceC90164IoA08 = C1CO.A08();
                        j = 36320395233607998L;
                        if (!C18N.A1X(interfaceC90164IoA08, j)) {
                            return true;
                        }
                    }
                    break;
                case 6:
                    return ((C36711iD) C273418w.A0D(this.A04)).A03(this.A02);
                case 7:
                    if (((C36711iD) C273418w.A0D(this.A04)).A00(this.A02) && C18N.A1X(C1CO.A08(), 36322203414907566L)) {
                        return true;
                    }
                    break;
                case 8:
                case 10:
                    return ((C36711iD) C273418w.A0D(this.A04)).A01(this.A02);
                case 9:
                    C273418w.A0G(this.A03);
                    return GJT.A00(this.A02);
                case 22:
                    if (((C36711iD) C273418w.A0D(this.A04)).A01(this.A02)) {
                        interfaceC90164IoA08 = C1CO.A08();
                        j = 36326622936390835L;
                        if (!C18N.A1X(interfaceC90164IoA08, j)) {
                        }
                    }
                    break;
                default:
                    return false;
            }
        }
        return false;
    }
}
