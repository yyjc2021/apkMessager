package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.core.BusinessExtensionParameters;
import com.facebook.businessextension.jscalls.SaveAutofillDataJSBridgeCall;
import com.facebook.businessextension.jscalls.SaveAutofillDataJSBridgeCallData;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.MissingResourceException;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nhz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49175Nhz implements InterfaceC36326HOb {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LVS A01;
    public final /* synthetic */ SaveAutofillDataJSBridgeCall A02;

    public C49175Nhz(FbUserSession fbUserSession, LVS lvs, SaveAutofillDataJSBridgeCall saveAutofillDataJSBridgeCall) {
        this.A01 = lvs;
        this.A02 = saveAutofillDataJSBridgeCall;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC36326HOb
    public void C4I() {
        AbstractC48424N4m.A01(this.A02, C0RG.A0J);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e A[PHI: r1
      0x007e: PHI (r1v14 java.lang.String) = (r1v10 java.lang.String), (r1v7 java.lang.String) binds: [B:20:0x007c, B:18:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // p000X.InterfaceC36326HOb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CXk(C58462jc c58462jc) throws MissingResourceException {
        if (c58462jc != null) {
            TreeJNI treeJNIA0L = c58462jc.A0L(-1097141669, C58462jc.class, -2077838088);
            Preconditions.checkNotNull(treeJNIA0L);
            if (!treeJNIA0L.getBooleanValue(126941351)) {
                AbstractC48424N4m.A01(this.A02, C0RG.A0K);
            }
        }
        LVS lvs = this.A01;
        FbUserSession fbUserSession = this.A00;
        SaveAutofillDataJSBridgeCall saveAutofillDataJSBridgeCall = this.A02;
        BusinessExtensionParameters businessExtensionParametersA00 = AbstractC47098McG.A00();
        SaveAutofillDataJSBridgeCallData saveAutofillDataJSBridgeCallData = (SaveAutofillDataJSBridgeCallData) saveAutofillDataJSBridgeCall.A04("saveAutofillDataData");
        ImmutableMap immutableMap = saveAutofillDataJSBridgeCallData == null ? null : saveAutofillDataJSBridgeCallData.A00;
        String strAdQ = saveAutofillDataJSBridgeCall.AdQ();
        if (immutableMap == null || strAdQ == null) {
            C18N.A0I(lvs.A06).DBI("SaveAutofillDataJSBridgeCallHandler", "Save autofill call is invalid");
            return;
        }
        new C50302OKx(EnumC46647MJd.A06, immutableMap.keySet());
        lvs.A03 = saveAutofillDataJSBridgeCall;
        MTH mth = lvs.A00;
        if (mth == null) {
            Context context = saveAutofillDataJSBridgeCall.A00;
            MQU mqu = lvs.A0C;
            String iSO3Country = (String) AbstractC93744aC.A0f(mqu.A00, 115533);
            if (iSO3Country == null || iSO3Country.length() == 0) {
                C1D3 c1d3 = (C1D3) C273418w.A0D(mqu.A01);
                iSO3Country = c1d3.A06(c1d3.A04()).getISO3Country();
                if (iSO3Country != null) {
                    if (iSO3Country.length() == 0) {
                        iSO3Country = "US";
                    }
                    C24750yX.A0G(context, 1);
                    C46789MPv c46789MPv = new C46789MPv();
                    c46789MPv.A00 = context;
                    c46789MPv.A01 = iSO3Country;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Executor executorA14 = C18N.A14(lvs.A08);
                    C0M4 c0m4 = lvs.A07;
                    Executor executorA142 = C18N.A14(c0m4);
                    N3V n3v = lvs.A0B;
                    C47168MdY c47168MdY = lvs.A0A;
                    AbstractC22363AkO.A1U(executorA14, executorA142, n3v, c47168MdY);
                    C48086MtO c48086MtO = new C48086MtO();
                    c48086MtO.A03 = executorA14;
                    c48086MtO.A02 = executorA142;
                    c48086MtO.A01 = n3v;
                    c48086MtO.A00 = c47168MdY;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Executor executorA143 = C18N.A14(c0m4);
                    C24750yX.A0H(executorA143, 1, n3v);
                    mth = new MTH();
                    mth.A03 = executorA143;
                    mth.A02 = n3v;
                    mth.A01 = c46789MPv;
                    mth.A00 = c48086MtO;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lvs.A00 = mth;
                }
            }
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        C48086MtO c48086MtO2 = mth.A00;
        SettableFuture settableFutureA0f2 = C18N.A0f();
        c48086MtO2.A03.execute(new OA0(c48086MtO2, new C48991Nec(c48086MtO2, settableFutureA0f2)));
        C1E6.A0E(new LGU(0, immutableMap, mth, settableFutureA0f), settableFutureA0f2, mth.A03);
        C1E6.A0C(lvs.A07, new C49939O4y(fbUserSession, businessExtensionParametersA00, lvs, saveAutofillDataJSBridgeCall, immutableMap, strAdQ, 0), settableFutureA0f);
    }
}
