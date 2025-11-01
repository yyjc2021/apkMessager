package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;
import com.google.common.base.Preconditions;
import java.util.HashMap;

/* renamed from: X.K0a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42243K0a implements View.OnTouchListener {
    public JNH A00;
    public C41675JlZ A01;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r1 != 3) goto L10;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw;
        InterfaceC44524Ky6 interfaceC44524Ky6;
        JNH jnh;
        C41675JlZ c41675JlZ;
        C24750yX.A0G(motionEvent, 1);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                C41675JlZ c41675JlZ2 = this.A01;
                if (c41675JlZ2 != null && (jnh = this.A00) != null) {
                    ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw2 = jnh.A00;
                    JQH jqh = viewOnTouchListenerC37125Hiw2.A03;
                    if (jqh != null) {
                        C39192IiH c39192IiH = jqh.A01;
                        if (c39192IiH.A00 != null) {
                            C37229Hkt c37229Hkt = c39192IiH.A01;
                            Preconditions.checkNotNull(c37229Hkt);
                            if (c37229Hkt.isEnabled()) {
                                C42041JuR.A0G(c39192IiH.A00.A00, EnumC39851Ivw.A0C);
                            }
                            c39192IiH.A00.A00();
                        }
                        DoodleControlsLayout doodleControlsLayout = c39192IiH.A02;
                        if (doodleControlsLayout != null) {
                            doodleControlsLayout.A0V();
                            if (c39192IiH.A0W()) {
                                c39192IiH.A02.A07.A01();
                            }
                        }
                    }
                    HashMap map = viewOnTouchListenerC37125Hiw2.A08;
                    if (map.containsKey(c41675JlZ2)) {
                        AbstractC93734aB.A1U(c41675JlZ2, map, false);
                    }
                }
            } else if (action == 2) {
                if (this.A01 == null) {
                    throw AnonymousClass001.A0O();
                }
                int historySize = motionEvent.getHistorySize();
                int i = 0;
                while (true) {
                    c41675JlZ = this.A01;
                    if (i >= historySize) {
                        break;
                    }
                    if (c41675JlZ != null) {
                        c41675JlZ.A01(AbstractC36435HSq.A0X(motionEvent.getHistoricalX(i), motionEvent.getHistoricalY(i)));
                    }
                    i++;
                }
                if (c41675JlZ != null) {
                    c41675JlZ.A01(AbstractC36438HSt.A0P(motionEvent));
                    return true;
                }
            }
            this.A01 = null;
            return true;
        }
        C41675JlZ c41675JlZ3 = new C41675JlZ();
        this.A01 = c41675JlZ3;
        JNH jnh2 = this.A00;
        if (jnh2 != null && (interfaceC44524Ky6 = (viewOnTouchListenerC37125Hiw = jnh2.A00).A02) != null) {
            c41675JlZ3.A01 = viewOnTouchListenerC37125Hiw.A07;
            viewOnTouchListenerC37125Hiw.A09.add(new C82663sU(interfaceC44524Ky6, c41675JlZ3));
            JQH jqh2 = viewOnTouchListenerC37125Hiw.A03;
            if (jqh2 != null) {
                C39192IiH c39192IiH2 = jqh2.A01;
                if (c39192IiH2.A00 != null) {
                    C37229Hkt c37229Hkt2 = c39192IiH2.A01;
                    Preconditions.checkNotNull(c37229Hkt2);
                    if (c37229Hkt2.isEnabled()) {
                        C42041JuR.A0G(c39192IiH2.A00.A00, EnumC39851Ivw.A0D);
                    }
                    c39192IiH2.A00.A00();
                }
                DoodleControlsLayout doodleControlsLayout2 = c39192IiH2.A02;
                if (doodleControlsLayout2 != null) {
                    doodleControlsLayout2.A0U();
                    c39192IiH2.A02.A07.A00();
                }
            }
            HashMap map2 = viewOnTouchListenerC37125Hiw.A08;
            if (!map2.containsKey(c41675JlZ3)) {
                AbstractC93734aB.A1U(c41675JlZ3, map2, true);
                return true;
            }
        }
        return true;
    }
}
