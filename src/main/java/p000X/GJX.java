package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.ratelimit.common.data.ForwardRateLimitInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GJX {
    public static void A00(Context context, CxC cxC, int i) {
        CharSequence text = context.getText(i);
        C24750yX.A0C(text);
        cxC.A03 = text;
        cxC.A02 = context.getText(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final InterfaceC165347no A01(Context context, FbUserSession fbUserSession, C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, HR3 hr3, ForwardRateLimitInfo forwardRateLimitInfo, C34429GRe c34429GRe, MigColorScheme migColorScheme, User user, String str, boolean z) {
        S2B gwI;
        CharSequence charSequenceA0f;
        String str2;
        int i;
        int i2;
        C24750yX.A0G(hr3, 1);
        AbstractC22360AkL.A1P(str, broadcastFlowMnetItem);
        AbstractC165617oR.A1V(migColorScheme, 9, c34429GRe);
        C24750yX.A0G(fbUserSession, 16);
        CxC cxC = (CxC) AbstractC272018e.A05(82015);
        C27539Cwv c27539Cwv = (C27539Cwv) AbstractC272018e.A05(82016);
        AbstractC272018e.A05(148026);
        switch (sendState.ordinal()) {
            case 1:
                A00(context, cxC, 2132032848);
                cxC.A05 = false;
                cxC.A01 = migColorScheme;
                return cxC.A00();
            case 2:
                CharSequence text = context.getText(z ? 2132024414 : 2132032848);
                C24750yX.A0F(text);
                if (threadSummary == null || (str2 = threadSummary.A1s) == null) {
                    charSequenceA0f = text;
                } else {
                    charSequenceA0f = C18O.A0f(context, str2, z ? 2132024415 : 2132032849);
                    C24750yX.A0F(charSequenceA0f);
                }
                cxC.A04 = StringFormatUtil.formatStrLocaleSafe("send:%s", threadKey.A06.toString());
                C24750yX.A0G(text, 0);
                cxC.A03 = text;
                cxC.A02 = charSequenceA0f;
                cxC.A00 = new GwF(c1cr, threadKey, threadSummary, broadcastFlowMnetItem, sendState, hr3, user, str);
                cxC.A01 = migColorScheme;
                return cxC.A00();
            case 3:
                CharSequence text2 = context.getText(2132019627);
                C24750yX.A0C(text2);
                cxC.A03 = text2;
                charSequenceA0f = context.getText(2132019627);
                cxC.A02 = charSequenceA0f;
                cxC.A00 = new GwF(c1cr, threadKey, threadSummary, broadcastFlowMnetItem, sendState, hr3, user, str);
                cxC.A01 = migColorScheme;
                return cxC.A00();
            case 4:
                i = 2132019653;
                c27539Cwv.A02 = context.getText(i);
                c27539Cwv.A03 = false;
                c27539Cwv.A01 = migColorScheme;
                return c27539Cwv.A00();
            case 5:
                c27539Cwv.A02 = context.getText(2132019733);
                i2 = 11;
                c27539Cwv.A00 = new GwI(hr3, threadKey, i2);
                c27539Cwv.A01 = migColorScheme;
                return c27539Cwv.A00();
            case 6:
                c27539Cwv.A02 = context.getText(2132034824);
                i2 = 12;
                c27539Cwv.A00 = new GwI(hr3, threadKey, i2);
                c27539Cwv.A01 = migColorScheme;
                return c27539Cwv.A00();
            case 7:
                C24750yX.A0C(C18O.A0f(context, threadSummary == null ? "" : threadSummary.A1s, 2132035264));
                C24750yX.A0J(c27539Cwv, cxC);
                if (C18N.A1X(ECG.A0d(68201), 36323002280922847L)) {
                    CharSequence text3 = context.getText(z ? 2132024484 : 2132032901);
                    C24750yX.A0C(text3);
                    cxC.A03 = text3;
                    cxC.A05 = false;
                    cxC.A01 = migColorScheme;
                    return cxC.A00();
                }
                if (z) {
                    i = 2132024484;
                }
                c27539Cwv.A02 = context.getText(i);
                c27539Cwv.A03 = false;
                c27539Cwv.A01 = migColorScheme;
                return c27539Cwv.A00();
            case 8:
                A00(context, cxC, 2132029579);
                gwI = new Gw6(8, threadKey, user, hr3);
                cxC.A00 = gwI;
                cxC.A01 = migColorScheme;
                return cxC.A00();
            case 9:
            case 15:
                if (forwardRateLimitInfo == null) {
                    AbstractC272018e.A05(68344);
                    if (new C8V5(fbUserSession, context).A00()) {
                        A00(context, cxC, 2132032848);
                        cxC.A05 = false;
                        gwI = new GwI(context, fbUserSession, 13);
                    }
                    A00(context, cxC, 2132032848);
                    cxC.A05 = false;
                    cxC.A01 = migColorScheme;
                    return cxC.A00();
                }
                A00(context, cxC, 2132032848);
                cxC.A05 = false;
                gwI = new GwE(4, migColorScheme, forwardRateLimitInfo, C273318u.A00(99925), context, fbUserSession, threadKey);
                cxC.A00 = gwI;
                cxC.A01 = migColorScheme;
                return cxC.A00();
            case 10:
                A00(context, cxC, 2132032848);
                gwI = new Gw6(9, context, fbUserSession, migColorScheme);
                cxC.A00 = gwI;
                cxC.A01 = migColorScheme;
                return cxC.A00();
            case 11:
            case 12:
            case 13:
            default:
                throw C18O.A0W("Invalid SendState ", sendState.name());
            case 14:
                i = 2132024544;
                c27539Cwv.A02 = context.getText(i);
                c27539Cwv.A03 = false;
                c27539Cwv.A01 = migColorScheme;
                return c27539Cwv.A00();
            case 16:
                C0CX c0cx = C0CW.A01;
                Object obj = c0cx.A00(user).A00(C35910H7a.A00).A00;
                String str3 = (String) (obj != null ? obj : null);
                if (str3 == null) {
                    Object obj2 = c0cx.A00(threadSummary).A00(ECW.A01(HL0.A00, 52)).A00;
                    str3 = (String) (obj2 != null ? obj2 : "");
                }
                A00(context, cxC, 2132032848);
                cxC.A05 = false;
                cxC.A00 = new Gw8(context, fbUserSession, c34429GRe, migColorScheme, str3);
                cxC.A01 = migColorScheme;
                return cxC.A00();
        }
    }
}
