package p000X;

import android.media.AudioManager;

/* renamed from: X.Qpd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54117Qpd implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ QRF A00;

    public C54117Qpd(QRF qrf) {
        this.A00 = qrf;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAudioFocusChange(int i) {
        boolean z;
        if (i == -3 || i == -2) {
            this.A00.A01();
            return;
        }
        if (i == -1) {
            this.A00.A02();
            return;
        }
        if (i == 1) {
            QRF qrf = this.A00;
            AudioManager audioManager = qrf.A02;
            if (!audioManager.isWiredHeadsetOn()) {
                z = audioManager.isBluetoothA2dpOn();
            }
            qrf.A03(z, qrf.A0B);
        }
    }
}
