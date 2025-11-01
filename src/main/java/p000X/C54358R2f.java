package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.R2f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54358R2f implements InterfaceC55629Rlr {
    public final ArrayList A00 = AnonymousClass001.A0t();

    @Override // p000X.InterfaceC55629Rlr
    public void DHq(Long l) {
        float fLongValue = l == null ? 0.0f : l.longValue() / 1.0E9f;
        Iterator itA0z = C18N.A0z(this.A00);
        while (itA0z.hasNext()) {
            AbstractC50863Ofy.A1L((ValueMapFilterModel) C18N.A0o(itA0z), "renderFrameTimeSeconds", fLongValue);
        }
    }
}
