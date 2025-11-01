package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.loader.HighlightsTabFeedLoaderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bqd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25110Bqd extends C1H4 {
    public MutableLiveData A00;
    public FbUserSession A01;
    public C22648ApA A02;
    public HighlightsTabFeedLoaderState A03;
    public C22711AqC A04;
    public C22487AmR A05;
    public EAE A06;
    public MigColorScheme A07;
    public InterfaceC36356HPh A08;
    public ImmutableList A09;
    public static final long A0A = AbstractC22358AkJ.A08();
    public static final long A0C = AbstractC165627oS.A0B();
    public static final long A0B = AbstractC165617oR.A06();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C873844v c873844v;
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        Integer num = this.A03.A01;
        Integer num2 = C0RG.A01;
        if (num == num2 && (c873844v = c120855moA00.A00) != null) {
            c873844v.A03();
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num2, 0)), C22383Akj.A0B(c479229a, this, 10));
        long j = A0C;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(A0B), AbstractC22352AkD.A0f(j), AbstractC22352AkD.A0f(j));
        C29102DnB c29102DnB = new C29102DnB(this, 28);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, A0A);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0j = AbstractC22359AkK.A0j(c41681s62, false);
        c2heA0j.A2h(2132029360);
        c2heA0j.A2X();
        c2heA0j.A2U();
        AbstractC22358AkJ.A1H(c2h4A0V, this.A07, c2heA0j);
        C2HE c2heA0j2 = AbstractC22359AkK.A0j(c41681s62, false);
        AbstractC93744aC.A1E(c2heA0j2, EnumC45451zD.A05);
        AbstractC22356AkH.A1N(c2heA0j2, 2132029359);
        AbstractC22358AkJ.A1H(c2h4A0V, this.A07, c2heA0j2);
        c120905mt.A00(C2H5.A0B(c41681s6, c2h4A0V, c29xA00));
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0V, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, null, c29102DnB, null, null, null, true, true, true, true, true, false, false);
    }
}
