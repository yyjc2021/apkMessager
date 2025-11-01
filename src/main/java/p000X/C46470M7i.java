package p000X;

import android.content.Intent;
import redex.C$StoreFenceHelper;

/* renamed from: X.M7i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46470M7i extends AbstractC46693MLx {
    public int zza;

    public C46470M7i(Intent intent, int i) {
        super("Google Play Services not available");
        super.zza = intent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.zza = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
