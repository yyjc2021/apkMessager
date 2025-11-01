package com.facebook.messaging.montage.viewer;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import p000X.AbstractC12100Xa;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass443;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C55052cz;
import p000X.C5QF;
import p000X.EnumC143056mU;

/* loaded from: classes5.dex */
public final class MontageViewerIntenHandler {
    public final C273418w A02 = C273518x.A00(32914);
    public final C273418w A03 = C273318u.A00(100264);
    public final C273418w A00 = C273518x.A00(66287);
    public final C273418w A01 = C273318u.A00(16428);

    public static final Intent A00(Context context, MontageBucketPreview montageBucketPreview, MontageCard montageCard) {
        EnumC143056mU enumC143056mU = EnumC143056mU.A0L;
        C5QF c5qf = new C5QF();
        c5qf.A0D(montageCard.A0G);
        c5qf.A1q = montageCard.A0K;
        Intent intentA1A = MontageViewerActivity.A1A(context, AbstractC93734aB.A0g(c5qf), montageBucketPreview, enumC143056mU, "");
        C24750yX.A0C(intentA1A);
        return intentA1A;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MontageBucketPreview A01(MontageCard montageCard) {
        boolean z;
        C55052cz c55052cz = MontageBucketPreview.A0H;
        MontageUser montageUser = montageCard.A08;
        String str = montageUser != null ? montageUser.A02 : null;
        boolean z2 = montageCard.A0Q;
        if (!z2) {
            z = montageCard.A0R;
        }
        return c55052cz.A01(montageCard, str, 1, z, z2);
    }

    public final Intent A02(Context context, FbUserSession fbUserSession, String str) {
        AbstractC93764aE.A0j(0, context, str, fbUserSession);
        MontageCard montageCard = (MontageCard) AbstractC12100Xa.A0a(((AnonymousClass443) C1C7.A05(fbUserSession, 65743)).BeE(Long.parseLong(str)), 0);
        if (montageCard == null) {
            return null;
        }
        return A00(context, A01(montageCard), montageCard);
    }
}
