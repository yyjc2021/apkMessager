package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q1 extends AbstractC63432tz {
    public static final C6BA A07 = C6BA.A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6ER A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C9Q1() {
        super("PhotoGridComponent");
        this.A02 = A07;
    }

    public static C9JP A05(C41681s6 c41681s6) {
        C9Q1 c9q1 = new C9Q1();
        C9JP c9jp = new C9JP(c9q1, c41681s6, 0, 0);
        c9jp.A03 = new String[]{"fbUserSession", "isAuthorViewer", "photos"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9jp.A02 = bitSetA1D;
        c9jp.A01 = c9q1;
        c9jp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jp;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0116  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C89744Gn c89744Gn;
        C2GG c2ggA05;
        boolean z2;
        boolean z3;
        boolean z4;
        C9QU c9qu = (C9QU) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A04;
        boolean z5 = this.A06;
        C6BA c6ba = this.A02;
        boolean z6 = c9qu.A01;
        String strA0O = c41681s6.A0O();
        C201309gr c201309gr = new C201309gr();
        c201309gr.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Number numberValueOf = (Number) c41681s6.A0N(c201309gr, strA0O, 1);
        if (numberValueOf == null) {
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            numberValueOf = Integer.valueOf(Math.max(resourcesA09.getDisplayMetrics().widthPixels, resourcesA09.getDisplayMetrics().heightPixels) / 2);
            c41681s6.A0U(c201309gr, numberValueOf, strA0O, 1);
        }
        int iIntValue = numberValueOf.intValue();
        String strA0O2 = c41681s6.A0O();
        ImmutableList immutableList2 = this.A04;
        boolean z7 = this.A06;
        boolean z8 = this.A05;
        C6ER c6er = this.A03;
        boolean z9 = ((C9QU) AbstractC165617oR.A0K(c41681s6)).A01;
        int i = ((C9QU) AbstractC165617oR.A0K(c41681s6)).A00;
        C201609hT c201609hT = new C201609hT();
        c201609hT.A03 = strA0O2;
        c201609hT.A02 = immutableList2;
        c201609hT.A05 = z7;
        c201609hT.A04 = z8;
        c201609hT.A01 = c6er;
        c201609hT.A06 = z9;
        c201609hT.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        float[][] fArr = (float[][]) c41681s6.A0N(c201609hT, strA0O2, 0);
        if (fArr == null) {
            ImmutableList immutableList3 = this.A04;
            boolean z10 = this.A06;
            boolean z11 = this.A05;
            C6ER c6er2 = this.A03;
            boolean z12 = ((C9QU) AbstractC165617oR.A0K(c41681s6)).A01;
            int i2 = ((C9QU) AbstractC165617oR.A0K(c41681s6)).A00;
            C24750yX.A0G(immutableList3, 1);
            int size = immutableList3.size();
            C167377sO c167377sO = new C167377sO(C41681s6.A00(c41681s6));
            fArr = new float[size][];
            for (int i3 = 0; i3 < size; i3++) {
                fArr[i3] = new float[4];
            }
            int i4 = size - 1;
            int i5 = (i4 / i2) + 1;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                int i8 = i7 * i2;
                int i9 = 0;
                while (i9 < i2 && i6 < size) {
                    int i10 = i9;
                    if (z12) {
                        i10 = (i2 - i9) - 1;
                    }
                    int i11 = i10 + i8;
                    int i12 = 0;
                    if (size != 2) {
                        z2 = size == 4;
                    }
                    if (c6er2 != C6ER.A02) {
                        z3 = c6er2 == C6ER.A05;
                    }
                    if (c6er2 != C6ER.A03) {
                        z4 = c6er2 == C6ER.A05;
                    }
                    int i13 = 3;
                    int i14 = 2;
                    if (z2) {
                        i13 = 2;
                        i14 = 1;
                    }
                    int i15 = (i4 / i13) * i13;
                    if (size % i13 == 0) {
                        i13 = 0;
                    }
                    int i16 = i15 - i13;
                    int i17 = size - 1;
                    int i18 = (z2 ? 1 : 2) + i16;
                    boolean zA1U = AbstractC93754aD.A1U(z10 ? 1 : 0, z12 ? 1 : 0);
                    if (i11 == 0) {
                        if ((z3 || zA1U) && !z11) {
                            i12 = 1;
                        }
                    } else if (i11 == i14 && ((z3 || !zA1U) && !z11)) {
                        i12 = 2;
                    }
                    if (((i11 == i16 || i11 == i15) && zA1U) || (i11 == i15 && z4)) {
                        i12 |= 8;
                    }
                    if (((i11 == i17 || i11 == i18) && !zA1U) || (i11 == i17 && z4)) {
                        i12 |= 4;
                    }
                    fArr[i6] = c167377sO.A00(i12);
                    i9++;
                    i6++;
                }
            }
            c41681s6.A0U(c201609hT, fArr, strA0O2, 0);
        }
        int i19 = c9qu.A00;
        AbstractC165637oT.A11(1, fbUserSession, immutableList, c6ba);
        int size2 = immutableList.size();
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            z = true;
        } else {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Photo photo = (Photo) it.next();
                if (photo == null || !photo.A0L) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        int i20 = iIntValue / i19;
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (c89744Gn = ((C9Q1) c1gb).A01) == null) {
            throw AnonymousClass001.A0O();
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0K();
        c26uA01.A1D(iIntValue);
        int i21 = ((size2 - 1) / i19) + 1;
        int i22 = 0;
        for (int i23 = 0; i23 < i21; i23++) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2S(z5 ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START);
            int i24 = i23 * i19;
            for (int i25 = 0; i25 < i19 && i22 < size2; i25++) {
                int i26 = i25;
                if (z6) {
                    i26 = (i19 - i25) - 1;
                }
                if (i26 + i24 < size2) {
                    float[] fArr2 = fArr[i22];
                    Photo photo2 = (Photo) immutableList.get(i22);
                    C207509t3 c207509t3 = new C207509t3();
                    c207509t3.A02 = fArr2;
                    c207509t3.A01 = photo2;
                    c207509t3.A00 = i20;
                    anonymousClass273A01.A2P((C1GB) c89744Gn.A00(c207509t3));
                    i22++;
                }
            }
            if (size2 % i19 > 0 && i23 == i21 - 1) {
                anonymousClass273A01.A1u(z5 ? AnonymousClass277.START : AnonymousClass277.END, (100.0f / i19) * (i19 - r15));
            }
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        }
        if (z) {
            c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A0R();
            c2ggA05.A2P(-1275068417);
            c2ggA05.A23(AnonymousClass277.RIGHT, 2132344832);
            c2ggA05.A1N(2132344832);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A4G, (C45761zk) C272118f.A01(16710));
        } else {
            c2ggA05 = null;
        }
        c26uA01.A2O(c2ggA05);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QU();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QU c9qu = (C9QU) abstractC64162vT;
        ImmutableList immutableList = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(immutableList, 3);
        int size = immutableList.size();
        int i = 2;
        if (size != 2 && size != 4) {
            i = 3;
        }
        Context context = c41681s6.A0C;
        Boolean boolValueOf = Boolean.valueOf((context.getApplicationInfo().flags & 4194304) != 0 ? AbstractC165627oS.A1V(AbstractC165617oR.A0A(context).getLayoutDirection()) : false);
        Integer numValueOf = Integer.valueOf(i);
        c9qu.A01 = boolValueOf.booleanValue();
        c9qu.A00 = numValueOf.intValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null, Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), this.A03, this.A04, this.A02};
    }
}
