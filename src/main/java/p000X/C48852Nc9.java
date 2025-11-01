package p000X;

import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.nativetemplates.p080fb.action.acpsecuritykeysignin.FBACPSecurityKeySignInActivity;
import com.facebook.screencast.p107ui.ScreencastActivity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Nc9 */
/* loaded from: classes9.dex */
public final class C48852Nc9 implements C0NP {

    /* renamed from: $t */
    public final int f2848$t;
    public final Object A00;

    public C48852Nc9(Object obj, int i) {
        this.f2848$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x0026  */
    @Override // p000X.C0NP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bnz(Object obj) throws C0FX {
        FragmentActivity activity;
        String str;
        String str2;
        long jA0A;
        String strA0s;
        HashMap mapA0w;
        String string;
        C48008Mrz c48008Mrz;
        byte[] byteArrayExtra;
        switch (this.f2848$t) {
            case 0:
                LLK llk = (LLK) this.A00;
                Boolean bool = (Boolean) obj;
                MOO moo = llk.A1O;
                ArrayList arrayList = llk.A0o;
                if (arrayList != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    String strA0g = AbstractC44813L6s.A0g("onRequestPermissionResult", sbA0k);
                    long jA06 = AbstractC44812L6r.A06(strA0g);
                    OY0 oy0 = moo.A00;
                    AbstractC48721NNh.A03(oy0, sbA0k);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC50584Ob0) it.next()).onRequestPermissionResult(bool.booleanValue());
                    }
                    AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
                    return;
                }
                return;
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                C24750yX.A0G(activityResult, 0);
                Intent intent = activityResult.A01;
                if (intent != null) {
                    AbstractC49120Ngy abstractC49120Ngy = (AbstractC49120Ngy) this.A00;
                    String stringExtra = intent.getStringExtra("result_type");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    abstractC49120Ngy.A05 = stringExtra;
                    if (activityResult.A00 == 0) {
                        String stringExtra2 = intent.getStringExtra("error");
                        abstractC49120Ngy.A00((stringExtra2 != null ? stringExtra2 : "").equals("LOGIN_CANCELLED_BY_USER") ? C0RG.A00 : C0RG.A01);
                        return;
                    }
                    if (stringExtra.equals("refresh_token_on_unauth")) {
                        NG3 ng3 = NG3.A07;
                        if (ng3 == null || (activity = abstractC49120Ngy.A02.getActivity()) == null) {
                            return;
                        }
                        NH9.A02(activity, ng3, true);
                        return;
                    }
                    if (!stringExtra.equals("refresh_access_token")) {
                        abstractC49120Ngy.A00(C0RG.A0C);
                    }
                    String stringExtra3 = intent.getStringExtra("access_token");
                    int intExtra = intent.getIntExtra("access_token_expiry_time", 0);
                    String stringExtra4 = intent.getStringExtra("external_id");
                    if (stringExtra4 == null) {
                        stringExtra4 = "";
                    }
                    NG3 ng32 = NG3.A07;
                    if (ng32 != null) {
                        C48007Mry c48007Mry = ng32.A00;
                        c48007Mry.A02 = stringExtra3;
                        c48007Mry.A00 = intExtra;
                        c48007Mry.A01 = C0RG.A0N;
                        ng32.A04 = stringExtra4;
                        FragmentActivity activity2 = abstractC49120Ngy.A02.getActivity();
                        if (activity2 != null) {
                            NH9.A02(activity2, ng32, false);
                        }
                    }
                    NG3 ng33 = NG3.A07;
                    if (ng33 != null) {
                        String strValueOf = NG3.A08;
                        if (strValueOf == null || strValueOf.length() == 0) {
                            strValueOf = String.valueOf(ng33.A02.A05);
                        }
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 36323904223400804L)) {
                            Uri.Builder builderBuildUpon = AbstractC93734aB.A0G(strValueOf).buildUpon();
                            builderBuildUpon.appendQueryParameter("mlinked", "2");
                            strValueOf = AbstractC44811L6q.A0U(builderBuildUpon);
                        }
                        LVK lvkBKL = abstractC49120Ngy.A02.BKL();
                        if (lvkBKL == null || strValueOf == null || strValueOf.length() == 0) {
                            return;
                        }
                        lvkBKL.A0C(strValueOf);
                        String str3 = abstractC49120Ngy.A05;
                        if (str3 != null) {
                            String str4 = "new_access_token".equals(str3) ? "PAGE_LOAD_AFTER_AUTH_SUCCESS" : "PAGE_LOAD_AFTER_TOKEN_REFRESH";
                            Bundle bundle = abstractC49120Ngy.A01;
                            long jA0A2 = AbstractC22360AkL.A0A(bundle.getString("ad_id"));
                            String string2 = bundle.getString("iab_session_id");
                            if (string2 == null) {
                                string2 = "";
                            }
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            if (str4.length() > 0) {
                                mapA0w2.put("pageLoadSource", str4);
                            }
                            if ("".length() > 0) {
                                mapA0w2.put("pageCloseReason", "");
                            }
                            String string3 = bundle.getString("token_source");
                            mapA0w2.put("tokenSource", string3 != null ? string3 : "");
                            NOT.A00().A08("PAGE_LOADED", string2, mapA0w2, jA0A2);
                            return;
                        }
                        C24750yX.A0O("pageReloadReason");
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 2:
                ActivityResult activityResult2 = (ActivityResult) obj;
                C24750yX.A0G(activityResult2, 0);
                Intent intent2 = activityResult2.A01;
                if (intent2 != null) {
                    C49121Ngz c49121Ngz = (C49121Ngz) this.A00;
                    String strValueOf2 = String.valueOf(intent2.getStringExtra("result_type"));
                    c49121Ngz.A08 = strValueOf2;
                    if (activityResult2.A00 != 0) {
                        if (strValueOf2 != null) {
                            if (strValueOf2.equals("refresh_token_on_unauth")) {
                                InterfaceC50561OYr interfaceC50561OYr = c49121Ngz.A02;
                                C24750yX.A0G(interfaceC50561OYr, 0);
                                C48706NLt c48706NLt = C48706NLt.A08;
                                if (c48706NLt == null) {
                                    C18960nH.A0G("BwPExtUtil", "BwPContext is null!");
                                } else {
                                    FragmentActivity activity3 = interfaceC50561OYr.getActivity();
                                    if (activity3 != null) {
                                        NHA.A02(activity3, c48706NLt, true);
                                    }
                                }
                                C48706NLt c48706NLt2 = C48706NLt.A08;
                                if (c48706NLt2 != null && (c48008Mrz = c48706NLt2.A00) != null) {
                                    c48008Mrz.A02 = null;
                                    c48008Mrz.A00 = 0L;
                                    c48008Mrz.A01 = C0RG.A0N;
                                }
                                ((C47713Mmy) C273418w.A0D(c49121Ngz.A07)).A00 = 0;
                                Bundle bundle2 = c49121Ngz.A01;
                                InterfaceC50561OYr interfaceC50561OYr2 = c49121Ngz.A02;
                                C18O.A1K(bundle2, 0, interfaceC50561OYr2);
                                C48706NLt c48706NLt3 = C48706NLt.A08;
                                if (c48706NLt3 == null) {
                                    str = "BwPExtUtil";
                                    C18960nH.A0F(str, "BwPContext is null");
                                    return;
                                }
                                String str5 = c48706NLt3.A03.A03;
                                LVK lvkBKL2 = interfaceC50561OYr2.BKL();
                                if (lvkBKL2 == null || str5 == null || str5.length() == 0) {
                                    return;
                                }
                                lvkBKL2.A0C(str5);
                                jA0A = AbstractC22360AkL.A0A(bundle2.getString("ad_id"));
                                strA0s = bundle2.getString("iab_session_id", "");
                                mapA0w = AnonymousClass001.A0w();
                                String string4 = bundle2.getString("media_id", "");
                                mapA0w.put("pageLoadSource", "PAGE_LOAD_AFTER_REFRESH_ON_UNAUTH");
                                mapA0w.put("tokenSource", AbstractC47021Mao.A00(c48706NLt3.A00.A01));
                                mapA0w.put("is_organic", String.valueOf(c48706NLt3.A06));
                                mapA0w.put("media_id", string4);
                                NOT.A00().A09("PAGE_LOADED", strA0s, mapA0w, jA0A);
                                return;
                            }
                            if (!strValueOf2.equals("refresh_token")) {
                                C49121Ngz.A00(c49121Ngz, C0RG.A0C);
                            }
                            InterfaceC50561OYr interfaceC50561OYr3 = c49121Ngz.A02;
                            boolean z = c49121Ngz.A09;
                            C24750yX.A0G(interfaceC50561OYr3, 1);
                            String stringExtra5 = intent2.getStringExtra("access_token");
                            int intExtra2 = intent2.getIntExtra("expiry_time", 0);
                            if (z) {
                                stringExtra5 = intent2.getStringExtra("access_token");
                                intExtra2 = intent2.getIntExtra("access_token_expiry_time", 0);
                            }
                            C48706NLt c48706NLt4 = C48706NLt.A08;
                            str = "BwPExtUtil";
                            if (c48706NLt4 == null) {
                                C18960nH.A0G("BwPExtUtil", "BwPContext is null!");
                            } else {
                                C48008Mrz c48008Mrz2 = c48706NLt4.A00;
                                c48008Mrz2.A02 = stringExtra5;
                                c48008Mrz2.A00 = intExtra2;
                                c48008Mrz2.A01 = C0RG.A0N;
                                FragmentActivity activity4 = interfaceC50561OYr3.getActivity();
                                if (activity4 != null) {
                                    NHA.A02(activity4, c48706NLt4, false);
                                }
                            }
                            String stringExtra6 = intent2.getStringExtra("access_token");
                            str2 = "";
                            if (stringExtra6 == null) {
                                stringExtra6 = "";
                            }
                            int intExtra3 = intent2.getIntExtra("expiry_time", 0);
                            if (c49121Ngz.A09) {
                                String stringExtra7 = intent2.getStringExtra("access_token");
                                String str6 = stringExtra7 != null ? stringExtra7 : "";
                                intExtra3 = intent2.getIntExtra("access_token_expiry_time", 0);
                                stringExtra6 = str6;
                            }
                            C47713Mmy c47713Mmy = (C47713Mmy) C273418w.A0D(c49121Ngz.A07);
                            if (stringExtra6.length() > 0) {
                                if (intExtra3 < 0) {
                                    intExtra3 = 0;
                                }
                                if (intExtra3 > c47713Mmy.A00) {
                                    c47713Mmy.A00 = intExtra3;
                                }
                            }
                            Bundle bundle3 = c49121Ngz.A01;
                            String str7 = c49121Ngz.A08;
                            if (str7 != null) {
                                InterfaceC50561OYr interfaceC50561OYr4 = c49121Ngz.A02;
                                C24750yX.A0H(bundle3, 0, interfaceC50561OYr4);
                                C48706NLt c48706NLt5 = C48706NLt.A08;
                                if (c48706NLt5 != null) {
                                    String str8 = C48706NLt.A09;
                                    if (str8 == null || str8.length() == 0 || !c48706NLt5.A05(str8)) {
                                        str8 = c48706NLt5.A03.A03;
                                    }
                                    LVK lvkBKL3 = interfaceC50561OYr4.BKL();
                                    if (lvkBKL3 == null || str8 == null || str8.length() == 0) {
                                        return;
                                    }
                                    lvkBKL3.A0C(str8);
                                    Object obj2 = bundle3.get("ad_id");
                                    jA0A = (obj2 == null || (string = obj2.toString()) == null) ? 0L : Long.parseLong(string);
                                    strA0s = AbstractC93754aD.A0s(bundle3.get("iab_session_id"));
                                    if (strA0s == null) {
                                        strA0s = str2;
                                    }
                                    mapA0w = AnonymousClass001.A0w();
                                    String str9 = "new_token".equals(str7) ? "PAGE_LOAD_AFTER_AUTH_SUCCESS" : "PAGE_LOAD_AFTER_TOKEN_REFRESH";
                                    String strValueOf3 = String.valueOf(bundle3.get("media_id"));
                                    str2 = strValueOf3 != null ? strValueOf3 : "";
                                    mapA0w.put("pageLoadSource", str9);
                                    mapA0w.put("tokenSource", AbstractC47021Mao.A00(c48706NLt5.A00.A01));
                                    mapA0w.put("is_organic", String.valueOf(c48706NLt5.A06));
                                    mapA0w.put("media_id", str2);
                                    NOT.A00().A09("PAGE_LOADED", strA0s, mapA0w, jA0A);
                                    return;
                                }
                                C18960nH.A0F(str, "BwPContext is null");
                                return;
                            }
                        }
                        C24750yX.A0O("pageReloadReason");
                        break;
                    } else {
                        String stringExtra8 = intent2.getStringExtra("error");
                        C49121Ngz.A00(c49121Ngz, (C24750yX.areEqual(stringExtra8, "LOGIN_CANCELED_BY_USER") || (c49121Ngz.A09 && C24750yX.areEqual(stringExtra8, "LOGIN_CANCELLED_BY_USER"))) ? C0RG.A00 : C0RG.A01);
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 3:
                ActivityResult activityResult3 = (ActivityResult) obj;
                C24750yX.A0G(activityResult3, 0);
                Intent intent3 = activityResult3.A01;
                byte[] byteArrayExtra2 = intent3 != null ? intent3.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA") : null;
                if (activityResult3.A00 != -1 || byteArrayExtra2 == null) {
                    FBACPSecurityKeySignInActivity fBACPSecurityKeySignInActivity = (FBACPSecurityKeySignInActivity) this.A00;
                    if (intent3 == null || (byteArrayExtra = intent3.getByteArrayExtra("FIDO2_ERROR_EXTRA")) == null) {
                        FBACPSecurityKeySignInActivity.A1B(fBACPSecurityKeySignInActivity, null, null);
                        return;
                    }
                    AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) SafeParcelableSerializer.A00(AuthenticatorErrorResponse.CREATOR, byteArrayExtra);
                    C24750yX.A0C(authenticatorErrorResponse);
                    FBACPSecurityKeySignInActivity.A1B(fBACPSecurityKeySignInActivity, Integer.valueOf(authenticatorErrorResponse.A01.zzb), authenticatorErrorResponse.A02);
                    return;
                }
                PublicKeyCredential publicKeyCredential = (PublicKeyCredential) SafeParcelableSerializer.A00(PublicKeyCredential.CREATOR, byteArrayExtra2);
                C24750yX.A0C(publicKeyCredential);
                SafeParcelable safeParcelable = publicKeyCredential.A02;
                if (safeParcelable == null && (safeParcelable = publicKeyCredential.A01) == null && (safeParcelable = publicKeyCredential.A03) == null) {
                    throw AnonymousClass001.A0P("No response set.");
                }
                if (safeParcelable instanceof AuthenticatorErrorResponse) {
                    AuthenticatorErrorResponse authenticatorErrorResponse2 = (AuthenticatorErrorResponse) safeParcelable;
                    FBACPSecurityKeySignInActivity.A1B((FBACPSecurityKeySignInActivity) this.A00, Integer.valueOf(authenticatorErrorResponse2.A01.zzb), authenticatorErrorResponse2.A02);
                    return;
                } else {
                    if (safeParcelable instanceof AuthenticatorAssertionResponse) {
                        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
                        String strA03 = C24750yX.A03(FBACPSecurityKeySignInActivity.A1A((AuthenticatorAssertionResponse) safeParcelable));
                        Intent intentA03 = AbstractC76803hP.A03();
                        AbstractC21730s9.A00.A00(fbFragmentActivity, intentA03, -1);
                        intentA03.putExtra("extra_result_code", strA03);
                        fbFragmentActivity.finish();
                        return;
                    }
                    return;
                }
            case 4:
                ScreencastActivity screencastActivity = (ScreencastActivity) this.A00;
                ScreencastActivity.A1B(screencastActivity.A00, screencastActivity);
                return;
            case 5:
                ActivityResult activityResult4 = (ActivityResult) obj;
                ScreencastActivity screencastActivity2 = (ScreencastActivity) this.A00;
                MediaProjectionManager mediaProjectionManager = screencastActivity2.A00;
                C24750yX.A0F(activityResult4);
                ScreencastActivity.A1A(mediaProjectionManager, activityResult4, screencastActivity2);
                return;
            case 6:
                Boolean bool2 = (Boolean) obj;
                C24750yX.A0G(bool2, 0);
                boolean zBooleanValue = bool2.booleanValue();
                C51409Osh c51409Osh = (C51409Osh) this.A00;
                if (zBooleanValue) {
                    c51409Osh.A04 = false;
                    C51409Osh.A03(c51409Osh);
                    return;
                } else {
                    if (c51409Osh.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        c51409Osh.A04 = false;
                    } else {
                        c51409Osh.A04 = true;
                    }
                    C51409Osh.A02(c51409Osh);
                    return;
                }
            default:
                LLF llf = (LLF) this.A00;
                if (llf.isAdded() && !llf.getParentFragmentManager().A1S()) {
                    AbstractC22359AkK.A1D(llf, llf.getParentFragmentManager());
                }
                if (obj instanceof List) {
                    if (obj == null) {
                        obj = C17700kr.A00;
                    }
                } else if (obj instanceof Uri) {
                    obj = C24750yX.A07(obj);
                }
                Function1 function1 = llf.A00;
                if (function1 != null) {
                    function1.invoke(obj);
                    return;
                }
                return;
        }
        throw C0RU.createAndThrow();
    }
}
