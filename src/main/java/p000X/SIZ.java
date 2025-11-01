package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SIZ extends C7M1 {
    public TL5 A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C58396TCx A03;
    public final DIF A04;

    public SIZ(FbUserSession fbUserSession, long j) {
        this.A01 = fbUserSession;
        C58396TCx c58396TCx = new C58396TCx();
        c58396TCx.A00 = j;
        c58396TCx.A01 = AbstractC29061Hl.A00(C18N.A0D(), fbUserSession, 98354);
        c58396TCx.A02 = AbstractC29061Hl.A00(C18N.A0D(), fbUserSession, 99764);
        c58396TCx.A03 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c58396TCx;
        this.A02 = C273518x.A00(67668);
        this.A04 = new DIF(this);
        this.A00 = TL5.A03;
    }

    public static final void A00(SIZ siz, Long l, Long l2, String str, boolean z, boolean z2) {
        int count;
        long jLongValue;
        String strValueOf = str;
        if (str == null) {
            if (z2) {
                jLongValue = l != null ? l.longValue() - 1 : -1L;
            } else {
                if (!z) {
                    C18960nH.A0E("ReverbMessageListDataSource", "loadMessageList called with incorrect parameters, returning");
                    return;
                }
                jLongValue = l2 != null ? l2.longValue() + 1 : Long.MAX_VALUE;
            }
            strValueOf = String.valueOf(jLongValue);
            InterfaceC165077nI interfaceC165077nI = siz.A00.A00.A04;
            count = (interfaceC165077nI != null ? interfaceC165077nI.getCount() : 0) + 20;
        } else {
            count = 20;
        }
        C58396TCx c58396TCx = siz.A03;
        C58960Tfj c58960Tfj = new C58960Tfj(siz);
        C24750yX.A0G(strValueOf, 0);
        if (c58396TCx.A00 != -1) {
            C58396TCx.A00(c58396TCx, new U15(c58396TCx, c58960Tfj, strValueOf, count, z, z2));
        }
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        A00(this, null, null, null, true, false);
        ((C476427v) C273418w.A0D(this.A02)).A01(this.A04);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        ((C476427v) C273418w.A0D(this.A02)).A02(this.A04);
    }

    @Override // p000X.InterfaceC22134AgK
    public void AFN(boolean z) {
        A00(this, null, null, null, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[PHI: r6
      0x0019: PHI (r6v1 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:9:0x0013, B:11:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC163107ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CrH(int i) {
        boolean z;
        if (i != 3) {
            if (i == 2) {
                A09(this.A00.A00);
                return;
            }
            TL5 tl5 = this.A00;
            boolean z2 = true;
            if (i != 1) {
                z2 = false;
                z = i == 0;
            }
            A00(this, tl5.A02, tl5.A01, null, z2, z);
        }
    }

    @Override // p000X.InterfaceC22134AgK
    public void DHY(String str) {
        C24750yX.A0G(str, 0);
        C58396TCx c58396TCx = this.A03;
        C22554AnZ c22554AnZ = new C22554AnZ(this, 49);
        Long lA0g = AbstractC18180ln.A0g(str);
        if (lA0g != null) {
            long jLongValue = lA0g.longValue();
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c58396TCx.A01);
            C56244Ryt c56244Ryt = new C56244Ryt(c22554AnZ, 13);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
            int iA00 = AbstractC62092re.A00(c56244Ryt, c1070751e, "loadMessageOtid");
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new C59119TiW(iA00, 5, jLongValue, mailboxFeatureA0Z, c1070751e), false), iA00);
        }
    }
}
