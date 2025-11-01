package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.ISc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38610ISc extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_TEXT)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;
    public C89744Gn A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JNQ A06;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A07;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int[] A08;

    public C38610ISc() {
        super("ReactionSegmentedTabs");
        this.A03 = 12;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca A[SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int iBCT;
        ThreadViewColorScheme threadViewColorScheme;
        JNQ jnq = this.A06;
        List list = this.A07;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A03;
        int[] iArr = this.A08;
        int i4 = this.A01;
        int iA04 = AbstractC93754aD.A04(c41681s6, jnq, 0);
        C24750yX.A0G(list, 3);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC16250gj.A1L();
            } else {
                CharSequence charSequence = (CharSequence) obj;
                int i7 = iArr != null ? iArr[i5] : 0;
                boolean zA1P = AnonymousClass001.A1P(i5, i);
                IJI ijiA05 = IVQ.A05(c41681s6);
                IVQ ivq = ijiA05.A01;
                ivq.A00 = i5;
                BitSet bitSet = ijiA05.A02;
                bitSet.set(0);
                ivq.A03 = i2;
                bitSet.set(4);
                ivq.A06 = charSequence;
                bitSet.set(6);
                ivq.A04 = i7;
                bitSet.set(5);
                ivq.A07 = zA1P;
                bitSet.set(1);
                ijiA05.A10(i3);
                AbstractC165607oQ.A1O(c41681s6);
                MessageReactorsFragment messageReactorsFragment = jnq.A00;
                ThreadViewColorScheme threadViewColorScheme2 = messageReactorsFragment.A03;
                if (zA1P) {
                    if (threadViewColorScheme2 != null) {
                        iBCT = threadViewColorScheme2.A0E.B7S();
                        ijiA05.A01.A02 = iBCT;
                        ijiA05.A02.set(3);
                        threadViewColorScheme = messageReactorsFragment.A03;
                        if (threadViewColorScheme == null) {
                            int iBCk = threadViewColorScheme.A0E.BCk();
                            IVQ ivq2 = ijiA05.A01;
                            ivq2.A01 = iBCk;
                            BitSet bitSet2 = ijiA05.A02;
                            bitSet2.set(iA04);
                            C1GB c1gb = c41681s6.A02;
                            ivq2.A05 = c1gb == null ? null : ((C38610ISc) c1gb).A05;
                            ECH.A1K(ijiA05, bitSet2, ijiA05.A03);
                            arrayListA1R.add(ijiA05.A01);
                            i5 = i6;
                        } else {
                            C24750yX.A0O("threadColorScheme");
                        }
                    } else {
                        C24750yX.A0O("threadColorScheme");
                    }
                } else if (threadViewColorScheme2 != null) {
                    iBCT = threadViewColorScheme2.A0E.BCT();
                    ijiA05.A01.A02 = iBCT;
                    ijiA05.A02.set(3);
                    threadViewColorScheme = messageReactorsFragment.A03;
                    if (threadViewColorScheme == null) {
                    }
                } else {
                    C24750yX.A0O("threadColorScheme");
                }
            }
            throw C0RU.createAndThrow();
        }
        ISI isi = new ISI();
        IG6 ig6 = new IG6(isi, c41681s6, 0, 0);
        ig6.A01 = isi;
        ig6.A00 = c41681s6;
        if (isi.A01.isEmpty()) {
            isi.A01 = arrayListA1R;
        } else {
            isi.A01.addAll(arrayListA1R);
        }
        ig6.A01.A00 = AbstractC22352AkD.A01(ig6, i4);
        ig6.A10(20.0f);
        ig6.A0D();
        ISI isi2 = ig6.A01;
        C24750yX.A0C(isi2);
        return isi2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A04, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A08, Integer.valueOf(this.A03), this.A07};
    }
}
