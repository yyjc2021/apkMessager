package com.facebook.messaging.aibot.botpicker.ugcbot.voice;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import p000X.AbstractC1519679d;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26261CaW;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BFC;
import p000X.BSQ;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C27855DAk;
import p000X.C29683Dwc;
import p000X.C29962E3d;
import p000X.C42811uK;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.D4F;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class VoicePreviewPlayer {
    public Context A00;
    public FbUserSession A01;
    public D4F A02;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(BSQ bsq, String str, InterfaceC09350Kg interfaceC09350Kg) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C22712AqD c22712AqD;
        VoicePreviewPlayer voicePreviewPlayer;
        Object objA0u;
        AbstractC1519679d abstractC1519679d;
        HT4 ht4;
        String strA0t;
        C42811uK c42811uKA0w;
        if (C22712AqD.A02(8, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 8);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            FbUserSession fbUserSession = this.A01;
            C27855DAk.A00(400896933);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            String str2 = bsq.A03;
            C24750yX.A0G(str2, 0);
            graphQlQueryParamSetA0U.A06("voice_id", str2);
            String str3 = bsq.A00;
            C24750yX.A0G(str3, 0);
            graphQlQueryParamSetA0U.A06("voice_intensity", str3);
            String str4 = bsq.A02;
            C24750yX.A0G(str4, 0);
            graphQlQueryParamSetA0U.A06("voice_sentiment", str4);
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("persona_id", str);
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BFC.class, null, "UGCVoiceSampleAudioUrlQuery", null, "fbandroid", null, 36068760, 0, 2898229701L, 2898229701L, false, true)));
                c22712AqD.A01 = this;
                c22712AqD.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c22712AqD);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                voicePreviewPlayer = this;
            } catch (Throwable th) {
                th = th;
                voicePreviewPlayer = this;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) != null) {
                }
                if (objA0u instanceof C0AK) {
                }
                abstractC1519679d = (AbstractC1519679d) objA0u;
                if (abstractC1519679d != null) {
                    c22712AqD.A01 = voicePreviewPlayer;
                    c22712AqD.A02 = strA0t;
                    c22712AqD.A03 = c22712AqD;
                    c22712AqD.A00 = 2;
                    c42811uKA0w = AbstractC22360AkL.A0w(c22712AqD);
                    C27855DAk.A02("play_voice_from_url_start", 400896933);
                    voicePreviewPlayer.A02.A01(strA0t, C29683Dwc.A01(c42811uKA0w, 41));
                    c42811uKA0w.BUr(C29962E3d.A00(voicePreviewPlayer, 19));
                    if (c42811uKA0w.A0F() == c0ay) {
                    }
                }
                return C0Es.A00;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            voicePreviewPlayer = (VoicePreviewPlayer) c22712AqD.A01;
            try {
                C0AX.A01(objA00);
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) != null) {
                }
                if (objA0u instanceof C0AK) {
                }
                abstractC1519679d = (AbstractC1519679d) objA0u;
                if (abstractC1519679d != null) {
                }
                return C0Es.A00;
            }
        }
        objA0u = (GraphQLResult) objA00;
        if (C0AW.A00(objA0u) != null) {
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 0);
            AbstractC26261CaW.A00(num, 400896933);
            C18960nH.A0N("VoicePreviewPlayer", "Failed to generate preview url", "");
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (strA0t = ht4.A0t(812101660)) != null) {
            c22712AqD.A01 = voicePreviewPlayer;
            c22712AqD.A02 = strA0t;
            c22712AqD.A03 = c22712AqD;
            c22712AqD.A00 = 2;
            c42811uKA0w = AbstractC22360AkL.A0w(c22712AqD);
            C27855DAk.A02("play_voice_from_url_start", 400896933);
            voicePreviewPlayer.A02.A01(strA0t, C29683Dwc.A01(c42811uKA0w, 41));
            c42811uKA0w.BUr(C29962E3d.A00(voicePreviewPlayer, 19));
            if (c42811uKA0w.A0F() == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}
