package p000X;

import android.net.Uri;
import android.text.Spannable;
import android.text.style.URLSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.json.JSONException;

/* renamed from: X.EGf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30277EGf {
    public static final C30277EGf A00 = new C30277EGf();

    public static final String A00(FbUserSession fbUserSession, Message message, String str, boolean z) {
        ThreadKey threadKey;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (str != null) {
            boolean zA00 = false;
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    zA00 = AbstractC30258EFl.A00(uriA04);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            arrayListA0t.add(zA00 ? FNB.A0P : FNB.A0g);
        }
        if (z) {
            arrayListA0t.add(FNB.A0N);
        }
        if (arrayListA0t.isEmpty()) {
            return null;
        }
        C5QY c5qy = new C5QY();
        C273418w c273418wA00 = C273518x.A00(32873);
        if (message != null && (threadKey = message.A0V) != null && threadKey.A13() && fbUserSession != null && C82883ss.A00((C82883ss) C273418w.A0D(c273418wA00), message) == C4DA.PHOTOS) {
            C0Js c0JsA0G = ECI.A0G();
            EZN ezn = new EZN();
            ezn.A07(AbstractC93724aA.A00(1022), Long.valueOf(AbstractC93734aB.A07(c0JsA0G.now())));
            EZP ezp = new EZP(ezn, AbstractC93724aA.A00(918));
            EZO ezo = new EZO();
            ezo.A03(PiB.A0E, "product_type");
            try {
                ezo.A00.put("product_extras", ezp.A00);
            } catch (JSONException unused2) {
            }
            try {
                AbstractC93734aB.A1O(c5qy, ezo.A00, "product_params");
            } catch (JSONException unused3) {
            }
        }
        C5QZ c5qz = new C5QZ();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) arrayListA0t);
        C24750yX.A0C(immutableListCopyOf);
        return EEM.A00(c5qz, c5qy, immutableListCopyOf).A01.toString();
    }

    public static final String A01(String str) {
        if (str != null && str.length() != 0) {
            Spannable spannableA05 = ECH.A05(str);
            C24750yX.A0C(spannableA05);
            C272118f.A01(66526);
            C8Vw.A00(spannableA05, null, null, null, 1);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableA05.getSpans(0, spannableA05.length(), URLSpan.class);
            if (uRLSpanArr == null) {
                C24750yX.A0F(uRLSpanArr);
            }
            if (uRLSpanArr.length != 0) {
                return uRLSpanArr[0].getURL();
            }
        }
        return null;
    }

    public final String A02(FbUserSession fbUserSession, Message message) {
        String strA01;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (c118285hPA11 = c118275hOA0y.A11()) == null || (strA01 = c118285hPA11.A0t(1852205030)) == null) {
            strA01 = A01(AbstractC93734aB.A13(message));
        }
        return A00(fbUserSession, message, strA01, true);
    }
}
