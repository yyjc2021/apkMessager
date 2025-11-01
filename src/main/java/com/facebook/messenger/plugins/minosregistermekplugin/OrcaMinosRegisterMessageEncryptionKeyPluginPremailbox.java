package com.facebook.messenger.plugins.minosregistermekplugin;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.messenger.plugins.minosregistermekplugin.OrcaMinosRegisterMessageEncryptionKeyPluginCallbacks;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C06T;
import p000X.C18M;
import p000X.C18N;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C48346Mzj;
import p000X.C48435N5a;
import p000X.C49423Nnq;
import p000X.C58472je;
import p000X.C99824lL;
import p000X.LEQ;
import p000X.LF8;

/* loaded from: classes9.dex */
public final class OrcaMinosRegisterMessageEncryptionKeyPluginPremailbox extends Premailbox {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrcaMinosRegisterMessageEncryptionKeyPluginPremailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(messengerSessionedMCPContext);
        C24750yX.A0G(messengerSessionedMCPContext, 1);
    }

    @Override // com.facebook.messenger.plugins.minosregistermekplugin.Premailbox
    /* renamed from: OrcaMinosRegisterMessageEncryptionKeyPluginPremailboxExtensionsDestroy */
    public void mo176x28a7c355() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    @Override // com.facebook.messenger.plugins.minosregistermekplugin.Premailbox
    /* renamed from: OrcaMinosRegisterMessageEncryptionKeyPlugin_MinosRegisterMessageEncryptionKey */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo177xef7645af(String str, String str2, String str3, Number number, String str4, String str5, String str6, List list, List list2, List list3, Number number2, boolean z, long j, OrcaMinosRegisterMessageEncryptionKeyPluginCallbacks.MinosRegisterMessageEncryptionKeyCallback minosRegisterMessageEncryptionKeyCallback) throws Exception {
        String strA0v;
        boolean z2;
        AnonymousClass067 anonymousClass067;
        boolean z3;
        boolean z4;
        String str7;
        boolean zA0V = C24750yX.A0V(str, str2);
        AbstractC22361AkM.A0z(2, str3, list, list2);
        AbstractC93744aC.A1L(list3, 9, number2);
        C24750yX.A0G(minosRegisterMessageEncryptionKeyCallback, 13);
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        C1OB c1obA0M = AbstractC22353AkE.A0M(this.mAppContext.fbUserSession);
        quickPerformanceLoggerA0m.markerPoint(637739903, number2.intValue(), "register_mek_start");
        C48346Mzj c48346Mzj = new C48346Mzj(minosRegisterMessageEncryptionKeyCallback, quickPerformanceLoggerA0m, number2);
        AnonymousClass067 anonymousClass0672 = null;
        C06T c06tA02 = null;
        AnonymousClass067 anonymousClass0673 = null;
        C06T c06tA022 = null;
        int size = list3.size();
        int size2 = list.size();
        int size3 = list2.size();
        if (size != 0 && size == size3 && size == size2) {
            boolean zA1S = AnonymousClass001.A1S(number);
            if (str4 == null || str5 == null) {
                z2 = false;
                int iIntValue = number2.intValue();
                if (zA1S == z2) {
                    if (number != null) {
                        quickPerformanceLoggerA0m.markerPoint(637739903, iIntValue, "mek_register_using_minos_sender_keys");
                        anonymousClass067 = GraphQlCallInput.A02;
                        anonymousClass0673 = anonymousClass067;
                        String string = number.toString();
                        C24750yX.A0G(string, 0);
                        c06tA022 = anonymousClass067.A02();
                        C06T.A00(c06tA022, string, "epoch_fbid");
                        z4 = true;
                        z3 = false;
                    } else {
                        quickPerformanceLoggerA0m.markerPoint(637739903, iIntValue, "mek_register_using_transport_keys");
                        anonymousClass067 = GraphQlCallInput.A02;
                        anonymousClass0672 = anonymousClass067;
                        c06tA02 = anonymousClass067.A02();
                        C06T.A00(c06tA02, str6, "signing_pub_key_base64");
                        C06T.A00(c06tA02, str4, "ephemeral_hpke_pub_key_base64");
                        C06T.A00(c06tA02, str5, "ephemeral_key_signature_base64");
                        z3 = true;
                        z4 = false;
                    }
                    C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "act_thread_id");
                    C06T.A00(c06tA0Q, str, "mek_id_base64");
                    C06T.A00(c06tA0Q, str3, "mek_roster_base64");
                    if (z4) {
                        if (c06tA022 == null) {
                            c06tA022 = anonymousClass0673.A02();
                        }
                        c06tA0Q.A0I(c06tA022, "minos_sender");
                    }
                    if (z3) {
                        if (c06tA02 == null) {
                            c06tA02 = anonymousClass0672.A02();
                        }
                        c06tA0Q.A0I(c06tA02, "transport_sender");
                    }
                    C06T.A00(c06tA0Q, Integer.valueOf((int) j), "mek_encryption_version");
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (int i = 0; i < size; i++) {
                        String string2 = list.get(i).toString();
                        String strA0w = C18N.A0w(list3, i);
                        String string3 = list2.get(i).toString();
                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(160);
                        C24750yX.A0G(string3, 0);
                        c58472jeA0H.A0A("mailbox_key_fbid", string3);
                        C24750yX.A0G(string2, 0);
                        c58472jeA0H.A0A("participant_id", string2);
                        C24750yX.A0G(strA0w, 0);
                        c58472jeA0H.A0A("encrypted_mek_base64", strA0w);
                        c58472jeA0H.A0A("mailbox_key_base64", "dummyMailboxKey");
                        arrayListA0t.add(c58472jeA0H);
                    }
                    int iIntValue2 = number2.intValue();
                    if (z) {
                        quickPerformanceLoggerA0m.markerPoint(637739903, iIntValue2, "mek_register_using_hardcoded_keys");
                        str7 = "HARDCODED_MAILBOX_KEYS";
                    } else {
                        quickPerformanceLoggerA0m.markerPoint(637739903, iIntValue2, "mek_register_using_real_keys");
                        str7 = "REAL_MAILBOX_KEYS";
                    }
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(161);
                    AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H2, "mek_info");
                    c58472jeA0H2.A0B("mek_envelopes", arrayListA0t);
                    String string4 = number2.toString();
                    String strA00 = C18M.A00(2073);
                    C24750yX.A0G(string4, 0);
                    c58472jeA0H2.A0A(strA00, string4);
                    c58472jeA0H2.A0A(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, str7);
                    try {
                        Object objA0n = AbstractC93754aD.A0n(C48435N5a.class);
                        C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.minos_sdk.graphql.MinosRegisterMessageEncryptionKeyMutationMutation.BuilderForInput");
                        C49423Nnq c49423Nnq = (C49423Nnq) objA0n;
                        c49423Nnq.A01.A01(c58472jeA0H2, "input");
                        C99824lL c99824lLA00 = C49423Nnq.A00(c49423Nnq);
                        quickPerformanceLoggerA0m.markerPoint(637739903, number2.intValue(), "mek_register_graphql_request_start");
                        c1obA0M.ASb(new LEQ(0, quickPerformanceLoggerA0m, c48346Mzj, number2), new LF8(0, c48346Mzj, number2, quickPerformanceLoggerA0m), c99824lLA00);
                        return zA0V;
                    } catch (Exception e) {
                        if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                            throw AnonymousClass001.A0U(e);
                        }
                        throw e;
                    }
                }
                quickPerformanceLoggerA0m.markerPoint(637739903, iIntValue, "mek_register_failure_invalid_minos_sender_or_transport_sender");
                strA0v = AbstractC93744aC.A0v("Invalid minos or transport keys. Minos keys present: %s, Transport keys present: %s", Arrays.copyOf(new Object[]{zA1S ? "YES" : "NO", z2 ? "YES" : "NO"}, 2));
            } else {
                z2 = true;
                if (str6 == null) {
                }
                int iIntValue3 = number2.intValue();
                if (zA1S == z2) {
                }
            }
        } else {
            quickPerformanceLoggerA0m.markerPoint(637739903, number2.intValue(), "mek_register_failure_invalid_minos_receipients");
            strA0v = "recipient fbids, mailbox public keys fbids, and encrypted MEKs must be the same length";
        }
        c48346Mzj.A00(strA0v, -3);
        return zA0V;
    }
}
