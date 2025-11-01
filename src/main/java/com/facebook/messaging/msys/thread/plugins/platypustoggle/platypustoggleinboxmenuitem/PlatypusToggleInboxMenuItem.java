package com.facebook.messaging.msys.thread.plugins.platypustoggle.platypustoggleinboxmenuitem;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93744aC;
import p000X.C273418w;
import p000X.C34420GQm;
import p000X.C41201r9;
import p000X.EnumC34131dQ;
import p000X.GCC;
import p000X.GSZ;

/* loaded from: classes7.dex */
public final class PlatypusToggleInboxMenuItem {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadSummary A03;

    public final C34420GQm A00() throws Resources.NotFoundException {
        GCC gcc = (GCC) C273418w.A0D(this.A02);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(this.A03);
        String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(gcc.A01), ((C41201r9) C273418w.A0D(gcc.A00)).A07(threadKeyA0b) ? 2132030585 : 2132030587);
        GSZ gsz = new GSZ();
        gsz.A00 = 47;
        gsz.A06(strA0k);
        gsz.A07(strA0k);
        gsz.A05(((C41201r9) C273418w.A0D(((GCC) C273418w.A0D(this.A02)).A00)).A07(threadKeyA0b) ? EnumC34131dQ.A2K : EnumC34131dQ.A1p);
        return C34420GQm.A00(gsz, "platypus toggle");
    }
}
