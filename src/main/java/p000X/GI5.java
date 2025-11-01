package p000X;

import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GI5 {
    public final C273418w A00 = C273518x.A00(65995);
    public final C273418w A01 = ECG.A0L();

    public static final boolean A00(GQT gqt) {
        ImmutableList immutableListA06 = gqt.A00.A0I.A06(SendState.SENT);
        C24750yX.A0C(immutableListA06);
        ImmutableList immutableListA062 = gqt.A00.A0I.A06(SendState.UNDO);
        C24750yX.A0C(immutableListA062);
        return (immutableListA06.isEmpty() && immutableListA062.isEmpty()) ? false : true;
    }
}
