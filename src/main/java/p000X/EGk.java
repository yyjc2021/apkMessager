package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EGk {
    public final AudioManager A00;
    public final Set A01;
    public final Context A02;
    public final C1Ae A03;

    public EGk(C1Ae c1Ae) {
        this.A03 = c1Ae;
        Context contextA04 = ECJ.A04(c1Ae);
        this.A02 = contextA04;
        this.A00 = (AudioManager) AbstractC165627oS.A12(contextA04, 131211);
        this.A01 = AbstractC93744aC.A0A();
    }

    public final boolean A00(int i, KeyEvent keyEvent) {
        AudioManager audioManager;
        int i2;
        C24750yX.A0G(keyEvent, 1);
        if (keyEvent.getAction() == 0) {
            if (i == 24) {
                audioManager = this.A00;
                i2 = 3;
                audioManager.adjustStreamVolume(3, 1, 0);
            } else if (i == 25) {
                audioManager = this.A00;
                i2 = 3;
                audioManager.adjustStreamVolume(3, -1, 0);
            }
            int streamVolume = audioManager.getStreamVolume(i2);
            int streamMaxVolume = audioManager.getStreamMaxVolume(i2);
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                ((InterfaceC36280HMg) it.next()).Cea(streamVolume, streamMaxVolume);
            }
            return true;
        }
        return false;
    }
}
