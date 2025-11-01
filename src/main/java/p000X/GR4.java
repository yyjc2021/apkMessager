package p000X;

import android.net.Uri;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GR4 {
    public static final C32990Fgo A00(FON fon, BroadcastFlowIntentModel broadcastFlowIntentModel, Boolean bool) {
        Share share = ((FacebookStoryIntentModel) broadcastFlowIntentModel).A00;
        String str = share.A0B;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = share.A0G;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str3 = share.A0H;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = share.A0F;
        if (str4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FNT fntValueOf = FNT.valueOf(str4);
        C2N6.A07(fntValueOf, "sharingAudience");
        String str5 = share.A0I;
        String str6 = str5 != null ? str5 : "";
        C32990Fgo c32990Fgo = new C32990Fgo();
        c32990Fgo.A04 = str;
        c32990Fgo.A01 = fon;
        c32990Fgo.A02 = null;
        c32990Fgo.A03 = bool;
        c32990Fgo.A05 = str2;
        c32990Fgo.A06 = str3;
        C2N6.A07(fntValueOf, "sharingAudience");
        c32990Fgo.A00 = fntValueOf;
        c32990Fgo.A07 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32990Fgo;
    }

    public static final C32990Fgo A01(FON fon, Boolean bool) {
        FNT fnt = FNT.PRIVATE;
        Boolean boolA0K = AnonymousClass001.A0K();
        C32990Fgo c32990Fgo = new C32990Fgo();
        c32990Fgo.A04 = null;
        c32990Fgo.A01 = fon;
        c32990Fgo.A02 = boolA0K;
        c32990Fgo.A03 = bool;
        c32990Fgo.A05 = "";
        c32990Fgo.A06 = null;
        c32990Fgo.A00 = fnt;
        c32990Fgo.A07 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32990Fgo;
    }

    public static final boolean A02(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        if (!(broadcastFlowIntentModel instanceof FacebookStoryIntentModel)) {
            return false;
        }
        Share share = ((FacebookStoryIntentModel) broadcastFlowIntentModel).A00;
        return (share.A0B == null || share.A0G == null || share.A0F == null || share.A0I == null || share.A0E == null) ? false : true;
    }

    public static final boolean A03(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        String strA0o;
        String strA1A;
        InterfaceC22304AjR interfaceC22304AjR;
        if (!(broadcastFlowIntentModel instanceof ForwardIntentModel)) {
            return false;
        }
        Message message = ((ForwardIntentModel) broadcastFlowIntentModel).A00;
        C118265hN c118265hNBG0 = (message == null || (interfaceC22304AjR = message.A09) == null) ? null : interfaceC22304AjR.BG0();
        if (c118265hNBG0 != null) {
            strA0o = c118265hNBG0.A0o();
            if (strA0o != null) {
            }
            strA1A = AbstractC165607oQ.A1A(message.A1B, AbstractC93724aA.A00(282));
            if (strA1A == null && !strA1A.equals("")) {
                return Boolean.parseBoolean(strA1A);
            }
        }
        strA0o = "";
        if (!strA0o.equals("")) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0o);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                return (C0CU.A03(uriA04) && !C0CU.A06(uriA04)) || AbstractC17990lQ.A00(uriA04);
            }
            return false;
        }
        strA1A = AbstractC165607oQ.A1A(message.A1B, AbstractC93724aA.A00(282));
        return strA1A == null ? false : false;
    }
}
