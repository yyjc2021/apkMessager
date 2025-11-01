package p000X;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.calllog.database.api.RtcCallLogInfo;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Gdc */
/* loaded from: classes7.dex */
public final class C34684Gdc implements CallerContextable {
    public static final int[] A07 = {1, 2, 3, 4};
    public static final String __redex_internal_original_name = "CallLogsDbHandlerImpl";
    public final Object A05;
    public final C273418w A03 = C273318u.A00(65552);
    public final AtomicBoolean A06 = new AtomicBoolean();
    public final C273418w A01 = AbstractC93734aB.A0W();
    public final C273418w A02 = ECF.A0Z();
    public final C28371Dz A00 = (C28371Dz) C272118f.A01(65728);
    public final C34146G9g A04 = (C34146G9g) C272118f.A01(100256);

    public C34684Gdc() {
        C272118f.A01(131141);
        this.A05 = new Object();
    }

    public static final SQLiteDatabase A00() {
        User userAwz;
        C34091G4j c34091G4j = (C34091G4j) C272118f.A01(100342);
        C1BN.A09();
        C4BJ c4bj = c34091G4j.A01;
        if (!c4bj.BYw() || c4bj.BZ1() || (userAwz = c4bj.Awz()) == null) {
            return null;
        }
        AtomicReference atomicReference = c34091G4j.A05;
        if (atomicReference.get() == null || !C24750yX.areEqual(userAwz.A17, atomicReference.get())) {
            C62982t8 c62982t8 = c34091G4j.A00;
            if (c62982t8 != null) {
                c62982t8.AGI();
            }
            c34091G4j.A00 = null;
            atomicReference.set(userAwz.A17);
        }
        C62982t8 eYd = c34091G4j.A00;
        if (eYd == null) {
            eYd = new EYd((Context) c34091G4j.A03.get(), c34091G4j.A02, ImmutableList.m411of((Object) c34091G4j.A04), AnonymousClass001.A0Z(atomicReference, "call_logs_db_", AnonymousClass001.A0k()));
            c34091G4j.A00 = eYd;
        }
        return eYd.get();
    }

    public static final void A01(FbUserSession fbUserSession, C34684Gdc c34684Gdc, int i) {
        synchronized (c34684Gdc.A05) {
            if (i == -1) {
                return;
            }
            A01(fbUserSession, c34684Gdc, i);
            C34146G9g c34146G9g = c34684Gdc.A04;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction("com.facebook.rtc.fbwebrtc.CALL_LOG_BADGE_UPDATED");
            c34146G9g.A00.Cur(intentA03);
        }
    }

    public static final void A02(C44n c44n, C34684Gdc c34684Gdc) {
        C273418w.A07(c34684Gdc.A01).A09("Call logs DB accessed from UI Thread");
        SQLiteDatabase sQLiteDatabaseA00 = A00();
        if (sQLiteDatabaseA00 == null || !sQLiteDatabaseA00.isOpen() || sQLiteDatabaseA00.delete("user_table", c44n.A01(), c44n.A02()) <= 0) {
            return;
        }
        A03(c34684Gdc);
        c34684Gdc.A04.A00();
    }

    public static final void A03(C34684Gdc c34684Gdc) {
        Object obj = c34684Gdc.A05;
        synchronized (obj) {
        }
        synchronized (obj) {
        }
        FbUserSession fbUserSession = C19p.A07;
        c34684Gdc.A00.execute(new RunnableC36041HCj(C273418w.A04(c34684Gdc.A03), c34684Gdc));
    }

    public void A04(ThreadKey threadKey, Collection collection) {
        C24750yX.A0I(threadKey, collection);
        if (collection.isEmpty()) {
            return;
        }
        C101154nt c101154ntA00 = AbstractC105354x7.A00(new C38171l0("thread_key", threadKey.toString()), new C6GI("message_id", collection));
        C24750yX.A0F(c101154ntA00);
        A02(c101154ntA00, this);
    }

    public void A05(RtcCallLogInfo rtcCallLogInfo) {
        C24750yX.A0G(rtcCallLogInfo, 0);
        C273418w.A0E(this.A02).execute(new HE9(C1BN.A03(), rtcCallLogInfo, this));
    }
}
