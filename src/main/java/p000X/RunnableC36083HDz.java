package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.HDz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36083HDz implements Runnable {
    public static final String __redex_internal_original_name = "MessagingMqttPushHandler$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C5G9 A01;
    public final /* synthetic */ byte[] A02;

    public RunnableC36083HDz(FbUserSession fbUserSession, C5G9 c5g9, byte[] bArr) {
        this.A01 = c5g9;
        this.A00 = fbUserSession;
        this.A02 = bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0127, code lost:
    
        r12.A0p();
        r0 = new p000X.H2I();
        r0.traceOrRequestId = r3;
        r0.checkpointId = r1;
        r0.tags = r2;
        r6 = p000X.ECK.A09(r0, r4, r6);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C5G9 c5g9 = this.A01;
        FbUserSession fbUserSession = this.A00;
        byte[] bArr = this.A02;
        C58952lF c58952lF = new C58952lF();
        C58982lI c58982lI = C58972lH.A02;
        AbstractC30253EFc abstractC30253EFcA0N = AbstractC93764aE.A0N(c58952lF, bArr, 0, bArr.length);
        try {
            abstractC30253EFcA0N.A0o();
            ArrayList arrayListA1F = null;
            loop0: while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcA0N.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    abstractC30253EFcA0N.A0p();
                    Iterator it = arrayListA1F.iterator();
                    while (it.hasNext()) {
                        H2I h2i = (H2I) it.next();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C5GA c5ga = h2i.checkpointId;
                        if (c5ga != null && C5G9.A0L.contains(c5ga)) {
                            C0M4 c0m4 = c5g9.A06;
                            C18N.A1R(arrayListA0t, ((C5R8) c0m4.get()).A01);
                            C18N.A1R(arrayListA0t, ((C5R8) c0m4.get()).A00);
                        }
                        List list = h2i.tags;
                        if (list != null && !list.isEmpty()) {
                            Iterator it2 = h2i.tags.iterator();
                            while (it2.hasNext()) {
                                C18N.A1R(arrayListA0t, ((EnumC32575FPz) it2.next()).value);
                            }
                        }
                        C5GA c5ga2 = h2i.checkpointId;
                        if (c5ga2 != null && h2i.traceOrRequestId != null) {
                            if (C5G9.A0M.contains(c5ga2)) {
                                C5R8 c5r8 = (C5R8) c5g9.A06.get();
                                boolean z = true;
                                if (C18N.A1X(C1CO.A08(), 36316345080163374L) && !c5r8.A06) {
                                    String str = c5r8.A02;
                                    z = false;
                                    try {
                                        AtomicBoolean atomicBoolean = c5r8.A03;
                                        synchronized (atomicBoolean) {
                                            if (!c5r8.A06) {
                                                atomicBoolean.wait(LocationComponentOptions.STALE_STATE_DELAY_MS);
                                            }
                                        }
                                        if (!TextUtils.isEmpty(str) && str.equals(c5r8.A02)) {
                                            z = c5r8.A06;
                                        }
                                    } catch (InterruptedException unused) {
                                    }
                                }
                                synchronized (c5g9.A04.get()) {
                                    try {
                                        C24750yX.A0G(fbUserSession, 0);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (z) {
                                }
                            }
                            if (!((C5R8) c5g9.A06.get()).A05) {
                                c5g9.A0E.A02(h2i.traceOrRequestId, arrayListA0t, 60, h2i.checkpointId.value, 0);
                            }
                        }
                    }
                    return;
                }
                if (c58942lEA0h.A03 == 1 && b == 15) {
                    int iA07 = AbstractC30253EFc.A07(abstractC30253EFcA0N);
                    int iA09 = 0;
                    arrayListA1F = ECK.A1F(iA07);
                    if (iA07 < 0) {
                        break;
                    }
                    while (iA09 < iA07) {
                        abstractC30253EFcA0N.A0o();
                        String strA0l = null;
                        C5GA c5ga3 = null;
                        ArrayList arrayListA1F2 = null;
                        while (true) {
                            C58942lE c58942lEA0h2 = abstractC30253EFcA0N.A0h();
                            byte b2 = c58942lEA0h2.A00;
                            if (b2 == 0) {
                                break;
                            }
                            short s = c58942lEA0h2.A03;
                            if (s != 1) {
                                if (s != 2) {
                                    if (s == 3 && b2 == 15) {
                                        int iA072 = AbstractC30253EFc.A07(abstractC30253EFcA0N);
                                        arrayListA1F2 = ECK.A1F(iA072);
                                        if (iA072 < 0) {
                                            break loop0;
                                        }
                                        for (int i = 0; i < iA072; i++) {
                                            arrayListA1F2.add(AbstractC93744aC.A0h(EnumC32575FPz.A00, abstractC30253EFcA0N.A0f()));
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFcA0N, b2);
                                    }
                                } else if (b2 == 8) {
                                    c5ga3 = (C5GA) AbstractC93744aC.A0h(C5GA.A00, abstractC30253EFcA0N.A0f());
                                } else {
                                    TIF.A00(abstractC30253EFcA0N, b2);
                                }
                            } else if (b2 == 11) {
                                strA0l = abstractC30253EFcA0N.A0l();
                            } else {
                                TIF.A00(abstractC30253EFcA0N, b2);
                            }
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFcA0N, b);
                }
            }
            AbstractC30253EFc.A0D();
            throw C0RU.createAndThrow();
        } catch (C79233mE e) {
            C18960nH.A0H(AbstractC93724aA.A00(788), AbstractC93724aA.A00(647), e);
            ((C101084nm) c5g9.A03.get()).A0D(e, AbstractC93724aA.A00(1099));
        }
    }
}
