package p000X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.LIq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44995LIq extends ClickableSpan {

    /* renamed from: $t */
    public final int f2709$t;
    public final Object A00;

    public C44995LIq(Object obj, int i) {
        this.f2709$t = i;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        switch (this.f2709$t) {
            case 0:
                C24750yX.A0G(view, 0);
                View.OnClickListener onClickListener = (View.OnClickListener) this.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 1:
                N0Q n0q = ((LLH) this.A00).A00;
                if (n0q == null) {
                    C24750yX.A0O("warningListener");
                    throw C0RU.createAndThrow();
                }
                String strA00 = AbstractC22351AkC.A00(552);
                C0X0 childFragmentManager = n0q.A03.getChildFragmentManager();
                if (childFragmentManager == null) {
                    throw AnonymousClass001.A0O();
                }
                childFragmentManager.A0v();
                C47903MqD c47903MqD = n0q.A01;
                c47903MqD.A01.A0C(strA00);
                c47903MqD.A00.A05 = true;
                OY1 oy1 = n0q.A02;
                if (oy1 != null) {
                    String str = n0q.A04;
                    C24750yX.A0F(str);
                    oy1.Bhn(str);
                }
                N0Q.A00(n0q);
                return;
            default:
                return;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        boolean z;
        switch (this.f2709$t) {
            case 0:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                break;
            case 1:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                return;
            default:
                textPaint.setColor(AbstractC22353AkE.A03(AbstractC44810L6p.A05(((Nxd) this.A00).A02), EnumC41571rt.A0B));
                z = false;
                break;
        }
        textPaint.setUnderlineText(z);
    }
}
