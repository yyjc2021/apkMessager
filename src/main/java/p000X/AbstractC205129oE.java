package p000X;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9oE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC205129oE {
    public static final MutableState A01;
    public static Map A00 = C18N.A10();
    public static final Map A02 = C18N.A10();

    static {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = new ParcelableSnapshotMutableState(AbstractC57375SmF.A00(), C18N.A0g());
    }
}
