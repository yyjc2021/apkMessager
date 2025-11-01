package com.facebook.messaging.neo.threadviewbannerentrypoint;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C19p;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C201569hP;
import p000X.C201699he;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.RunnableC21572ARw;

/* loaded from: classes4.dex */
public final class KidThreadBannerNotificationsManager {
    public static final ImmutableList A0C = ImmutableList.m410of();
    public C201699he A00;
    public C201569hP A01;
    public User A02;
    public WeakReference A03;
    public final Context A04;
    public final Context A05;
    public final Uri A06;
    public final FbUserSession A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final Object A0B;

    public KidThreadBannerNotificationsManager(Context context) {
        this.A0B = new Object();
        this.A08 = new C271818c(131160);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A04 = contextA00;
        this.A0A = new C271818c(16421);
        this.A07 = ((C19p) C272118f.A01(66011)).A02();
        this.A05 = context;
        this.A09 = new C271918d(82249);
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("android.resource").authority(contextA00.getResources().getResourcePackageName(C01892.mk_logo_circle)).appendPath(contextA00.getResources().getResourceTypeName(C01892.mk_logo_circle));
        contextA00.getResources();
        this.A06 = builderAppendPath.appendPath("mk_logo_circle").build();
    }

    public static void A00(FbUserSession fbUserSession, KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager) {
        if (kidThreadBannerNotificationsManager.A02 != null) {
            C1IT c1it = (C1IT) C272118f.A01(67028);
            C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
            c1i7.A01 = new RunnableC21572ARw(fbUserSession, kidThreadBannerNotificationsManager);
            c1i7.A03("ManagingKidBannerDataFetch");
            c1i7.A02("ForUiThread");
            c1it.A03(c1i7.A01(), "KeepExisting");
        }
    }

    public KidThreadBannerNotificationsManager() {
    }
}
