package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.984, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass984 extends AbstractC191338zW {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C188518uc A08;
    public final Context A09;
    public final InterfaceC89804Gu A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass984(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        int iA04 = AbstractC93754aD.A04(str, fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A09 = context;
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66444);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66079);
        this.A03 = C273318u.A01(context, 66427);
        this.A06 = C273318u.A01(context, 69116);
        this.A0A = (InterfaceC89804Gu) C1C7.A02(context, fbUserSession, 65714);
        this.A04 = AbstractC165607oQ.A0R(context, fbUserSession);
        this.A08 = new C188518uc(this, iA04);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(AnonymousClass984 anonymousClass984) {
        boolean z;
        C0M4 c0m4 = anonymousClass984.A02.A00;
        int i = AbstractC165627oS.A0e(c0m4).A02 == 1 ? AbstractC165617oR.A0N(anonymousClass984.A01).A06.bottom : 0;
        C208369ut c208369ut = (C208369ut) C273418w.A0D(anonymousClass984.A06);
        FbUserSession fbUserSession = anonymousClass984.A00;
        boolean zA00 = c208369ut.A00(fbUserSession);
        boolean zBa7 = ((InterfaceC22289Aj9) c0m4.get()).Ba7(5);
        boolean z2 = AbstractC165627oS.A0e(c0m4).A0B;
        boolean zA01 = A01(fbUserSession, anonymousClass984);
        if (((InterfaceC22289Aj9) c0m4.get()).Ba7(5)) {
            z = C8JG.A03(((AbstractC191338zW) anonymousClass984).A00);
        }
        anonymousClass984.A0a(new C22817AsB(i, zA00, zBa7, z2, zA01, z));
    }

    public static final boolean A01(FbUserSession fbUserSession, AnonymousClass984 anonymousClass984) {
        C177098Ra c177098Ra = (C177098Ra) C273318u.A05(anonymousClass984.A09, 69055);
        C80113nm c80113nm = ((AbstractC191338zW) anonymousClass984).A00;
        boolean zA01 = c177098Ra.A01(AbstractC165637oT.A0i(c80113nm), EnumC177128Rd.LOCAL_MEDIA_SHARE);
        C1DO c1do = C1DO.A09;
        C24750yX.A0D(c1do);
        boolean zA00 = AbstractC189458wB.A00(fbUserSession, c1do);
        if (zA01) {
            return !zA00 || AbstractC185248nT.A01(c80113nm);
        }
        return false;
    }
}
