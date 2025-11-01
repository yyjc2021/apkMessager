package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.SetSettingsParams;

/* renamed from: X.NKv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48693NKv {
    public int A00;
    public long A01;
    public C47g A02;
    public SetSettingsParams A03;
    public C47935Mqm A04;
    public final C4BJ A05 = (C4BJ) C272118f.A01(66262);
    public final C273418w A06 = C273318u.A00(65947);
    public final C273418w A07 = C18N.A0L();
    public final C273418w A08 = C273318u.A00(101368);
    public final C100874nQ A0B = (C100874nQ) C272118f.A01(131244);
    public final C273418w A0A = C273518x.A00(65723);
    public final C273418w A09 = C273518x.A00(16429);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.NKv) */
    public static final synchronized void A00(FbUserSession fbUserSession, C48693NKv c48693NKv) {
        synchronized (c48693NKv) {
            if (c48693NKv.A04 != null && c48693NKv.A05.BYw() && c48693NKv.A02 == null) {
                C47935Mqm c47935Mqm = c48693NKv.A04;
                C24750yX.A0F(c47935Mqm);
                SetSettingsParams setSettingsParams = new SetSettingsParams();
                setSettingsParams.A01 = c47935Mqm.A01;
                setSettingsParams.A00 = c47935Mqm.A00;
                c48693NKv.A03 = setSettingsParams;
                c48693NKv.A04 = null;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable(C18M.A00(2113), c48693NKv.A03);
                C1EZ c1ezA0E = AbstractC44810L6p.A0E(ECH.A0A(c48693NKv.A06).newInstance(AbstractC76793hO.A00(46), bundleA0G, fbUserSession));
                c48693NKv.A02 = c1ezA0E;
                C1E6.A0D(L9u.A00(c48693NKv, fbUserSession, 24), c1ezA0E);
            }
        }
    }

    public static final void A01(C48693NKv c48693NKv, Integer num, Throwable th) {
        String str;
        C2R7 c2r7A0H = ECF.A0H("android_messenger_notif_pref");
        SetSettingsParams setSettingsParams = c48693NKv.A03;
        c2r7A0H.A0E("pref", setSettingsParams == null ? "" : setSettingsParams.A00.toString());
        switch (num.intValue()) {
            case 0:
                str = "SUCCESS";
                break;
            case 1:
                str = "RETRY";
                break;
            default:
                str = "FINAL_ERROR";
                break;
        }
        c2r7A0H.A0E("status", str);
        c2r7A0H.A0C("retry", c48693NKv.A00);
        c2r7A0H.A0A(th, "error");
        C35291fi c35291fiA08 = ECH.A08(c48693NKv.A0A);
        if (LNP.A00 == null) {
            synchronized (LNP.class) {
                if (LNP.A00 == null) {
                    LNP.A00 = new LNP(c35291fiA08);
                }
            }
        }
        LNP.A00.A03(c2r7A0H);
    }
}
