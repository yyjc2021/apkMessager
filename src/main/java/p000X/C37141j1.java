package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Set;

/* renamed from: X.1j1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37141j1 {
    public static final Set A07 = AbstractC061004r.A0G(new EnumC28011By[]{EnumC28011By.A0Q, EnumC28011By.A0V});
    public Set A00 = C18170lm.A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C4LY A04;
    public final Context A05;
    public final FbUserSession A06;

    public C37141j1(Context context, FbUserSession fbUserSession, C4LY c4ly) {
        this.A05 = context;
        this.A04 = c4ly;
        this.A06 = fbUserSession;
        this.A02 = C273318u.A01(context, 67065);
        this.A01 = C273318u.A01(context, 16678);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67066);
        ((C37151j2) this.A02.A00.get()).A01 = new C37161j3(this);
        ((C37171j4) this.A01.A00.get()).A02 = new C37181j5(this);
    }

    public final void A00() {
        C37151j2 c37151j2 = (C37151j2) this.A02.A00.get();
        FbUserSession fbUserSession = this.A06;
        if (c37151j2.A01 == null) {
            throw AnonymousClass001.A0P("setListener() was not called");
        }
        C4EB c4ebA02 = c37151j2.A00;
        if (c4ebA02 == null) {
            C62222rs c62222rs = new C62222rs(c37151j2, 9);
            C2vI c2vI = new C2vI(c37151j2, fbUserSession, 5);
            C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c37151j2.A03.A00.get()));
            c1Dq.A05(c62222rs, "com.facebook.orca.ACTION_THREAD_LIST_UPDATED_FOR_UI");
            c1Dq.A05(c62222rs, "com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI");
            c1Dq.A05(c62222rs, "MONTAGE_MESSAGE_UPDATED_FOR_UI");
            c1Dq.A05(c62222rs, "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI");
            c1Dq.A05(c62222rs, "com.facebook.orca.ACTION_MULTIPLE_THREADS_REMOVED_FOR_UI");
            c1Dq.A05(c2vI, "com.facebook.orca.ACTION_MULTIPLE_THREADS_READ_FOR_UI");
            c1Dq.A05(c62222rs, "com.facebook.orca.ACTION_SERVER_KEY_CREATED_FOR_PENDING_THREAD");
            c4ebA02 = c1Dq.A02();
            c37151j2.A00 = c4ebA02;
        }
        if (c4ebA02 == null) {
            throw AnonymousClass001.A0O();
        }
        c4ebA02.Cm1();
        ((FbSharedPreferences) c37151j2.A05.A00.get()).CmZ(c37151j2.A06, C1DM.A3S);
        C37171j4 c37171j4 = (C37171j4) this.A01.A00.get();
        if (c37171j4.A02 == null) {
            throw AnonymousClass001.A0R("setListener() was not called");
        }
        C4EB c4ebA022 = c37171j4.A01;
        if (c4ebA022 == null) {
            C62222rs c62222rs2 = new C62222rs(c37171j4, 23);
            C1Dq c1Dq2 = new C1Dq((C4DX) ((C49Y) c37171j4.A04.get()));
            c1Dq2.A05(c62222rs2, "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
            c4ebA022 = c1Dq2.A02();
            c37171j4.A01 = c4ebA022;
        }
        AnonymousClass066.A00(c4ebA022);
        c37171j4.A01.Cm1();
    }

    public final void A01() {
        C37151j2 c37151j2 = (C37151j2) this.A02.A00.get();
        C4EB c4eb = c37151j2.A00;
        if (c4eb != null) {
            c4eb.DGl();
        }
        ((FbSharedPreferences) c37151j2.A05.A00.get()).DH3(c37151j2.A06, C1DM.A3S);
        C4EB c4eb2 = ((C37171j4) this.A01.A00.get()).A01;
        if (c4eb2 != null) {
            c4eb2.DGl();
        }
    }
}
