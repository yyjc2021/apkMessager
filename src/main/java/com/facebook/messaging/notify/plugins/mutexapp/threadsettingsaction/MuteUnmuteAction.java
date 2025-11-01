package com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165617oR;
import p000X.C0X0;
import p000X.C1CO;
import p000X.C209469xc;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC34141dR;
import p000X.G8F;
import p000X.GaD;
import p000X.HRZ;

/* loaded from: classes7.dex */
public final class MuteUnmuteAction {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public ThreadSummary A08;
    public HRZ A09;
    public C33901cz A0A;

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C209469xc A00() {
        Long lA0j;
        GaD gaD;
        EnumC34141dR enumC34141dR;
        int i;
        ThreadKey threadKey;
        ThreadSummary threadSummary = this.A08;
        Long lA1A = null;
        if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
            lA0j = null;
            if (threadSummary != null) {
            }
            boolean zA1a = false;
            if (((G8F) C273418w.A0D(this.A04)).A00(this.A00, this.A02, this.A07, this.A08, this.A0A)) {
                gaD = new GaD(14, lA0j, lA1A, this);
                enumC34141dR = EnumC34141dR.A0U;
                i = 2132034385;
            } else {
                gaD = new GaD(13, lA0j, lA1A, this);
                enumC34141dR = EnumC34141dR.A0V;
                i = 2132034389;
                C273418w.A0G(this.A03);
                zA1a = ECG.A1a(C1CO.A0B(this.A02, 0), 36315559100426089L);
            }
            return new C209469xc(null, gaD, enumC34141dR, i, i, true, zA1a, false);
        }
        lA0j = AbstractC165617oR.A0j(threadKey);
        lA1A = ECF.A1A(threadSummary);
        boolean zA1a2 = false;
        if (((G8F) C273418w.A0D(this.A04)).A00(this.A00, this.A02, this.A07, this.A08, this.A0A)) {
        }
        return new C209469xc(null, gaD, enumC34141dR, i, i, true, zA1a2, false);
    }
}
