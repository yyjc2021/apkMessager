package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.Ru4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56001Ru4 {
    void A5h(MediaEffect mediaEffect);

    void A5i(MediaEffect mediaEffect, String str);

    void AHU(C52650Pqy c52650Pqy);

    void AOV(String str);

    void AQh(String str);

    void CoW(MediaEffect mediaEffect);

    void CoY(MediaEffect mediaEffect, String str);

    int getWarmupDurationInSec();

    boolean isEffectSupported(MediaEffect mediaEffect);

    ByteBuffer process(Map map, long j);

    void warmup(Map map, long j);
}
