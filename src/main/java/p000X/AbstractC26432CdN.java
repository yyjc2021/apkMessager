package p000X;

import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CdN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26432CdN {
    @NeverInline
    public static final void A00(C4H5 c4h5, String str) {
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A0G = AbstractC93734aB.A0F(str);
        c5vsA00.A02();
        c4h5.ARf(new SendRemoteMediaEvent(AbstractC93734aB.A0p(c5vsA00)));
    }
}
