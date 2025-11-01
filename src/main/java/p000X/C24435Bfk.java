package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24435Bfk extends C1H4 {
    public FbUserSession A00;
    public BT9 A01;
    public MigColorScheme A02;
    public Boolean A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x039c A[PHI: r4 r5 r10 r12
      0x039c: PHI (r4v11 int) = (r4v9 int), (r4v12 int) binds: [B:147:0x039a, B:145:0x0393] A[DONT_GENERATE, DONT_INLINE]
      0x039c: PHI (r5v7 android.content.Context) = (r5v5 android.content.Context), (r5v8 android.content.Context) binds: [B:147:0x039a, B:145:0x0393] A[DONT_GENERATE, DONT_INLINE]
      0x039c: PHI (r10v4 int) = (r10v2 int), (r10v5 int) binds: [B:147:0x039a, B:145:0x0393] A[DONT_GENERATE, DONT_INLINE]
      0x039c: PHI (r12v5 java.lang.Object[]) = (r12v3 java.lang.Object[]), (r12v6 java.lang.Object[]) binds: [B:147:0x039a, B:145:0x0393] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0150  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        EnumC45451zD enumC45451zD;
        C1GB c1gbA2N;
        int i;
        boolean zA0D;
        Context context;
        int i2;
        Name name;
        Object[] objArr;
        String str;
        String str2;
        String str3;
        String strA02;
        C23028Avh c23028Avh;
        Context context2;
        C0DK c0dkA0H;
        String string;
        char c;
        int i3;
        Object[] objArr2;
        String strA022;
        CharSequence charSequenceA0G;
        boolean z;
        C2H9 c2h9A2N;
        int i4;
        C25080Bq9 c25080Bq9;
        int i5;
        ThreadKey threadKey;
        String strA023;
        ThreadKey threadKey2;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(148071);
        C41681s6 c41681s6 = c479229a.A06;
        Context context3 = c41681s6.A0C;
        BT9 bt9 = this.A01;
        User user = (User) bt9.A04;
        MigColorScheme migColorScheme = this.A02;
        View.OnClickListener onClickListener = (View.OnClickListener) bt9.A01;
        boolean z2 = bt9.A05;
        boolean z3 = bt9.A06;
        ThreadSummary threadSummary = (ThreadSummary) bt9.A03;
        C18Q.A0J(1, context3, user, migColorScheme, onClickListener);
        CVV cvv = new CVV();
        cvv.A00 = context3;
        cvv.A03 = user;
        cvv.A02 = migColorScheme;
        cvv.A01 = onClickListener;
        cvv.A04 = z2;
        cvv.A05 = z3;
        boolean z4 = true;
        if ((threadSummary == null || (threadKey2 = threadSummary.A0i) == null || !threadKey2.A1O()) && user.A1R == null) {
            z4 = false;
        }
        cvv.A06 = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (C18O.A1Y(this.A03, true)) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C57392hg c57392hgA05 = C56852gf.A05(c41681s62);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(C24750yX.A03(AbstractC22363AkO.A0A(AbstractC165607oQ.A09(c41681s62), new Uri.Builder().scheme("android.resource"), AbstractC93754aD.A0O().A04(EnumC34131dQ.A5w))));
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c57392hgA05.A2P(uriA04);
            c57392hgA05.A2Q(AbstractC53282Ze.A0A);
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            C56852gf c56852gf = c57392hgA05.A01;
            c56852gf.A06 = enumC53342Zk;
            c56852gf.A00 = 0;
            c56852gf.A04 = EnumC53302Zg.CIRCULAR;
            c57392hgA05.A2R(this.A02);
            enumC45451zD = EnumC45451zD.A03;
            AbstractC93744aC.A1E(c57392hgA05, enumC45451zD);
            c57392hgA05.A1o(C28u.CENTER);
            c1gbA2N = c57392hgA05.A2N();
        } else {
            FbUserSession fbUserSession = this.A00;
            ImmutableList immutableListA0y = AbstractC93734aB.A0y(((User) this.A01.A04).A0n);
            MigColorScheme migColorScheme2 = this.A02;
            C53292Zf c53292Zf = AbstractC53282Ze.A0A;
            C24750yX.A0D(c53292Zf);
            EnumC53342Zk enumC53342Zk2 = EnumC53342Zk.A0G;
            C29Y c29y = C29X.A02;
            enumC45451zD = EnumC45451zD.A03;
            C29X c29xA01 = C61692qy.A01(AbstractC22363AkO.A0K(null, enumC45451zD, 0), C0RG.A00, C28u.CENTER, 1);
            ImmutableList immutableListM410of = ImmutableList.m410of();
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            c1gbA2N = new C33Q(fbUserSession, null, c29xA01, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk2, enumC53342Zk2, migColorScheme2, immutableListA0y, immutableListM410of, 0, false, false);
        }
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c1gbA2N, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
        boolean z5 = cvv.A04;
        User user2 = cvv.A03;
        if (z5) {
            i = 2;
            if (!AbstractC34394GLv.A01(user2)) {
                boolean z6 = cvv.A06;
                context = cvv.A00;
                i2 = 2132035068;
                if (z6) {
                    i2 = 2132019288;
                    objArr = new Object[i];
                    str = user2.A1S;
                    str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    objArr[0] = str;
                    str3 = user2.A1R;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    objArr[1] = str2;
                }
                objArr = new Object[1];
                objArr[0] = strA02;
            } else if (user2.A0C()) {
                name = user2.A0a;
                String str4 = name.displayName;
                boolean z7 = false;
                if (str4 != null && str4.length() != 0 && !str4.equals(user2.A1S)) {
                    z7 = true;
                }
                context = cvv.A00;
                i2 = 2132035068;
                if (z7) {
                    i2 = 2132023674;
                    objArr = new Object[i];
                    objArr[0] = name.displayName;
                    str2 = user2.A1S;
                    objArr[1] = str2;
                }
                objArr = new Object[1];
                strA02 = user2.A1S;
                objArr[0] = strA02;
            } else {
                zA0D = user2.A0D();
                context = cvv.A00;
                i2 = 2132035068;
                objArr = new Object[1];
                strA02 = !zA0D ? user2.A0a.displayName : user2.A0a.A02();
                objArr[0] = strA02;
            }
        } else {
            i = 2;
            if (!AbstractC34394GLv.A01(user2) && !AbstractC34394GLv.A00(user2)) {
                boolean z8 = cvv.A06;
                context = cvv.A00;
                i2 = 2132035085;
                if (z8) {
                    i2 = 2132034812;
                    objArr = new Object[i];
                    str = user2.A1S;
                    str2 = "";
                    if (str == null) {
                    }
                    objArr[0] = str;
                    str3 = user2.A1R;
                    if (str3 != null) {
                    }
                    objArr[1] = str2;
                }
                objArr = new Object[1];
                objArr[0] = strA02;
            } else if (user2.A0C()) {
                name = user2.A0a;
                String str5 = name.displayName;
                boolean z9 = false;
                if (str5 != null && str5.length() != 0 && !str5.equals(user2.A1S)) {
                    z9 = true;
                }
                context = cvv.A00;
                i2 = 2132035085;
                if (z9) {
                    i2 = 2132023675;
                    objArr = new Object[i];
                    objArr[0] = name.displayName;
                    str2 = user2.A1S;
                    objArr[1] = str2;
                }
                objArr = new Object[1];
                strA02 = user2.A1S;
                objArr[0] = strA02;
            } else {
                zA0D = user2.A0D();
                context = cvv.A00;
                i2 = 2132035085;
                objArr = new Object[1];
                if (!zA0D) {
                }
                objArr[0] = strA02;
            }
        }
        String string2 = context.getString(i2, objArr);
        C24750yX.A0F(string2);
        AbstractC22358AkJ.A1T(c2heA05, string2);
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD2);
        c2heA05.A2p(this.A02);
        c2heA05.A2D(true);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s6A0M, c2h4A0V, c2heA05, 0);
        if (cvv.A04) {
            User user3 = cvv.A03;
            if (AbstractC34394GLv.A01(user3) || cvv.A06) {
                c23028Avh = new C23028Avh(cvv, 5);
                context2 = cvv.A00;
                c0dkA0H = AbstractC165637oT.A0H(context2);
                User user4 = cvv.A03;
                c = 1;
                if (user4.A0C()) {
                    i3 = 2132023673;
                    objArr2 = new Object[1];
                    strA023 = user4.A1S;
                } else if (user4.A0D()) {
                    i3 = 2132035076;
                    objArr2 = new Object[1];
                    strA023 = user4.A0a.displayName;
                } else if (cvv.A06) {
                    i3 = 2132019287;
                    objArr2 = new Object[i];
                    String str6 = user4.A1S;
                    strA022 = "";
                    if (str6 == null) {
                        str6 = "";
                    }
                    objArr2[0] = str6;
                    String str7 = user4.A1R;
                    if (str7 != null) {
                        strA022 = str7;
                    }
                    objArr2[c] = strA022;
                    string = context2.getString(i3, objArr2);
                    c0dkA0H.A03(string);
                    charSequenceA0G = AbstractC22360AkL.A0G(c0dkA0H, c23028Avh, context2.getString(2132023200));
                } else {
                    i3 = 2132035076;
                    objArr2 = new Object[1];
                    strA023 = user4.A0a.A02();
                }
                objArr2[0] = strA023;
                string = context2.getString(i3, objArr2);
                c0dkA0H.A03(string);
                charSequenceA0G = AbstractC22360AkL.A0G(c0dkA0H, c23028Avh, context2.getString(2132023200));
            } else {
                Context context4 = cvv.A00;
                Name name2 = user3.A0a;
                String strA024 = name2.firstName;
                if (strA024 == null) {
                    strA024 = name2.A02();
                }
                charSequenceA0G = C18O.A0f(context4, strA024, 2132035067);
                C24750yX.A0F(charSequenceA0G);
            }
        } else {
            c23028Avh = new C23028Avh(cvv, 5);
            context2 = cvv.A00;
            c0dkA0H = AbstractC165637oT.A0H(context2);
            User user5 = cvv.A03;
            if (AbstractC34394GLv.A01(user5) || AbstractC34394GLv.A00(user5)) {
                string = context2.getString(2132035077);
                c0dkA0H.A03(string);
                charSequenceA0G = AbstractC22360AkL.A0G(c0dkA0H, c23028Avh, context2.getString(2132023200));
            } else {
                c = 0;
                if (cvv.A06) {
                    i3 = 2132034811;
                    String str8 = user5.A1S;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = user5.A1R;
                    objArr2 = new Object[]{str8, str9 != null ? str9 : ""};
                    string = context2.getString(i3, objArr2);
                    c0dkA0H.A03(string);
                    charSequenceA0G = AbstractC22360AkL.A0G(c0dkA0H, c23028Avh, context2.getString(2132023200));
                } else {
                    i3 = 2132035084;
                    objArr2 = new Object[1];
                    Name name3 = user5.A0a;
                    strA022 = name3.firstName;
                    if (strA022 == null) {
                        strA022 = name3.A02();
                    }
                    objArr2[c] = strA022;
                    string = context2.getString(i3, objArr2);
                    c0dkA0H.A03(string);
                    charSequenceA0G = AbstractC22360AkL.A0G(c0dkA0H, c23028Avh, context2.getString(2132023200));
                }
            }
        }
        AbstractC22358AkJ.A1P(c2heA0e, charSequenceA0G);
        EnumC45451zD enumC45451zDA0P = AbstractC22356AkH.A0P(this.A02, c2heA0e);
        AbstractC22362AkN.A1N(c2heA0e, enumC45451zDA0P, enumC45451zD);
        AbstractC165617oR.A1H(c2heA0e, enumC45451zD2);
        c2heA0e.A2s(true);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        BT9 bt92 = this.A01;
        ThreadSummary threadSummary2 = (ThreadSummary) bt92.A03;
        if (threadSummary2 == null || (threadKey = threadSummary2.A0i) == null || !threadKey.A1O()) {
            z = ((User) bt92.A04).A1R != null;
        }
        if (!bt92.A05 || AbstractC34394GLv.A01((User) bt92.A04) || z) {
            c2h9A2N = null;
        } else {
            C2HE c2heA052 = C2H9.A05(c41681s6A0M, 0);
            Context context5 = cvv.A00;
            C0DK c0dkA0H2 = AbstractC165637oT.A0H(context5);
            c0dkA0H2.A03("[[learn-more]]");
            c2heA052.A2q(AbstractC22359AkK.A0D(c0dkA0H2, new C23028Avh(cvv, 5), "[[learn-more]]", context5.getString(2132035069)));
            c2heA052.A2o(C29T.A0E);
            c2heA052.A2V();
            c2heA052.A2p(this.A02);
            c2heA052.A2Q();
            AbstractC165617oR.A1G(c2heA052, enumC45451zD2);
            c2heA052.A2s(true);
            c2h9A2N = c2heA052.A2N();
        }
        c2h4A0V.A00(c2h9A2N);
        C29Y c29y2 = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC22359AkK.A08(enumC45451zD)), 0, AbstractC22359AkK.A08(enumC45451zDA0P)), C0RG.A00, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        if (this.A01.A05) {
            MigColorScheme migColorScheme3 = this.A02;
            boolean z10 = cvv.A04;
            boolean z11 = cvv.A05;
            Context context6 = cvv.A00;
            if (z10) {
                i5 = 2132019269;
                if (z11) {
                    i5 = 2132019272;
                }
            } else {
                i5 = 2132034801;
                if (z11) {
                    i5 = 2132034804;
                }
            }
            String strA0t = C18N.A0t(context6, i5);
            C49332Fj c49332FjA0L = AbstractC22359AkK.A0L(this, 20);
            boolean z12 = !this.A01.A06;
            EnumC112645Ps enumC112645Ps = EnumC112645Ps.A02;
            EnumC94054aj enumC94054aj = EnumC94054aj.A02;
            C24750yX.A0G(migColorScheme3, 3);
            C24661BjO c24661BjO = new C24661BjO();
            c24661BjO.A05 = strA0t;
            c24661BjO.A04 = migColorScheme3;
            c24661BjO.A00 = 28;
            c24661BjO.A02 = enumC112645Ps;
            c24661BjO.A03 = enumC94054aj;
            c24661BjO.A06 = z12;
            c24661BjO.A01 = c49332FjA0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25080Bq9 = c24661BjO;
        } else {
            MigColorScheme migColorScheme4 = this.A02;
            boolean z13 = cvv.A04;
            boolean z14 = cvv.A05;
            Context context7 = cvv.A00;
            if (z13) {
                i4 = 2132019269;
                if (z14) {
                    i4 = 2132019272;
                }
            } else {
                i4 = 2132034801;
                if (z14) {
                    i4 = 2132034804;
                }
            }
            c25080Bq9 = new C25080Bq9(AbstractC22359AkK.A0L(this, 21), null, EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme4, C18N.A0t(context7, i4), null, !this.A01.A06);
        }
        c2h4A0V2.A00(c25080Bq9);
        return AbstractC165617oR.A0H(C2H5.A0D(c41681s6A0M, c2h4A0V2, c29xA0P), c41681s6, c2h4A0V);
    }
}
