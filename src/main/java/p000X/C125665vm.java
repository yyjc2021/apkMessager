package p000X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;

/* renamed from: X.5vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125665vm {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public SpannableString A05;
    public SpannableString A06;
    public ClickableSpan A07;
    public ClickableSpan A08;
    public ClickableSpan A09;
    public GestureDetector A0A;
    public TextView A0B;
    public TextView A0C;
    public FbUserSession A0D;
    public C113595Um A0E;
    public C0M4 A0F;
    public GDI A0G;
    public C34107G5o A0H;
    public SingleMontageAd A0I;
    public C40891JWu A0J;
    public FiJ A0K;
    public InterfaceC77103i2 A0L;
    public CharSequence A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public int A0S;
    public int A0T;
    public SpannableString A0U;
    public CharSequence A0V;
    public boolean A0W;

    private void A00(int i, boolean z) {
        if (z || !this.A0I.A0F) {
            this.A0B.setVisibility(8);
            return;
        }
        this.A0B.setVisibility(0);
        this.A0B.setTextColor(this.A00);
        this.A0B.setText(this.A04.getResources().getString(2132026972));
        this.A0B.setY(i);
    }

    public static void A01(C125665vm c125665vm) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c125665vm.A0C.getY(), c125665vm.A0R ? c125665vm.A0T : c125665vm.A0S);
        valueAnimatorOfFloat.setDuration(200L);
        AbstractC93744aC.A13(valueAnimatorOfFloat, c125665vm, 0);
        float height = c125665vm.A0C.getHeight();
        c125665vm.A0C.setMaxLines(c125665vm.A0R ? c125665vm.A03 : c125665vm.A02);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(height, c125665vm.A01 * r1);
        valueAnimatorOfFloat2.setDuration(200L);
        AbstractC93744aC.A13(valueAnimatorOfFloat2, c125665vm, 1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new C36499HVs(c125665vm, 0));
        C0ID.A00(animatorSet);
    }

    public void A02(int i, int i2, int i3) {
        this.A0T = i;
        if (this.A0Q) {
            int lineHeight = i - this.A0C.getLineHeight();
            if (lineHeight - i3 >= this.A0C.getLineHeight()) {
                this.A0T = lineHeight;
                this.A03++;
            }
        }
        this.A0S = i2;
    }

    public void A03(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        int lineStart;
        int iMin;
        String string;
        Spanned spanned;
        CharSequence charSequenceBjF = this.A0L.BjF(-1, charSequence);
        if (this.A0M == null) {
            SpannableString spannableString = new SpannableString(this.A04.getResources().getString(2132026978));
            this.A06 = spannableString;
            spannableString.setSpan(this.A07, 0, spannableString.length(), 18);
            this.A03 = i2;
            TextView textView = this.A0C;
            int i4 = i3 - 1;
            String string2 = charSequenceBjF.subSequence(textView.getLayout().getLineStart(i4), Math.min(textView.getLayout().getLineEnd(i4), charSequenceBjF.length())).toString();
            boolean zA1S = AbstractC93754aD.A1S((this.A0C.getPaint().measureText(AnonymousClass001.A0b(this.A06, AnonymousClass001.A0n(string2))) > r2.getMeasuredWidth() ? 1 : (this.A0C.getPaint().measureText(AnonymousClass001.A0b(this.A06, AnonymousClass001.A0n(string2))) == r2.getMeasuredWidth() ? 0 : -1)));
            this.A0Q = !zA1S;
            this.A0M = new SpannableStringBuilder().append(charSequenceBjF).append((CharSequence) (!zA1S ? "\n" : " ")).append((CharSequence) this.A06);
        }
        if (this.A0V == null) {
            if (z) {
                this.A0W = z;
                this.A02 = 1;
                SpannableString spannableString2 = new SpannableString(this.A04.getResources().getString(2132026979));
                this.A0U = spannableString2;
                spannableString2.setSpan(this.A09, 0, spannableString2.length(), 33);
                spanned = this.A0U;
            } else {
                SpannableString spannableString3 = new SpannableString(this.A04.getResources().getString(2132026980));
                this.A05 = spannableString3;
                spannableString3.setSpan(this.A08, 0, spannableString3.length(), 33);
                while (true) {
                    this.A02 = i;
                    TextView textView2 = this.A0C;
                    int i5 = i - 1;
                    lineStart = textView2.getLayout().getLineStart(i5);
                    iMin = Math.min(textView2.getLayout().getLineEnd(i5), charSequenceBjF.length());
                    string = charSequenceBjF.subSequence(lineStart, iMin).toString();
                    if (!string.equals("\n")) {
                        break;
                    } else {
                        i = this.A02 - 1;
                    }
                }
                int length = string.length();
                int i6 = length - 1;
                if (string.codePointAt(i6) == 10) {
                    string = string.substring(0, i6);
                    length = i6;
                    iMin--;
                }
                String string3 = this.A05.toString();
                int length2 = (length - (string3 != null ? string3.length() : 0)) - 4;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                TextView textView3 = this.A0C;
                String strA0u = AbstractC93744aC.A0u("... ", this.A05);
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        break;
                    }
                    if (textView3.getPaint().measureText(AbstractC10760Rg.A0Z(string.substring(0, length2 - i7), strA0u)) >= textView3.getMeasuredWidth()) {
                        i7++;
                    } else if (i7 >= 0) {
                        iMin = (lineStart + length2) - i7;
                    }
                }
                spannableStringBuilder.append(charSequenceBjF.subSequence(0, iMin));
                spannableStringBuilder.append((CharSequence) "... ").append((CharSequence) this.A05);
                spanned = spannableStringBuilder;
            }
            this.A0V = spanned;
        }
    }

    public void A04(boolean z) {
        if (this.A0O && z) {
            return;
        }
        int i = this.A02;
        if (z) {
            if (i == 1) {
                this.A0C.setGravity(0);
            }
            this.A0C.setText(this.A0M);
            this.A0C.setMaxLines(this.A03);
            this.A0C.setHeight(this.A03 * this.A01);
            this.A0O = true;
            A00(this.A0T + (this.A03 * this.A01), false);
            return;
        }
        if (i == 1) {
            this.A0C.setGravity(1);
        }
        this.A0C.setText(this.A0V);
        this.A0C.scrollTo(0, 0);
        this.A0C.setMaxLines(this.A02);
        this.A0C.setHeight(this.A02 * this.A01);
        this.A0C.setY(this.A0S);
        this.A0O = false;
        A00(this.A0S + (this.A02 * this.A01), this.A0W);
    }

    public boolean A05(MotionEvent motionEvent) {
        if ((motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) || !this.A0P) {
            return this.A0A.onTouchEvent(motionEvent);
        }
        C34107G5o c34107G5o = this.A0H;
        c34107G5o.A02 = false;
        EWA.A03(c34107G5o.A00.A00);
        this.A0P = false;
        return true;
    }
}
