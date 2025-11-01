package p000X;

import com.facebook.messaging.montage.composer.doodle.TextColorLayout;
import com.facebook.messaging.photos.editing.TextStylesLayout;

/* renamed from: X.KCo */
/* loaded from: classes8.dex */
public final class C42568KCo implements InterfaceC44286Ku7 {
    public C41860Jqg A00;
    public final /* synthetic */ C37621Htu A01;

    public C42568KCo(C37621Htu c37621Htu) {
        this.A01 = c37621Htu;
    }

    @Override // p000X.InterfaceC44286Ku7
    public void Bu2(C41860Jqg c41860Jqg) {
        C41860Jqg c41860Jqg2;
        if (c41860Jqg.A07) {
            C41860Jqg c41860Jqg3 = this.A00;
            if (c41860Jqg3 == null) {
                this.A00 = c41860Jqg;
            } else if (!c41860Jqg3.equals(c41860Jqg)) {
                C41860Jqg c41860Jqg4 = this.A00;
                C24750yX.A0K(c41860Jqg4, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.ColorViewModel");
                c41860Jqg4.A07 = false;
                C41860Jqg.A00(c41860Jqg4);
                this.A00 = c41860Jqg;
            }
            JNI jni = this.A01.A01;
            if (jni == null || (c41860Jqg2 = this.A00) == null) {
                return;
            }
            int i = c41860Jqg2.A02;
            TextColorLayout textColorLayout = jni.A00;
            textColorLayout.A00 = i;
            C0RG.A00(28);
            C40664JNg c40664JNg = textColorLayout.A05;
            if (c40664JNg != null) {
                TextStylesLayout.A02(c40664JNg.A00);
            }
        }
    }
}
