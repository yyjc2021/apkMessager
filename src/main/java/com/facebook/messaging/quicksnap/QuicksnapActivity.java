package com.facebook.messaging.quicksnap;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveCardViewerFragment;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import p000X.AbstractC11620Va;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.C0Kh;
import p000X.C0X0;
import p000X.C11670Vf;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.CRS;
import p000X.D3G;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class QuicksnapActivity extends FbFragmentActivity {
    private final void A1A(Intent intent) {
        String stringExtra = intent.getStringExtra("quicksnap_bucket_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("quicksnap_id");
        String str = stringExtra2 != null ? stringExtra2 : "";
        boolean booleanExtra = intent.getBooleanExtra("open_creation", false);
        if (str.length() <= 0) {
            if (!booleanExtra) {
                AbstractC272018e.A05(147952);
                D3G.A00(AbstractC22361AkM.A0B(this), null, new D3G(BH4()), stringExtra);
                return;
            }
            AbstractC272018e.A05(147954);
            C0X0 c0x0BH4 = BH4();
            C24750yX.A0G(c0x0BH4, 1);
            MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = new MsgrQuicksnapComposerFragment();
            msgrQuicksnapComposerFragment.A03 = null;
            if (c0x0BH4.A0a("MsgrQuicksnapComposerFragment") == null) {
                msgrQuicksnapComposerFragment.A0x(c0x0BH4, "MsgrQuicksnapComposerFragment");
                return;
            }
            return;
        }
        AbstractC272018e.A05(164105);
        C0X0 c0x0BH42 = BH4();
        C24750yX.A0G(c0x0BH42, 1);
        CRS crs = new CRS();
        crs.A00 = c0x0BH42;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MsgrQuicksnapArchiveCardViewerFragment msgrQuicksnapArchiveCardViewerFragment = new MsgrQuicksnapArchiveCardViewerFragment();
        msgrQuicksnapArchiveCardViewerFragment.A02 = str;
        C0X0 c0x0 = crs.A00;
        Fragment fragmentA0a = c0x0.A0a("MsgrQuicksnapArchiveCardViewerFragment");
        if (fragmentA0a == null) {
            msgrQuicksnapArchiveCardViewerFragment.A0x(c0x0, "MsgrQuicksnapArchiveCardViewerFragment");
        } else {
            msgrQuicksnapArchiveCardViewerFragment.A0x(c0x0, "MsgrQuicksnapArchiveCardViewerFragment");
            AbstractC22352AkD.A1Q(fragmentA0a);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
        setIntent(intent);
        A1A(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        BH4().A1I(new C23073Awe(this, 8), true);
        if (bundle == null) {
            Window window = getWindow();
            if (window != null) {
                C0Kh.A00(window, false);
                AbstractC11620Va abstractC11620Va = new C11670Vf(window.getDecorView(), window).A00;
                abstractC11620Va.A01(7);
                abstractC11620Va.A00();
            }
            A1A(getIntent());
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }
}
