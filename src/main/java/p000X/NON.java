package p000X;

import android.hardware.Camera;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NON {
    public C1CI A00;
    public C48J A01;
    public C48672NGb A02;
    public C48204Mvt A03;
    public InterfaceC76673fl A04;
    public C47773Mnx A05;
    public Object A06;
    public Queue A07;
    public volatile float A08;
    public volatile EnumC46550MFa A09;
    public volatile C48017MsA A0A;
    public volatile Integer A0B;
    public volatile boolean A0C;
    public volatile boolean A0D;
    public volatile boolean A0E;

    private void A00(FbUserSession fbUserSession, MQI mqi) {
        synchronized (this.A06) {
            this.A07.add(mqi);
            this.A01.execute(new RunnableC50061OAz(fbUserSession, this));
        }
    }

    public static void A01(FbUserSession fbUserSession, NON non, Integer num) {
        MQI mqi = new MQI();
        mqi.A00 = num;
        mqi.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        non.A00(fbUserSession, mqi);
    }

    public static void A02(NON non) {
        if (non.A0B == C0RG.A0C) {
            A04(non, C0RG.A0j, null);
            C48204Mvt c48204Mvt = non.A03;
            C48204Mvt.A00(c48204Mvt, c48204Mvt.A0C ? C0RG.A0N : C0RG.A00);
            Camera camera = non.A02.A04;
            if (camera != null) {
                C0R8.A01(camera);
            }
            non.A0B = C0RG.A01;
            A04(non, C0RG.A0u, new C47910MqL());
        }
    }

    public static void A03(NON non, Integer num) {
        synchronized (non.A06) {
            Iterator it = non.A07.iterator();
            while (it.hasNext()) {
                if (((MQI) it.next()).A00 == num) {
                    it.remove();
                }
            }
        }
    }

    public static void A04(NON non, Integer num, Object obj) {
        non.A00.A04(new ODH(non, num, obj));
    }

    public void A05() {
        Preconditions.checkState(this.A0D);
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A04);
        A03(this, C0RG.A00);
        A03(this, C0RG.A0C);
        A03(this, C0RG.A0j);
        A03(this, C0RG.A0Y);
        A03(this, C0RG.A0N);
        A03(this, C0RG.A0u);
        A03(this, C0RG.A15);
        A03(this, C0RG.A1G);
        A03(this, C0RG.A1O);
        A03(this, C0RG.A05);
        A03(this, C0RG.A06);
        A03(this, C0RG.A07);
        A03(this, C0RG.A02);
        A03(this, C0RG.A03);
        A03(this, C0RG.A04);
        A01(fbUserSessionA0F, this, C0RG.A01);
    }

    public void A06() {
        Preconditions.checkState(this.A0D);
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A04);
        A03(this, C0RG.A05);
        A01(fbUserSessionA0F, this, C0RG.A06);
    }

    public void A07(C48017MsA c48017MsA) {
        Preconditions.checkState(this.A0D);
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A04);
        A03(this, C0RG.A01);
        Integer num = C0RG.A00;
        MQI mqi = new MQI();
        mqi.A00 = num;
        mqi.A01 = c48017MsA;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(fbUserSessionA0F, mqi);
    }
}
