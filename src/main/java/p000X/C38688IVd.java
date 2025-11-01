package p000X;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38688IVd extends AbstractC63432tz {
    public static final int A0J;
    public static final Typeface A0K;
    public static final Layout.Alignment A0L;
    public static final Layout.Alignment[] A0M;
    public static final TextUtils.TruncateAt[] A0N;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC50589Ob5 A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44259Ktg A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0I;

    static {
        Typeface typeface = Typeface.DEFAULT;
        A0J = typeface.getStyle();
        A0K = typeface;
        A0L = Layout.Alignment.ALIGN_NORMAL;
        A0M = Layout.Alignment.values();
        A0N = TextUtils.TruncateAt.values();
    }

    public C38688IVd() {
        super("LinkableTextWithEntitiesComponent");
        this.A01 = Integer.MAX_VALUE;
        this.A02 = Integer.MIN_VALUE;
        this.A0I = true;
        this.A00 = 1.0f;
        this.A0E = A0L;
        this.A07 = -16777216;
        this.A08 = -15460317;
        this.A09 = 0;
        this.A0A = 1;
        this.A0B = 13;
        this.A0C = A0J;
        this.A0D = A0K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpannableStringBuilder A05(Typeface typeface, GSD gsd, C41876Jqw c41876Jqw, InterfaceC50589Ob5 interfaceC50589Ob5, InterfaceC44259Ktg interfaceC44259Ktg, int i, int i2, int i3, boolean z) {
        C37172Hjq c37172Hjq;
        HT4 ht4 = (HT4) interfaceC50589Ob5;
        String strA0k = ht4.A0k();
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0k);
        C4GG c4ggA0T = AbstractC36440HSv.A0T(ht4, C58462jc.class, -938283306, -378253412);
        while (c4ggA0T.hasNext()) {
            C58462jc c58462jc = (C58462jc) c4ggA0T.next();
            try {
                C40924JYd c40924JYdA01 = AbstractC41008Jaf.A01(strA0k, ECG.A02(c58462jc), ECG.A01(c58462jc));
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(new ForegroundColorSpan(i));
                arrayListA0t.add(new AbsoluteSizeSpan(i2));
                C37197HkF c37197HkF = new C37197HkF(null);
                c37197HkF.A00 = typeface;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c37197HkF);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i4 = c40924JYdA01.A01;
                    spannableStringBuilderA0A.setSpan(next, i4, c40924JYdA01.A00 + i4, i3);
                }
                if (z) {
                    C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1298275357, 2012351341);
                    if (interfaceC44259Ktg != null) {
                        C37172Hjq c37172Hjq2 = new C37172Hjq();
                        c37172Hjq2.A01 = interfaceC44259Ktg;
                        c37172Hjq2.A00 = c58462jcA0K;
                        c37172Hjq = c37172Hjq2;
                    } else if (c58462jcA0K != null) {
                        String strA02 = c41876Jqw.A02(c58462jcA0K);
                        if (strA02 == null) {
                            strA02 = c58462jcA0K.A0o();
                            if (!Platform.stringIsNullOrEmpty(strA02)) {
                            }
                        }
                        C39263Ikq c39263Ikq = new C39263Ikq();
                        c39263Ikq.A01 = gsd;
                        c39263Ikq.A02 = strA02;
                        c39263Ikq.A00 = i;
                        c37172Hjq = c39263Ikq;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int i5 = c40924JYdA01.A01;
                    spannableStringBuilderA0A.setSpan(c37172Hjq, i5, c40924JYdA01.A00 + i5, i3);
                }
            } catch (J08 e) {
                C18960nH.A0M("LinkableTextWithEntitiesComponentSpec", "Error processing text %s with offset %d and length %d", e, C18O.A1a(strA0k, Integer.valueOf(ECG.A02(c58462jc)), ECG.A01(c58462jc)));
            }
        }
        return spannableStringBuilderA0A;
    }

    public static C38392IJp A06(C41681s6 c41681s6, int i) {
        C38688IVd c38688IVd = new C38688IVd();
        C38392IJp c38392IJp = new C38392IJp(c38688IVd, c41681s6, 0, i);
        c38392IJp.A03 = new String[]{"linkableTextWithEntities"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38392IJp.A02 = bitSetA1D;
        c38392IJp.A01 = c38688IVd;
        c38392IJp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38392IJp;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 262644498145293L);
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        InterfaceC50589Ob5 interfaceC50589Ob5 = this.A0G;
        InterfaceC44259Ktg interfaceC44259Ktg = this.A0H;
        TextUtils.TruncateAt truncateAt = this.A0F;
        boolean z = this.A0I;
        Layout.Alignment alignment = this.A0E;
        int i = this.A02;
        int i2 = this.A01;
        float f = this.A00;
        int i3 = this.A07;
        int i4 = this.A08;
        int i5 = this.A0C;
        int i6 = this.A0A;
        int dimensionPixelSize = this.A0B;
        int i7 = this.A09;
        Typeface typeface = this.A0D;
        int i8 = this.A06;
        int i9 = this.A04;
        int i10 = this.A05;
        int i11 = this.A03;
        GSD gsd = (GSD) C272118f.A01(101175);
        C41876Jqw c41876Jqw = (C41876Jqw) C272118f.A01(115468);
        Preconditions.checkNotNull(interfaceC50589Ob5);
        Preconditions.checkNotNull(((HT4) interfaceC50589Ob5).A0k());
        if (dimensionPixelSize == 0) {
            dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190017);
        }
        if (i7 == 0) {
            i7 = dimensionPixelSize;
        }
        Typeface typefaceCreate = Typeface.create(typeface, i6);
        AbstractC93744aC.A17(c41681s6.A0C);
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        C2II c2ii = c2ijA05.A00;
        c2ii.A0a = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2ijA05.A2W(A05(typefaceCreate, gsd, c41876Jqw, interfaceC50589Ob5, interfaceC44259Ktg, i4, i7, 18, true));
        c2ijA05.A2V(truncateAt);
        c2ii.A0M = dimensionPixelSize;
        c2ii.A0N = i5;
        c2ijA05.A2U(typeface);
        c2ii.A0Q = alignment;
        c2ii.A0G = i;
        c2ijA05.A2R(i2);
        c2ii.A0L = i3;
        c2ii.A06 = f;
        c2ii.A0d = z;
        c2ii.A03 = i9;
        c2ii.A04 = i10;
        c2ii.A05 = i8;
        c2ii.A0K = i11;
        c2ii.A0Z = true;
        return c2ijA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        TextUtils.TruncateAt truncateAt = null;
        Boolean boolValueOf = null;
        Float fA0Y = null;
        Integer numA0Z = null;
        Integer numA0Z2 = null;
        Integer numA0Z3 = null;
        Integer numA0b = null;
        Integer numValueOf = null;
        Layout.Alignment alignment = null;
        Integer numA0Z4 = null;
        Integer numA0c = null;
        Integer numA0c2 = null;
        Integer numA0c3 = null;
        Integer numA0b2 = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC179338bs.A02);
        int indexCount = typedArrayA03.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 0) {
                numValueOf = Integer.valueOf(typedArrayA03.getDimensionPixelSize(index, 0));
            } else if (index == 5) {
                int integer = typedArrayA03.getInteger(index, 0);
                if (integer > 0) {
                    truncateAt = A0N[integer - 1];
                }
            } else if (index == 25) {
                alignment = A0M[typedArrayA03.getInteger(index, 0)];
            } else if (index == 15) {
                boolValueOf = Boolean.valueOf(typedArrayA03.getBoolean(index, false));
            } else if (index == 11) {
                numA0Z2 = AbstractC36440HSv.A0Z(typedArrayA03, index, -1);
            } else if (index == 10) {
                numA0Z3 = AbstractC36440HSv.A0Z(typedArrayA03, index, -1);
            } else if (index == 3) {
                numA0b = AbstractC36440HSv.A0b(typedArrayA03, index, 0);
            } else if (index == 1) {
                numA0Z4 = AbstractC36440HSv.A0Z(typedArrayA03, index, 0);
            } else if (index == 21) {
                fA0Y = AbstractC36440HSv.A0Y(typedArrayA03, index);
            } else if (index == 2) {
                numA0Z = AbstractC36440HSv.A0Z(typedArrayA03, index, 0);
            } else if (index == 17) {
                numA0c2 = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            } else if (index == 18) {
                numA0c3 = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            } else if (index == 19) {
                numA0c = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            } else if (index == 16) {
                numA0b2 = AbstractC36440HSv.A0b(typedArrayA03, index, 0);
            }
        }
        typedArrayA03.recycle();
        if (truncateAt != null) {
            this.A0F = truncateAt;
        }
        if (boolValueOf != null) {
            this.A0I = boolValueOf.booleanValue();
        }
        if (fA0Y != null) {
            this.A00 = fA0Y.floatValue();
        }
        if (numA0Z != null) {
            this.A07 = numA0Z.intValue();
        }
        if (numA0Z2 != null) {
            this.A02 = numA0Z2.intValue();
        }
        if (numA0Z3 != null) {
            this.A01 = numA0Z3.intValue();
        }
        if (numA0b != null) {
            this.A08 = numA0b.intValue();
        }
        if (numValueOf != null) {
            this.A0B = numValueOf.intValue();
        }
        if (alignment != null) {
            this.A0E = alignment;
        }
        if (numA0Z4 != null) {
            this.A0C = numA0Z4.intValue();
        }
        if (numA0c != null) {
            this.A06 = numA0c.intValue();
        }
        if (numA0c2 != null) {
            this.A04 = numA0c2.intValue();
        }
        if (numA0c3 != null) {
            this.A05 = numA0c3.intValue();
        }
        if (numA0b2 != null) {
            this.A03 = numA0b2.intValue();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{AnonymousClass001.A0K(), this.A0F, null, this.A0H, this.A0G, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05), Integer.valueOf(this.A06), Boolean.valueOf(this.A0I), Float.valueOf(this.A00), this.A0E, Integer.valueOf(this.A07), Integer.valueOf(this.A08), Integer.valueOf(this.A09), Integer.valueOf(this.A0A), Integer.valueOf(this.A0B), Integer.valueOf(this.A0C), this.A0D};
    }
}
