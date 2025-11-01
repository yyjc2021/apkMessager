package p000X;

import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;

/* loaded from: classes8.dex */
public abstract class JH9 {
    public static String A00(ImagineVideoParams imagineVideoParams) {
        ImagineSource imagineSource = imagineVideoParams.A01;
        String str = imagineVideoParams.A07;
        int iOrdinal = imagineSource.ordinal();
        return ((iOrdinal == 78 || iOrdinal == 83) && str != null) ? str : imagineSource.name();
    }
}
