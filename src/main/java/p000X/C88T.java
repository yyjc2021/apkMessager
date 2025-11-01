package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;

/* renamed from: X.88T */
/* loaded from: classes5.dex */
public final class C88T implements InterfaceC30531Og {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final InterfaceC89624Gb A07;

    public C88T(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC89624Gb interfaceC89624Gb) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A03 = context;
        this.A06 = threadKey;
        this.A04 = fbUserSession;
        this.A07 = interfaceC89624Gb;
        this.A05 = C273318u.A01(context, 99300);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1991585123:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                    if (this.A02) {
                        FbUserSession fbUserSession = this.A04;
                        C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(this.A05)).A02(this.A06);
                        c113085RyA02.A02 = true;
                        c113085RyA02.A03(new C21184ABo(fbUserSession, this, 2));
                        return;
                    }
                    return;
                }
                break;
            case -812952152:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                    this.A01 = false;
                    return;
                }
                break;
            case -798010397:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart")) {
                    OnDataFetchRenderStart onDataFetchRenderStart = (OnDataFetchRenderStart) interfaceC872644c;
                    C24750yX.A0G(onDataFetchRenderStart, 0);
                    InterfaceC22249AiT interfaceC22249AiT = onDataFetchRenderStart.A00;
                    if (interfaceC22249AiT.Awf() == 2) {
                        if (interfaceC22249AiT.B06().A00(AnonymousClass830.A01) == null) {
                            this.A02 = false;
                        } else if (!this.A01 || this.A00) {
                            this.A02 = true;
                        } else {
                            FbUserSession fbUserSession2 = this.A04;
                            C113085Ry c113085RyA022 = ((C5Rw) C273418w.A0D(this.A05)).A02(this.A06);
                            c113085RyA022.A02 = true;
                            c113085RyA022.A03(new C21184ABo(fbUserSession2, this, 2));
                        }
                        this.A00 = true;
                        return;
                    }
                    return;
                }
                break;
            case 1942735149:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    this.A01 = true;
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
