package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;

/* renamed from: X.HZk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36576HZk extends AbstractC63432tz {
    public static final C273418w A0C = C273518x.A00(66918);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public QuickReplyLoggingType A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC165037nE A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C36576HZk() {
        super("IceBreakerPillContainer");
    }

    public static final C26T A05(C41681s6 c41681s6, MigColorScheme migColorScheme, CharSequence charSequence) {
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2t(false);
        c2heA05.A2q(charSequence);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A2s(true);
        C26u c26uA01 = C26D.A01(c41681s6, null, C01942._name_removed__res_0x7f1f0011);
        c26uA01.A2U();
        c26uA01.A2O(c2heA05);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        String strA03 = this.A0A;
        ThreadKey threadKey = this.A03;
        C24750yX.A0G(threadKey, 2);
        if (strA03 == null) {
            strA03 = C24750yX.A03(threadKey);
        }
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, strA03);
        c51932RwA00.A03(C2IU.A01);
        c51932RwA00.A01(0.0f);
        AbstractC22352AkD.A1L(c51932RwA00);
        c51932RwA00.A01(0.0f);
        return c51932RwA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == -684197697) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C36576HZk c36576HZk = (C36576HZk) c4aq;
            C38707IVw c38707IVw = (C38707IVw) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
            ThreadKey threadKey = c36576HZk.A03;
            ImmutableList immutableList = c36576HZk.A06;
            QuickReplyLoggingType quickReplyLoggingType = c36576HZk.A02;
            boolean z = c38707IVw.A00;
            AbstractC93764aE.A0k(2, threadKey, immutableList, quickReplyLoggingType);
            if (!z) {
                if (quickReplyLoggingType == QuickReplyLoggingType.A06) {
                    C208619vi c208619vi = (C208619vi) C272118f.A01(69133);
                    String strValueOf = String.valueOf(threadKey.A02);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        QuickReplyItem quickReplyItem = (QuickReplyItem) c4ggA0e.next();
                        String strA05 = quickReplyItem.A0A;
                        if (strA05 != null) {
                            String strA00 = AbstractC165597oP.A00(633);
                            if (AbstractC18130li.A0V(strA05, strA00, false)) {
                                int length = strA05.length();
                                strA05 = C24750yX.A05(strA05, AbstractC18130li.A07(strA05, strA00, length - 1), length - 3);
                            }
                        }
                        arrayListA0t.add(strA05);
                        String str = quickReplyItem.A0B;
                        C24750yX.A0B(str);
                        arrayListA0t2.add(str);
                    }
                    if (!arrayListA0t.isEmpty()) {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c208619vi.A00), C18M.A00(473));
                        if (c62112rgA0A.isSampled() && strValueOf != null) {
                            C23251Azj c23251Azj = new C23251Azj();
                            c23251Azj.A07("id", strValueOf);
                            c62112rgA0A.A7h(c23251Azj, "page");
                            C23250Azi c23250Azi = new C23250Azi();
                            c23250Azi.A08(AbstractC165597oP.A00(98), arrayListA0t);
                            c23250Azi.A06(C18M.A00(519), C18N.A0l(arrayListA0t.size()));
                            c62112rgA0A.A7h(c23250Azi, AbstractC165597oP.A00(182));
                            c62112rgA0A.Beo();
                        }
                    }
                }
                if (c41681s6.A02 != null) {
                    AbstractC22364AkP.A10(c41681s6, true);
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.2Sd, X.4Cm] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.273, X.4Cm, X.4KA] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.4Cm] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.26u, X.4KA] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ?? A01;
        FbUserSession fbUserSession = this.A01;
        String str = this.A09;
        CharSequence charSequence = this.A07;
        MigColorScheme migColorScheme = this.A05;
        ImmutableList immutableList = this.A06;
        C0X0 c0x0 = this.A00;
        ThreadKey threadKey = this.A03;
        InterfaceC165037nE interfaceC165037nE = this.A04;
        boolean z = this.A0B;
        QuickReplyLoggingType quickReplyLoggingType = this.A02;
        String strA03 = this.A0A;
        String str2 = this.A08;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC22361AkM.A0y(2, str, migColorScheme, immutableList);
        C24750yX.A0G(c0x0, 6);
        C24750yX.A0G(threadKey, 7);
        C24750yX.A0G(interfaceC165037nE, 8);
        C24750yX.A0G(quickReplyLoggingType, 10);
        Context contextA00 = C41681s6.A00(c41681s6);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 69135);
        C271918d c271918dA0J2 = AbstractC22352AkD.A0J(contextA00, 101011);
        if (immutableList.isEmpty()) {
            return C26D.A01(c41681s6, null, 0).A00;
        }
        C0M4 c0m4 = A0C.A00;
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m4.get()).markerStart(5520442);
        if (z) {
            A01 = C26D.A01(c41681s6, null, 0);
            C95F c95f = (C95F) c271918dA0J.get();
            C30405ELp c30405ELp = (C30405ELp) c271918dA0J2.get();
            C0Js c0Js = (C0Js) C272118f.A01(65750);
            A01.A2P(A05(c41681s6, migColorScheme, str));
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                QuickReplyItem quickReplyItem = (QuickReplyItem) immutableList.get(i);
                C36578HZm c36578HZm = new C36578HZm(c41681s6, new C36577HZl());
                C36577HZl c36577HZl = c36578HZm.A01;
                c36577HZl.A02 = fbUserSession;
                BitSet bitSet = c36578HZm.A02;
                bitSet.set(3);
                c36577HZl.A0A = migColorScheme;
                bitSet.set(zA0Q ? 1 : 0);
                c36577HZl.A07 = quickReplyItem;
                bitSet.set(5);
                c36577HZl.A09 = interfaceC165037nE;
                bitSet.set(7);
                c36577HZl.A08 = threadKey;
                bitSet.set(13);
                c36577HZl.A01 = c0x0;
                bitSet.set(4);
                c36577HZl.A00 = i;
                bitSet.set(9);
                c36577HZl.A0D = zA0Q;
                bitSet.set(6);
                c36577HZl.A0C = quickReplyLoggingType == QuickReplyLoggingType.A02;
                bitSet.set(2);
                c36577HZl.A05 = quickReplyLoggingType;
                bitSet.set(11);
                c36577HZl.A03 = c0Js;
                bitSet.set(8);
                c36577HZl.A04 = c95f;
                bitSet.set(10);
                c36577HZl.A06 = c30405ELp;
                bitSet.set(12);
                c36577HZl.A0B = str2;
                bitSet.set(0);
                AbstractC88894Cm.A05(bitSet, c36578HZm.A03, 14);
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c36578HZm.A0D();
                }
                A01.A2P(c36577HZl);
            }
            if (charSequence != null) {
                A01.A2P(A05(c41681s6, migColorScheme, charSequence));
            }
        } else {
            A01 = AbstractC474926y.A01(c41681s6, null);
            C95F c95f2 = (C95F) c271918dA0J.get();
            C30405ELp c30405ELp2 = (C30405ELp) c271918dA0J2.get();
            C0Js c0Js2 = (C0Js) C272118f.A01(65750);
            C2SW c2sw = new C2SW();
            c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A02, null, null, 2.0f, 0, 0, 0, false, false, false, false, zA0Q), null, null, false, false);
            c2sw.A01 = 0;
            C51982Sb c51982SbACS = c2sw.ACS();
            ?? A05 = C2SV.A05(c41681s6);
            A05.A2Y(c51982SbACS);
            AbstractC22352AkD.A1I(c41681s6);
            IXQ ixq = new IXQ();
            ixq.A01 = fbUserSession;
            ixq.A07 = migColorScheme;
            ixq.A08 = immutableList;
            ixq.A06 = interfaceC165037nE;
            ixq.A03 = c95f2;
            ixq.A04 = c30405ELp2;
            ixq.A05 = threadKey;
            ixq.A00 = c0x0;
            ixq.A02 = c0Js2;
            ixq.A09 = str2;
            ixq.A0A = quickReplyLoggingType == QuickReplyLoggingType.A02;
            A05.A2W(ixq);
            A05.A0s(4.0f);
            A01.A2P(A05.A2N());
            A01.A2S(EnumC49622Gn.CENTER);
            A01.A10(6.0f);
        }
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m4.get()).markerEnd(5520442, (short) 2);
        A01.A1l(c41681s6.A0E(C36576HZk.class, "IceBreakerPillContainer", -684197697));
        A01.A0v(4.0f);
        if (strA03 == null) {
            strA03 = C24750yX.A03(threadKey);
        }
        A01.A2C(strA03);
        C1GB c1gbA2N = A01.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38707IVw();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A05, this.A01, this.A00, this.A06, this.A09, Boolean.valueOf(this.A0B), this.A0A, this.A04, this.A07, this.A02, this.A03};
    }
}
