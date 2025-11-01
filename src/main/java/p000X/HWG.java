package p000X;

import com.facebook.messaging.common.volume.VolumeBar;

/* loaded from: classes8.dex */
public final class HWG implements Runnable {
    public static final String __redex_internal_original_name = "VolumeBar$SlideOut";
    public final /* synthetic */ VolumeBar A00;

    public HWG(VolumeBar volumeBar) {
        this.A00 = volumeBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.animate().setDuration(200L).translationY(-r3.A00);
    }
}
