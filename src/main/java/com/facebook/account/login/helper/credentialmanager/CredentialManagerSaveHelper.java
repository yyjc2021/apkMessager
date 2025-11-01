package com.facebook.account.login.helper.credentialmanager;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C18N;
import p000X.C22613AoX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C44957LEe;
import p000X.C46786MPs;
import p000X.C46822MRm;
import p000X.ECG;
import p000X.InterfaceC09350Kg;
import p000X.L8B;
import p000X.L8C;
import p000X.LEX;
import p000X.LKK;
import p000X.LKX;
import p000X.LKd;
import p000X.MMD;
import p000X.MTF;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class CredentialManagerSaveHelper {
    public Context A00;
    public C46786MPs A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:113:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(CredentialManagerSaveHelper credentialManagerSaveHelper, FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        if (C22613AoX.A03(8, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(credentialManagerSaveHelper, interfaceC09350Kg, 8);
            }
        }
        Object objCreateCredential = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objCreateCredential);
                Context context = credentialManagerSaveHelper.A00;
                C24750yX.A0G(context, 0);
                LEX lex = new LEX(context);
                ((C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03)).A01("save_attempted");
                C24750yX.A0H(str, 1, str2);
                C46822MRm c46822MRm = new C46822MRm();
                c46822MRm.A01 = str;
                c46822MRm.A00 = null;
                c46822MRm.A02 = SignInWithGoogleFetchHelper.PROVIDER_CLASS;
                if (str.length() <= 0) {
                    throw AnonymousClass001.A0L("userId should not be empty");
                }
                Bundle bundleA07 = ECG.A07();
                bundleA07.putString("androidx.credentials.BUNDLE_KEY_ID", str);
                bundleA07.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str2);
                Bundle bundleA0G = C18N.A0G();
                LKK lkk = new LKK();
                lkk.A03 = "android.credentials.TYPE_PASSWORD_CREDENTIAL";
                ((MTF) lkk).A01 = bundleA07;
                ((MTF) lkk).A00 = bundleA0G;
                lkk.A02 = c46822MRm;
                bundleA07.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
                bundleA07.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
                bundleA0G.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lkk.A00 = str;
                lkk.A01 = str2;
                if (str2.length() <= 0) {
                    throw AnonymousClass001.A0L("password should not be empty");
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C22613AoX.A01(credentialManagerSaveHelper, fbUserSession, c22613AoX, 1);
                objCreateCredential = lex.createCredential(context, lkk, c22613AoX);
                if (objCreateCredential == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                credentialManagerSaveHelper = (CredentialManagerSaveHelper) c22613AoX.A01;
                C0AX.A01(objCreateCredential);
            }
            C24750yX.A0K(objCreateCredential, "null cannot be cast to non-null type androidx.credentials.CreatePasswordResponse");
            ((C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03)).A01(AbstractC36434HSp.A00(397));
            L8B l8b = (L8B) C273418w.A0D(credentialManagerSaveHelper.A02);
            Integer num = C0RG.A0D;
            Integer num2 = C0RG.A01;
            L8B.A00(L8C.A03, l8b, num, num2, num2, C0RG.A15);
            C44957LEe c44957LEe = (C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03);
            AbstractC93744aC.A0O(c44957LEe.A01).flowEndSuccess(c44957LEe.A00);
            c44957LEe.A00 = 0L;
        } catch (MMD e) {
            ((C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03)).A01("save_failed");
            L8B l8b2 = (L8B) C273418w.A0D(credentialManagerSaveHelper.A02);
            String message = e.getMessage();
            Integer num3 = C0RG.A0E;
            Integer num4 = C0RG.A01;
            L8B.A01(L8C.A03, l8b2, num3, num4, num4, C0RG.A15, null, message, null);
            C44957LEe c44957LEe2 = (C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03);
            boolean z = e instanceof LKX;
            String str3 = z ? ((LKX) e).type : e instanceof LKd ? ((LKd) e).type : e.type;
            String message2 = e.getMessage();
            C24750yX.A0G(str3, 1);
            AbstractC93744aC.A0O(c44957LEe2.A01).flowMarkError(c44957LEe2.A00, str3, message2);
            ((C44957LEe) C273418w.A0D(credentialManagerSaveHelper.A03)).A02(z ? ((LKX) e).type : e instanceof LKd ? ((LKd) e).type : e.type, e.getMessage());
        }
        return C0Es.A00;
    }
}
