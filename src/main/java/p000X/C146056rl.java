package p000X;

import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.takedown.threadsummary.model.CommunityTakeDownMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146056rl extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A05;
    public long A00;
    public CommunityTakeDownMetadata A01;
    public Long A02;
    public boolean A03;
    public boolean A04;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A05 = new AnonymousClass289(C146056rl.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C146056rl) {
                C146056rl c146056rl = (C146056rl) obj;
                if (this.A00 != c146056rl.A00 || !C24750yX.areEqual(this.A02, c146056rl.A02) || !C24750yX.areEqual(this.A01, c146056rl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18O.A00(this.A00) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
