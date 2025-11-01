package p000X;

import android.graphics.drawable.Animatable;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.ImageOverlayCropView;

/* loaded from: classes6.dex */
public final class B6N extends AbstractC37856Hyv {
    public final /* synthetic */ ImageOverlayCropView A00;

    public B6N(ImageOverlayCropView imageOverlayCropView) {
        this.A00 = imageOverlayCropView;
    }

    @Override // p000X.C36444HTb, p000X.InterfaceC44586Kz6
    public /* bridge */ /* synthetic */ void C5i(Animatable animatable, Object obj, String str) {
        ImageOverlayCropView imageOverlayCropView = this.A00;
        C26746Cit c26746Cit = imageOverlayCropView.A04;
        if (c26746Cit != null) {
            Integer num = imageOverlayCropView.A05;
            C24750yX.A0G(num, 0);
            B5Z.A04(c26746Cit.A00, num);
        }
    }
}
