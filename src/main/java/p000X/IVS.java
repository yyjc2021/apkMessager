package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVS extends AbstractC63432tz {
    public static final EnumC39744IuD A07 = EnumC39744IuD.A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_TEXT)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JNQ A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39744IuD A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A06;

    public IVS() {
        super("ReactionSegmentedControl");
        this.A05 = A07;
    }

    public static final int A05(int[] iArr, int i, int i2) {
        int length = iArr.length;
        if (length == 0) {
            return i2;
        }
        int i3 = 0;
        int i4 = 0;
        do {
            if (iArr[i3] > i2) {
                i4++;
            }
            i3++;
        } while (i3 < length);
        int i5 = 0;
        int i6 = 0;
        do {
            int i7 = iArr[i5];
            if (i7 <= i2) {
                i7 = 0;
            }
            i6 += i7;
            i5++;
        } while (i5 < length);
        int i8 = (i - i6) / (length - i4);
        return i8 != i2 ? A05(iArr, i, i8) : i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0235  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        int[] iArr;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A02;
        JNQ jnq = this.A04;
        int i3 = this.A00;
        int i4 = this.A01;
        List list = this.A06;
        EnumC39744IuD enumC39744IuD = this.A05;
        String strA0O = c41681s6.A0O();
        J83 j83 = new J83();
        j83.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JLD jld = (JLD) c41681s6.A0N(j83, strA0O, 0);
        if (jld == null) {
            jld = new JLD();
            c41681s6.A0U(j83, jld, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        FbUserSession fbUserSession2 = this.A02;
        int i5 = this.A01;
        List list2 = this.A06;
        JNQ jnq2 = this.A04;
        C40284J8e c40284J8e = new C40284J8e();
        c40284J8e.A03 = strA0O2;
        c40284J8e.A01 = fbUserSession2;
        c40284J8e.A00 = i5;
        c40284J8e.A04 = list2;
        c40284J8e.A02 = jnq2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int[] iArr2 = (int[]) c41681s6.A0N(c40284J8e, strA0O2, 1);
        if (iArr2 == null) {
            int i6 = this.A01;
            List list3 = this.A06;
            JNQ jnq3 = this.A04;
            C24750yX.A0G(list3, 3);
            C24750yX.A0G(jnq3, 4);
            C44301x5 c44301x5 = new C44301x5();
            int size = list3.size();
            iArr2 = new int[size];
            for (int i7 = 0; i7 < size; i7++) {
                IJI ijiA05 = IVQ.A05(c41681s6);
                IVQ ivq = ijiA05.A01;
                ivq.A00 = i7;
                BitSet bitSet = ijiA05.A02;
                bitSet.set(0);
                ivq.A03 = i6;
                bitSet.set(4);
                CharSequence charSequence = (CharSequence) list3.get(i7);
                IVQ ivq2 = ijiA05.A01;
                ivq2.A06 = charSequence;
                BitSet bitSet2 = ijiA05.A02;
                bitSet2.set(6);
                ivq2.A04 = 0;
                bitSet2.set(5);
                ivq2.A07 = true;
                bitSet2.set(1);
                ijiA05.A10(A07 == EnumC39744IuD.A03 ? 12 : 16);
                AbstractC165607oQ.A1O(c41681s6);
                MessageReactorsFragment messageReactorsFragment = jnq3.A00;
                ThreadViewColorScheme threadViewColorScheme = messageReactorsFragment.A03;
                if (threadViewColorScheme != null) {
                    ijiA05.A01.A02 = threadViewColorScheme.A0E.BCT();
                    ijiA05.A02.set(3);
                    ThreadViewColorScheme threadViewColorScheme2 = messageReactorsFragment.A03;
                    if (threadViewColorScheme2 != null) {
                        ijiA05.A01.A01 = threadViewColorScheme2.A0E.BCk();
                        BitSet bitSet3 = ijiA05.A02;
                        bitSet3.set(2);
                        ECH.A1K(ijiA05, bitSet3, ijiA05.A03);
                        IVQ ivq3 = ijiA05.A01;
                        C24750yX.A0C(ivq3);
                        ivq3.measure(c41681s6, 0, 0, c44301x5);
                        iArr2[i7] = c44301x5.A01;
                    }
                }
                C24750yX.A0O("threadColorScheme");
                throw C0RU.createAndThrow();
            }
            c41681s6.A0U(c40284J8e, iArr2, strA0O2, 1);
        }
        C24750yX.A0G(fbUserSession, 3);
        AbstractC22361AkM.A0z(4, jnq, list, enumC39744IuD);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = list.size();
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA00 = size2 - (C0CS.A00(contextA00, 20.0f) * 2);
        EnumC39744IuD enumC39744IuD2 = EnumC39744IuD.A02;
        if (enumC39744IuD == enumC39744IuD2) {
            iA00 -= (size3 - 1) * C0CS.A00(contextA00, 8.0f);
        }
        int length = iArr2.length;
        int i8 = 0;
        for (int i9 : iArr2) {
            i8 += i9;
        }
        Integer num = i8 > iA00 ? C0RG.A01 : enumC39744IuD == enumC39744IuD2 ? C0RG.A0C : C0RG.A00;
        if (num == C0RG.A00) {
            int i10 = length;
            if (length < 1) {
                i10 = 1;
            }
            int iA05 = A05(iArr2, iA00, iA00 / i10);
            iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = iArr2[i11];
                if (i12 < iA05) {
                    i12 = iA05;
                }
                iArr[i11] = i12;
            }
        } else {
            iArr = null;
        }
        C38610ISc c38610ISc = new C38610ISc();
        IJH ijh = new IJH(c38610ISc, c41681s6, 0, 0);
        ijh.A03 = new String[]{"colorStrategy", "fbUserSession", "selectedTab", "tabTextSize", "titles"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        ijh.A02 = bitSetA1D;
        ijh.A01 = c38610ISc;
        ijh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38610ISc.A04 = fbUserSession;
        bitSetA1D.set(1);
        c38610ISc.A06 = jnq;
        bitSetA1D.set(0);
        c38610ISc.A02 = i4;
        bitSetA1D.set(3);
        c38610ISc.A07 = list;
        bitSetA1D.set(4);
        c38610ISc.A00 = i3;
        bitSetA1D.set(2);
        EnumC39744IuD enumC39744IuD3 = EnumC39744IuD.A03;
        c38610ISc.A03 = enumC39744IuD == enumC39744IuD3 ? 12 : 16;
        c38610ISc.A08 = iArr;
        c38610ISc.A01 = enumC39744IuD == enumC39744IuD2 ? 8 : 0;
        ijh.A01.A05 = c41681s6.A0G(IVS.class, "ReactionSegmentedControl", AnonymousClass001.A1a(jld, size2), 823540209);
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            ijh.A0T();
            int iA002 = C0CS.A00(contextA00, 20.0f);
            for (int i13 = 0; i13 < i3; i13++) {
                iA002 += iArr2[i13];
            }
            int i14 = iArr2[i3] + iA002;
            int i15 = iA002 - 64;
            if (i14 < size2) {
                i15 = 0;
            }
            BZA bzaA05 = C25406Bw6.A05(c41681s6);
            AbstractC88894Cm.A05(ijh.A02, ijh.A03, 5);
            ijh.A0D();
            bzaA05.A2Q(ijh.A01);
            C25406Bw6 c25406Bw6 = bzaA05.A01;
            c25406Bw6.A02 = jld;
            c25406Bw6.A00 = i15;
            c1gbA2N = bzaA05.A2N();
        } else {
            if (iIntValue == 2) {
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A0T();
                anonymousClass273A00.A2V();
                AbstractC88894Cm.A05(ijh.A02, ijh.A03, 5);
                ijh.A0D();
                c1gbA2N = AbstractC22352AkD.A0S(ijh.A01, anonymousClass273A00);
                AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A002.A0a(enumC39744IuD == enumC39744IuD3 ? 48.0f : 56.0f);
                anonymousClass273A002.A2U();
                return AbstractC22352AkD.A0S(c1gbA2N, anonymousClass273A002);
            }
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            ijh.A0T();
            AbstractC88894Cm.A05(ijh.A02, ijh.A03, 5);
            ijh.A0D();
            c1gbA2N = ijh.A01;
        }
        C24750yX.A0F(c1gbA2N);
        AnonymousClass273 anonymousClass273A0022 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A0022.A0a(enumC39744IuD == enumC39744IuD3 ? 48.0f : 56.0f);
        anonymousClass273A0022.A2U();
        return AbstractC22352AkD.A0S(c1gbA2N, anonymousClass273A0022);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 823540209) {
            C40743JQm c40743JQm = (C40743JQm) obj;
            C4AQ c4aq = c89744Gn.A00.A01;
            Object[] objArr = c89744Gn.A03;
            JLD jld = (JLD) AbstractC36435HSq.A1I(objArr);
            int iA0N = AbstractC36437HSs.A0N(objArr, 1);
            int i2 = c40743JQm.A00;
            View view = c40743JQm.A01;
            C89744Gn c89744Gn2 = ((IVS) c4aq).A03;
            C18O.A1N(jld, 2, view);
            int left = view.getLeft();
            int i3 = left - 64;
            if (view.getWidth() + left < iA0N) {
                i3 = 0;
            }
            C37313HnJ c37313HnJ = jld.A00;
            if (c37313HnJ != null) {
                c37313HnJ.smoothScrollTo(i3, 0);
            }
            if (c89744Gn2 != null) {
                C40743JQm c40743JQm2 = new C40743JQm();
                c40743JQm2.A01 = view;
                c40743JQm2.A00 = i2;
                c89744Gn2.A00(c40743JQm2);
            }
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, Integer.valueOf(this.A00), this.A03, Integer.valueOf(this.A01), this.A06, this.A05};
    }
}
