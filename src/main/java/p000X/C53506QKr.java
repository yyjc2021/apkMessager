package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.QKr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53506QKr {
    public final int A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Map A07;
    public final AtomicInteger A08;
    public final C110495Fz A09;
    public final InterfaceC55709RnA mqttListener;

    public C53506QKr(FbUserSession fbUserSession) {
        C24750yX.A0M(fbUserSession, "fbUserSession");
        this.A01 = fbUserSession;
        C273518x c273518x = C273518x.A00;
        C110495Fz c110495Fz = (C110495Fz) C273518x.A01(147556);
        this.A09 = c110495Fz;
        C273518x c273518x2 = C273518x.A00;
        this.A06 = C273518x.A00(98421);
        this.A07 = new HashMap();
        this.A08 = new AtomicInteger(1);
        this.A00 = 5;
        C273518x c273518x3 = C273518x.A00;
        this.A05 = C273518x.A00(65750);
        C273318u c273318u = C273318u.A00;
        this.A03 = C273318u.A00(98423);
        Context contextA00 = FbInjector.A00();
        C27791Ba c27791Ba = C27791Ba.A00;
        C24750yX.A0F(contextA00);
        this.A04 = C27791Ba.A00(contextA00, 16843);
        C273318u c273318u2 = C273318u.A00;
        this.A02 = C273318u.A00(16417);
        TreeSet treeSet = new TreeSet();
        treeSet.add("/video_rt_pipe_res");
        C54520R9h c54520R9h = new C54520R9h(this, treeSet);
        this.mqttListener = c54520R9h;
        c110495Fz.A00(c54520R9h);
    }
}
