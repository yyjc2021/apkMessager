package p000X;

import android.view.View;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;
import java.util.List;

/* renamed from: X.JzY */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42215JzY implements View.OnClickListener {
    public final /* synthetic */ DoodleControlsLayout A00;

    public ViewOnClickListenerC42215JzY(DoodleControlsLayout doodleControlsLayout) {
        this.A00 = doodleControlsLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C37229Hkt c37229Hkt;
        JNX jnx;
        int iA05 = C0DX.A05(1400362459);
        DoodleControlsLayout doodleControlsLayout = this.A00;
        List list = DoodleControlsLayout.A0G;
        JQG jqg = doodleControlsLayout.A08;
        if (jqg != null && (c37229Hkt = jqg.A01.A01) != null) {
            ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = c37229Hkt.A00;
            if (viewOnTouchListenerC37125Hiw == null) {
                C24750yX.A0O("doodleDrawable");
                throw C0RU.createAndThrow();
            }
            List list2 = viewOnTouchListenerC37125Hiw.A09;
            if (!list2.isEmpty()) {
                list2.remove(AnonymousClass001.A05(list2));
                viewOnTouchListenerC37125Hiw.A05.set(viewOnTouchListenerC37125Hiw.getBounds());
                if (list2.isEmpty() && (jnx = viewOnTouchListenerC37125Hiw.A04) != null) {
                    C39192IiH c39192IiH = jnx.A00;
                    JVL jvl = c39192IiH.A00;
                    if (jvl != null) {
                        jvl.A00();
                    }
                    DoodleControlsLayout doodleControlsLayout2 = c39192IiH.A02;
                    if (doodleControlsLayout2 != null) {
                        doodleControlsLayout2.A07.A00();
                    }
                }
                viewOnTouchListenerC37125Hiw.A00 = 0;
                viewOnTouchListenerC37125Hiw.invalidateSelf();
            }
        }
        C0DX.A0B(-924050660, iA05);
    }
}
