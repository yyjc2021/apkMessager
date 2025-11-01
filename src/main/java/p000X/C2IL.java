package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.media.attachment.Kaleidoscope;
import java.text.BreakIterator;
import java.util.Collections;

/* renamed from: X.2IL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2IL extends AbstractC63432tz {
    public static final int A0k;
    public static final ColorStateList A0l;
    public static final Path A0m;
    public static final Rect A0n;
    public static final RectF A0o;
    public static final Typeface A0p;
    public static final Typeface A0q;
    public static final EnumC49722Gy A0r;
    public static final int[] A0s;
    public static final int[][] A0t;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A01;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A02;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public float A03;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A04;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A05;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A06;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A07;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0R;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0T;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0U;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC90634Ku A0W;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C45441zC A0X;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29W A0Y;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49722Gy A0Z;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44461Kx3 A0a;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44335Kuv A0b;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0c;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0d;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0e;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0f;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0g;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0h;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0i;
    public C45441zC[] A0j;

    static {
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        A0p = typeface;
        int[][] iArr = {new int[]{0}};
        A0t = iArr;
        int[] iArr2 = {-16777216};
        A0s = iArr2;
        A0l = new ColorStateList(iArr, iArr2);
        A0k = typeface.getStyle();
        A0q = typeface;
        A0r = EnumC49722Gy.A04;
        A0m = new Path();
        A0n = new Rect();
        A0o = new RectF();
    }

    public C2IL() {
        super("TextComponent");
        this.A09 = 0;
        this.A0f = true;
        this.A0B = -1;
        this.A0C = -1;
        this.A0D = 0;
        this.A0E = 0;
        this.A03 = Float.MAX_VALUE;
        this.A0F = -16776961;
        this.A0G = -1;
        this.A0H = Integer.MAX_VALUE;
        this.A0I = Integer.MAX_VALUE;
        this.A0J = -1;
        this.A0K = Integer.MIN_VALUE;
        this.A0L = 0;
        this.A0N = 0;
        this.A04 = 0.0f;
        this.A0O = -7829368;
        this.A0i = true;
        this.A08 = 1.0f;
        this.A0P = 0;
        this.A0S = A0l;
        this.A0Q = -1;
        this.A0R = A0k;
        this.A0T = A0q;
        this.A0Z = A0r;
    }

    public static final int A05(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(View.MeasureSpec.getSize(i), i2);
        }
        if (mode == 0) {
            return i2;
        }
        if (mode == 1073741824) {
            return View.MeasureSpec.getSize(i);
        }
        throw C18O.A0V("Unexpected size mode: ", View.MeasureSpec.getMode(i));
    }

    public static final C29W A06(Layout.Alignment alignment, C29W c29w) {
        int i;
        if (c29w != null) {
            return c29w;
        }
        if (alignment != null && (i = AbstractC50142Is.A00[alignment.ordinal()]) != 1) {
            if (i == 2) {
                return C29W.A07;
            }
            if (i == 3) {
                return C29W.A02;
            }
        }
        return C29W.A08;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C50102Io();
    }

    @Override // p000X.AbstractC63432tz
    public void A0Q(int i, Object obj) {
        TextPaint paint;
        if (i == 0) {
            C2KV c2kv = (C2KV) obj;
            C45441zC c45441zC = this.A0X;
            Number number = (Number) (c45441zC != null ? c45441zC.A00 : null);
            C24750yX.A0G(c2kv, 0);
            if (number != null) {
                int iIntValue = number.intValue();
                c2kv.A06 = iIntValue;
                Layout layout = c2kv.A09;
                if (layout != null && (paint = layout.getPaint()) != null) {
                    paint.setColor(iIntValue);
                }
                c2kv.invalidateSelf();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0299 A[EDGE_INSN: B:101:0x0299->B:76:0x0299 BREAK  A[LOOP:1: B:41:0x018c->B:98:0x0321], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x030f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        int lineCount;
        int i;
        boolean z;
        boolean z2;
        int offsetForAdvance;
        int lineStart;
        Layout layoutA00 = null;
        Float fValueOf = null;
        Float fValueOf2 = null;
        Object[] spans = null;
        Object[] spans2 = null;
        CharSequence charSequenceConcat = this.A0d;
        TextUtils.TruncateAt truncateAt = this.A0V;
        boolean z3 = this.A0i;
        int i2 = this.A0H;
        int i3 = this.A0J;
        int i4 = this.A0G;
        int i5 = this.A0L;
        int i6 = this.A0I;
        float f = this.A07;
        float f2 = this.A05;
        float f3 = this.A06;
        int i7 = this.A0O;
        boolean z4 = this.A0g;
        int i8 = this.A0P;
        ColorStateList colorStateList = this.A0S;
        int i9 = this.A0F;
        int i10 = this.A0Q;
        float f4 = this.A01;
        float f5 = this.A08;
        float f6 = this.A02;
        EnumC49722Gy enumC49722Gy = this.A0Z;
        int i11 = this.A0R;
        Typeface typeface = this.A0T;
        Layout.Alignment alignment = this.A0U;
        C29W c29w = this.A0Y;
        int i12 = this.A09;
        int i13 = this.A0D;
        InterfaceC90634Ku interfaceC90634Ku = this.A0W;
        CharSequence charSequence = this.A0c;
        float f7 = this.A03;
        boolean z5 = this.A0h;
        C50102Io c50102Io = (C50102Io) interfaceC49842Hl;
        Layout layout = c50102Io.A00;
        Integer num = c50102Io.A07;
        Integer num2 = c50102Io.A06;
        Integer num3 = c50102Io.A05;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c49852Hm, 1);
        if (charSequenceConcat != null && charSequenceConcat.length() != 0) {
            float fA05 = (c49852Hm.A05() - c49852Hm.A02()) - c49852Hm.A03();
            float fA00 = (c49852Hm.A00() - c49852Hm.A04()) - c49852Hm.A01();
            float f8 = 0.0f;
            if (layout == null) {
                layoutA00 = AbstractC50112Ip.A00(colorStateList, typeface, truncateAt, interfaceC90634Ku, c41681s6, A06(alignment, c29w), c49852Hm.A06(), charSequenceConcat, f, f2, f3, f4, f5, f6, c41681s6.A0C.getResources().getDisplayMetrics().density, f7, View.MeasureSpec.makeMeasureSpec((int) fA05, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2, i7, i8, i9, i10, i11, i3, i4, i5, i6, i12, i13, 0, z3, z4);
                float height = layoutA00.getHeight();
                if (enumC49722Gy != null) {
                    int[] iArr = AbstractC50142Is.A00;
                    int iOrdinal = enumC49722Gy.ordinal();
                    if (iOrdinal == 1) {
                        f8 = (fA00 - height) / 2.0f;
                    } else if (iOrdinal == 2) {
                        f8 = fA00 - height;
                    }
                }
                fValueOf2 = Float.valueOf(f8);
                if (charSequence != null && !charSequence.equals("")) {
                    lineCount = layoutA00.getLineCount();
                    i = 0;
                    while (true) {
                        if (i >= lineCount) {
                            break;
                        }
                        if (layoutA00.getEllipsisCount(i) <= 0) {
                            i++;
                        } else if (i != -1) {
                            int i14 = (int) fA05;
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            C29W c29wA06 = A06(alignment, c29w);
                            C2H0 c2h0A06 = c49852Hm.A06();
                            Context context = c41681s6.A0C;
                            Layout layoutA002 = AbstractC50112Ip.A00(colorStateList, typeface, truncateAt, interfaceC90634Ku, c41681s6, c29wA06, c2h0A06, charSequence, f, f2, f3, f4, f5, f6, C18O.A08(context).density, f7, iMakeMeasureSpec, i2, i7, i8, i9, i10, i11, i3, i4, i5, i6, i12, i13, 0, z3, z4);
                            C2H0 c2h0A062 = c49852Hm.A06();
                            InterfaceC90634Ku interfaceC90634Ku2 = interfaceC90634Ku;
                            if (interfaceC90634Ku == null) {
                                interfaceC90634Ku2 = c2h0A062 == C2H0.RTL ? AbstractC43861wL.A02 : AbstractC43861wL.A01;
                            }
                            Layout.Alignment alignment2 = layoutA002.getAlignment();
                            C24750yX.A0C(alignment2);
                            if (interfaceC90634Ku2 != null) {
                                boolean zBae = interfaceC90634Ku2.Bae(charSequenceConcat, charSequenceConcat.length());
                                z = true;
                                z2 = true;
                                if (!zBae) {
                                }
                                if (alignment2 != Layout.Alignment.ALIGN_NORMAL) {
                                    z = false;
                                }
                                boolean z6 = z2 ^ z;
                                float lineWidth = layoutA002.getLineWidth(0);
                                if (z2) {
                                    lineWidth = z6 ? fA05 - lineWidth : (fA05 - lineWidth) + (fA05 - layoutA00.getLineWidth(i));
                                } else if (z6) {
                                    lineWidth -= fA05 - layoutA00.getLineWidth(i);
                                }
                                TextPaint paint = layoutA00.getPaint();
                                C24750yX.A0C(paint);
                                int lineStart2 = layoutA00.getLineStart(i);
                                int lineEnd = layoutA00.getLineEnd(i);
                                offsetForAdvance = paint.getOffsetForAdvance(charSequenceConcat, lineStart2, lineEnd, lineStart2, lineEnd, z2, lineWidth);
                                if (offsetForAdvance > 0) {
                                    if (!AnonymousClass050.enableFixForTextEllipsisOffset) {
                                        offsetForAdvance--;
                                    }
                                    if (layoutA00.getEllipsisCount(i) > 0 && offsetForAdvance > (lineStart = layoutA00.getLineStart(i) + layoutA00.getEllipsisStart(i))) {
                                        offsetForAdvance = lineStart;
                                    }
                                    if (offsetForAdvance < 0) {
                                        offsetForAdvance = 0;
                                    } else if (offsetForAdvance > charSequenceConcat.length()) {
                                        offsetForAdvance = charSequenceConcat.length();
                                    } else if (Character.isSurrogate(charSequenceConcat.charAt(offsetForAdvance)) && offsetForAdvance != 0 && offsetForAdvance != charSequenceConcat.length()) {
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            offsetForAdvance = C3DT.A00(charSequenceConcat, offsetForAdvance);
                                        } else {
                                            BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                                            characterInstance.setText(charSequenceConcat.toString());
                                            offsetForAdvance = characterInstance.preceding(offsetForAdvance);
                                        }
                                    }
                                    charSequenceConcat = TextUtils.concat(charSequenceConcat.subSequence(0, offsetForAdvance), charSequence);
                                    C24750yX.A0C(charSequenceConcat);
                                }
                                layoutA00 = AbstractC50112Ip.A00(colorStateList, typeface, truncateAt, interfaceC90634Ku, c41681s6, A06(alignment, c29w), c49852Hm.A06(), charSequenceConcat, f, f2, f3, f4, f5, f6, C18O.A08(context).density, f7, View.MeasureSpec.makeMeasureSpec(i14, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2, i7, i8, i9, i10, i11, i3, i4, i5, i6, i12, i13, 0, z3, z4);
                            } else {
                                z = true;
                            }
                            z2 = false;
                            if (alignment2 != Layout.Alignment.ALIGN_NORMAL) {
                            }
                            boolean z62 = z2 ^ z;
                            float lineWidth2 = layoutA002.getLineWidth(0);
                            if (z2) {
                            }
                            TextPaint paint2 = layoutA00.getPaint();
                            C24750yX.A0C(paint2);
                            int lineStart22 = layoutA00.getLineStart(i);
                            int lineEnd2 = layoutA00.getLineEnd(i);
                            offsetForAdvance = paint2.getOffsetForAdvance(charSequenceConcat, lineStart22, lineEnd2, lineStart22, lineEnd2, z2, lineWidth2);
                            if (offsetForAdvance > 0) {
                            }
                            layoutA00 = AbstractC50112Ip.A00(colorStateList, typeface, truncateAt, interfaceC90634Ku, c41681s6, A06(alignment, c29w), c49852Hm.A06(), charSequenceConcat, f, f2, f3, f4, f5, f6, C18O.A08(context).density, f7, View.MeasureSpec.makeMeasureSpec(i14, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2, i7, i8, i9, i10, i11, i3, i4, i5, i6, i12, i13, 0, z3, z4);
                        }
                    }
                }
                if (charSequenceConcat instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequenceConcat;
                    spans = spanned.getSpans(0, charSequenceConcat.length(), ClickableSpan.class);
                    spans2 = spanned.getSpans(0, charSequenceConcat.length(), ImageSpan.class);
                }
            } else if ((num != null ? num.intValue() : 0.0f) == fA05) {
                if ((num2 != null ? num2.intValue() : 0.0f) == fA00) {
                    layoutA00 = layout;
                    if (z5 && !C24750yX.areEqual(num3, num)) {
                        float fIntValue = num != null ? num.intValue() : 0.0f;
                        int lineCount2 = layout.getLineCount();
                        for (int i15 = 0; i15 < lineCount2; i15++) {
                            fIntValue = Math.min(fIntValue, layout.getLineLeft(i15));
                        }
                        fValueOf = Float.valueOf(-fIntValue);
                    }
                }
                float height2 = layoutA00.getHeight();
                if (enumC49722Gy != null) {
                }
                fValueOf2 = Float.valueOf(f8);
                if (charSequence != null) {
                    lineCount = layoutA00.getLineCount();
                    i = 0;
                    while (true) {
                        if (i >= lineCount) {
                        }
                        i++;
                    }
                }
                if (charSequenceConcat instanceof Spanned) {
                }
            }
        }
        c50102Io.A02 = charSequenceConcat;
        c50102Io.A01 = layoutA00;
        c50102Io.A03 = fValueOf;
        c50102Io.A04 = fValueOf2;
        c50102Io.A08 = (ClickableSpan[]) spans;
        c50102Io.A09 = (ImageSpan[]) spans2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0d() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0e() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C45441zC[] A0j() {
        return this.A0j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0143  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        Layout layoutA00;
        int iA05;
        int lineCount;
        int iA052;
        int i3;
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        Integer numValueOf3 = null;
        CharSequence charSequence = this.A0d;
        TextUtils.TruncateAt truncateAt = this.A0V;
        boolean z = this.A0i;
        int i4 = this.A0K;
        int i5 = this.A0H;
        int i6 = this.A0J;
        int i7 = this.A0G;
        int i8 = this.A0L;
        int i9 = this.A0I;
        float f = this.A07;
        float f2 = this.A05;
        float f3 = this.A06;
        int i10 = this.A0O;
        boolean z2 = this.A0g;
        int i11 = this.A0P;
        ColorStateList colorStateList = this.A0S;
        int i12 = this.A0F;
        int i13 = this.A0Q;
        float f4 = this.A01;
        float f5 = this.A08;
        float f6 = this.A02;
        int i14 = this.A0R;
        Typeface typeface = this.A0T;
        Layout.Alignment alignment = this.A0U;
        C29W c29w = this.A0Y;
        int i15 = this.A09;
        int i16 = this.A0D;
        int i17 = this.A0E;
        InterfaceC90634Ku interfaceC90634Ku = this.A0W;
        boolean z3 = this.A0h;
        int i18 = this.A0M;
        float f7 = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c49852Hm, 1);
        C24750yX.A0G(c44301x5, 4);
        if (charSequence == null || charSequence.length() == 0) {
            layoutA00 = null;
            c44301x5.A01 = 0;
            c44301x5.A00 = 0;
        } else {
            layoutA00 = AbstractC50112Ip.A00(colorStateList, typeface, truncateAt, interfaceC90634Ku, c41681s6, A06(alignment, c29w), c49852Hm.A06(), charSequence, f, f2, f3, f4, f5, f6, c41681s6.A0C.getResources().getDisplayMetrics().density, f7, i, i5, i10, i11, i12, i13, i14, i6, i7, i8, i9, i15, i16, i17, z, z2);
            numValueOf3 = Integer.valueOf(Math.max(0, A05(i, layoutA00.getWidth())));
            int iA053 = A05(i, layoutA00.getWidth());
            if (!z3 || layoutA00.getLineCount() <= 1) {
                iA05 = iA053;
                c44301x5.A01 = iA05;
                int height = layoutA00.getHeight();
                lineCount = layoutA00.getLineCount();
                if (lineCount < i4) {
                    C24750yX.A0C(layoutA00.getPaint());
                    height += Math.round((r1.getFontMetricsInt(null) * f5) + f4) * (i4 - lineCount);
                }
                iA052 = A05(i2, height);
                c44301x5.A00 = iA052;
                i3 = c44301x5.A01;
                if (i3 >= 0 || iA052 < 0) {
                    c44301x5.A01 = Math.max(i3, 0);
                    c44301x5.A00 = Math.max(iA052, 0);
                    C2Nt.A01(C0RG.A01, "TextComponentSpec:WrongTextSize", "Text layout measured to less than 0 pixels");
                }
                numValueOf = Integer.valueOf(c44301x5.A01);
                numValueOf2 = Integer.valueOf(c44301x5.A00);
            } else {
                float fMin = iA053;
                int lineCount2 = layoutA00.getLineCount();
                float fMax = 0.0f;
                for (int i19 = 0; i19 < lineCount2; i19++) {
                    fMin = Math.min(fMin, layoutA00.getLineLeft(i19));
                    fMax = Math.max(fMax, layoutA00.getLineRight(i19));
                }
                iA05 = A05(i, (int) (fMax - fMin));
                if (iA053 - iA05 <= i18) {
                }
                c44301x5.A01 = iA05;
                int height2 = layoutA00.getHeight();
                lineCount = layoutA00.getLineCount();
                if (lineCount < i4) {
                }
                iA052 = A05(i2, height2);
                c44301x5.A00 = iA052;
                i3 = c44301x5.A01;
                if (i3 >= 0) {
                    c44301x5.A01 = Math.max(i3, 0);
                    c44301x5.A00 = Math.max(iA052, 0);
                    C2Nt.A01(C0RG.A01, "TextComponentSpec:WrongTextSize", "Text layout measured to less than 0 pixels");
                    numValueOf = Integer.valueOf(c44301x5.A01);
                    numValueOf2 = Integer.valueOf(c44301x5.A00);
                }
            }
        }
        C50102Io c50102Io = (C50102Io) interfaceC49842Hl;
        c50102Io.A00 = layoutA00;
        c50102Io.A07 = numValueOf;
        c50102Io.A06 = numValueOf2;
        c50102Io.A05 = numValueOf3;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C2KV c2kv = (C2KV) obj;
        int i = this.A0P;
        int i2 = this.A0A;
        float f = this.A04;
        int i3 = this.A0N;
        ColorStateList colorStateList = this.A0S;
        int i4 = this.A0C;
        float f2 = this.A00;
        boolean z = this.A0f;
        InterfaceC44461Kx3 interfaceC44461Kx3 = this.A0a;
        InterfaceC44335Kuv interfaceC44335Kuv = this.A0b;
        C50102Io c50102Io = (C50102Io) interfaceC49842Hl;
        CharSequence charSequence = c50102Io.A02;
        Layout layout = c50102Io.A01;
        Float f3 = c50102Io.A03;
        Float f4 = c50102Io.A04;
        ClickableSpan[] clickableSpanArr = c50102Io.A08;
        ImageSpan[] imageSpanArr = c50102Io.A09;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c2kv, 1);
        if (c41681s6.A02 != null) {
            C24750yX.A0C(Collections.singletonList(charSequence == null ? "" : charSequence));
        }
        c2kv.A08(colorStateList, layout, interfaceC44461Kx3, interfaceC44335Kuv, charSequence, c41681s6.A03.A01.A09, clickableSpanArr != null ? (ClickableSpan[]) AbstractC061004r.A0C(clickableSpanArr).toArray(new ClickableSpan[0]) : null, imageSpanArr != null ? (ImageSpan[]) AbstractC061004r.A0C(imageSpanArr).toArray(new ImageSpan[0]) : null, f3 != null ? f3.floatValue() : 0.0f, f4 != null ? f4.floatValue() : 0.0f, f, f2, i, i2, i3, i4, z);
        if (charSequence instanceof C2KW) {
            C37159Hjd c37159Hjd = (C37159Hjd) ((C2KW) charSequence);
            if (c37159Hjd.A01 != null) {
                c37159Hjd.A01 = null;
            }
            if (c37159Hjd.A00 != null) {
                c37159Hjd.A00 = null;
            }
            c37159Hjd.A00 = c2kv;
            c37159Hjd.A00();
        }
    }

    @Override // p000X.AbstractC63432tz, p000X.C4E5
    public int Chd() {
        return 30;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C2KV();
    }
}
