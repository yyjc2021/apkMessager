package p000X;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.TMj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58538TMj {
    public Context A00;
    public Handler A01;
    public C0NH A02;
    public C1Ae A03;
    public C273418w A04;
    public SAB A05;
    public SAB A06;
    public FbSharedPreferences A07;
    public InterfaceC12750aj A08;
    public boolean A09;
    public boolean A0A;

    public static final void A00(Point point, FbUserSession fbUserSession, C58538TMj c58538TMj, Integer num) {
        View.OnClickListener tXt;
        if (c58538TMj.A03(fbUserSession)) {
            boolean z = !c58538TMj.A07.Ac7(C1DM.A0X, false);
            boolean z2 = !z;
            try {
                if (c58538TMj.A06 == null) {
                    int i = z2 ? 2132019997 : 2132019981;
                    SAB sab = (SAB) c58538TMj.A08.get();
                    c58538TMj.A06 = sab;
                    if (sab != null) {
                        sab.A05(i);
                        sab.A01();
                    }
                }
                SAB sab2 = c58538TMj.A06;
                if (z2) {
                    if (sab2 != null) {
                        tXt = new TXt(c58538TMj, 2);
                        View.OnClickListener onClickListener = tXt;
                        C24750yX.A0G(onClickListener, 0);
                        ((AbstractC57339Sle) sab2).A01.setOnClickListener(onClickListener);
                    }
                } else if (sab2 != null) {
                    tXt = TXs.A00;
                    View.OnClickListener onClickListener2 = tXt;
                    C24750yX.A0G(onClickListener2, 0);
                    ((AbstractC57339Sle) sab2).A01.setOnClickListener(onClickListener2);
                }
                SAB sab3 = c58538TMj.A06;
                if (sab3 != null) {
                    sab3.A06(num);
                    sab3.A00 = point.x;
                    SAB.A00(sab3);
                    sab3.A01 = point.y;
                    SAB.A00(sab3);
                    c58538TMj.A0A = true;
                    sab3.A04();
                }
                if (z) {
                    return;
                }
                c58538TMj.A01.postDelayed(new RunnableC59654Tuk(fbUserSession, c58538TMj), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            } catch (RemoteException | WindowManager.BadTokenException e) {
                A01(c58538TMj, e, "T2190668:wm_ex_add_first_chat_head_nux", "Failed to add first chat head nux window");
            }
        }
    }

    public static final void A01(C58538TMj c58538TMj, Exception exc, String str, String str2) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str2);
        sbA0n.append(": ");
        sbA0n.append(exc);
        sbA0n.append(":\n\n");
        C09U c09uA00 = C09T.A00(Thread.currentThread().getStackTrace());
        while (c09uA00.hasNext()) {
            AnonymousClass001.A1H(sbA0n, c09uA00.next());
            sbA0n.append("\n");
        }
        String strA03 = C24750yX.A03(sbA0n);
        C18960nH.A0E("ChatHeadNuxController", strA03);
        c58538TMj.A02.DBI(str, strA03);
    }

    public final void A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A01.removeCallbacksAndMessages(null);
        SAB sab = this.A06;
        if (sab != null) {
            sab.A03();
            this.A06 = null;
        }
    }

    public final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        FbSharedPreferences fbSharedPreferences = this.A07;
        C28051Cd c28051Cd = C1DM.A0X;
        if (!(!fbSharedPreferences.Ac7(c28051Cd, false))) {
            C273418w c273418wA01 = C273318u.A01(this.A00, 98777);
            if ((!this.A07.Ac7(c28051Cd, false)) || !(!this.A07.Ac7(C1DM.A0Y, false))) {
                return false;
            }
            C273418w.A0G(c273418wA01);
            if (!C18N.A1X(C1CO.A03(), 72343677514950791L)) {
                return false;
            }
        }
        return true;
    }
}
