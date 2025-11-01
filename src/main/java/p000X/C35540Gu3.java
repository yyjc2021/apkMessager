package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.google.common.base.Preconditions;

/* renamed from: X.Gu3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35540Gu3 implements HPW {
    public final /* synthetic */ F02 A00;

    public C35540Gu3(F02 f02) {
        this.A00 = f02;
    }

    @Override // p000X.HPW
    public void CZY(int i, Bundle bundle) {
        F02 f02 = this.A00;
        ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
        Preconditions.checkNotNull(f02.A0D);
        Intent intentA03 = AbstractC76803hP.A03();
        if (bundle != null) {
            intentA03.putExtras(bundle);
        }
        F02.A03(f02);
        f02.A0D.onActivityResult(101, i, intentA03);
    }

    @Override // p000X.HPW
    public void CcD() {
        F02 f02 = this.A00;
        ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
        Preconditions.checkNotNull(f02.A0D);
        new Intent();
        F02.A03(f02);
        f02.A0D.onActivityResult(101, -1, AbstractC76803hP.A03());
    }
}
