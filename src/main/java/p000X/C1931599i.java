package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.messaging.business.plugins.marketingmessaging.hintcard.MMBYOSComposerBlockHintCardImplementation;
import com.facebook.orca.R$color.C01872;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.99i */
/* loaded from: classes5.dex */
public final class C1931599i extends ClickableSpan {

    /* renamed from: $t */
    public final int f657$t;
    public final Object A00;
    public final Object A01;

    public C1931599i(Object obj, Object obj2, int i) {
        this.f657$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        if (this.f657$t == 0) {
            GTB gtb = (GTB) AbstractC165617oR.A0o(this.A00);
            MMBYOSComposerBlockHintCardImplementation mMBYOSComposerBlockHintCardImplementation = (MMBYOSComposerBlockHintCardImplementation) this.A01;
            gtb.A0D(mMBYOSComposerBlockHintCardImplementation.A00, AbstractC93734aB.A0H("https://www.facebook.com/help/messenger-app/719578818758231?ref=android"), mMBYOSComposerBlockHintCardImplementation.A01, EnumC93794aH.A1V);
            return;
        }
        C1728585j c1728585j = (C1728585j) this.A01;
        long j = c1728585j.A00;
        Set set = c1728585j.A03;
        if (set == null) {
            c1728585j.A01.BjZ(j);
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c1728585j.A01.BjZ(AnonymousClass001.A07(it.next()));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = this.f657$t;
        C24750yX.A0G(textPaint, 0);
        if (i != 0) {
            super.updateDrawState(textPaint);
            C49D c49d = (C49D) this.A00;
            C24750yX.A0G(c49d, 0);
            textPaint.setColor(c49d.BAl().A03(C01872._name_removed__res_0x7f1802a8));
        } else {
            super.updateDrawState(textPaint);
        }
        textPaint.setUnderlineText(false);
    }
}
