package p000X;

import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import java.util.List;

/* loaded from: classes8.dex */
public final class JWO {
    public int A00;
    public final List A01 = AnonymousClass001.A0t();

    public final synchronized ImagineVideoResponse A00() {
        int i;
        i = this.A00;
        return i == 0 ? null : (ImagineVideoResponse) this.A01.get(i - 1);
    }
}
