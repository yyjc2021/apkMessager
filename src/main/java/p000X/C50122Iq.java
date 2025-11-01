package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;

/* renamed from: X.2Iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50122Iq {
    public static final C0SS A07 = new C0SS(100);
    public int A02 = 0;
    public int A03 = 2;
    public int A00 = Integer.MAX_VALUE;
    public int A01 = 2;
    public final C50132Ir A06 = new C50132Ir();
    public Layout A04 = null;
    public boolean A05 = true;

    /* JADX WARN: Removed duplicated region for block: B:74:0x0174 A[Catch: IndexOutOfBoundsException -> 0x0177, TRY_LEAVE, TryCatch #1 {IndexOutOfBoundsException -> 0x0177, blocks: (B:56:0x00e7, B:58:0x0137, B:59:0x0139, B:60:0x0154, B:62:0x0158, B:63:0x015b, B:65:0x015f, B:67:0x0163, B:68:0x0166, B:70:0x016a, B:71:0x016d, B:73:0x0171, B:74:0x0174), top: B:85:0x00e7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Layout A00() {
        int iHashCode;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutBuild;
        Layout layout;
        if (this.A05 && (layout = this.A04) != null) {
            return layout;
        }
        C50132Ir c50132Ir = this.A06;
        CharSequence charSequence = c50132Ir.A0I;
        BoringLayout.Metrics metricsIsBoring = null;
        if (charSequence == null || (charSequence.length() == 0 && !c50132Ir.A0L)) {
            return null;
        }
        boolean z = false;
        if (this.A05) {
            CharSequence charSequence2 = c50132Ir.A0I;
            if ((charSequence2 instanceof Spannable) && ((ClickableSpan[]) ((Spanned) charSequence2).getSpans(0, charSequence2.length() - 1, ClickableSpan.class)).length > 0) {
                z = true;
            }
        }
        if (!this.A05 || z) {
            iHashCode = -1;
        } else {
            iHashCode = c50132Ir.hashCode();
            Layout layout2 = (Layout) A07.A03(Integer.valueOf(iHashCode));
            if (layout2 != null) {
                return layout2;
            }
        }
        int i = c50132Ir.A0M ? 1 : c50132Ir.A0A;
        if (i == 1) {
            try {
                metricsIsBoring = BoringLayout.isBoring(c50132Ir.A0I, c50132Ir.A0F);
            } catch (NullPointerException e) {
                throw e;
            }
        }
        int i2 = c50132Ir.A0B;
        int iMin = i2 != 0 ? i2 != 1 ? Math.min((int) Math.ceil(Layout.getDesiredWidth(c50132Ir.A0I, c50132Ir.A0F)), c50132Ir.A0C) : c50132Ir.A0C : (int) Math.ceil(Layout.getDesiredWidth(c50132Ir.A0I, c50132Ir.A0F));
        float fontMetricsInt = c50132Ir.A0F.getFontMetricsInt(null);
        float f = c50132Ir.A05;
        float f2 = c50132Ir.A04;
        int iRound = Math.round((fontMetricsInt * f) + f2);
        int i3 = this.A01;
        int i4 = this.A00;
        if (i3 == 1) {
            i4 *= iRound;
        }
        int iMax = Math.max(Math.min(iMin, i4), this.A03 == 1 ? this.A02 * iRound : this.A02);
        if (metricsIsBoring != null) {
            layoutBuild = BoringLayout.make(c50132Ir.A0I, c50132Ir.A0F, iMax, c50132Ir.A0E, f, f2, metricsIsBoring, c50132Ir.A0J, c50132Ir.A0G, iMax);
        } else {
            while (true) {
                try {
                    CharSequence charSequence3 = c50132Ir.A0I;
                    int length = charSequence3.length();
                    TextPaint textPaint = c50132Ir.A0F;
                    Layout.Alignment alignment = c50132Ir.A0E;
                    float f3 = c50132Ir.A05;
                    float f4 = c50132Ir.A04;
                    boolean z2 = c50132Ir.A0J;
                    TextUtils.TruncateAt truncateAt = c50132Ir.A0G;
                    InterfaceC90634Ku interfaceC90634Ku = c50132Ir.A0H;
                    int i5 = c50132Ir.A06;
                    int i6 = c50132Ir.A07;
                    int i7 = c50132Ir.A08;
                    StaticLayout.Builder maxLines = StaticLayout.Builder.obtain(charSequence3, 0, length, textPaint, iMax).setAlignment(alignment).setLineSpacing(f4, f3).setIncludePad(z2).setEllipsize(truncateAt).setEllipsizedWidth(iMax).setMaxLines(i);
                    if (interfaceC90634Ku == AbstractC43861wL.A04) {
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    } else if (interfaceC90634Ku == AbstractC43861wL.A05) {
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    } else if (interfaceC90634Ku == AbstractC43861wL.A01) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                    } else if (interfaceC90634Ku == AbstractC43861wL.A02) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    } else if (interfaceC90634Ku == AbstractC43861wL.A00) {
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    } else if (interfaceC90634Ku == AbstractC43861wL.A03) {
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    }
                    StaticLayout.Builder indents = maxLines.setTextDirection(textDirectionHeuristic).setBreakStrategy(i5).setHyphenationFrequency(i6).setIndents(null, null);
                    indents.setJustificationMode(i7);
                    indents.setUseLineSpacingFromFallbacks(true);
                    layoutBuild = indents.build();
                    break;
                } catch (IndexOutOfBoundsException e2) {
                    if (c50132Ir.A0I instanceof String) {
                        throw e2;
                    }
                    Log.e("TextLayoutBuilder", "Hit bug #35412, retrying with Spannables removed", e2);
                    c50132Ir.A0I = c50132Ir.A0I.toString();
                }
            }
        }
        if (this.A05 && !z) {
            this.A04 = layoutBuild;
            A07.A05(Integer.valueOf(iHashCode), layoutBuild);
        }
        c50132Ir.A0K = true;
        return layoutBuild;
    }

    public void A01(float f) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0F.density != f) {
            if (c50132Ir.A0K) {
                c50132Ir.A00();
            }
            c50132Ir.A0F.density = f;
            this.A04 = null;
        }
    }

    public void A02(float f) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A00 != f) {
            c50132Ir.A00 = f;
            c50132Ir.A04 = f - c50132Ir.A0F.getFontMetrics(null);
            c50132Ir.A05 = 1.0f;
            this.A04 = null;
        }
    }

    public void A03(float f) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A00 != Float.MAX_VALUE || c50132Ir.A04 == f) {
            return;
        }
        c50132Ir.A04 = f;
        this.A04 = null;
    }

    public void A04(float f) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A00 != Float.MAX_VALUE || c50132Ir.A05 == f) {
            return;
        }
        c50132Ir.A05 = f;
        this.A04 = null;
    }

    public void A05(float f, float f2, float f3, int i) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0K) {
            c50132Ir.A00();
        }
        c50132Ir.A03 = f;
        c50132Ir.A01 = f2;
        c50132Ir.A02 = f3;
        c50132Ir.A09 = i;
        c50132Ir.A0F.setShadowLayer(f, f2, f3, i);
        this.A04 = null;
    }

    public void A06(int i) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A06 != i) {
            c50132Ir.A06 = i;
            this.A04 = null;
        }
    }

    public void A07(int i) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0F.linkColor != i) {
            if (c50132Ir.A0K) {
                c50132Ir.A00();
            }
            c50132Ir.A0F.linkColor = i;
            this.A04 = null;
        }
    }

    public void A08(int i) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0A != i) {
            c50132Ir.A0A = i;
            this.A04 = null;
        }
    }

    public void A09(int i) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0K) {
            c50132Ir.A00();
        }
        c50132Ir.A0D = null;
        c50132Ir.A0F.setColor(i);
        this.A04 = null;
    }

    public void A0A(int i) {
        C50132Ir c50132Ir = this.A06;
        float f = i;
        if (c50132Ir.A0F.getTextSize() != f) {
            if (c50132Ir.A0K) {
                c50132Ir.A00();
            }
            c50132Ir.A0F.setTextSize(f);
            this.A04 = null;
        }
    }

    public void A0B(int i, int i2) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0C == i && c50132Ir.A0B == i2) {
            return;
        }
        c50132Ir.A0C = i;
        c50132Ir.A0B = i2;
        this.A04 = null;
    }

    public void A0C(ColorStateList colorStateList) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0K) {
            c50132Ir.A00();
        }
        c50132Ir.A0D = colorStateList;
        c50132Ir.A0F.setColor(colorStateList != null ? colorStateList.getDefaultColor() : -16777216);
        this.A04 = null;
    }

    public void A0D(Typeface typeface) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0F.getTypeface() != typeface) {
            if (c50132Ir.A0K) {
                c50132Ir.A00();
            }
            c50132Ir.A0F.setTypeface(typeface);
            this.A04 = null;
        }
    }

    public void A0E(Layout.Alignment alignment) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0E != alignment) {
            c50132Ir.A0E = alignment;
            this.A04 = null;
        }
    }

    public void A0F(TextUtils.TruncateAt truncateAt) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0G != truncateAt) {
            c50132Ir.A0G = truncateAt;
            this.A04 = null;
        }
    }

    public void A0G(CharSequence charSequence) {
        C50132Ir c50132Ir = this.A06;
        if (charSequence != c50132Ir.A0I) {
            if (!(charSequence instanceof SpannableStringBuilder)) {
                if (charSequence != null) {
                }
                c50132Ir.A0I = charSequence;
                this.A04 = null;
            } else {
                try {
                    charSequence.hashCode();
                } catch (NullPointerException e) {
                    throw new IllegalArgumentException("The given text contains a null span. Due to an Android framework bug, this will cause an exception later down the line.", e);
                }
            }
            if (charSequence.equals(c50132Ir.A0I)) {
                return;
            }
            c50132Ir.A0I = charSequence;
            this.A04 = null;
        }
    }

    public void A0H(boolean z) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0J != z) {
            c50132Ir.A0J = z;
            this.A04 = null;
        }
    }

    public void A0I(boolean z) {
        C50132Ir c50132Ir = this.A06;
        if (c50132Ir.A0M != z) {
            c50132Ir.A0M = z;
            this.A04 = null;
        }
    }
}
