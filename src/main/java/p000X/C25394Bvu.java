package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25394Bvu extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25394Bvu() {
        super("ManageChannelInboxUnitComponent");
        this.A05 = true;
    }

    public static BZ4 A05(C41681s6 c41681s6) {
        C25394Bvu c25394Bvu = new C25394Bvu();
        BZ4 bz4 = new BZ4(c25394Bvu, c41681s6, 0, 0);
        bz4.A03 = new String[]{"callerContext", "colorScheme", "fbUserSession", "fragmentManager", "threadSummary"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bz4.A02 = bitSetA1D;
        bz4.A01 = c25394Bvu;
        bz4.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz4;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableList immutableListM410of;
        FbUserSession fbUserSession = this.A01;
        ThreadSummary threadSummary = this.A03;
        MigColorScheme migColorScheme = this.A04;
        C0X0 c0x0 = this.A00;
        CallerContext callerContext = this.A02;
        boolean z = this.A05;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, threadSummary, migColorScheme, c0x0);
        C24750yX.A0G(callerContext, 5);
        Context contextA00 = C41681s6.A00(c41681s6);
        C53742aO c53742aO = (C53742aO) C28231Dh.A01(contextA00, 65583);
        C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
        C51412Ph c51412Ph = (C51412Ph) C1C7.A05(fbUserSession, 16787);
        int i = C2IH.A07.textSizeResId;
        C53072Yi c53072Yi = ((C53062Yh) c51412Ph.A00(threadSummary)).A00;
        if (c53072Yi == null) {
            c53072Yi = C53072Yi.A01;
            C24750yX.A0C(c53072Yi);
        }
        C53792aT c53792aTA01 = c53742aO.A01(new C53792aT(c53072Yi.A00), i);
        CharSequence charSequence = c53792aTA01.A00;
        if (charSequence != null) {
            if (AbstractC29281Ij.A09(charSequence)) {
                ((C0NH) C272118f.A01(65727)).DBI("ManageChannelInboxUnitComponentSpec", AbstractC10760Rg.A0W("Empty channel name for thread ", threadSummary.A0i.A0w()));
                c53792aTA01 = new C53792aT("-");
            }
            GwE gwE = new GwE(0, callerContext, c0x0, c41681s6, migColorScheme, fbUserSession, threadSummary);
            if (z) {
                EnumC34141dR enumC34141dR = EnumC34141dR.A1K;
                C2JK c2jk = C2JK.SIZE_36;
                charSequence = c53792aTA01.A00;
                if (charSequence != null) {
                    immutableListM410of = ImmutableList.m411of((Object) DAC.A01(enumC34141dR, c2jk, gwE, migColorScheme, C18O.A0f(contextA00, charSequence, 2132019910)));
                }
            } else {
                immutableListM410of = ImmutableList.m410of();
            }
            C58H c58hA05 = C58G.A05(c41681s6);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = threadSummary.A0i.A0w();
            c1083656wA0c.A0C = z;
            charSequence = c53792aTA01.A00;
            if (charSequence != null) {
                c1083656wA0c.A08(charSequence);
                c1083656wA0c.A05(migColorScheme);
                AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                anonymousClass572.A02(migColorScheme);
                anonymousClass572.A01(AbstractC53282Ze.A09);
                anonymousClass572.A03(c36571hz.A0G(threadSummary, 0, false, false));
                c1083656wA0c.A03 = anonymousClass572.A00();
                c1083656wA0c.A06(immutableListM410of);
                AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
                return c58hA05.A2N();
            }
        }
        AnonymousClass066.A00(charSequence);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, Boolean.valueOf(this.A05), this.A01, this.A00, C18N.A0g(), this.A03};
    }
}
