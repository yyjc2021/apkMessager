package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.credentials.CBLFacebookCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Alk */
/* loaded from: classes6.dex */
public final class C22444Alk implements C4LW {

    /* renamed from: $t */
    public final int f917$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C22444Alk(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f917$t = i;
        this.A04 = obj4;
        this.A02 = obj2;
        this.A01 = obj5;
        this.A00 = obj;
        this.A03 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f917$t != 0) {
            C24750yX.A0G(th, 0);
            C18960nH.A0R(C18M.A00(284), th, C18M.A00(734));
            return;
        }
        C24750yX.A0G(th, 0);
        C37971kW c37971kW = (C37971kW) this.A04;
        HashMap map = (HashMap) this.A01;
        String message = th.getMessage();
        if (message == null) {
            message = "graph_call_failed";
        }
        map.put("error", message);
        L8B l8bA00 = C37971kW.A00(c37971kW);
        Integer num = C0RG.A0r;
        Integer num2 = C0RG.A01;
        L8B.A01(L8C.A07, l8bA00, num, num2, C0RG.A0N, num2, null, null, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        String message;
        C1CI c1ciA01;
        Runnable runnableC28902Did;
        switch (this.f917$t) {
            case 0:
                OperationResult operationResult = (OperationResult) obj;
                C37971kW c37971kW = (C37971kW) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                HashMap map = (HashMap) this.A01;
                Context context = (Context) this.A00;
                L8C l8c = (L8C) this.A03;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                if (operationResult != null && operationResult.A08() != null) {
                    Bundle bundleA08 = operationResult.A08();
                    C24750yX.A0C(bundleA08);
                    str = "error";
                    try {
                        CBLFacebookCredentials cBLFacebookCredentials = (CBLFacebookCredentials) bundleA08.getParcelable("result");
                        if (cBLFacebookCredentials != null) {
                            String str2 = cBLFacebookCredentials.mUserId;
                            String str3 = cBLFacebookCredentials.mNonce;
                            if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
                                map.put("error", "uid_or_nonce_null_or_empty");
                            } else {
                                L8B l8bA00 = C37971kW.A00(c37971kW);
                                Integer num = C0RG.A0q;
                                Integer num2 = C0RG.A01;
                                L8C l8c2 = L8C.A07;
                                Integer num3 = C0RG.A0N;
                                L8B.A00(l8c2, l8bA00, num, num2, num3, num2);
                                atomicBoolean.set(true);
                                AbstractC42681u7.A02(null, AbstractC43031uk.A02(num3), new C29032Dlu(context, fbUserSession, l8c, c37971kW, str2, str3, (InterfaceC09350Kg) null), AbstractC93754aD.A10(), 2);
                            }
                        } else {
                            map.put("error", "null_credentials");
                        }
                    } catch (Exception e) {
                        AbstractC19000nL.A04("MaaBlockStoreHelper", "Failed to save credentials to block store", e);
                        message = e.getMessage();
                        if (message == null) {
                            message = "unknown_error";
                        }
                    }
                    if (atomicBoolean.get()) {
                        L8B l8bA002 = C37971kW.A00(c37971kW);
                        C24750yX.A0G(map, 0);
                        Integer num4 = C0RG.A0r;
                        Integer num5 = C0RG.A01;
                        L8B.A01(L8C.A07, l8bA002, num4, num5, C0RG.A0N, num5, null, null, map);
                        return;
                    }
                    return;
                }
                str = "error";
                message = "null_bundle";
                map.put(str, message);
                if (atomicBoolean.get()) {
                }
                break;
            case 1:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null) {
                    C56512ft c56512ft = (C56512ft) this.A00;
                    Note note = c56512ft.A02;
                    C2QR c2qr = (C2QR) this.A04;
                    C2QR.A08(c2qr);
                    if (C35791gc.A04(c2qr.A03) && note != null && c56512ft.A03 != null) {
                        c1ciA01 = C2QR.A01(c2qr);
                        runnableC28902Did = new RunnableC28902Did((EnumC56827SXp) this.A03, (EnumC81683qh) this.A01, (C273418w) this.A02, c2qr, threadKey, c56512ft, note);
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            default:
                ThreadKey threadKey2 = (ThreadKey) obj;
                if (threadKey2 != null) {
                    C78453ki c78453ki = (C78453ki) this.A00;
                    Note noteA03 = c78453ki.A03();
                    User userA04 = c78453ki.A04();
                    C2QR c2qr2 = (C2QR) this.A04;
                    C2QR.A08(c2qr2);
                    if (C35791gc.A04(c2qr2.A03) && noteA03 != null && userA04 != null) {
                        c1ciA01 = C2QR.A01(c2qr2);
                        C0M4 c0m4 = (C0M4) this.A02;
                        runnableC28902Did = new RunnableC28905Dig((EnumC56827SXp) this.A03, (EnumC81683qh) this.A01, c0m4, c2qr2, threadKey2, c78453ki, noteA03, userA04);
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
        }
        c1ciA01.A06(runnableC28902Did);
    }
}
