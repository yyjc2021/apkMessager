package p000X;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;

/* loaded from: classes8.dex */
public final class JUV {
    public final InterfaceC44635Kzu A09;
    public final InterfaceC44635Kzu A0A;
    public final MutableState A08 = AbstractC36440HSv.A0I(AnonymousClass001.A0K());
    public final MutableState A07 = AbstractC36440HSv.A0I(C18N.A0g());
    public final L0E A05 = new ParcelableSnapshotMutableFloatState(0.0f);
    public final L0D A06 = new ParcelableSnapshotMutableLongState(0);
    public final L0E A04 = new ParcelableSnapshotMutableFloatState(1.0f);
    public long A00 = -1;
    public long A01 = -1;
    public long A02 = -1;
    public long A03 = -1;

    public JUV(String str) {
        this.A09 = new K2L(AbstractC10760Rg.A0Z(str, " source"));
        this.A0A = new K2L(AbstractC10760Rg.A0Z(str, " target"));
    }
}
