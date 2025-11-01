package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxE */
/* loaded from: classes6.dex */
public final class C25476BxE extends AbstractC63432tz {
    public static final TextUtils.TruncateAt A08 = TextUtils.TruncateAt.END;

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
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Typeface A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnLongClickListener A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A07;

    public C25476BxE() {
        super("ColorTransitionText");
        this.A04 = A08;
        this.A00 = 1;
    }

    public static C24053BZa A05(C41681s6 c41681s6) {
        C25476BxE c25476BxE = new C25476BxE();
        C24053BZa c24053BZa = new C24053BZa(c25476BxE, c41681s6, 0, 0);
        c24053BZa.A03 = new String[]{"fbUserSession", "text", "textColor", "textSize", "typeface"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24053BZa.A02 = bitSetA1D;
        c24053BZa.A01 = c25476BxE;
        c24053BZa.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24053BZa;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        CharSequence charSequence = this.A07;
        int i3 = this.A02;
        int i4 = this.A01;
        Typeface typeface = this.A03;
        int i5 = this.A00;
        TextUtils.TruncateAt truncateAt = this.A04;
        View.OnLongClickListener onLongClickListener = this.A05;
        C18O.A1M(c41681s6, 0, c44301x5);
        C24750yX.A0G(truncateAt, 10);
        TextView textView = new TextView(c41681s6.A0C);
        textView.setText(charSequence);
        textView.setTextColor(i4);
        textView.setTypeface(typeface);
        textView.setTextSize(0, i3);
        textView.setMaxLines(i5);
        textView.setEllipsize(truncateAt);
        textView.measure(AbstractC53732aN.A00(i), AbstractC53732aN.A00(i2));
        c44301x5.A01 = textView.getMeasuredWidth();
        c44301x5.A00 = textView.getMeasuredHeight();
        if (onLongClickListener != null) {
            textView.setOnLongClickListener(onLongClickListener);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        TextView textView = (TextView) obj;
        CharSequence charSequenceBjF = this.A07;
        int i = this.A02;
        int i2 = this.A01;
        Typeface typeface = this.A03;
        int i3 = this.A00;
        TextUtils.TruncateAt truncateAt = this.A04;
        View.OnLongClickListener onLongClickListener = this.A05;
        AbstractC165617oR.A1U(textView, 1, truncateAt);
        C273418w c273418wA0D = AbstractC22354AkF.A0D();
        if (charSequenceBjF != null) {
            charSequenceBjF = AbstractC165627oS.A0y(c273418wA0D).BjF(i, charSequenceBjF);
        }
        textView.setText(charSequenceBjF);
        textView.setTextColor(i2);
        textView.setTypeface(typeface);
        textView.setTextSize(0, i);
        textView.setMaxLines(i3);
        textView.setEllipsize(truncateAt);
        if (onLongClickListener != null) {
            textView.setOnLongClickListener(onLongClickListener);
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C25476BxE c25476BxE = (C25476BxE) c1gb;
                TextUtils.TruncateAt truncateAt = this.A04;
                TextUtils.TruncateAt truncateAt2 = c25476BxE.A04;
                if (truncateAt != null) {
                    if (truncateAt.equals(truncateAt2)) {
                    }
                } else if (truncateAt2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A06;
                FbUserSession fbUserSession2 = c25476BxE.A06;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c25476BxE.A00) {
                    View.OnLongClickListener onLongClickListener = this.A05;
                    View.OnLongClickListener onLongClickListener2 = c25476BxE.A05;
                    if (onLongClickListener != null) {
                        if (!onLongClickListener.equals(onLongClickListener2)) {
                            return false;
                        }
                    } else if (onLongClickListener2 != null) {
                        return false;
                    }
                    CharSequence charSequence = this.A07;
                    CharSequence charSequence2 = c25476BxE.A07;
                    if (charSequence != null) {
                        if (!charSequence.equals(charSequence2)) {
                            return false;
                        }
                    } else if (charSequence2 != null) {
                        return false;
                    }
                    if (this.A01 == c25476BxE.A01 && this.A02 == c25476BxE.A02) {
                        Typeface typeface = this.A03;
                        Typeface typeface2 = c25476BxE.A03;
                        if (typeface != null) {
                            if (!typeface.equals(typeface2)) {
                                return false;
                            }
                        } else if (typeface2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new TextView(context);
    }
}
