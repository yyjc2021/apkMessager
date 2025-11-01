package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bv6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25344Bv6 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C25344Bv6() {
        super("FBMessengerCallToActionButtonContainerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25572Bym c25572Bym = (C25572Bym) AbstractC165617oR.A0K(c41681s6);
        int i = c25572Bym.A00;
        List list = c25572Bym.A01;
        boolean z = c25572Bym.A02;
        C24750yX.A0G(list, 2);
        if (list.isEmpty()) {
            return null;
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        BuE buE = new BuE();
        BYO byo = new BYO(buE, c41681s6, 0, 0);
        byo.A03 = new String[]{"componentSideMargin", "componentSpacing", "componentWidth", "ctaComponents", "vertical"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        byo.A02 = bitSetA1D;
        byo.A01 = buE;
        byo.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        buE.A03 = list;
        bitSetA1D.set(3);
        buE.A04 = z;
        bitSetA1D.set(4);
        C41731sB c41731sB = ((AbstractC88894Cm) byo).A02;
        buE.A01 = c41731sB.A01(8.0f);
        byo.A02.set(1);
        byo.A01.A00 = c41731sB.A01(12.0f);
        BitSet bitSet = byo.A02;
        bitSet.set(0);
        byo.A01.A02 = i;
        bitSet.set(2);
        anonymousClass273A00.A2O(byo);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25572Bym();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        Message message;
        RandomAccess randomAccess;
        C25572Bym c25572Bym = (C25572Bym) abstractC64162vT;
        Integer numValueOf = null;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1K(l02, c118825ig);
        Context context = c41681s6.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C273418w c273418wA00 = C273318u.A00(69216);
        C273418w c273418wA002 = AbstractC29061Hl.A00(context, fbUserSessionA0G, 66539);
        List listAeZ = l02.AeZ(32);
        Boolean boolValueOf = true;
        if (AbstractC165607oQ.A1a(listAeZ)) {
            randomAccess = C17700kr.A00;
        } else {
            boolean z2 = l02.getBoolean(56, true);
            ArrayList arrayListA0r = C18O.A0r(listAeZ);
            int size = listAeZ.size();
            for (int i = 0; i < size; i++) {
                arrayListA0r.add(C36597Ha8.A02(c41681s6, (L02) listAeZ.get(i), c118825ig));
            }
            C178808ar c178808ar = (C178808ar) C273418w.A0D(c273418wA00);
            C181278g2 c181278g2 = (C181278g2) C273418w.A0D(c273418wA002);
            AFJ afj = (AFJ) AbstractC42032JuC.A01(c118825ig).A00(AFJ.class);
            int iA00 = c178808ar.A00(context, (afj == null || (message = afj.A01) == null) ? false : c181278g2.A00(message));
            numValueOf = Integer.valueOf(iA00);
            randomAccess = arrayListA0r;
            if (z2) {
                int size2 = arrayListA0r.size();
                randomAccess = arrayListA0r;
                if (size2 == 2) {
                    C41731sB c41731sB = c41681s6.A0E;
                    C24750yX.A0C(c41731sB);
                    int iA01 = ((iA00 - (c41731sB.A01(12.0f) * 2)) / arrayListA0r.size()) - c41731sB.A01(8.0f);
                    C44301x5 c44301x5 = new C44301x5();
                    Iterator it = arrayListA0r.iterator();
                    while (true) {
                        z = false;
                        if (!it.hasNext()) {
                            break;
                        }
                        ((C1GB) it.next()).measure(c41681s6, 0, 0, c44301x5);
                        if (c44301x5.A01 > iA01) {
                            z = true;
                            break;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                    randomAccess = arrayListA0r;
                }
            }
        }
        c25572Bym.A00 = numValueOf.intValue();
        c25572Bym.A01 = (List) randomAccess;
        c25572Bym.A02 = boolValueOf.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
