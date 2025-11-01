package com.facebook.messaging.nativepagereply.plugins.highmessagespersecond.quickpromotion;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C40191pC;
import p000X.C40431pd;
import p000X.C4LP;
import p000X.C58453TGs;
import p000X.C69523Gd;
import p000X.InterfaceC88964Cw;

/* loaded from: classes2.dex */
public final class HMPSQuickPromotionBanner {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public InterfaceC88964Cw A04;
    public C69523Gd A05;

    public static final void A00(HMPSQuickPromotionBanner hMPSQuickPromotionBanner) {
        if (((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A0M) {
            C58453TGs c58453TGs = (C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02);
            c58453TGs.A0L = false;
            C40431pd c40431pd = c58453TGs.A0G;
            if (c40431pd != null) {
                C24750yX.A0G(c58453TGs.A02, 0);
                C40191pC c40191pC = ((C4LP) c40431pd).A00;
                if (c40191pC != null) {
                    c40191pC.A05(c40431pd);
                }
            }
            hMPSQuickPromotionBanner.A04.CrY("high_messages_per_second_quick_promotion_banner", null, false);
        }
    }
}
