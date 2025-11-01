package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.0qF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20640qF implements InterfaceC162087iA {
    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        C273418w c273418wA00 = C273318u.A00(290);
        HML hml = (HML) C273318u.A04(289);
        C273418w c273418wA002 = C273318u.A00(291);
        return A02(hml, A00(c273418wA00), A01(c273418wA002), (ScheduledExecutorService) C273518x.A01(16431));
    }

    public static final boolean A02(HML hml, C19870op c19870op, C19050nQ c19050nQ, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(c19870op, 0);
        C24750yX.A0H(hml, 1, c19050nQ);
        C24750yX.A0G(scheduledExecutorService, 3);
        Set set = null;
        GIO gio = new GIO(0, 0, 3, null);
        byte b = 0 == true ? 1 : 0;
        GKK gkk = new GKK(gio, new GPZ(set, b, 3, false), hml, c19870op, c19050nQ, scheduledExecutorService, 192);
        final SettableFuture settableFutureCreate = SettableFuture.create();
        gkk.A01(new InterfaceC36332HOh() { // from class: X.0nE
            @Override // p000X.InterfaceC36332HOh
            public void CYK(String str) {
                C24750yX.A0G(str, 0);
                settableFutureCreate.set(str);
            }

            @Override // p000X.InterfaceC36332HOh
            public void C4i(Throwable th) {
                settableFutureCreate.setException(th);
            }
        });
        try {
            settableFutureCreate.get();
            return true;
        } catch (Exception e) {
            C18960nH.A0Q("PlayIntegrityAttestationConditionalWorkerMessenger", e, "Play Integrity Attestation failed");
            return false;
        }
    }

    public static final C19870op A00(C273418w c273418w) {
        return (C19870op) c273418w.A0M();
    }

    public static final C19050nQ A01(C273418w c273418w) {
        return (C19050nQ) c273418w.A0M();
    }
}
