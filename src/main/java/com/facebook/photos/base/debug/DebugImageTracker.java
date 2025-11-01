package com.facebook.photos.base.debug;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C0SS;
import p000X.C111725Lp;
import p000X.C18N;
import p000X.C19510oB;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C46J;
import p000X.C4Hb;
import p000X.C4JI;
import p000X.C4LA;
import p000X.InterfaceC44323Kui;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceC90284Je;
import p000X.KFR;
import p000X.KFS;
import p000X.KFT;
import p000X.KFU;
import p000X.RunnableC43128KYy;

/* loaded from: classes2.dex */
public final class DebugImageTracker extends C4LA implements InterfaceC90284Je, C4JI {
    public final C273418w A02 = C273518x.A00(65750);
    public final C273418w A03 = C273518x.A00(131091);
    public final C273418w A04 = C273518x.A00(16494);
    public final C0SS A00 = new C0SS(5000);
    public final C0M4 A01 = C273318u.A00(16419);

    public static final QuickPerformanceLogger A00(DebugImageTracker debugImageTracker) {
        return C273418w.A0C(debugImageTracker.A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(FbUserSession fbUserSession, CallerContext callerContext, C111725Lp c111725Lp, InterfaceC44323Kui interfaceC44323Kui) {
        Uri uri = null;
        if (c111725Lp != null) {
            Map map = c111725Lp.A0F;
            if (map != null) {
                Object obj = map.get("uri_source");
                Object obj2 = obj;
                if (obj == null) {
                    Map map2 = c111725Lp.A0E;
                    obj2 = map2 != null ? map2.get("uri_source") : null;
                }
                if (obj2 instanceof Uri) {
                    uri = (Uri) obj2;
                }
            }
        }
        C18N.A14(this.A01).execute(new RunnableC43128KYy(uri, fbUserSession, callerContext, interfaceC44323Kui, this));
    }

    @Override // p000X.C4JI
    public void C8p(CallerContext callerContext, C111725Lp c111725Lp, String str, int i, long j, long j2) {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        if (C18N.A1X(C1CO.A08(), 36315013639578964L) && C273418w.A0C(this.A04).isMarkerOn(42673451, i)) {
            A01(fbUserSessionA03, callerContext, c111725Lp, new KFU(fbUserSessionA03, c111725Lp, this, str, i, 0, j2));
        }
    }

    @Override // p000X.C4JI
    public void C8q(CallerContext callerContext, C111725Lp c111725Lp, String str, int i, long j) {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        if (C18N.A1X(C1CO.A08(), 36315013639578964L) && C273418w.A0C(this.A04).isMarkerOn(42673451, i)) {
            A01(fbUserSessionA03, callerContext, c111725Lp, new KFU(fbUserSessionA03, c111725Lp, this, str, i, 1, j));
        }
    }

    @Override // p000X.C4JI
    public void C8r(CallerContext callerContext, ContextChain contextChain, C111725Lp c111725Lp, String str, String str2, int i, long j) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315013639578964L)) {
            C273418w c273418w = this.A04;
            C273418w.A0C(c273418w).markerStart(42673451, i, j, TimeUnit.MILLISECONDS);
            if (C273418w.A0C(c273418w).isMarkerOn(42673451, i)) {
                A01(fbUserSessionA06, callerContext, c111725Lp, new KFS(contextChain, this, str2, str, i, j));
            }
        }
    }

    @Override // p000X.C4JI
    public void C8t(CallerContext callerContext, C111725Lp c111725Lp, String str, String str2, int i, long j, long j2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315013639578964L) && C273418w.A0C(this.A04).isMarkerOn(42673451, i)) {
            A01(fbUserSessionA06, callerContext, c111725Lp, new KFT(fbUserSessionA06, c111725Lp, this, str, str2, i, j2));
        }
    }

    @Override // p000X.C4LA, p000X.AnonymousClass446
    public void CPr(C4Hb c4Hb) {
        String string;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A03.A00.get())).Ac4(36315013639775574L) || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315013639578964L)) {
            return;
        }
        C46J c46j = (C46J) c4Hb;
        Uri uri = c46j.A07.A05;
        C24750yX.A0C(uri);
        Object obj = c46j.A08;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.common.callercontext.ImageAttribution");
        CallerContext callerContext = (CallerContext) obj;
        ContextChain contextChain = callerContext.A01;
        String strA0G = callerContext.A0G();
        if (contextChain == null || (string = contextChain.toString()) == null) {
            string = "";
        }
        C18N.A14(this.A01).execute(new RunnableC43128KYy(uri, fbUserSessionA06, callerContext, new KFR(c4Hb, strA0G, string, C19510oB.A01(), C273418w.A01(this.A02)), this));
    }
}
