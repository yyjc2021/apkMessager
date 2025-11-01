package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;

/* renamed from: X.A8b, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21094A8b implements C0KA {

    /* renamed from: $t */
    public final int f744$t;
    public final Object A00;

    public C21094A8b(Object obj, int i) {
        this.f744$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0KA
    public void Bpj(Fragment fragment, C0X0 c0x0) {
        MediaViewFragment mediaViewFragment;
        MediaGridViewFragment mediaGridViewFragment;
        if (this.f744$t != 0) {
            C24750yX.A0I(c0x0, fragment);
            if (!(fragment instanceof MediaGridViewFragment) || (mediaGridViewFragment = (MediaGridViewFragment) fragment) == null) {
                return;
            }
            c0x0.A0Z.remove(this);
            mediaGridViewFragment.A04 = (ACG) this.A00;
            return;
        }
        C24750yX.A0I(c0x0, fragment);
        if (!(fragment instanceof MediaViewFragment) || (mediaViewFragment = (MediaViewFragment) fragment) == null) {
            return;
        }
        c0x0.A0Z.remove(this);
        mediaViewFragment.A0O = (ACF) this.A00;
    }
}
