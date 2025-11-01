package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BmJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24842BmJ extends C1H4 {
    public FbUserSession A00;
    public C52082Sn A01;
    public E6R A02;
    public ThreadSummary A03;
    public InterfaceC30117E9d A04;
    public MigColorScheme A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public boolean A0D;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0098  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        String strA08;
        E6R e6r;
        boolean z;
        boolean z2;
        C24493Bgg c24493Bgg;
        DBA dbaA02;
        boolean z3;
        int i2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A05;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29291DqG.A00);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93994ad c93994adA05 = C93974ab.A05(c41681s62);
        FbUserSession fbUserSession = this.A00;
        c93994adA05.A2P(fbUserSession);
        C22884AtG c22884AtG = new C22884AtG(c41681s62, new C22885AtH());
        C22885AtH c22885AtH = c22884AtG.A01;
        c22885AtH.A00 = fbUserSession;
        BitSet bitSet = c22884AtG.A02;
        bitSet.set(1);
        c22885AtH.A03 = migColorScheme;
        bitSet.set(zA1b ? 1 : 0);
        c22885AtH.A01 = C29T.A08;
        bitSet.set(2);
        c22885AtH.A02 = C29T.A0C;
        bitSet.set(3);
        if (this.A0D) {
            E6R e6r2 = this.A02;
            if (!(e6r2 instanceof BVH)) {
                if (e6r2 instanceof BVG) {
                    i = 2132023412;
                    if (this.A03 == null) {
                        i = 2132023417;
                    }
                }
                c22885AtH.A04 = strA08;
                bitSet.set(4);
                c93994adA05.A01.A04 = c22884AtG.A2N();
                c93994adA05.A2T(new C28262DSi(this.A07, 6));
                c93994adA05.A2W(zA1b);
                c93994adA05.A2R(migColorScheme);
                e6r = this.A02;
                z = e6r instanceof BVH;
                if (z) {
                }
                z2 = e6r instanceof BVG;
                if (z2) {
                }
                c2h4A0V.A00(c93994adA05.A2N());
                if (e6r instanceof BVF) {
                }
                return AbstractC22358AkJ.A0S(c24493Bgg, c41681s6, c2h4A0V, c29xA0V);
            }
            strA08 = AbstractC480029j.A09(c2h4A0V, ((BVH) e6r2).A00.A02, 2132023415);
            c22885AtH.A04 = strA08;
            bitSet.set(4);
            c93994adA05.A01.A04 = c22884AtG.A2N();
            c93994adA05.A2T(new C28262DSi(this.A07, 6));
            c93994adA05.A2W(zA1b);
            c93994adA05.A2R(migColorScheme);
            e6r = this.A02;
            z = e6r instanceof BVH;
            if (z) {
                int i3 = AbstractC93944aY.A00;
                DBA dbaA022 = DBA.A02(c2h4A0V, this.A0D ? 2132023413 : 2132034131);
                dbaA022.A02 = migColorScheme;
                DBA.A06(dbaA022, c2h4A0V, this.A0D ? 2132023413 : 2132034131);
                DBA.A08(dbaA022, c2jgA00, this, 20);
                c93994adA05.A2U(dbaA022.A09());
            }
            z2 = e6r instanceof BVG;
            if (z2) {
                ThreadSummary threadSummary = this.A03;
                int i4 = AbstractC93944aY.A00;
                if (threadSummary != null) {
                    dbaA02 = DBA.A02(c2h4A0V, 2132023411);
                    dbaA02.A02 = migColorScheme;
                    DBA.A06(dbaA02, c2h4A0V, 2132023411);
                    dbaA02.A05 = AbstractC165607oQ.A1b(((BVG) e6r).A01);
                    i2 = 48;
                } else {
                    dbaA02 = DBA.A02(c2h4A0V, 2132034131);
                    dbaA02.A02 = migColorScheme;
                    DBA.A06(dbaA02, c2h4A0V, 2132034131);
                    ImmutableList immutableList = ((BVG) e6r).A01;
                    if (immutableList.size() < 2 || ((immutableList instanceof Collection) && immutableList.isEmpty())) {
                        z3 = false;
                        dbaA02.A05 = z3;
                        i2 = 49;
                    } else {
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            if (C18N.A0Z(it).A1R != null) {
                                z3 = true;
                                break;
                            }
                        }
                        z3 = false;
                        dbaA02.A05 = z3;
                        i2 = 49;
                    }
                }
                c93994adA05.A2U(DBA.A03(dbaA02, this, i2));
            }
            c2h4A0V.A00(c93994adA05.A2N());
            if (e6r instanceof BVF) {
                List list = ((BVF) e6r).A00;
                Function1 function1 = this.A0B;
                boolean z4 = this.A0D;
                AbstractC22357AkI.A1T(fbUserSession, list, 3);
                C24750yX.A0G(function1, 4);
                C24492Bgf c24492Bgf = new C24492Bgf();
                c24492Bgf.A00 = fbUserSession;
                c24492Bgf.A01 = migColorScheme;
                c24492Bgf.A02 = list;
                c24492Bgf.A03 = function1;
                c24492Bgf.A04 = z4;
                c24493Bgg = c24492Bgf;
            } else if (z) {
                BVH bvh = (BVH) e6r;
                BR7 br7 = bvh.A00;
                boolean z5 = bvh.A03;
                Integer num = bvh.A01;
                Function1 function12 = this.A0C;
                C29963E3e c29963E3eA00 = C29963E3e.A00(c2jgA00, 32);
                C24750yX.A0G(fbUserSession, 1);
                C18O.A1N(br7, 3, num);
                C24750yX.A0G(function12, 6);
                C24673Bja c24673Bja = new C24673Bja();
                c24673Bja.A00 = fbUserSession;
                c24673Bja.A02 = migColorScheme;
                c24673Bja.A01 = br7;
                c24673Bja.A06 = z5;
                c24673Bja.A03 = num;
                c24673Bja.A05 = function12;
                c24673Bja.A04 = c29963E3eA00;
                c24493Bgg = c24673Bja;
            } else {
                if (!z2) {
                    throw AnonymousClass001.A0L("Unknown screen type");
                }
                BVG bvg = (BVG) e6r;
                ImmutableList immutableList2 = bvg.A01;
                if (!immutableList2.isEmpty()) {
                    C24008BXh c24008BXhA05 = C25453Bwr.A05(c41681s62);
                    C25453Bwr c25453Bwr = c24008BXhA05.A01;
                    c25453Bwr.A00 = fbUserSession;
                    BitSet bitSet2 = c24008BXhA05.A02;
                    bitSet2.set(1);
                    c25453Bwr.A05 = immutableList2;
                    bitSet2.set(4);
                    c25453Bwr.A02 = this.A04;
                    bitSet2.set(2);
                    c25453Bwr.A01 = this.A01;
                    bitSet2.set(3);
                    c25453Bwr.A03 = migColorScheme;
                    bitSet2.set(zA1b ? 1 : 0);
                    c24008BXhA05.A0L();
                    AbstractC88894Cm.A04(bitSet2, c24008BXhA05.A03);
                    c24008BXhA05.A0D();
                    c2h4A0V.A00(c24008BXhA05.A01);
                }
                BR7 br72 = bvg.A00;
                Function1 function13 = this.A0B;
                Function0 function0 = this.A09;
                C24750yX.A0G(fbUserSession, 1);
                C18O.A1N(function13, 4, function0);
                C24493Bgg c24493Bgg2 = new C24493Bgg();
                c24493Bgg2.A00 = fbUserSession;
                c24493Bgg2.A02 = migColorScheme;
                c24493Bgg2.A01 = br72;
                c24493Bgg2.A04 = function13;
                c24493Bgg2.A03 = function0;
                c24493Bgg = c24493Bgg2;
            }
            return AbstractC22358AkJ.A0S(c24493Bgg, c41681s6, c2h4A0V, c29xA0V);
        }
        i = 2132034133;
        strA08 = AbstractC480029j.A08(c2h4A0V, i);
        c22885AtH.A04 = strA08;
        bitSet.set(4);
        c93994adA05.A01.A04 = c22884AtG.A2N();
        c93994adA05.A2T(new C28262DSi(this.A07, 6));
        c93994adA05.A2W(zA1b);
        c93994adA05.A2R(migColorScheme);
        e6r = this.A02;
        z = e6r instanceof BVH;
        if (z) {
        }
        z2 = e6r instanceof BVG;
        if (z2) {
        }
        c2h4A0V.A00(c93994adA05.A2N());
        if (e6r instanceof BVF) {
        }
        return AbstractC22358AkJ.A0S(c24493Bgg, c41681s6, c2h4A0V, c29xA0V);
    }
}
