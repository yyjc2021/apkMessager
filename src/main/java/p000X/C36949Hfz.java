package p000X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.view.View;
import com.facebook.rendercore.text.RCTextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hfz */
/* loaded from: classes8.dex */
public final class C36949Hfz extends AbstractC37168Hjm {
    public final C118825ig A00;
    public final HTZ A01;
    public final C0K4 A02;
    public final HTZ A03;
    public final InterfaceC44543KyP A04;
    public final boolean A05;

    public C36949Hfz(C118825ig c118825ig, HTZ htz, HTZ htz2, InterfaceC44543KyP interfaceC44543KyP, String str, String str2, boolean z) {
        super.A02 = false;
        super.A00 = str;
        super.A01 = str2;
        this.A04 = interfaceC44543KyP;
        this.A01 = htz;
        this.A03 = htz2;
        this.A00 = c118825ig;
        this.A05 = z;
        this.A02 = AnonymousClass016.A00(C0RG.A0C, new C56252Rz4(this, 47));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C118825ig c118825ig;
        C24750yX.A0G(view, 0);
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(this.A01, 0);
        if (this.A05 && (view instanceof RCTextView)) {
            RCTextView rCTextView = (RCTextView) view;
            CharSequence charSequence = rCTextView.A0F;
            C24750yX.A0K(charSequence, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) charSequence;
            Layout layout = rCTextView.A0B;
            C24750yX.A0C(layout);
            double spanStart = spanned.getSpanStart(this);
            double spanEnd = spanned.getSpanEnd(this);
            int i = (int) spanStart;
            double primaryHorizontal = layout.getPrimaryHorizontal(i);
            double primaryHorizontal2 = layout.getPrimaryHorizontal((int) spanEnd);
            int lineForOffset = layout.getLineForOffset(i);
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            layout.getLineBounds(lineForOffset, rectA0Y);
            RectF rectF = new RectF(rectA0Y);
            float paddingBottom = rectF.left + ((float) (((rCTextView.getPaddingBottom() + primaryHorizontal) - rCTextView.getScrollX()) + rCTextView.A01));
            rectF.left = paddingBottom;
            rectF.right = (float) ((paddingBottom + primaryHorizontal2) - primaryHorizontal);
            rectF.top += scrollY;
            rectF.bottom += scrollY;
            rCTextView.getMatrix().mapRect(rectF);
            rectF.offset(rCTextView.getLeft(), rCTextView.getTop());
            float fWidth = rectF.left + (rectF.width() / 2.0f);
            float fHeight = rectF.top + (rectF.height() / 2.0f);
            float fWidth2 = rectF.width();
            float fHeight2 = rectF.height();
            J5O j5o = new J5O();
            j5o.A00 = fWidth;
            j5o.A01 = fHeight;
            j5o.A03 = fWidth2;
            j5o.A02 = fHeight2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c118825ig = j5o;
        } else {
            c118825ig = this.A00;
        }
        c36443HSz.A03(c118825ig);
        AbstractC36766Hcw.A01(this.A03, this.A00, C36443HSz.A00(c36443HSz), this.A04);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Number number;
        int iIntValue;
        C24750yX.A0G(textPaint, 0);
        if (!super.A02 || (number = (Number) this.A02.getValue()) == null || (iIntValue = number.intValue()) == 0) {
            return;
        }
        textPaint.setColor(iIntValue);
    }
}
