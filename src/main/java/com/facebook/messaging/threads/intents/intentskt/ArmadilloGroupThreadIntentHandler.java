package com.facebook.messaging.threads.intents.intentskt;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC165597oP;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC44809L6o;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18960nH;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29053DmF;
import p000X.EnumC28021Bz;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class ArmadilloGroupThreadIntentHandler {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, Uri uri, FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        Context context2 = context;
        AnonymousClass473 anonymousClass473 = fbUserSession;
        Uri uri2 = uri;
        if (C22712AqD.A02(25, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 25);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0H("ArmadilloGroupThreadIntentHandler", "Failed to open group thread from QP", e);
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            C273418w c273418wA00 = C273318u.A00(66726);
            String queryParameter = uri2.getQueryParameter(AbstractC44809L6o.A00(70));
            if (queryParameter != null && queryParameter.length() != 0) {
                AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
                C29053DmF c29053DmFA01 = C29053DmF.A01(c273418wA00, anonymousClass473, queryParameter, null, 36);
                C22712AqD.A00(context2, anonymousClass473, uri2, c22712AqD, 1);
                objA00 = AbstractC42681u7.A00(c22712AqD, abstractC63382trA14, c29053DmFA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            return C0Es.A00;
        }
        uri2 = (Uri) c22712AqD.A03;
        anonymousClass473 = (AnonymousClass473) c22712AqD.A02;
        context2 = (Context) c22712AqD.A01;
        C0AX.A01(objA00);
        ImmutableList immutableList = (ImmutableList) objA00;
        String queryParameter2 = uri2.getQueryParameter(AbstractC165597oP.A00(740));
        AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) AbstractC29061Hl.A06(anonymousClass473, 82943);
        C24750yX.A0F(immutableList);
        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A22;
        c22712AqD.A01 = null;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 2;
        if (advancedCryptoThreadOpener.A03(context2, enumC28021Bz, immutableList, queryParameter2, c22712AqD) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
