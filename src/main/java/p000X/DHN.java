package p000X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.base.fragment.DefaultNavigableFragmentController;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.messaging.encryptedbackups.nux.activity.EncryptedBackupsNuxActivity;

/* loaded from: classes6.dex */
public final class DHN implements OT6 {
    public final /* synthetic */ EncryptedBackupsNuxActivity A00;

    public DHN(EncryptedBackupsNuxActivity encryptedBackupsNuxActivity) {
        this.A00 = encryptedBackupsNuxActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OT6
    public final void C5p(Intent intent, NavigableFragment navigableFragment) {
        Intent intentA08;
        EncryptedBackupsNuxActivity encryptedBackupsNuxActivity = this.A00;
        String action = intent.getAction();
        Bundle bundleExtra = intent.getBundleExtra("bundle_extras");
        if (bundleExtra == null) {
            bundleExtra = Bundle.EMPTY;
            C24750yX.A0D(bundleExtra);
        }
        if (action == null || navigableFragment == 0 || !(navigableFragment instanceof AbstractNavigableFragment)) {
            return;
        }
        CRC crc = (CRC) AbstractC29061Hl.A06(encryptedBackupsNuxActivity.A2g(), 82182);
        Fragment fragment = (Fragment) navigableFragment;
        C24750yX.A0G(fragment, 0);
        C46093Lq2 c46093Lq2A02 = ((D54) C273418w.A0D(crc.A00)).A02(bundleExtra, fragment, action);
        if (c46093Lq2A02 != null) {
            Class cls = c46093Lq2A02.A01;
            boolean z = c46093Lq2A02.A03;
            boolean z2 = c46093Lq2A02.A02;
            C24750yX.A0G(cls, 0);
            NEZ nez = new NEZ(cls);
            if (z) {
                nez.A00.putExtra(AbstractC44809L6o.A00(MinidumpReader.MODULE_FULL_SIZE), true);
            }
            if (z2) {
                nez.A00.putExtra(AbstractC44809L6o.A00(366), true);
            }
            intentA08 = nez.A00;
            intentA08.putExtra("com.facebook.fragment.BUNDLE_EXTRAS", bundleExtra);
        } else {
            intentA08 = AnonymousClass001.A08(EnumC26000CMu.A0D.toString());
        }
        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, intentA08.getAction())) {
            encryptedBackupsNuxActivity.finish();
            return;
        }
        DefaultNavigableFragmentController defaultNavigableFragmentController = encryptedBackupsNuxActivity.A00;
        if (defaultNavigableFragmentController == null) {
            C24750yX.A0O("fragmentController");
            throw C0RU.createAndThrow();
        }
        LSz.A02(intentA08, defaultNavigableFragmentController, null);
    }
}
