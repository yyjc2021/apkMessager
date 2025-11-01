package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.9Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196499Ns extends C1H4 {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final MessageReactionsCount A02;
    public final InterfaceC22221Ahy A03;
    public final InterfaceC21908AcS A04;
    public final boolean A05;
    public final C1GB A06;
    public final InterfaceC22058Aeu A07;
    public final InterfaceC22208Ahj A08;
    public final InterfaceC22184AhD A09;
    public final String A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C196499Ns(FbUserSession fbUserSession, C1GB c1gb, ThreadKey threadKey, MessageReactionsCount messageReactionsCount, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22221Ahy interfaceC22221Ahy, InterfaceC22208Ahj interfaceC22208Ahj, InterfaceC22184AhD interfaceC22184AhD, InterfaceC21908AcS interfaceC21908AcS, String str, boolean z, boolean z2, boolean z3) {
        C18O.A1N(fbUserSession, 1, str);
        this.A00 = fbUserSession;
        this.A04 = interfaceC21908AcS;
        this.A06 = c1gb;
        this.A02 = messageReactionsCount;
        this.A0A = str;
        this.A03 = interfaceC22221Ahy;
        this.A08 = interfaceC22208Ahj;
        this.A09 = interfaceC22184AhD;
        this.A07 = interfaceC22058Aeu;
        this.A0B = z;
        this.A05 = z2;
        this.A0C = z3;
        this.A01 = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005d  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        Drawable drawableB3u;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22462Am2(this, 26));
        MessageReactionsCount messageReactionsCount = this.A02;
        List list = (List) C2J4.A00(c479229a, new C188018sx(7, c2jgA00, this), new Object[]{messageReactionsCount, c2jgA00.A00()});
        C2JI.A00(c479229a, new C188018sx(6, c2jgA00, this), new Object[]{messageReactionsCount});
        long j = messageReactionsCount.A00;
        boolean zIsEmpty = list.isEmpty();
        C94K c94k = null;
        ALQ alq = new ALQ(this, list, j);
        C131016Ek c131016Ek = (C131016Ek) this.A04;
        C7JJ c7jj = (C7JJ) c131016Ek.A01.A01.A00(C7JJ.A01);
        if (c7jj != null) {
            z = this.A01 != null;
        }
        C2JG c2jgA002 = C2JB.A00(c479229a, AZH.A00);
        boolean zA1P = z ? AnonymousClass001.A1P(c7jj.A00 ? 1 : 0, 1) : AbstractC165627oS.A1Y(c2jgA002);
        ALN aln = new ALN(c2jgA002, this, z);
        ALL all = new ALL(this, list);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C28u c28u = ((AbstractC187088rA) c131016Ek.A00).A0F ? C28u.FLEX_END : C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        boolean z2 = false;
        C2GO c2goA00 = C2GL.A00(c2h4A0V2.A00);
        c2goA00.A2P(this.A06);
        c2h4A0V2.A00(c2goA00.A2N());
        c2h4A0V.A00(C2H5.A0g(c41681s62, c2h4A0V2, null, null, null, null, null, enumC25949CKv, false));
        C29X c29xA002 = C61672qw.A00(null, num, 0.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        if (!zIsEmpty) {
            ImmutableList immutableListA0d = C18N.A0d(list);
            String str = this.A0A;
            InterfaceC22208Ahj interfaceC22208Ahj = this.A08;
            InterfaceC22184AhD interfaceC22184AhD = this.A09;
            C94L c94l = C94L.A00;
            Drawable drawableAXm = interfaceC22184AhD.AXm(AbstractC480329m.A00(c2h4A0V3));
            boolean z3 = this.A0B;
            if (z3) {
                z2 = z3;
                drawableB3u = interfaceC22184AhD.B3u(AbstractC480329m.A00(c2h4A0V3));
            } else {
                drawableB3u = null;
            }
            c94k = new C94K(drawableAXm, drawableB3u, c94l, all, aln, alq, interfaceC22208Ahj, new ALS(), interfaceC22184AhD, immutableListA0d, str, 5, false, true, z2, true, false, zA1P, this.A0C);
        }
        c2h4A0V.A00(AbstractC165607oQ.A0c(c94k, c41681s62, c2h4A0V3, c29xA002));
        return C2H5.A0I(c41681s6, c2h4A0V, c29xA00, c28u);
    }
}
