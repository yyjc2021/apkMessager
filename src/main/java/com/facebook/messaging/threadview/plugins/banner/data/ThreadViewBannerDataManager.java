package com.facebook.messaging.threadview.plugins.banner.data;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableSortedMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC22363AkO;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93734aB;
import p000X.C137796cr;
import p000X.C17700kr;
import p000X.C180548eO;
import p000X.C18170lm;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C30301Nb;
import p000X.C44910LBq;
import p000X.C82683sW;
import p000X.InterfaceC165037nE;
import p000X.LAc;
import p000X.LBl;

/* loaded from: classes9.dex */
public final class ThreadViewBannerDataManager {
    public ThreadKey A00;
    public C44910LBq A01;
    public List A02;
    public Set A03;
    public final Context A04;
    public final FbUserSession A05;
    public final AbstractC90674Kz A06;
    public final C273418w A07;
    public final ThreadKey A08;
    public final LBl A09;
    public final InterfaceC165037nE A0A;
    public final Map A0B;
    public final C30301Nb A0C;
    public final C180548eO A0D;

    public ThreadViewBannerDataManager(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C180548eO c180548eO, InterfaceC165037nE interfaceC165037nE) {
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A1V(fbUserSession, c180548eO, threadKey, interfaceC165037nE, abstractC90674Kz);
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A0D = c180548eO;
        this.A08 = threadKey;
        this.A0A = interfaceC165037nE;
        this.A06 = abstractC90674Kz;
        this.A02 = C17700kr.A00;
        this.A01 = C44910LBq.A02;
        this.A0B = new ConcurrentHashMap();
        this.A03 = C18170lm.A00;
        this.A0C = (C30301Nb) C272118f.A01(67424);
        this.A09 = (LBl) C28231Dh.A01(context, 131556);
        this.A07 = AbstractC93734aB.A0W();
    }

    public static final void A00(ThreadViewBannerDataManager threadViewBannerDataManager) {
        if (threadViewBannerDataManager.A00 != null) {
            C180548eO c180548eO = threadViewBannerDataManager.A0D;
            C44910LBq c44910LBq = threadViewBannerDataManager.A01;
            SortedMap sortedMap = c44910LBq.A01;
            LAc lAc = new LAc(c44910LBq.A00, 3);
            C24750yX.A0G(sortedMap, 0);
            ImmutableSortedMap immutableSortedMap = ImmutableSortedMap.A03;
            C82683sW c82683sW = new C82683sW(lAc);
            c82683sW.A01(sortedMap);
            ImmutableSortedMap immutableSortedMapA00 = C82683sW.A00(c82683sW);
            C24750yX.A0C(immutableSortedMapA00);
            c180548eO.A02(new C137796cr(immutableSortedMapA00));
        }
    }
}
