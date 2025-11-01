package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* renamed from: X.96c */
/* loaded from: classes5.dex */
public final class C1925696c extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6ZF A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    public C1925696c() {
        super("MessageRequestRemediationActionsComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException, NumberFormatException {
        EN0 en0;
        ThreadKey threadKey;
        EnumC28011By enumC28011By;
        int i;
        int i2 = c89744Gn.A01;
        if (i2 == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i2 == 766065424) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C6ZF c6zf = ((C1925696c) c4aq).A01;
            C24750yX.A0I(c41681s6, c6zf);
            Context contextA00 = C41681s6.A00(c41681s6);
            C6ZE c6ze = c6zf.A00;
            ThreadSummary threadSummary = c6ze.A00;
            if (threadSummary != null) {
                ((CZQ) c6ze.A0A.get()).A01(contextA00, c6ze.A05, c6ze.A06, threadSummary, "thread", c6ze.A0M);
                return null;
            }
        } else if (i2 == 988335545) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            C6ZF c6zf2 = ((C1925696c) c4aq2).A01;
            C24750yX.A0I(c41681s62, c6zf2);
            AbstractC165607oQ.A1O(c41681s62);
            C6ZE c6ze2 = c6zf2.A00;
            boolean zA02 = C6ZE.A02(c6ze2);
            ThreadSummary threadSummary2 = c6ze2.A00;
            if (!zA02) {
                User user = c6ze2.A01;
                if (threadSummary2 != null) {
                    if (user == null) {
                        C18960nH.A0G("MessageRequestHintCardPresenter", "user is null when clicking on actions in negative actions sheet");
                        return null;
                    }
                    FNA fna = threadSummary2.A0c == EnumC28011By.A0V ? FNA.A0L : FNA.A0B;
                    CZQ czq = (CZQ) c6ze2.A0A.get();
                    FbUserSession fbUserSession = c6ze2.A06;
                    C0X0 c0x0 = c6ze2.A05;
                    ((C1722382p) C272118f.A01(68486)).A01(C0RG.A00);
                    ((C34424GQq) AbstractC93744aC.A0f(czq.A00, 99573)).A07(c0x0, fbUserSession, threadSummary2, fna, user);
                    en0 = (EN0) c6ze2.A0C.get();
                    threadKey = threadSummary2.A0i;
                    C24750yX.A0C(threadKey);
                    enumC28011By = threadSummary2.A0c;
                    if (enumC28011By == null) {
                        enumC28011By = EnumC28011By.A0S;
                    }
                    i = 2;
                    en0.A05(enumC28011By, threadKey, c6ze2.A0M, i);
                }
            } else if (threadSummary2 != null) {
                ((CZQ) c6ze2.A0A.get()).A02(c6ze2.A05, c6ze2.A06, threadSummary2);
                en0 = (EN0) c6ze2.A0C.get();
                threadKey = threadSummary2.A0i;
                C24750yX.A0C(threadKey);
                enumC28011By = threadSummary2.A0c;
                if (enumC28011By == null) {
                    enumC28011By = EnumC28011By.A0S;
                }
                i = 10;
                en0.A05(enumC28011By, threadKey, c6ze2.A0M, i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0088  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        C2HE c2heA0n;
        FbUserSession fbUserSession = this.A00;
        boolean z3 = this.A08;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A04;
        String str2 = this.A05;
        String str3 = this.A06;
        String str4 = this.A03;
        String str5 = this.A07;
        final String strA0O = c41681s6.A0O();
        final MigColorScheme migColorScheme2 = this.A02;
        final String str6 = this.A04;
        final String str7 = this.A03;
        final C6ZF c6zf = this.A01;
        Object obj = new Object(c6zf, migColorScheme2, strA0O, str6, str7) { // from class: X.96e
            public final C6ZF A00;
            public final MigColorScheme A01;
            public final String A02;
            public final String A03;
            public final String A04;

            {
                this.A04 = strA0O;
                this.A01 = migColorScheme2;
                this.A03 = str6;
                this.A02 = str7;
                this.A00 = c6zf;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
            
                if (r1.equals(r0) == false) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C1925896e)) {
                        C1925896e c1925896e = (C1925896e) obj2;
                        if (C24750yX.areEqual(this.A04, c1925896e.A04)) {
                            MigColorScheme migColorScheme3 = this.A01;
                            MigColorScheme migColorScheme4 = c1925896e.A01;
                            if (migColorScheme3 == null) {
                                if (migColorScheme4 != null) {
                                    return false;
                                }
                            }
                            String str8 = this.A03;
                            String str9 = c1925896e.A03;
                            if (str8 != null) {
                                if (!str8.equals(str9)) {
                                    return false;
                                }
                            } else if (str9 != null) {
                                return false;
                            }
                            String str10 = this.A02;
                            String str11 = c1925896e.A02;
                            if (str10 != null) {
                                if (!str10.equals(str11)) {
                                    return false;
                                }
                            } else if (str11 != null) {
                                return false;
                            }
                            C6ZF c6zf2 = this.A00;
                            C6ZF c6zf3 = c1925896e.A00;
                            if (c6zf2 != null) {
                                if (!c6zf2.equals(c6zf3)) {
                                    return false;
                                }
                            } else if (c6zf3 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A04, this.A01, this.A03, this.A02, this.A00, getClass()});
            }
        };
        CharSequence charSequenceA00 = (CharSequence) c41681s6.A0N(obj, strA0O, 0);
        if (charSequenceA00 == null) {
            MigColorScheme migColorScheme3 = this.A02;
            charSequenceA00 = this.A04;
            String str8 = this.A03;
            C6ZF c6zf2 = this.A01;
            AbstractC165637oT.A1P(migColorScheme3, charSequenceA00, c6zf2);
            if (str8 != null) {
                C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s6.A0C);
                c0dkA0H.A03(charSequenceA00);
                c0dkA0H.A03(" ");
                AbstractC165617oR.A15(c0dkA0H, str8, new C1931799k(3, c6zf2, migColorScheme3, c41681s6), 33);
                charSequenceA00 = c0dkA0H.A00();
            }
            c41681s6.A0U(obj, charSequenceA00, strA0O, 0);
        }
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, str);
        C24750yX.A0G(str2, 5);
        if (str5 != null) {
            z = str5.length() == 0;
        }
        if (str4 != null) {
            z2 = str4.length() == 0;
        }
        C83O c83oA2N = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(migColorScheme.BHB());
        c26uA01.A2P(new C22721AqR(null, migColorScheme, 0));
        if (z) {
            c2heA0n = null;
        } else {
            c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            if (str5 == null) {
                throw AnonymousClass001.A0O();
            }
            c2heA0n.A2q(str5);
            c2heA0n.A2Q();
            AbstractC93744aC.A1E(c2heA0n, EnumC45451zD.A04);
            c2heA0n.A2b();
            c2heA0n.A2U();
            c2heA0n.A2H(true);
        }
        c26uA01.A2O(c2heA0n);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2Q();
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c2heA0o, enumC45451zD);
        AbstractC93744aC.A1E(c2heA0o, !z ? EnumC45451zD.A09 : EnumC45451zD.A04);
        c2heA0o.A0r(!z2 ? AbstractC165607oQ.A00() : 0.0f);
        c2heA0o.A2q(charSequenceA00);
        c2heA0o.A2b();
        c2heA0o.A2V();
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2s(true);
        c2heA0o.A2H(true);
        AbstractC165607oQ.A1L(c26uA01, c2heA0o);
        if (z3) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
            c22765ArHA05.A2T(str2);
            c22765ArHA05.A2L("");
            c22765ArHA05.A1a(c41681s6.A0E(C1925696c.class, "MessageRequestRemediationActionsComponent", 766065424));
            c22765ArHA05.A0K();
            c22765ArHA05.A0X(0.0f);
            c22765ArHA05.A2R(migColorScheme);
            c22765ArHA05.A2H(true);
            builder.add((Object) c22765ArHA05.A2N());
            if (str3 != null && str3.length() != 0) {
                C22765ArH c22765ArHA052 = C22766ArI.A05(c41681s6);
                c22765ArHA052.A2T(str3);
                c22765ArHA052.A2L("");
                c22765ArHA052.A1a(c41681s6.A0E(C1925696c.class, "MessageRequestRemediationActionsComponent", 988335545));
                c22765ArHA052.A0K();
                c22765ArHA052.A0X(0.0f);
                c22765ArHA052.A2R(migColorScheme);
                c22765ArHA052.A2H(true);
                builder.add((Object) c22765ArHA052.A2N());
            }
            C83P c83pA05 = C83O.A05(c41681s6);
            c83pA05.A2S(builder.build());
            c83pA05.A2P(10.0f);
            c83pA05.A2R(10.0f);
            AbstractC165617oR.A1F(c83pA05, EnumC45451zD.A04);
            AbstractC165617oR.A1H(c83pA05, enumC45451zD);
            c83oA2N = c83pA05.A2N();
        }
        return AbstractC165607oQ.A0X(c26uA01, c83oA2N);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A03, this.A04, this.A00, this.A05, this.A06, Boolean.valueOf(this.A08), this.A07};
    }
}
