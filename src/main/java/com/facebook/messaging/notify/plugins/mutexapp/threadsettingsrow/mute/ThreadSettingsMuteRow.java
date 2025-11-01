package com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.mute;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC165617oR;
import p000X.C0X0;
import p000X.C18O;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.C35533Gtw;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.G3U;
import p000X.G8F;
import p000X.GL2;
import p000X.GS9;
import p000X.GaD;

/* loaded from: classes7.dex */
public final class ThreadSettingsMuteRow {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public User A08;
    public C33901cz A09;

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C35533Gtw A00() {
        Long lA0j;
        Long lA1A;
        boolean zA00;
        G3U g3u;
        EnumC34131dQ enumC34131dQ;
        Object obj;
        Object obj2;
        ThreadKey threadKey;
        ThreadSummary threadSummary = this.A07;
        Object obj3 = null;
        if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
            lA0j = null;
            if (threadSummary == null) {
                lA1A = null;
            }
            G8F g8f = (G8F) C273418w.A0D(this.A03);
            Context context = this.A00;
            zA00 = g8f.A00(context, this.A02, this.A06, threadSummary, this.A09);
            GS9 gs9A00 = GS9.A00();
            if (zA00) {
                User user = this.A08;
                if (user != null && (obj = user.A0a) != null) {
                    obj3 = obj;
                } else if (threadSummary != null) {
                    obj3 = threadSummary.A1s;
                }
                gs9A00.A05(C18O.A0f(context, obj3, 2132034431));
                gs9A00.A02 = FND.A1k;
                GS9.A03(gs9A00, FND.A1j);
                gs9A00.A01 = new GaD(16, lA0j, lA1A, this);
                g3u = new G3U();
                enumC34131dQ = EnumC34131dQ.A14;
            } else {
                User user2 = this.A08;
                if (user2 != null && (obj2 = user2.A0a) != null) {
                    obj3 = obj2;
                } else if (threadSummary != null) {
                    obj3 = threadSummary.A1s;
                }
                gs9A00.A05(C18O.A0f(context, obj3, 2132034489));
                gs9A00.A02 = FND.A1n;
                GS9.A03(gs9A00, FND.A1j);
                gs9A00.A01 = new GaD(15, lA0j, lA1A, this);
                g3u = new G3U();
                enumC34131dQ = EnumC34131dQ.A15;
            }
            g3u.A02 = enumC34131dQ;
            gs9A00.A05 = new GL2(g3u);
            return new C35533Gtw(gs9A00);
        }
        lA0j = AbstractC165617oR.A0j(threadKey);
        lA1A = ECF.A1A(threadSummary);
        G8F g8f2 = (G8F) C273418w.A0D(this.A03);
        Context context2 = this.A00;
        zA00 = g8f2.A00(context2, this.A02, this.A06, threadSummary, this.A09);
        GS9 gs9A002 = GS9.A00();
        if (zA00) {
        }
        g3u.A02 = enumC34131dQ;
        gs9A002.A05 = new GL2(g3u);
        return new C35533Gtw(gs9A002);
    }
}
