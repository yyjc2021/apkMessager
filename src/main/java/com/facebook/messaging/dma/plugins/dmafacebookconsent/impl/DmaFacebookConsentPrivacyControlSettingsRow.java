package com.facebook.messaging.dma.plugins.dmafacebookconsent.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C124645tt;
import p000X.C18960nH;
import p000X.C22613AoX;
import p000X.C273418w;
import p000X.C29054DmG;
import p000X.C2C2;
import p000X.C2S9;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC36308HNj;
import p000X.RunnableC28596DdO;

/* loaded from: classes6.dex */
public final class DmaFacebookConsentPrivacyControlSettingsRow {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public InterfaceC36308HNj A04;
    public boolean A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.473] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, DmaFacebookConsentPrivacyControlSettingsRow dmaFacebookConsentPrivacyControlSettingsRow, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        FbUserSession fbUserSession2;
        boolean z;
        if (C22613AoX.A03(46, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(dmaFacebookConsentPrivacyControlSettingsRow, interfaceC09350Kg, 46);
            }
        }
        Object objA01 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            Object objA06 = AbstractC29061Hl.A06(fbUserSession, 82333);
            C22613AoX.A01(dmaFacebookConsentPrivacyControlSettingsRow, fbUserSession, c22613AoXA00, 1);
            objA01 = C29054DmG.A01(objA06, c22613AoXA00, AbstractC22353AkE.A14(), 3);
            fbUserSession2 = fbUserSession;
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                dmaFacebookConsentPrivacyControlSettingsRow = (DmaFacebookConsentPrivacyControlSettingsRow) c22613AoXA00.A01;
                C0AX.A01(objA01);
                z = ((C124645tt) objA01).A00;
                if (dmaFacebookConsentPrivacyControlSettingsRow.A05 != z) {
                    dmaFacebookConsentPrivacyControlSettingsRow.A05 = z;
                    C273418w.A07(dmaFacebookConsentPrivacyControlSettingsRow.A02).A06(new RunnableC28596DdO(dmaFacebookConsentPrivacyControlSettingsRow));
                }
                return C0Es.A00;
            }
            ?? r7 = (AnonymousClass473) c22613AoXA00.A02;
            dmaFacebookConsentPrivacyControlSettingsRow = (DmaFacebookConsentPrivacyControlSettingsRow) c22613AoXA00.A01;
            C0AX.A01(objA01);
            fbUserSession2 = r7;
        }
        if (!AnonymousClass001.A1U(objA01)) {
            C18960nH.A0E("DmaFacebookConsentPrivacyControlSettingsRow", "Failed to fetch data combination consent state from server");
            return C0Es.A00;
        }
        MailboxFutureImpl mailboxFutureImplA03 = ((C2S9) AbstractC29061Hl.A06(fbUserSession2, 65705)).A03(null, "is_user_consented_to_data_combination", false);
        C22613AoX.A01(dmaFacebookConsentPrivacyControlSettingsRow, null, c22613AoXA00, 2);
        objA01 = C2C2.A00(mailboxFutureImplA03, c22613AoXA00);
        if (objA01 == c0ay) {
            return c0ay;
        }
        z = ((C124645tt) objA01).A00;
        if (dmaFacebookConsentPrivacyControlSettingsRow.A05 != z) {
        }
        return C0Es.A00;
    }
}
