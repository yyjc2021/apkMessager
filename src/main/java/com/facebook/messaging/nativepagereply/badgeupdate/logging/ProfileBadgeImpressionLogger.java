package com.facebook.messaging.nativepagereply.badgeupdate.logging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165597oP;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C1080755n;
import p000X.C114155Xi;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C271818c;
import p000X.C28231Dh;
import p000X.C62112rg;

/* loaded from: classes4.dex */
public final class ProfileBadgeImpressionLogger {
    public final C0M4 A00 = new C271818c(66068);
    public final C0M4 A01 = new C271818c(49616);

    @NeverInline
    public ProfileBadgeImpressionLogger() {
    }

    public void A00(FbUserSession fbUserSession, int i) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1966));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("overall_badge_count", C18N.A0l(((C114155Xi) C28231Dh.A01(FbInjector.A00(), 131383)).A00(fbUserSession)));
            c62112rgA0A.A6X("page_badge_count", C18N.A0l(((C1080755n) this.A01.get()).A02(fbUserSession)));
            C62112rg.A07(c62112rgA0A, AbstractC165597oP.A00(525), i);
            c62112rgA0A.Beo();
        }
    }
}
