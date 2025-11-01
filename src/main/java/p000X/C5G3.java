package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.service.model.UpdateFolderCountsParams;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5G3 */
/* loaded from: classes4.dex */
public final class C5G3 implements InterfaceC76233en, CallerContextable {
    public static final String __redex_internal_original_name = "OrcaMqttPushHandler";
    public final C4BJ A02 = (C4BJ) C272118f.A01(66262);
    public final C273418w A00 = C273318u.A00(65947);
    public final C273418w A01 = C273518x.A00(66011);

    @NeverInline
    public C5G3() {
    }

    private final void A00(FbUserSession fbUserSession, int i, int i2) {
        C34601GcD c34601GcD = (C34601GcD) AbstractC29061Hl.A06(fbUserSession, 99715);
        synchronized (c34601GcD) {
            GA1 ga1 = c34601GcD.A01;
            ga1.A00 = i;
            ga1.A01 = i2;
            ga1.A02 = System.currentTimeMillis();
        }
        if (C18P.A1P(98331)) {
            Bundle bundleA0G = C18N.A0G();
            EnumC28011By enumC28011By = EnumC28011By.A0M;
            UpdateFolderCountsParams updateFolderCountsParams = new UpdateFolderCountsParams();
            updateFolderCountsParams.A02 = enumC28011By;
            updateFolderCountsParams.A00 = i;
            updateFolderCountsParams.A01 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G.putParcelable(ECE.A00(724), updateFolderCountsParams);
            C1ER c1erA01 = C1EO.A01(bundleA0G, fbUserSession, CallerContext.A06(C5G3.class), (BlueServiceOperationFactory) C273418w.A0D(this.A00), C18M.A00(251), 0, -1066029402);
            c1erA01.A0A = true;
            C1ER.A00(c1erA01, true);
        }
    }

    @Override // p000X.InterfaceC76233en
    public String getHandlerName() {
        return __redex_internal_original_name;
    }

    @Override // p000X.InterfaceC76233en
    public void onMessage(String str, byte[] bArr, int i, long j, Long l) throws IOException {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        try {
            if (this.A02.BYw() && "/t_inbox".equals(str)) {
                C58952lF c58952lF = new C58952lF();
                C58982lI c58982lI = C58972lH.A02;
                AbstractC30253EFc abstractC30253EFcA0N = AbstractC93764aE.A0N(c58952lF, bArr, 0, bArr.length);
                try {
                    C5GC.A00(abstractC30253EFcA0N);
                    abstractC30253EFcA0N.A0n();
                    Integer numValueOf = null;
                    Integer numValueOf2 = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFcA0N.A0h();
                        byte b = c58942lEA0h.A00;
                        if (b != 0) {
                            switch (c58942lEA0h.A03) {
                                case 1:
                                    if (b != 8) {
                                        TIF.A00(abstractC30253EFcA0N, b);
                                        break;
                                    } else {
                                        numValueOf2 = Integer.valueOf(abstractC30253EFcA0N.A0f());
                                        break;
                                    }
                                case 2:
                                    if (b != 8) {
                                        TIF.A00(abstractC30253EFcA0N, b);
                                        break;
                                    } else {
                                        numValueOf = Integer.valueOf(abstractC30253EFcA0N.A0f());
                                        break;
                                    }
                                case 3:
                                case 5:
                                    if (b != 10) {
                                        TIF.A00(abstractC30253EFcA0N, b);
                                        break;
                                    } else {
                                        abstractC30253EFcA0N.A0g();
                                        break;
                                    }
                                case 4:
                                case 6:
                                    if (b != 8) {
                                        TIF.A00(abstractC30253EFcA0N, b);
                                        break;
                                    } else {
                                        abstractC30253EFcA0N.A0f();
                                        break;
                                    }
                                default:
                                    TIF.A00(abstractC30253EFcA0N, b);
                                    break;
                            }
                        } else {
                            abstractC30253EFcA0N.A0p();
                            FbUserSession fbUserSessionA05 = C273418w.A05(this.A01);
                            C24750yX.A0F(numValueOf2);
                            int iIntValue = numValueOf2.intValue();
                            C24750yX.A0F(numValueOf);
                            A00(fbUserSessionA05, iIntValue, numValueOf.intValue());
                            return;
                        }
                    }
                } catch (C79233mE e) {
                    throw new IOException(e);
                }
            }
        } catch (IOException unused) {
        }
    }
}
