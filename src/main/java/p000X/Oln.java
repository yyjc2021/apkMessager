package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public final class Oln extends C0RQ implements Function0 {
    public static final Oln A00 = new Oln();

    public Oln() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new YuvConverter();
    }
}
