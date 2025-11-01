package p000X;

import android.media.MediaCodecInfo;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class Rfr extends C0RQ implements Function1 {
    public static final Rfr A00 = new Rfr();

    public Rfr() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = (MediaCodecInfo.CodecProfileLevel) obj;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        sbA0k.append(codecProfileLevel.profile);
        sbA0k.append(',');
        return AbstractC36440HSv.A0h(sbA0k, codecProfileLevel.level);
    }
}
