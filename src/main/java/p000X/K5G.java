package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K5G implements InterfaceC76533fV {
    public C40219J5i A00;
    public final Context A01;
    public final C273418w A02;
    public final Handler A03;
    public volatile C41656JlF A04;
    public volatile Integer A05;
    public volatile Pattern A06;
    public volatile boolean A07;
    public volatile int A08;

    public K5G() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A02 = AbstractC36436HSr.A0f(contextA0D);
        this.A03 = AnonymousClass001.A09();
        this.A05 = C0RG.A00;
        this.A08 = -1;
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 1);
        C41656JlF c41656JlF = new C41656JlF();
        c41656JlF.A00 = c08540FuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c41656JlF;
    }

    public static final void A00(C41656JlF c41656JlF, K5G k5g) {
        k5g.A04 = c41656JlF;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(k5g.A02);
        C40219J5i c40219J5i = k5g.A00;
        if (c40219J5i != null) {
            C24750yX.A0G(fbUserSessionA04, 0);
            LithoView lithoView = c40219J5i.A05;
            if (lithoView.A00 != null) {
                JKY jky = c40219J5i.A00;
                C24750yX.A0G(jky, 3);
                ILS ils = new ILS();
                ils.A00 = fbUserSessionA04;
                ils.A01 = c41656JlF;
                ils.A02 = jky;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(ils);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A07 && AbstractC40380JBx.A00(this.A06, interfaceC09780Mr.getMarkerId())) {
            int iIntValue = this.A05.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                int markerId = interfaceC09780Mr.getMarkerId();
                if (Integer.valueOf(markerId) != null) {
                    int i = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
                    if (markerId != 10236297) {
                        i = 2000;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    short sAXC = interfaceC09780Mr.AXC();
                    if (sAXC != 4 && sAXC != 3 && interfaceC09780Mr.Akm() < i) {
                        return;
                    }
                }
            }
            if (!this.A04.A00.containsKey(Integer.valueOf(interfaceC09780Mr.BLs())) && this.A08 > 0) {
                this.A03.postDelayed(new KUC(this, interfaceC09780Mr), AbstractC22355AkG.A04(this.A08));
            }
            A00(this.A04.A02(interfaceC09780Mr, false), this);
        }
    }

    @Override // p000X.InterfaceC76533fV
    public void CDk(InterfaceC09780Mr interfaceC09780Mr) {
        A01(interfaceC09780Mr);
    }

    @Override // p000X.InterfaceC76533fV
    public void CDm(C06S c06s, InterfaceC09780Mr interfaceC09780Mr, String str, long j) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        A01(interfaceC09780Mr);
    }

    @Override // p000X.InterfaceC76533fV
    public void D0b(Integer num) {
        C24750yX.A0G(num, 0);
        this.A05 = num;
    }

    @Override // p000X.InterfaceC76533fV
    public void D2c(Pattern pattern) {
        this.A06 = pattern;
    }

    @Override // p000X.InterfaceC76533fV
    public void DHd(int i) {
        this.A08 = i;
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        if (this.A07 && AbstractC40380JBx.A00(this.A06, interfaceC09780Mr.getMarkerId())) {
            A00(this.A04.A02(interfaceC09780Mr, true), this);
        }
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        A01(interfaceC09780Mr);
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        A01(interfaceC09780Mr);
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        A01(interfaceC09780Mr);
    }

    @Override // p000X.InterfaceC76533fV
    public void setEnabled(boolean z) {
        this.A07 = z;
        if (!z) {
            C40219J5i c40219J5i = this.A00;
            if (c40219J5i != null) {
                AbstractC93754aD.A0I(c40219J5i.A01).post(new RunnableC42912KQq(c40219J5i));
                return;
            }
            return;
        }
        Context context = this.A01;
        JKY jky = new JKY(this);
        C40219J5i c40219J5i2 = new C40219J5i();
        c40219J5i2.A00 = jky;
        c40219J5i2.A02 = AbstractC36436HSr.A0f(context);
        c40219J5i2.A03 = C27791Ba.A00(context, 131208);
        c40219J5i2.A01 = C273318u.A00(16396);
        c40219J5i2.A04 = AbstractC22352AkD.A0P();
        c40219J5i2.A05 = new LithoView(context);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41656JlF c41656JlF = this.A04;
        C24750yX.A0G(c41656JlF, 0);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A0I(c40219J5i2.A01).post(new RunnableC43048KVw(C273418w.A04(c40219J5i2.A02), c41656JlF, c40219J5i2));
        this.A00 = c40219J5i2;
    }
}
