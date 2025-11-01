package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.94K */
/* loaded from: classes5.dex */
public final class C94K extends C1H4 {
    public final Drawable A00;
    public final InterfaceC22058Aeu A01;
    public final InterfaceC22059Aev A02;
    public final InterfaceC22142AgS A03;
    public final InterfaceC22208Ahj A04;
    public final InterfaceC22184AhD A05;
    public final ImmutableList A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final int A0E;
    public final Drawable A0F;
    public final InterfaceC22059Aev A0G;
    public final InterfaceC21906AcQ A0H;
    public final boolean A0I;

    public C94K(Drawable drawable, Drawable drawable2, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22059Aev interfaceC22059Aev, InterfaceC22059Aev interfaceC22059Aev2, InterfaceC22142AgS interfaceC22142AgS, InterfaceC22208Ahj interfaceC22208Ahj, InterfaceC21906AcQ interfaceC21906AcQ, InterfaceC22184AhD interfaceC22184AhD, ImmutableList immutableList, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C18Q.A0J(1, immutableList, str, interfaceC22142AgS, interfaceC22208Ahj);
        AbstractC93754aD.A1M(interfaceC22184AhD, interfaceC22058Aeu);
        C24750yX.A0G(interfaceC21906AcQ, 20);
        this.A06 = immutableList;
        this.A07 = str;
        this.A03 = interfaceC22142AgS;
        this.A04 = interfaceC22208Ahj;
        this.A05 = interfaceC22184AhD;
        this.A01 = interfaceC22058Aeu;
        this.A0B = z;
        this.A0C = z2;
        this.A00 = drawable;
        this.A02 = interfaceC22059Aev;
        this.A0D = z3;
        this.A0F = drawable2;
        this.A0G = interfaceC22059Aev2;
        this.A09 = z4;
        this.A08 = z5;
        this.A0A = z6;
        this.A0I = z7;
        this.A0E = i;
        this.A0H = interfaceC21906AcQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AnonymousClass271 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, InterfaceC22059Aev interfaceC22059Aev, ImmutableList immutableList, Set set, int i, int i2, int i3, int i4, boolean z) {
        Drawable drawable;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        Iterator<E> it = immutableList.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            MessageReactionCount messageReactionCount = (MessageReactionCount) next;
            if (messageReactionCount == null) {
                C24750yX.A0F(messageReactionCount);
            }
            c2h4A0V.A00(A07(c2h4A0V, messageReactionCount, set, i));
            i5 = i6;
        }
        if (this.A0D && this.A0A) {
            if (z) {
                if (i2 > i3 + 1) {
                    c2h4A0V.A00(A06(fbUserSession, c2h4A0V, interfaceC22059Aev, i2 - i3));
                }
                if (immutableList.size() < i4) {
                }
            }
        } else if (z) {
            if (immutableList.size() < i4) {
                Drawable drawableAWd = this.A01.AWd(C41681s6.A00(c2h4A0V.A00), this.A04, false);
                InterfaceC22059Aev interfaceC22059Aev2 = this.A02;
                C170667xy c170667xy = null;
                if (interfaceC22059Aev2 != null && (drawable = this.A00) != null) {
                    String str = this.A07;
                    String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031400);
                    C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, AbstractC480029j.A05(c2h4A0V, C8t6.A01(num))), 0, AbstractC480029j.A05(c2h4A0V, C8t6.A01(C0RG.A0Y)));
                    int iA01 = C8t6.A01(C0RG.A0j);
                    c170667xy = new C170667xy(drawableAWd, drawable, AbstractC165637oT.A0K(c29xA0M, AbstractC165607oQ.A0s(C0RG.A1O, 0, AbstractC480029j.A05(c2h4A0V, iA01)), 0, AbstractC480029j.A05(c2h4A0V, iA01)), interfaceC22059Aev2, str, strA08, C01882._name_removed__res_0x7f190040, C01882._name_removed__res_0x7f190040);
                }
                c2h4A0V.A00(c170667xy);
            }
        }
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0d);
    }

    private final C95U A06(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, InterfaceC22059Aev interfaceC22059Aev, int i) throws Resources.NotFoundException {
        InterfaceC22058Aeu interfaceC22058Aeu = this.A01;
        Context contextA00 = C41681s6.A00(interfaceC881248q.AgU());
        InterfaceC22208Ahj interfaceC22208Ahj = this.A04;
        Drawable drawableAWd = interfaceC22058Aeu.AWd(contextA00, interfaceC22208Ahj, false);
        int iB8p = interfaceC22208Ahj.B8p(contextA00, fbUserSession, C0RG.A01, false);
        String strA00 = C0RB.A00(C18N.A0F(contextA00), Integer.valueOf(i), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
        InterfaceC22059Aev interfaceC22059Aev2 = this.A0G;
        if (interfaceC22059Aev2 == null) {
            return null;
        }
        String str = this.A07;
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132031402);
        if (this.A0A) {
            interfaceC22059Aev2 = interfaceC22059Aev;
        }
        Drawable drawable = this.A0F;
        C29Y c29y = C29X.A02;
        C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, AbstractC480029j.A05(interfaceC881248q, C8t6.A01(C0RG.A0C))), 0, AbstractC480029j.A05(interfaceC881248q, C8t6.A01(C0RG.A0Y)));
        int iA01 = C8t6.A01(C0RG.A0j);
        long jA05 = AbstractC480029j.A05(interfaceC881248q, iA01);
        return new C95U(drawableAWd, drawable, AbstractC165637oT.A0K(c29xA0M, AbstractC165607oQ.A0s(C0RG.A1O, 0, jA05), 0, AbstractC480029j.A05(interfaceC881248q, iA01)), interfaceC22059Aev2, str, strA08, strA00, iB8p);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C94M A07(InterfaceC881248q interfaceC881248q, MessageReactionCount messageReactionCount, Set set, int i) {
        boolean z;
        String str = this.A07;
        String str2 = messageReactionCount.A02;
        String strA0b = AbstractC10760Rg.A0b(str, str2, '_');
        C24750yX.A0C(str2);
        int i2 = messageReactionCount.A00;
        boolean z2 = messageReactionCount.A05;
        InterfaceC22208Ahj interfaceC22208Ahj = this.A04;
        InterfaceC22184AhD interfaceC22184AhD = this.A05;
        InterfaceC22058Aeu interfaceC22058Aeu = this.A01;
        InterfaceC22142AgS interfaceC22142AgS = this.A03;
        boolean z3 = this.A0B;
        C29Y c29y = C29X.A02;
        C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, AbstractC480029j.A05(interfaceC881248q, C8t6.A01(C0RG.A0C))), 0, AbstractC480029j.A05(interfaceC881248q, C8t6.A01(C0RG.A0Y)));
        boolean z4 = this.A09;
        if (z4) {
            z = set.contains(str2);
        }
        C94M c94m = new C94M(c29xA0M, interfaceC22058Aeu, interfaceC22142AgS, interfaceC22208Ahj, interfaceC22184AhD, str2, str, messageReactionCount.A03, i2, i, z2, z3, z4, z);
        AbstractC138016dJ.A01(c94m, strA0b);
        return c94m;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        int i = this.A0I ? 4 : 5;
        int i2 = this.A0E;
        int i3 = i * i2;
        int i4 = i3 - 2;
        ImmutableList immutableList = this.A06;
        Object objA00 = C2J4.A00(c479229a, new C22462Am2(this, 24), new Object[]{immutableList});
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22462Am2(this, 25));
        Object objA002 = c2jgA00.A00();
        Object objA003 = C2J4.A00(c479229a, new C188018sx(5, objA002, this), new Object[]{objA002});
        Set set = (Set) C2J4.A00(c479229a, new C187348rc(48, objA003, objA00, this), new Object[]{objA00, objA003});
        C2J4.A00(c479229a, new C187348rc(47, objA003, objA00, this), new Object[]{objA00, objA003});
        InterfaceC22059Aev interfaceC22059Aev = (C94N) C2J4.A00(c479229a, new C22500Ame(i4, 21, c479229a, this), new Object[]{immutableList});
        C2JI.A00(c479229a, new C188018sx(4, c2jgA00, this), new Object[]{immutableList});
        float size = immutableList.size();
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        boolean z2 = this.A0D;
        if (z2 && this.A0G != null && size > i && !this.A0A) {
            C29Y c29y = C29X.A02;
            C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC93754aD.A0S(C0RG.A0C, 1.0f, 1), C0RG.A00, new C22691Apr(i, 22, this));
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            if (immutableList.size() >= i) {
                int i5 = i - 1;
                int i6 = 0;
                ImmutableList immutableListSubList = immutableList.subList(0, i5);
                C24750yX.A0C(immutableListSubList);
                Iterator<E> it = immutableListSubList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    MessageReactionCount messageReactionCount = (MessageReactionCount) next;
                    if (messageReactionCount == null) {
                        C24750yX.A0F(messageReactionCount);
                    }
                    c2h4A0V.A00(A07(c2h4A0V, messageReactionCount, set, 1));
                    i6 = i7;
                }
                c2h4A0V.A00(A06(fbUserSessionA0G, c2h4A0V, interfaceC22059Aev, immutableList.size() - i5));
            }
            return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Y);
        }
        int iMin = Math.min((int) Math.ceil(size / i), i2);
        int iMin2 = Math.min(i, immutableList.size());
        C29Y c29y2 = C29X.A02;
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(null, C0RG.A00, C187118rD.A00(this, 4));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        int i8 = 0;
        int i9 = 0;
        while (i9 < iMin) {
            int i10 = (int) size;
            int i11 = iMin2;
            boolean z3 = true;
            boolean z4 = this.A0C && (iMin2 == i3 || iMin2 == immutableList.size() || (this.A0A && iMin2 == i4 && immutableList.size() > i4 + 1));
            if (z2) {
                if (!z4 || (i10 > i && !this.A0A)) {
                    z3 = false;
                }
                z4 = z3;
            }
            ImmutableList immutableListSubList2 = immutableList.subList(i8, iMin2);
            C24750yX.A0C(immutableListSubList2);
            int i12 = i;
            c2h4A0V2.A00(A05(fbUserSessionA0G, c2h4A0V2, interfaceC22059Aev, immutableListSubList2, set, i9 + 1, i10, i4, i12, z4));
            if (z4 && iMin2 - i8 >= i) {
                ImmutableList immutableListM410of = ImmutableList.m410of();
                C24750yX.A0C(immutableListM410of);
                c2h4A0V2.A00(A05(fbUserSessionA0G, c2h4A0V2, interfaceC22059Aev, immutableListM410of, set, i9 + 2, i10, i4, i12, z4));
            }
            if (iMin2 == i3 || iMin2 == immutableList.size() || ((z = this.A0A) && iMin2 == i4 && immutableList.size() > i4 + 1)) {
                break;
            }
            iMin2 = Math.min(iMin2 + i, immutableList.size());
            if (z) {
                int i13 = i4 + 1;
                int i14 = i4;
                if (immutableList.size() == i13) {
                    i14 = i13;
                }
                iMin2 = Math.min(iMin2, i14);
            }
            i9++;
            i8 = i11;
        }
        return C2H5.A0F(c41681s6, c2h4A0V2, c29xA0Y2);
    }
}
