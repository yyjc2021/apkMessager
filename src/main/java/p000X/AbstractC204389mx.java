package p000X;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import redex.C$StoreFenceHelper;

/* renamed from: X.9mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204389mx {
    public static final MutableState A00;

    static {
        C201639hW c201639hW = new C201639hW();
        c201639hW.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = new ParcelableSnapshotMutableState(AbstractC57375SmF.A00(), c201639hW);
    }
}
