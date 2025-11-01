package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2aG */
/* loaded from: classes2.dex */
public final class C53662aG extends AbstractC63432tz {
    public static final Typeface A0C;
    public static final Layout.Alignment A0D;
    public static final InterfaceC90634Ku A0E;
    public static final C29W A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_TEXT)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC90634Ku A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29W A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53062Yh A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    static {
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        A0C = typeface;
        A0D = Layout.Alignment.ALIGN_NORMAL;
        A0F = C29W.A04;
        A0E = AbstractC43861wL.A03;
    }

    public C53662aG() {
        super("ThreadNameComponent");
        this.A08 = A0F;
        this.A0A = false;
        this.A00 = 1;
        this.A05 = A0D;
        this.A06 = A0E;
        this.A03 = A0C;
    }

    public static final C53792aT A05(Drawable drawable, C0NH c0nh, C53742aO c53742aO, C53072Yi c53072Yi, int i) {
        C53792aT c53792aT = new C53792aT(c53072Yi.A00);
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i);
            CharSequence charSequence = c53792aT.A00;
            if (charSequence == null) {
                AnonymousClass066.A00(charSequence);
                throw C0RU.createAndThrow();
            }
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) "DRAWABLE_PLACEHOLDER").append((CharSequence) " ").append(charSequence);
            C24750yX.A0F(spannableStringBuilderAppend);
            SpannableStringBuilder spannableStringBuilderA00 = AbstractC204099mU.A00(drawable, spannableStringBuilderAppend, "DRAWABLE_PLACEHOLDER");
            if (spannableStringBuilderA00 != null) {
                c53792aT = new C53792aT(spannableStringBuilderA00);
            }
        }
        C53792aT c53792aTA01 = c53742aO.A01(c53792aT, i);
        if (c53792aTA01.A00.length() == 0) {
            c0nh.DBI("ThreadNameComponentSpec", "Empty name text displayed");
        }
        return c53792aTA01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x02a4, code lost:
    
        r1 = p000X.C2GL.A00(r34);
        r1.A2P(r17);
        r1.A2A("thread_name");
        r0 = r20.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b4, code lost:
    
        if (r0 == 0) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02b6, code lost:
    
        r1.A2L(r0);
        r1 = r1.A2N();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02bd, code lost:
    
        p000X.C02M.A00(-242668021);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02c3, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /* JADX WARN: Type inference failed for: r0v50, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v59, types: [com.google.common.collect.ImmutableList, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v74, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.lang.CharSequence, java.lang.String] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C53072Yi c53072YiA00;
        C53072Yi c53072YiA002;
        CharSequence charSequence;
        C2GO c2goA00;
        FbUserSession fbUserSession = this.A07;
        C53062Yh c53062Yh = this.A09;
        int i3 = this.A01;
        int i4 = this.A02;
        Typeface typeface = this.A03;
        int i5 = this.A00;
        Layout.Alignment alignment = this.A05;
        C29W c29w = this.A08;
        InterfaceC90634Ku interfaceC90634Ku = this.A06;
        boolean z = this.A0B;
        boolean z2 = this.A0A;
        Drawable drawable = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(typeface, 7);
        C24750yX.A0G(alignment, 9);
        C24750yX.A0G(c29w, 10);
        C24750yX.A0G(interfaceC90634Ku, 12);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C27801Bb c27801Bb = new C27801Bb(context, 65583);
        C271818c c271818c = new C271818c(65727);
        C2HW c2hwA05 = C2HO.A05(c41681s6);
        C2HO c2ho = c2hwA05.A01;
        c2ho.A0K = fbUserSession;
        c2ho.A0T = false;
        c2ho.A0A = i5;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        c2ho.A0I = truncateAt;
        float f = i4;
        c2ho.A03 = (int) (f / context.getResources().getDisplayMetrics().scaledDensity);
        c2hwA05.A2P(i3);
        c2ho.A0L = c29w;
        c2ho.A0G = typeface;
        c2ho.A0J = interfaceC90634Ku;
        if (c53062Yh != null) {
            if (z2) {
                charSequence = new C53792aT(C53072Yi.A00(context.getResources().getString(2132034235)).A00).A00;
                if (charSequence != null) {
                    c2hwA05.A2Q(charSequence);
                    c2goA00 = C2GL.A00(c41681s6);
                    c2goA00.A2P(c2hwA05.A2N());
                    c2goA00.A2A("thread_name");
                    c2goA00.A17(2132034235);
                }
                AnonymousClass066.A00(charSequence);
                throw C0RU.createAndThrow();
            }
            C53072Yi c53072Yi = c53062Yh.A00;
            if (c53072Yi != null) {
                charSequence = A05(drawable, (C0NH) c271818c.get(), (C53742aO) c27801Bb.get(), c53072Yi, i4).A00;
                if (charSequence != null) {
                    c2hwA05.A2Q(charSequence);
                    c2goA00 = C2GL.A00(c41681s6);
                    c2goA00.A2P(c2hwA05.A2N());
                    c2goA00.A2A("thread_name");
                    c27801Bb.get();
                    C53072Yi c53072YiA003 = C53742aO.A00(context, c53072Yi, z);
                    C53072Yi c53072Yi2 = C53072Yi.A01;
                    charSequence = c53072YiA003.A00;
                    if (charSequence != null) {
                        c2goA00.A2L(charSequence);
                    }
                }
                AnonymousClass066.A00(charSequence);
                throw C0RU.createAndThrow();
            }
            ImmutableList immutableList = c53062Yh.A01.A01;
            int size = immutableList.size();
            c27801Bb.get();
            C53742aO c53742aO = (C53742aO) c27801Bb.get();
            if (immutableList.isEmpty()) {
                c53072YiA00 = C53072Yi.A00(c53742aO.A01.A00.getString(2132034238));
                C24750yX.A0F(c53072YiA00);
            } else {
                c53072YiA00 = C53072Yi.A00(c53742aO.A00.A00.A01(immutableList));
            }
            C53072Yi c53072YiA004 = C53742aO.A00(context, c53072YiA00, z);
            if (size < 2 || View.MeasureSpec.getMode(i) == 0) {
                C53742aO c53742aO2 = (C53742aO) c27801Bb.get();
                C53742aO c53742aO3 = (C53742aO) c27801Bb.get();
                if (immutableList.isEmpty()) {
                    c53072YiA002 = C53072Yi.A00(c53742aO3.A01.A00.getString(2132034238));
                    C24750yX.A0F(c53072YiA002);
                } else {
                    c53072YiA002 = C53072Yi.A00(c53742aO3.A00.A00.A01(immutableList));
                }
                charSequence = A05(drawable, (C0NH) c271818c.get(), c53742aO2, c53072YiA002, i4).A00;
                if (charSequence != null) {
                    c2hwA05.A2Q(charSequence);
                    c2goA00 = C2GL.A00(c41681s6);
                    c2goA00.A2P(c2hwA05.A2N());
                    c2goA00.A2A("thread_name");
                    charSequence = c53072YiA004.A00;
                    if (charSequence != null) {
                    }
                }
                AnonymousClass066.A00(charSequence);
                throw C0RU.createAndThrow();
            }
            C02M.A05("ThreadNameComponent#GroupName", -191482275);
            try {
                int size2 = View.MeasureSpec.getSize(i);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                C44301x5 c44301x5 = new C44301x5();
                C53742aO c53742aO4 = (C53742aO) c27801Bb.get();
                C53072Yi c53072YiA005 = C53072Yi.A00(C18N.A0w(immutableList, 0));
                C53072Yi c53072YiA02 = ((C53742aO) c27801Bb.get()).A02(size - 1);
                String str = c53072YiA005.A00;
                if (str != null) {
                    Object obj = c53072YiA02.A00;
                    if (obj != 0 && (obj = c53742aO4.A01(new C53792aT(C53072Yi.A00(AbstractC10760Rg.A0Z(str, obj)).A00), i4).A00) != 0) {
                        c2hwA05.A2Q(obj);
                        C2HO c2hoA2N = c2hwA05.A2N();
                        int i6 = 1;
                        while (true) {
                            C53742aO c53742aO5 = (C53742aO) c27801Bb.get();
                            C53082Yj c53082Yj = new C53082Yj(immutableList.subList(0, i6));
                            C53762aQ c53762aQ = c53742aO5.A00.A00;
                            obj = c53082Yj.A01;
                            if (obj != 0 && (obj = C53072Yi.A00(c53762aQ.A01(obj)).A00) != 0) {
                                StringBuilder sbA0o = AnonymousClass001.A0o(obj);
                                if (i6 < size) {
                                    String str2 = ((C53742aO) c27801Bb.get()).A02(size - i6).A00;
                                    if (str2 == null) {
                                        AnonymousClass066.A00(str2);
                                        break;
                                    }
                                    sbA0o.append(str2);
                                }
                                C2HW c2hwA052 = C2HO.A05(c41681s6);
                                C2HO c2ho2 = c2hwA052.A01;
                                c2ho2.A0K = fbUserSession;
                                c2ho2.A0T = false;
                                c2ho2.A0A = i5;
                                c2ho2.A0I = truncateAt;
                                c2ho2.A03 = (int) (f / C18O.A08(context).scaledDensity);
                                c2hwA052.A2P(i3);
                                c2ho2.A0G = typeface;
                                obj = A05(drawable, (C0NH) c271818c.get(), (C53742aO) c27801Bb.get(), C53072Yi.A00(sbA0o.toString()), i4).A00;
                                if (obj == 0) {
                                    break;
                                }
                                c2hwA052.A2Q(obj);
                                c2ho2.A0J = interfaceC90634Ku;
                                C2HO c2hoA2N2 = c2hwA052.A2N();
                                c2hoA2N2.measure(c41681s6, iMakeMeasureSpec, iMakeMeasureSpec, c44301x5, false);
                                if (c44301x5.A01 <= size2) {
                                    if (i6 == size) {
                                        c2hoA2N = c2hoA2N2;
                                        break;
                                    }
                                    i6++;
                                    c2hoA2N = c2hoA2N2;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    } else {
                        AnonymousClass066.A00(obj);
                    }
                } else {
                    AnonymousClass066.A00(str);
                }
                throw C0RU.createAndThrow();
            } catch (Throwable th) {
                C02M.A00(1440092884);
                throw th;
            }
        }
        c2hwA05.A2Q("");
        c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c2hwA05.A2N());
        c2goA00.A2A("thread_name");
        return c2goA00.A2N();
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A09, this.A07, Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), Integer.valueOf(this.A00), 0, this.A05, Integer.valueOf(this.A01), this.A06, Integer.valueOf(this.A02), this.A04, this.A03, null};
    }
}
