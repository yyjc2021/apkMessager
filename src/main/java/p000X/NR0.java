package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.facebook.facecast.display.debugoverlay.FacecastDebugOverlayService;
import java.util.List;

/* loaded from: classes9.dex */
public final class NR0 implements ServiceConnection {
    public final /* synthetic */ NFR A00;

    public NR0(NFR nfr) {
        this.A00 = nfr;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        M2I m2i;
        C24750yX.A0G(iBinder, 1);
        NFR nfr = this.A00;
        FacecastDebugOverlayService facecastDebugOverlayService = ((LHb) iBinder).A00;
        nfr.A00 = facecastDebugOverlayService;
        M2I m2i2 = facecastDebugOverlayService.A00;
        if (m2i2 != null) {
            m2i2.A04 = nfr;
        }
        if (m2i2 != null) {
            C0M4 c0m4 = nfr.A05.A00;
            m2i2.setPosition(C18N.A0R(c0m4).Atr(NFR.A08, 0), C18N.A0R(c0m4).Atr(NFR.A09, 0));
        }
        List<MS9> list = nfr.A06;
        for (MS9 ms9 : list) {
            FacecastDebugOverlayService facecastDebugOverlayService2 = nfr.A00;
            if (facecastDebugOverlayService2 != null && (m2i = facecastDebugOverlayService2.A00) != null) {
                CharSequence charSequence = ms9.A01;
                CharSequence charSequence2 = ms9.A00;
                String str = ms9.A02;
                C24750yX.A0G(charSequence, 0);
                M2I.A00(m2i, charSequence, charSequence2, str);
            }
        }
        list.clear();
        nfr.A01 = false;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        NFR nfr = this.A00;
        C28051Cd c28051Cd = NFR.A09;
        nfr.A00 = null;
        nfr.A01 = false;
    }
}
