package p000X;

import android.view.View;
import com.facebook.messaging.customthreads.plugins.core.customize.threadsettingsactionbutton.ThreadSettingsCustomizeChatActionButton;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.plugins.threadsettings.calloptions.RtcCallOptionsActionButton;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GaA */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34480GaA implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1781$t;
    public final Object A00;
    public final boolean A01;

    public ViewOnClickListenerC34480GaA(int i, Object obj, boolean z) {
        this.f1781$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f1781$t) {
            case 0:
                iA05 = C0DX.A05(-929467270);
                ThreadSettingsCustomizeChatActionButton threadSettingsCustomizeChatActionButton = (ThreadSettingsCustomizeChatActionButton) this.A00;
                ThreadSummary threadSummary = threadSettingsCustomizeChatActionButton.A03;
                if (threadSummary != null) {
                    if (this.A01) {
                        threadSettingsCustomizeChatActionButton.A05.Cfz(threadSummary, null, threadSettingsCustomizeChatActionButton.A06, 21, threadSettingsCustomizeChatActionButton.A00, false);
                    } else {
                        threadSettingsCustomizeChatActionButton.A04.CZX(101);
                    }
                }
                i = -1705476003;
                break;
            case 1:
                iA05 = AbstractC165627oS.A09(view, -1553364633);
                RtcCallOptionsActionButton rtcCallOptionsActionButton = (RtcCallOptionsActionButton) this.A00;
                new G5L(view, rtcCallOptionsActionButton.A01, new C35283GpQ(rtcCallOptionsActionButton), (MigColorScheme) AbstractC272018e.A07(AbstractC93734aB.A0B(view), 66203), this.A01).A00.A01();
                i = 600236602;
                break;
            case 2:
                iA05 = C0DX.A05(-1833646426);
                C34150G9l c34150G9l = (C34150G9l) this.A00;
                boolean z = this.A01;
                GTD gtd = c34150G9l.A00;
                GTD.A0C(gtd, z, false);
                GTD.A09(gtd, C0RG.A00);
                i = 1739256111;
                break;
            case 3:
                iA05 = C0DX.A05(1551833747);
                ((C34150G9l) this.A00).A00(this.A01);
                i = -1149360861;
                break;
            case 4:
                iA05 = C0DX.A05(770906203);
                ((C34150G9l) this.A00).A00(this.A01);
                i = 219280793;
                break;
            case 5:
                iA05 = C0DX.A05(1552942477);
                ((C34150G9l) this.A00).A00(this.A01);
                i = -1793817800;
                break;
            default:
                iA05 = C0DX.A05(1337719293);
                ((C34150G9l) this.A00).A00(this.A01);
                i = -417525285;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
