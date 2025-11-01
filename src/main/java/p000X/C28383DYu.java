package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.ImagineComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28383DYu implements InterfaceC164527mK {
    public int A00;
    public Context A01;
    public HashSet A02;
    public boolean A03;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(ImagineComposerEvent.class);
        this.A02 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ImagineComposerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof ImagineComposerEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            Context context = this.A01;
            int i = this.A00;
            C18O.A1K(c137236bs, 0, context);
            EnumC134246Ry enumC134246Ry = EnumC134246Ry.A04;
            String strA0N = AbstractC10760Rg.A0N(C18N.A0t(context, AnonymousClass001.A01(AbstractC12100Xa.A0U(enumC134246Ry.searchStrings))), '/');
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            C5WC c5wc = new C5WC(enumC134246Ry, null, i);
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0N);
            spannableStringBuilderA0A.setSpan(c5wc, 0, strA0N.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableStringBuilderA0A).append((CharSequence) " ");
            AbstractC167517se.A02(c137236bs, C7VS.A00(spannableStringBuilder));
            AbstractC167517se.A02(c137236bs, ActivateText.A04);
            AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A03) {
            return;
        }
        this.A03 = true;
    }
}
