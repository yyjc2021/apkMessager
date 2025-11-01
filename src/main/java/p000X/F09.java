package p000X;

import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* loaded from: classes7.dex */
public final class F09 extends AbstractC158737cT {
    public final /* synthetic */ GJJ A00;

    public F09(GJJ gjj) {
        this.A00 = gjj;
    }

    @Override // p000X.C7n9
    public void CB1() {
        C136646ar c136646ar;
        GJJ gjj = this.A00;
        if (gjj.A00.getVisibility() != 0 || (c136646ar = gjj.A08) == null || c136646ar.A1z()) {
            return;
        }
        Fragment fragmentA0a = gjj.A08.getChildFragmentManager().A0a("montage_composer");
        if (fragmentA0a == null || !fragmentA0a.isVisible()) {
            GJJ.A00(gjj);
        }
    }

    @Override // p000X.C7n9
    public void CBi(View view, MotionEvent motionEvent) {
        ((C6T5) this.A00.A04.get()).A05(view, motionEvent);
    }

    @Override // p000X.C7n9
    public void CTS(C5QV c5qv, Message message) {
        GJJ gjj = this.A00;
        C5QQ c5qq = (C5QQ) C1C7.A04(gjj.A02, 49653);
        C136646ar c136646ar = gjj.A08;
        if (c136646ar != null) {
            c136646ar.A1b();
            gjj.A08.A1a();
            GJJ.A00(gjj);
        }
        C5QF c5qfA0k = ECF.A0k(message);
        c5qfA0k.A0V = gjj.A0B.A0i;
        c5qq.A0O(c5qv, AbstractC93734aB.A0g(c5qfA0k), NavigationTrigger.A03(AbstractC22351AkC.A00(147)), "messenger_ephemeral_media_viewer");
        AbstractC22355AkG.A1V(ECF.A10(gjj.A07), gjj.A0F);
    }
}
