package p000X;

import com.google.common.base.Absent;
import com.google.common.base.Optional;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QGE {
    public Optional A00 = Absent.INSTANCE;

    public QGE() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
