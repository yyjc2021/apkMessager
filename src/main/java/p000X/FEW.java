package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.avatar.avatarprofile.api.ProfilePictureSyncStatusDataFetch;

/* loaded from: classes7.dex */
public final class FEW extends C4N1 {
    public FEW() {
        super("ProfilePictureSyncStatusProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return ECK.A00();
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        return C18N.A0G();
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return ProfilePictureSyncStatusDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEW few = new FEW();
        ECF.A1J(context, few);
        return few;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof FEW);
    }

    public int hashCode() {
        return ECK.A00();
    }

    public String toString() {
        return AnonymousClass001.A0n(this.A03).toString();
    }
}
