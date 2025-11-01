package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.MontageComposerFragment;

/* renamed from: X.Awc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23071Awc extends AbstractC12040Wu {
    public Fragment A00;
    public FbUserSession A01;
    public C137236bs A02;
    public C4H5 A03;

    @Override // p000X.AbstractC12040Wu
    public void A03(Bundle bundle, Fragment fragment) {
        if (fragment instanceof MontageComposerFragment) {
            MontageComposerFragment montageComposerFragment = (MontageComposerFragment) fragment;
            C6HV c6hv = montageComposerFragment.A0A;
            C24750yX.A0C(c6hv);
            if (C6HW.A04(c6hv)) {
                montageComposerFragment.A07 = new DOT(this);
            }
        }
    }
}
