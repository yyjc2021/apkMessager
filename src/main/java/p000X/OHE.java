package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.hardware.camera2.CaptureRequest;
import android.net.Uri;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OHE implements Callable {

    /* renamed from: $t */
    public final int f3020$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public OHE(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3020$t = i;
        this.A03 = obj3;
        this.A00 = obj;
        this.A02 = obj4;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:358:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:524:? A[RETURN, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Throwable {
        CaptureRequest.Builder builder;
        C48268MyL c48268MyL;
        StringBuilder sbA0k;
        String str;
        MQA mqaA00;
        BufferedWriter bufferedWriter;
        Throwable th;
        String str2;
        StringBuilder sbA0k2;
        C3MX c3mx;
        OutputStream outputStream;
        int i;
        boolean z;
        switch (this.f3020$t) {
            case 0:
                C48411N3u c48411N3u = (C48411N3u) this.A00;
                InterfaceC50549OYa interfaceC50549OYa = (InterfaceC50549OYa) this.A01;
                C48005Mrw c48005Mrw = (C48005Mrw) this.A03;
                int iIncrementAndGet = ((AtomicInteger) this.A02).incrementAndGet();
                C02M.A05(AbstractC34521e6.A00(interfaceC50549OYa.getClass()), -1867382614);
                try {
                    try {
                        C0M4 c0m4 = c48411N3u.A09;
                        C18N.A0V(c0m4).markerStart(9699331, iIncrementAndGet, "type", interfaceC50549OYa.AvF());
                        interfaceC50549OYa.AB9(c48005Mrw.A02);
                        C18N.A0V(c0m4).markerEnd(9699331, iIncrementAndGet, (short) 2);
                        i = -486150611;
                    } catch (Throwable th2) {
                        C02M.A00(1021038422);
                        throw th2;
                    }
                } catch (Exception e) {
                    AbstractC19000nL.A04("AuthLogoutCommonHelper", "Exception in runBeforeLogout operation", e);
                    C18N.A0V(c48411N3u.A09).markerEnd(9699331, iIncrementAndGet, (short) 3);
                    i = 2079522582;
                }
                C02M.A00(i);
                return null;
            case 1:
                ((C104034tl) C273418w.A0D(((C49023NfD) this.A03).A04)).A00.DBu((C51316OqH) this.A00, (C44926LCt) this.A01, (InterfaceC55930Rsg) this.A02);
                return null;
            case 2:
                File file = (File) this.A01;
                Uri uri = null;
                try {
                    c3mx = (C3MX) AbstractC272018e.A05(131568);
                    mqaA00 = NNX.A00(file, "mobileconfig_additonal_info.json");
                    try {
                        outputStream = mqaA00.A01;
                        bufferedWriter = new BufferedWriter(new PrintWriter(outputStream));
                    } catch (IOException e2) {
                        e = e2;
                        bufferedWriter = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (mqaA00 != null) {
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    mqaA00 = null;
                    bufferedWriter = null;
                } catch (Throwable th4) {
                    throw th4;
                }
                try {
                    try {
                        InterfaceC90144Im interfaceC90144Im = (InterfaceC90144Im) c3mx.A02.get();
                        InterfaceC90144Im interfaceC90144Im2 = (InterfaceC90144Im) c3mx.A04.get();
                        if (interfaceC90144Im != null && interfaceC90144Im2 != null) {
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            try {
                                jSONObjectA15.put("Flags", "");
                                jSONObjectA15.put("Session-based Runtime Flags", interfaceC90144Im.getConsistencyLoggingFlagsJSON());
                                jSONObjectA15.put("Sessionless Runtime Flags", interfaceC90144Im2.getConsistencyLoggingFlagsJSON());
                                InterfaceC12750aj interfaceC12750aj = c3mx.A00;
                                if (interfaceC12750aj != null) {
                                    jSONObjectA15.put("AdminId Runtime Flags", ((InterfaceC90144Im) interfaceC12750aj.get()).getConsistencyLoggingFlagsJSON());
                                }
                                String string = jSONObjectA15.toString(2);
                                if (string != null) {
                                    bufferedWriter.write(string);
                                    bufferedWriter.newLine();
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        uri = mqaA00.A00;
                        try {
                            bufferedWriter.close();
                        } catch (IOException e4) {
                            NHJ.A01("MobileConfigAdditionalInfo.Close", "failed to close MobileConfigAdditionalInfo writer", e4);
                        }
                        try {
                            outputStream.close();
                        } catch (IOException e5) {
                            e = e5;
                            sbA0k2 = AnonymousClass001.A0k();
                            str2 = NP9.A0P;
                            NHJ.A02(C18P.A0n(str2, "MobileConfigAdditionalInfo.Attachment.Close", sbA0k2), "failed to close MobileConfigAdditionalInfo attachment", e);
                            if (uri != null) {
                            }
                            return C0Es.A00;
                        }
                        if (uri != null) {
                            Map map = (Map) this.A00;
                            C24750yX.A0F(map);
                            AbstractC93734aB.A1S(uri, "mobileconfig_additonal_info.json", map);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e6) {
                                NHJ.A01("MobileConfigAdditionalInfo.Close", "failed to close MobileConfigAdditionalInfo writer", e6);
                            }
                        }
                        if (mqaA00 != null) {
                            throw th;
                        }
                        try {
                            mqaA00.A01.close();
                            throw th;
                        } catch (IOException e7) {
                            NHJ.A01("MobileConfigAdditionalInfo.Attachment.Close", "failed to close MobileConfigAdditionalInfo attachment", e7);
                            throw th;
                        }
                    }
                } catch (IOException e8) {
                    e = e8;
                    str2 = NP9.A0P;
                    NHJ.A02(AbstractC10760Rg.A0Z(str2, "MobileConfigAdditionalInfo.Save"), "failed to save MobileConfigAdditionalInfo", e);
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e9) {
                            NHJ.A00(str2, "MobileConfigAdditionalInfo.Close", "failed to close MobileConfigAdditionalInfo writer", e9);
                        }
                    }
                    if (mqaA00 != null) {
                        try {
                            mqaA00.A01.close();
                        } catch (IOException e10) {
                            e = e10;
                            sbA0k2 = AnonymousClass001.A0k();
                            NHJ.A02(C18P.A0n(str2, "MobileConfigAdditionalInfo.Attachment.Close", sbA0k2), "failed to close MobileConfigAdditionalInfo attachment", e);
                            if (uri != null) {
                            }
                            return C0Es.A00;
                        }
                    }
                    return C0Es.A00;
                }
                return C0Es.A00;
            case 3:
                NNI nni = (NNI) this.A03;
                List list = (List) this.A00;
                C24750yX.A0F(list);
                C273418w.A0C(nni.A0A).markerPoint(896612552, "fetch_previously_used_accounts_from_local_storage_start");
                ArrayList arrayListA02 = ((C37981kX) C273418w.A0D(nni.A04)).A02();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = arrayListA02.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String str3 = ((DblLiteCredentials) next).userId;
                    if (str3 != null && str3.length() != 0) {
                        arrayListA0t.add(next);
                    }
                }
                Iterator it2 = arrayListA0t.iterator();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    String str4 = "nonce";
                    if (!it2.hasNext()) {
                        C41796Jnj c41796JnjA00 = NNI.A00(nni);
                        if (i2 == 0) {
                            c41796JnjA00.A04("none");
                        } else {
                            c41796JnjA00.A05("none");
                        }
                        C41796Jnj c41796JnjA002 = NNI.A00(nni);
                        if (i3 == 0) {
                            c41796JnjA002.A04("nonce");
                        } else {
                            c41796JnjA002.A05("nonce");
                        }
                        C273418w.A0C(nni.A0A).markerAnnotate(896612552, "aymh_fetch_account_counter_nonce", i3);
                        C273418w.A0C(nni.A0A).markerAnnotate(896612552, "aymh_fetch_account_counter_none", i2);
                        C273418w.A0C(nni.A0A).markerPoint(896612552, "fetch_previously_used_accounts_from_local_storage_end");
                        return C0Es.A00;
                    }
                    DblLiteCredentials dblLiteCredentials = (DblLiteCredentials) it2.next();
                    String str5 = dblLiteCredentials.nonce;
                    if (str5 == null || str5.length() == 0) {
                        str5 = "";
                        str4 = "none";
                    }
                    String strValueOf = String.valueOf(dblLiteCredentials.userId);
                    C03R c03rA17 = C18N.A17("uid", strValueOf);
                    C03R c03rA172 = C18N.A17("credential_type", str4);
                    C03R c03rA173 = C18N.A17("token", str5);
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(nni.A05);
                    C28051Cd c28051Cd = AbstractC103834tM.A00;
                    String strBGH = fbSharedPreferencesA0B.BGH(MaN.A00(strValueOf));
                    if (strBGH == null) {
                        strBGH = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    list.add(AbstractC165637oT.A10("metadata", C18O.A0x("last_access_time", strBGH), c03rA17, c03rA172, c03rA173));
                    if (str4.equals("none")) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                break;
            case 4:
                NjL njL = (NjL) this.A00;
                NjL.A01(njL, (Map) this.A01, (CountDownLatch) this.A03);
                njL.A0F.get();
                njL.A04.get(0);
                throw AnonymousClass001.A0R("mediaItem");
            case 5:
                C44984LFy c44984LFy = (C44984LFy) this.A03;
                Account account = (Account) this.A00;
                Object obj = this.A02;
                AccountManager accountManager = (AccountManager) this.A01;
                C24750yX.A0G(obj, 1);
                String strA0Z = AbstractC10760Rg.A0Z("audience:server:client_id:", SignInWithGoogleFetchHelper.FB4A_CLIENT_ID);
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(c44984LFy.A06);
                try {
                    return accountManager.blockingGetAuthToken(account, strA0Z, false);
                } catch (AuthenticatorException e11) {
                    e = e11;
                    ((C65652yB) C273418w.A0D(c44984LFy.A03)).A01("token_fetch_authenticator_exception", e);
                    c48268MyL = (C48268MyL) C273418w.A0D(c44984LFy.A01);
                    sbA0k = AnonymousClass001.A0k();
                    str = "Get ID token method AuthenticatorException: ";
                    AbstractC36438HSt.A1W(str, sbA0k, e);
                    c48268MyL.A00(sbA0k.toString());
                    return null;
                } catch (OperationCanceledException e12) {
                    e = e12;
                    ((C65652yB) C273418w.A0D(c44984LFy.A03)).A01("token_fetch_operation_canceled_exception", e);
                    c48268MyL = (C48268MyL) C273418w.A0D(c44984LFy.A01);
                    sbA0k = AnonymousClass001.A0k();
                    str = "Get ID token method OperationCanceledException: ";
                    AbstractC36438HSt.A1W(str, sbA0k, e);
                    c48268MyL.A00(sbA0k.toString());
                    return null;
                } catch (IOException e13) {
                    e = e13;
                    ((C65652yB) C273418w.A0D(c44984LFy.A03)).A01("token_fetch_io_exception", e);
                    c48268MyL = (C48268MyL) C273418w.A0D(c44984LFy.A01);
                    sbA0k = AnonymousClass001.A0k();
                    str = "Get ID token method IOException: ";
                    AbstractC36438HSt.A1W(str, sbA0k, e);
                    c48268MyL.A00(sbA0k.toString());
                    return null;
                } catch (Exception e14) {
                    e = e14;
                    ((C65652yB) C273418w.A0D(c44984LFy.A03)).A01("token_fetch_exception", e);
                    c48268MyL = (C48268MyL) C273418w.A0D(c44984LFy.A01);
                    sbA0k = AnonymousClass001.A0k();
                    str = "Get ID token method exception: ";
                    AbstractC36438HSt.A1W(str, sbA0k, e);
                    c48268MyL.A00(sbA0k.toString());
                    return null;
                }
            case 6:
                InterfaceC55937Rso interfaceC55937Rso = (InterfaceC55937Rso) this.A02;
                if (interfaceC55937Rso == null || (builder = (CaptureRequest.Builder) this.A03) == null) {
                    return this.A01;
                }
                builder.set(CaptureRequest.CONTROL_AF_TRIGGER, AbstractC36436HSr.A0m());
                CaptureRequest captureRequestBuild = builder.build();
                C54482R7p c54482R7p = (C54482R7p) this.A01;
                interfaceC55937Rso.AEL(captureRequestBuild, c54482R7p);
                return c54482R7p;
            default:
                String strBGI = C18N.A0Q((C0M4) this.A02).BGI(((C29071Hm) this.A03).A00("UIQR_SEMI_AUTOMATION_UNIXNAME"), "");
                if (C18N.A1X(C1CO.A08(), 36324505517315712L)) {
                    z = strBGI.isEmpty() ? false : true;
                }
                return Boolean.valueOf(z);
        }
    }
}
