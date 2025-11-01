package p000X;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.Hju */
/* loaded from: classes8.dex */
public final class C37176Hju extends ClickableSpan {

    /* renamed from: $t */
    public final int f2201$t;
    public final Object A00;

    public C37176Hju(Object obj, int i) {
        this.f2201$t = i;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        InterfaceC44209Ksr interfaceC44209Ksr;
        Intent intentA0C;
        String str;
        switch (this.f2201$t) {
            case 0:
                Dialog dialog = J1L.A00;
                if (dialog != null) {
                    dialog.dismiss();
                }
                interfaceC44209Ksr = ((C41761Jn6) this.A00).A01;
                intentA0C = AbstractC93734aB.A0C();
                str = "https://www.facebook.com/maps/attribution_terms/";
                break;
            case 1:
                Dialog dialog2 = J1L.A00;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                interfaceC44209Ksr = ((C41761Jn6) this.A00).A01;
                intentA0C = AbstractC93734aB.A0C();
                str = "https://www.openstreetmap.org/copyright/";
                break;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((AbstractC41993JtO) this.A00).A06();
                return;
            case 5:
                C24750yX.A0G(view, 0);
                AbstractC36436HSr.A11(AbstractC93734aB.A0D(C0C4.A04(AbstractC22351AkC.A00(7))), view, ((C06I) C273418w.A0D(((ViewOnClickListenerC37775HxG) this.A00).A0B)).A05());
                return;
        }
        interfaceC44209Ksr.DBq(intentA0C.setData(Uri.parse(str)).setFlags(268435456));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b A[PHI: r0 r3
      0x006b: PHI (r0v5 X.8r6) = (r0v4 X.8r6), (r0v9 X.8r6) binds: [B:29:0x0069, B:25:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r3v1 boolean) = (r3v0 boolean), (r3v2 boolean) binds: [B:29:0x0069, B:25:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateDrawState(TextPaint textPaint) {
        boolean z;
        int iA00;
        InterfaceC187048r6 interfaceC187048r6;
        switch (this.f2201$t) {
            case 2:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                AbstractC39236Ik6 abstractC39236Ik6 = (AbstractC39236Ik6) this.A00;
                C24750yX.A0C(abstractC39236Ik6.getResources());
                CallerContext callerContext = IYN.A0L;
                interfaceC187048r6 = abstractC39236Ik6.A00.A00;
                iA00 = interfaceC187048r6 == null ? -16089857 : interfaceC187048r6.BOV();
                textPaint.setColor(iA00);
                textPaint.setUnderlineText(z);
                break;
            case 3:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                AbstractC39236Ik6 abstractC39236Ik62 = (AbstractC39236Ik6) this.A00;
                CallerContext callerContext2 = IYO.A0N;
                iA00 = ECI.A00(AbstractC93734aB.A0B(abstractC39236Ik62), R.attr._name_removed__res_0x7f040a24);
                interfaceC187048r6 = abstractC39236Ik62.A00.A00;
                if (interfaceC187048r6 != null) {
                }
                textPaint.setColor(iA00);
                textPaint.setUnderlineText(z);
                break;
            case 4:
                break;
            case 5:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                iA00 = AbstractC165627oS.A0o(((ViewOnClickListenerC37775HxG) this.A00).A09).AwF();
                textPaint.setColor(iA00);
                textPaint.setUnderlineText(z);
                break;
            default:
                AbstractC36436HSr.A0w(((C41761Jn6) this.A00).A00, textPaint, C01872._name_removed__res_0x7f180269);
                z = false;
                textPaint.setUnderlineText(z);
                break;
        }
    }
}
