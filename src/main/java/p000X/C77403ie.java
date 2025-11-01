package p000X;

import android.telephony.TelephonyCallback;
import java.util.List;

/* renamed from: X.3ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77403ie extends TelephonyCallback implements TelephonyCallback.CellInfoListener {
    public final /* synthetic */ C56982gs A00;

    @Override // android.telephony.TelephonyCallback.CellInfoListener
    public void onCellInfoChanged(List list) {
        C56982gs.A0N(this.A00, list);
    }
}
