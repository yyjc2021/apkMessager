package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.MontageAdsVideo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.orca.R;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Preconditions;

/* renamed from: X.GjH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35024GjH implements HQX {
    public Context A00;
    public ViewGroup A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C35030GjN A06;
    public C34107G5o A07;
    public SingleMontageAd A08;
    public Runnable A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.HQX
    public void BrI() {
        AbstractC93734aB.A0I(this.A03).removeCallbacks(this.A09);
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
        this.A08 = singleMontageAd;
        View viewFindViewById = this.A01.findViewById(R.id._name_removed__res_0x7f0b0fe8);
        Preconditions.checkNotNull(viewFindViewById);
        MontageAdsVideo montageAdsVideo = ((MontageAdsMediaInfo) C18N.A0p(this.A08.A04)).A05;
        Preconditions.checkNotNull(montageAdsVideo);
        int i2 = montageAdsVideo.A00;
        ((TextView) viewFindViewById).setText(this.A00.getString(2132026976, AnonymousClass001.A1a(Integer.valueOf(i2 / 60000), (i2 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) % 60)));
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        Integer num = C1C7.A00;
        ViewOnClickListenerC34508Gag.A00(this.A01, this, new C29931Lm(context, fbUserSession, 101260), 11);
    }

    @Override // p000X.HQX
    public void CG1() {
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
        if (!z || this.A0B) {
            return;
        }
        if (!this.A0A) {
            C1C7.A02(this.A00, this.A02, 163997);
            if (C18N.A1X(C1CO.A08(), 36311831070117927L)) {
                this.A09 = new RunnableC35962H9b(this);
                AbstractC93734aB.A0I(this.A03).postDelayed(this.A09, 2000L);
            } else {
                this.A0A = true;
            }
        }
        this.A0B = true;
    }
}
