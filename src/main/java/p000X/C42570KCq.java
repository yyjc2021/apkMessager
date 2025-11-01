package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;
import com.facebook.p116ui.emoji.model.Emoji;
import redex.C$StoreFenceHelper;

/* renamed from: X.KCq */
/* loaded from: classes8.dex */
public final class C42570KCq implements InterfaceC44287Ku8 {
    public C40809JTk A00;
    public final /* synthetic */ C37622Htv A01;

    public C42570KCq(C37622Htv c37622Htv) {
        this.A01 = c37622Htv;
    }

    @Override // p000X.InterfaceC44287Ku8
    public void Bu3(C40809JTk c40809JTk) {
        C40809JTk c40809JTk2;
        if (c40809JTk.A05) {
            C40809JTk c40809JTk3 = this.A00;
            if (c40809JTk3 == null) {
                this.A00 = c40809JTk;
            } else if (!c40809JTk3.equals(c40809JTk)) {
                C40809JTk c40809JTk4 = this.A00;
                C24750yX.A0K(c40809JTk4, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.EmojiViewModel");
                c40809JTk4.A05 = false;
                C40809JTk.A00(c40809JTk4);
                C40809JTk c40809JTk5 = this.A00;
                C24750yX.A0K(c40809JTk5, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.EmojiViewModel");
                int i = c40809JTk5.A00;
                this.A00 = c40809JTk;
                c40809JTk.A00 = i;
                C40809JTk.A00(c40809JTk);
            }
            JNW jnw = this.A01.A05;
            if (jnw == null || (c40809JTk2 = this.A00) == null) {
                return;
            }
            Emoji emoji = c40809JTk2.A02;
            Number number = (Number) AbstractC93744aC.A0h(DoodleControlsLayout.A0J, c40809JTk2.A00);
            DoodleControlsLayout doodleControlsLayout = jnw.A00;
            if (doodleControlsLayout.A08 == null || number == null || emoji == null) {
                return;
            }
            Drawable drawableAbQ = doodleControlsLayout.A09.AbQ(emoji);
            float fA02 = AbstractC36435HSq.A02(doodleControlsLayout.getContext(), number.floatValue());
            String strA00 = emoji.A00();
            int iCodePointAt = strA00.isEmpty() ? 0 : Character.codePointAt(strA00, 0);
            C42572KCs c42572KCs = new C42572KCs();
            c42572KCs.A03 = drawableAbQ;
            c42572KCs.A02 = iCodePointAt;
            c42572KCs.A01 = fA02;
            c42572KCs.A00 = fA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            JQG jqg = doodleControlsLayout.A08;
            C39192IiH.A00(jqg.A00, c42572KCs, jqg.A01);
        }
    }
}
