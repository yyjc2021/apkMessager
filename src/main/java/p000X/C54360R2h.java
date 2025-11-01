package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TransitionFilter;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.R2h, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54360R2h implements InterfaceC55629Rlr {
    public final ArrayList A00 = AnonymousClass001.A0t();

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(TransitionFilter transitionFilter, float f, float f2, long j, long j2, boolean z) {
        boolean z2;
        ArrayList arrayList = this.A00;
        QKl qKl = new QKl();
        qKl.A06 = transitionFilter;
        qKl.A05 = j;
        qKl.A04 = j2;
        qKl.A01 = f;
        qKl.A03 = f2;
        qKl.A07 = z;
        float f3 = j2 - j;
        qKl.A00 = f3;
        float f4 = f2 - f;
        qKl.A02 = f4;
        if (f4 > 0.0f) {
            z2 = f3 > 0.0f;
        }
        qKl.A08 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayList.add(qKl);
    }

    @Override // p000X.InterfaceC55629Rlr
    public void DHq(Long l) {
        long jLongValue = l == null ? 0L : l.longValue() / 1000000;
        Iterator itA0z = C18N.A0z(this.A00);
        while (itA0z.hasNext()) {
            QKl qKl = (QKl) C18N.A0o(itA0z);
            FilterModel filterModel = qKl.A06;
            if (filterModel instanceof ValueMapFilterModel) {
                ((ValueMapFilterModel) filterModel).A04("transition_progress", Float.valueOf(QKl.A00(qKl, jLongValue)));
            } else if (filterModel instanceof TransitionFilter) {
                ((TransitionFilter) filterModel).D5n(QKl.A00(qKl, jLongValue));
            }
        }
    }
}
