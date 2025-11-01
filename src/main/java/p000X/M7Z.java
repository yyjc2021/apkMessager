package p000X;

import android.content.Intent;
import com.google.android.gms.auth.UserRecoverableAuthException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M7Z extends UserRecoverableAuthException {
    public final int zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M7Z(Intent intent, String str, int i) {
        super(str);
        MF9 mf9 = MF9.LEGACY;
        super.zza = intent;
        this.zzb = mf9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.zza = i;
    }
}
