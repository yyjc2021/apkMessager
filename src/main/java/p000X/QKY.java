package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Queue;

/* loaded from: classes10.dex */
public final class QKY {
    public final int A04;
    public final C132806Mh A06;
    public long A03 = 0;
    public int A00 = 0;
    public int A02 = Integer.MAX_VALUE;
    public int A01 = Integer.MIN_VALUE;
    public final Queue A05 = AbstractC50863Ofy.A11();

    public QKY(C132806Mh c132806Mh, HeroPlayerSetting heroPlayerSetting) {
        this.A04 = heroPlayerSetting.liveBufferDurationFluctuationTolerancePercent;
        this.A06 = c132806Mh;
    }
}
