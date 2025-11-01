package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes8.dex */
public final class HYX implements C4H3 {
    public C36738HcQ A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;

    public HYX(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A03 = C273518x.A00(65574);
        this.A02 = C273318u.A00(147605);
    }

    @Override // p000X.C4H3
    public synchronized void AG0() {
        List listA0m;
        C36738HcQ c36738HcQ = this.A00;
        if (c36738HcQ != null) {
            ComponentCallbacks2C36728HcG componentCallbacks2C36728HcG = c36738HcQ.A03;
            C36736HcO c36736HcO = c36738HcQ.A04;
            C24750yX.A0G(c36736HcO, 0);
            componentCallbacks2C36728HcG.A00.remove(c36736HcO);
            c36738HcQ.A06.A02.A04(C0RG.A00);
            synchronized (c36738HcQ.A0A) {
                C36606HaH c36606HaH = c36738HcQ.A07;
                synchronized (c36606HaH.A00) {
                    listA0m = AbstractC12100Xa.A0m(c36606HaH.A01);
                }
                for (C36608HaJ c36608HaJ : AbstractC12100Xa.A0m(listA0m)) {
                    c36608HaJ.A00.invoke(c36608HaJ);
                    c36608HaJ.A01 = null;
                }
                c36738HcQ.A0B.run();
            }
            synchronized (c36738HcQ.A09) {
                c36738HcQ.A0C.clear();
            }
        }
        this.A00 = null;
    }
}
