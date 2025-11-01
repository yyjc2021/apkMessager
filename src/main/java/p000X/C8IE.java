package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8IE */
/* loaded from: classes5.dex */
public final class C8IE {
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final String A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;

    public C8IE(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A07 = C273318u.A00(68171);
        this.A08 = C273518x.A00(67656);
        this.A09 = C273318u.A00(132786);
        this.A02 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595019741071952L);
        this.A01 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595019741137489L);
        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544767315274L);
        this.A0F = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544767184200L);
        this.A0O = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544767249737L);
        this.A00 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595019743365714L);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876494718173950L);
        C24750yX.A0C(strBGD);
        this.A0A = strBGD;
        this.A0N = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544764955964L);
        this.A0M = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544765349181L);
        this.A0K = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544765414718L);
        this.A0I = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544765611327L);
        this.A0C = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544765939010L);
        this.A0E = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544766004547L);
        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544766790982L);
        this.A0L = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318883405707974L);
        this.A0H = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544767511883L);
        this.A05 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595019744414293L);
        this.A04 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595019744348756L);
        this.A03 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595019744283219L);
        this.A0J = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156553982254414L);
        this.A0P = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544768625999L);
        this.A0D = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544765742400L);
        this.A0B = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544765807937L);
        this.A0G = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544766397765L);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00() {
        boolean z;
        this.A09.A00.get();
        FbUserSession fbUserSession = this.A06;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317474656236101L)) {
            z = C18N.A1X(C1CO.A08(), 36317474656301638L);
        }
        if (z) {
            return false;
        }
        if (this.A0G ? AbstractC93754aD.A1Y(this.A08) : ((C8IH) AbstractC29061Hl.A02(fbUserSession, 66482).A00.get()).A01()) {
            return false;
        }
        C8ID c8id = (C8ID) AbstractC272018e.A05(68186);
        if ((!(((C40611px) AbstractC29061Hl.A02(fbUserSession, 66479).A00.get()).A0I() && C18N.A1X(C1CO.A08(), 36313544760827182L)) && (((C40611px) AbstractC29061Hl.A02(fbUserSession, 66479).A00.get()).A0I() || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544761548080L))) || !((C8BV) this.A07.A00.get()).A01(fbUserSession, C0RG.A0N) || c8id.A00(fbUserSession)) {
            return false;
        }
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544760892719L);
    }

    public final boolean A01() {
        FbUserSession fbUserSession = this.A06;
        return !((C8IH) AbstractC29061Hl.A02(fbUserSession, 66482).A00.get()).A01() && ((C40531pn) ((C49W) AbstractC29061Hl.A02(fbUserSession, 65713).A00.get())).A0N && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544761875763L);
    }
}
