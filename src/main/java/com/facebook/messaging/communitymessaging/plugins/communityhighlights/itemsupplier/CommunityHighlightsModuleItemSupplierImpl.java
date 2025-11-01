package com.facebook.messaging.communitymessaging.plugins.communityhighlights.itemsupplier;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Future;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.C273418w;
import p000X.C27756D2r;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C56255Rz7;
import p000X.C57186SiH;
import p000X.C57197SiU;

/* loaded from: classes11.dex */
public final class CommunityHighlightsModuleItemSupplierImpl {
    public LiveData A00;
    public C57186SiH A01;
    public final Context A02;
    public final Observer A03;
    public final Observer A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C35611gH A07;
    public final C35641gK A08;
    public final FbUserSession A09;

    public CommunityHighlightsModuleItemSupplierImpl(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        C18P.A1J(context, c35611gH);
        this.A02 = context;
        this.A08 = c35641gK;
        this.A07 = c35611gH;
        this.A09 = fbUserSession;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 100309);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 82566);
        this.A04 = new C56255Rz7(this, 14);
        this.A03 = new C56255Rz7(this, 13);
    }

    public static final void A00(CommunityHighlightsModuleItemSupplierImpl communityHighlightsModuleItemSupplierImpl, boolean z) {
        C57186SiH c57186SiH = communityHighlightsModuleItemSupplierImpl.A01;
        if (c57186SiH != null) {
            C57197SiU c57197SiU = c57186SiH.A02;
            c57197SiU.A02.removeObserver(c57186SiH.A01);
            synchronized (c57197SiU) {
                C27756D2r c27756D2r = (C27756D2r) C273418w.A0D(c57197SiU.A04);
                long j = c57197SiU.A00;
                synchronized (c27756D2r) {
                    C27756D2r.A00(c27756D2r, j, (short) 4);
                }
                Future future = c57197SiU.A06;
                if (future != null) {
                    future.cancel(true);
                }
                c57197SiU.A06 = null;
            }
            c57186SiH.A06 = false;
        }
        if (z) {
            return;
        }
        communityHighlightsModuleItemSupplierImpl.A01 = null;
    }
}
