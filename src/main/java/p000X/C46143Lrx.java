package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.orca.R;
import com.fbpay.w3c.CardDetails;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Lrx */
/* loaded from: classes9.dex */
public final class C46143Lrx extends C1H4 {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public MutableLiveData A06;
    public MutableLiveData A07;
    public NG9 A08;
    public List A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public boolean A0F;

    /* JADX WARN: Code restructure failed: missing block: B:76:0x016c, code lost:
    
        if (p000X.AnonymousClass001.A1U(r1) != false) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0185 A[PHI: r58
      0x0185: PHI (r58v2 boolean) = (r58v0 boolean), (r58v4 boolean), (r58v4 boolean) binds: [B:102:0x01f7, B:83:0x017e, B:85:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019a A[PHI: r49
      0x019a: PHI (r49v3 java.lang.Integer) = (r49v1 java.lang.Integer), (r49v4 java.lang.Integer) binds: [B:100:0x01f2, B:91:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ec  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        boolean z;
        boolean z2;
        Object objA00;
        int i;
        boolean z3;
        Integer numValueOf;
        int i2;
        int i3;
        C24750yX.A0G(c479229a, 0);
        int iA03 = C18P.A03((Number) AbstractC41083Jbs.A00(this.A07, c479229a));
        Function1 function1A0v = AbstractC44814L6t.A0v(c479229a, this, 18);
        CardDetails cardDetails = (CardDetails) this.A09.get(iA03);
        boolean zA09 = NQ7.A09(cardDetails);
        boolean z4 = !zA09;
        boolean zA1Y = C18O.A1Y(cardDetails.A02, false);
        String str = (String) AbstractC41083Jbs.A00(this.A01, c479229a);
        if (str == null) {
            str = "";
        }
        String str2 = (String) AbstractC41083Jbs.A00(this.A00, c479229a);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) AbstractC41083Jbs.A00(this.A06, c479229a);
        String str4 = str3 != null ? str3 : "";
        C57162hE c57162hEA0H = AbstractC44813L6s.A0H(c479229a, ONS.A00, new Object[0]);
        C57162hE c57162hEA0H2 = AbstractC44813L6s.A0H(c479229a, ONR.A00, new Object[0]);
        C57162hE c57162hEA0H3 = AbstractC44813L6s.A0H(c479229a, ONU.A00, new Object[0]);
        boolean zA1P = AnonymousClass001.A1P(str.length(), 5);
        C2JG c2jgA00 = C50367OOd.A00(c479229a, this, 21);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C21748AZj(c57162hEA0H2, c479229a, cardDetails, this, AbstractC44814L6t.A0v(c479229a, c2jgA00, 15), str2, 0));
        boolean zA1X = AbstractC22359AkK.A1X((Boolean) AbstractC41083Jbs.A00(this.A02, c479229a));
        Function1 function1A0v2 = AbstractC44814L6t.A0v(c479229a, this, 14);
        boolean zA1X2 = AbstractC22359AkK.A1X((Boolean) AbstractC41083Jbs.A00(this.A04, c479229a));
        int i4 = NEL.A00(cardDetails.A07).maxCardLength;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = str4.length();
        for (int i5 = 0; i5 < length; i5++) {
            AbstractC22364AkP.A19(str4, sbA0k, i5);
        }
        int length2 = sbA0k.toString().length();
        boolean zA1P2 = AnonymousClass001.A1P(length2, i4);
        C2JG c2jgA002 = C50367OOd.A00(c479229a, this, 22);
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, new OPA(this, c479229a, c57162hEA0H, c57162hEA0H2, cardDetails, str, str2, AbstractC44814L6t.A0v(c479229a, c2jgA002, 16), z4));
        this.A0E.invoke(new L73(48, c479229a, c57162hEA0H2));
        this.A0D.invoke(new L73(49, c479229a, c57162hEA0H3));
        boolean zA1X3 = AbstractC22359AkK.A1X((Boolean) AbstractC41083Jbs.A00(this.A05, c479229a));
        C2JG c2jgA003 = C2JB.A00(c479229a, ONT.A00);
        Function1 function1A0v3 = AbstractC44814L6t.A0v(c479229a, c2jgA003, 17);
        int i6 = Integer.parseInt(NEL.A00(cardDetails.A07).securityCodeLength);
        boolean zA0B = NQ7.A0B(cardDetails, str2);
        NG9 ng9 = this.A08;
        String strA00 = NQC.A00(ng9.A07, cardDetails);
        if (strA00 != null) {
            z = strA00.length() == 0;
        }
        boolean zA1X4 = C18N.A1X(ng9.A0D.A00, 36311728009383748L);
        if (zA1Y) {
            objA00 = c2jgA002.A00();
            if (zA09) {
                if (!AnonymousClass001.A1U(objA00)) {
                    z2 = true;
                    if (!zA0B) {
                    }
                    if (!zA1Y) {
                        i = R.string._name_removed__res_0x7f1401e3;
                        if (zA09) {
                            i = R.string._name_removed__res_0x7f140106;
                        }
                    }
                }
                z3 = this.A0F;
                if (!z3) {
                    i2 = R.string._name_removed__res_0x7f140105;
                } else {
                    if (!zA1Y) {
                        numValueOf = null;
                        i3 = R.string._name_removed__res_0x7f14003c;
                        return new C38559IQa(ng9, null, null, null, C29W.A05, numValueOf, Integer.valueOf(R.string._name_removed__res_0x7f14004c), z ? null : Integer.valueOf(R.string._name_removed__res_0x7f14003d), C50367OOd.A01(this, 19), C50367OOd.A01(this, 20), new C43797KlJ(this, c57162hEA0H3, c57162hEA0H, c57162hEA0H2, c2jgA003, c2jgA002, c2jgA00, str4, str, str2, function1A0v, function1A0v3, function1A012, function1A01, function1A0v2, iA03, length2, i4, i6, zA1Y, zA1P2, zA1X2, zA1X3, zA1X4, z4, zA1P, zA1X, zA0B), i, i3, zA1X3, z2);
                    }
                    i2 = R.string._name_removed__res_0x7f140107;
                }
                numValueOf = Integer.valueOf(i2);
                i3 = R.string._name_removed__res_0x7f140050;
                if (!z3) {
                    i3 = R.string._name_removed__res_0x7f14003c;
                }
                if (z) {
                }
                return new C38559IQa(ng9, null, null, null, C29W.A05, numValueOf, Integer.valueOf(R.string._name_removed__res_0x7f14004c), z ? null : Integer.valueOf(R.string._name_removed__res_0x7f14003d), C50367OOd.A01(this, 19), C50367OOd.A01(this, 20), new C43797KlJ(this, c57162hEA0H3, c57162hEA0H, c57162hEA0H2, c2jgA003, c2jgA002, c2jgA00, str4, str, str2, function1A0v, function1A0v3, function1A012, function1A01, function1A0v2, iA03, length2, i4, i6, zA1Y, zA1P2, zA1X2, zA1X3, zA1X4, z4, zA1P, zA1X, zA0B), i, i3, zA1X3, z2);
            }
            z2 = false;
            if (!zA1Y) {
            }
            z3 = this.A0F;
            if (!z3) {
            }
            numValueOf = Integer.valueOf(i2);
            i3 = R.string._name_removed__res_0x7f140050;
            if (!z3) {
            }
            if (z) {
            }
            return new C38559IQa(ng9, null, null, null, C29W.A05, numValueOf, Integer.valueOf(R.string._name_removed__res_0x7f14004c), z ? null : Integer.valueOf(R.string._name_removed__res_0x7f14003d), C50367OOd.A01(this, 19), C50367OOd.A01(this, 20), new C43797KlJ(this, c57162hEA0H3, c57162hEA0H, c57162hEA0H2, c2jgA003, c2jgA002, c2jgA00, str4, str, str2, function1A0v, function1A0v3, function1A012, function1A01, function1A0v2, iA03, length2, i4, i6, zA1Y, zA1P2, zA1X2, zA1X3, zA1X4, z4, zA1P, zA1X, zA0B), i, i3, zA1X3, z2);
        }
        if (zA09) {
            z2 = zA0B;
            i = R.string._name_removed__res_0x7f140106;
            z3 = this.A0F;
            if (!z3) {
            }
            numValueOf = Integer.valueOf(i2);
            i3 = R.string._name_removed__res_0x7f140050;
            if (!z3) {
            }
            if (z) {
            }
            return new C38559IQa(ng9, null, null, null, C29W.A05, numValueOf, Integer.valueOf(R.string._name_removed__res_0x7f14004c), z ? null : Integer.valueOf(R.string._name_removed__res_0x7f14003d), C50367OOd.A01(this, 19), C50367OOd.A01(this, 20), new C43797KlJ(this, c57162hEA0H3, c57162hEA0H, c57162hEA0H2, c2jgA003, c2jgA002, c2jgA00, str4, str, str2, function1A0v, function1A0v3, function1A012, function1A01, function1A0v2, iA03, length2, i4, i6, zA1Y, zA1P2, zA1X2, zA1X3, zA1X4, z4, zA1P, zA1X, zA0B), i, i3, zA1X3, z2);
        }
        objA00 = c2jgA00.A00();
        if (!AnonymousClass001.A1U(objA00)) {
            z2 = false;
            if (!zA1Y) {
            }
        }
        z3 = this.A0F;
        if (!z3) {
        }
        numValueOf = Integer.valueOf(i2);
        i3 = R.string._name_removed__res_0x7f140050;
        if (!z3) {
        }
        if (z) {
        }
        return new C38559IQa(ng9, null, null, null, C29W.A05, numValueOf, Integer.valueOf(R.string._name_removed__res_0x7f14004c), z ? null : Integer.valueOf(R.string._name_removed__res_0x7f14003d), C50367OOd.A01(this, 19), C50367OOd.A01(this, 20), new C43797KlJ(this, c57162hEA0H3, c57162hEA0H, c57162hEA0H2, c2jgA003, c2jgA002, c2jgA00, str4, str, str2, function1A0v, function1A0v3, function1A012, function1A01, function1A0v2, iA03, length2, i4, i6, zA1Y, zA1P2, zA1X2, zA1X3, zA1X4, z4, zA1P, zA1X, zA0B), i, i3, zA1X3, z2);
    }
}
