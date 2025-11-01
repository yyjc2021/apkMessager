package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fury.context.ReqContext;
import com.facebook.zero.common.ZeroIndicatorData;
import com.facebook.zero.protocol.params.FetchZeroIndicatorRequestParams;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.4FR */
/* loaded from: classes3.dex */
public final class C4FR implements C4G0, CallerContextable {
    public static final CallerContext A0C = CallerContext.A06(C4FR.class);
    public static final String __redex_internal_original_name = "ZeroTokenHandler";
    public final Context A09;
    public final C0M4 A0A = new C271818c(65733);
    public final C4IV A0B = (C4IV) AbstractC272018e.A05(32954);
    public final C89154Dr A02 = (C89154Dr) AbstractC272018e.A05(32946);
    public final C5H7 A06 = (C5H7) AbstractC272018e.A05(49261);
    public final C4BF A05 = (C4BF) AbstractC272018e.A05(32944);
    public final C0M4 A00 = new C271818c(65663);
    public final C4BB A07 = (C4BB) AbstractC272018e.A05(32943);
    public final C4JK A08 = (C4JK) AbstractC272018e.A05(32956);
    public final C46I A04 = (C46I) AbstractC272018e.A05(32936);
    public final C880448g A03 = (C880448g) AbstractC272018e.A05(32940);
    public final C0M4 A01 = new C271918d(69206);

    public C4FR(Context context) {
        this.A09 = context;
    }

    private Object A00(InterfaceC93664a3 interfaceC93664a3, Object obj, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, 0);
        try {
            C1UK c1uk = (C1UK) this.A0A.get();
            C863740i c863740i = new C863740i();
            c863740i.A06 = z ? C0RG.A0C : C0RG.A00;
            Object objA04 = c1uk.A04(A0C, interfaceC93664a3, c863740i, obj);
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            return objA04;
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c0  */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) throws Exception {
        Parcelable parcelable;
        InterfaceC93664a3 interfaceC93664a3;
        Object objA00;
        boolean z;
        String str = c1nl.A06;
        if (str.equals("fetch_zero_token")) {
            z = true;
        } else {
            if (!str.equals(C18M.A00(1323))) {
                if (!str.equals(C18M.A00(1321))) {
                    if (str.equals(C18M.A00(430))) {
                        parcelable = c1nl.A00.getParcelable("fetchZeroOptinContentRequestParams");
                        interfaceC93664a3 = this.A05;
                    } else if (str.equals(C18M.A00(619))) {
                        parcelable = c1nl.A00.getParcelable("zeroOptinParams");
                        interfaceC93664a3 = this.A07;
                    } else if (str.equals(C18M.A00(620))) {
                        parcelable = c1nl.A00.getParcelable("zeroOptoutParams");
                        interfaceC93664a3 = this.A08;
                    } else if (str.equals(C18M.A00(1322))) {
                        parcelable = c1nl.A00.getParcelable("fetchZeroInterstitialEligibilityParams");
                        interfaceC93664a3 = this.A04;
                    } else {
                        if (!str.equals(C18M.A00(429))) {
                            throw new Exception(AbstractC10760Rg.A0Z(C18M.A00(312), str));
                        }
                        parcelable = c1nl.A00.getParcelable("fetchZeroInterstitialContentParams");
                        interfaceC93664a3 = this.A03;
                    }
                    objA00 = A00(interfaceC93664a3, parcelable, true);
                    return objA00 == null ? OperationResult.A05(objA00) : OperationResult.A02(EnumC37701k2.API_ERROR);
                }
                try {
                    ZeroIndicatorData zeroIndicatorData = (ZeroIndicatorData) A00(this.A02, ((FetchZeroIndicatorRequestParams) c1nl.A00.getParcelable("fetchZeroIndicatorParams")).A00, true);
                    if (zeroIndicatorData == null) {
                        return OperationResult.A02(EnumC37701k2.API_ERROR);
                    }
                    C48c c48cA0V = C18P.A0V(this.A00);
                    C28051Cd c28051Cd = (C28051Cd) ((C28991He) this.A01.get()).A0P.getValue();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", zeroIndicatorData.A03);
                        jSONObject.put("title", zeroIndicatorData.A04);
                        jSONObject.put("content", zeroIndicatorData.A02);
                        jSONObject.put(ECE.A00(9), zeroIndicatorData.A00);
                        jSONObject.put("action_url", zeroIndicatorData.A01);
                        c48cA0V.CkF(c28051Cd, jSONObject.toString());
                        c48cA0V.commit();
                        return OperationResult.A05(zeroIndicatorData);
                    } catch (JSONException e) {
                        throw new IOException(e);
                    }
                } catch (C79183m8 e2) {
                    if (e2.AnZ().A00() == 100) {
                        return OperationResult.A04(EnumC37701k2.NO_ERROR, e2);
                    }
                    throw e2;
                }
            }
            z = false;
        }
        objA00 = A00(this.A06, c1nl.A00.getParcelable("fetchZeroTokenRequestParams"), z);
        if (objA00 == null) {
        }
    }
}
