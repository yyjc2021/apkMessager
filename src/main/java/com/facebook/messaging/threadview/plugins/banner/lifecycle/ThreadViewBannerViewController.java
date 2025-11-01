package com.facebook.messaging.threadview.plugins.banner.lifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC90674Kz;
import p000X.C135736Xz;
import p000X.C137796cr;
import p000X.C24750yX;
import p000X.C6Y2;
import p000X.EAJ;
import p000X.InterfaceC163717ku;
import p000X.InterfaceC165037nE;

/* loaded from: classes4.dex */
public final class ThreadViewBannerViewController {
    public ThreadKey A00;
    public C137796cr A01;
    public C6Y2 A02;
    public final FbUserSession A03;
    public final AbstractC90674Kz A04;
    public final InterfaceC165037nE A05;
    public final EAJ A06;
    public final InterfaceC163717ku A07;
    public final C135736Xz A08;
    public final Context A09;

    public ThreadViewBannerViewController(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC165037nE interfaceC165037nE, EAJ eaj, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC163717ku, 2);
        C24750yX.A0G(eaj, 3);
        C24750yX.A0G(interfaceC165037nE, 4);
        C24750yX.A0G(abstractC90674Kz, 5);
        C24750yX.A0G(context, 6);
        this.A03 = fbUserSession;
        this.A07 = interfaceC163717ku;
        this.A06 = eaj;
        this.A05 = interfaceC165037nE;
        this.A04 = abstractC90674Kz;
        this.A09 = context;
        this.A08 = new C135736Xz(this);
    }
}
