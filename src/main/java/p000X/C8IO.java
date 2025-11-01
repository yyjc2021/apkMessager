package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8IO */
/* loaded from: classes5.dex */
public final class C8IO {
    public Activity A00;
    public C175798Ik A01;
    public C8GK A02;
    public final C0U1 A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C4JB A07;
    public final FbUserSession A08;

    public C8IO(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A08 = fbUserSession;
        this.A06 = C273518x.A00(16398);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68132);
        this.A04 = C273318u.A00(66848);
        this.A07 = new C188508ub(this, 7);
        this.A03 = new C0U1() { // from class: X.8IP
            @Override // p000X.C0U1
            public /* bridge */ /* synthetic */ void accept(Object obj) {
                C1920993o c1920993o = (C1920993o) obj;
                C24750yX.A0G(c1920993o, 0);
                AbstractC198729aC c8hs = C8G3.A00;
                List list = c1920993o.A00;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof InterfaceC22292AjF) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    C8IO c8io = this.A00;
                    if (!AbstractC165637oT.A1X(c8io.A05)) {
                        InterfaceC22292AjF interfaceC22292AjF = (InterfaceC22292AjF) AbstractC12100Xa.A0U(arrayList);
                        C273418w.A0G(c8io.A04);
                        if (C24750yX.areEqual(((C21101A8i) interfaceC22292AjF).A01, C208849wC.A02)) {
                            c8hs = new C8HS(interfaceC22292AjF);
                        }
                    }
                }
                C8GK c8gk = this.A00.A02;
                if (c8gk != null) {
                    c8gk.A00(c8hs);
                }
            }
        };
    }
}
