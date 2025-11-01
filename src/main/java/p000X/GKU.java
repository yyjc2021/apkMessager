package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GKU {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public Boolean A0B;

    public static CharSequence A00(Spanned spanned, ClickableSpan clickableSpan) {
        int spanStart = spanned.getSpanStart(clickableSpan);
        int spanEnd = spanned.getSpanEnd(clickableSpan);
        if (spanStart < 0 || spanEnd < 0) {
            return null;
        }
        return spanned.subSequence(spanStart, spanEnd);
    }

    public static void A01(Context context, Uri uri, FbUserSession fbUserSession, Message message, GKU gku, EnumC93794aH enumC93794aH, String str) throws NumberFormatException {
        ThreadKey threadKey;
        if (message == null || (threadKey = message.A0V) == null || !((C34411GQb) gku.A02.get()).A04(uri, fbUserSession, message, threadKey, str)) {
            ((C140926iV) gku.A07.get()).A0K(context, uri, fbUserSession, message, enumC93794aH);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(Context context, Spanned spanned, ClickableSpan clickableSpan, C0X0 c0x0, FbUserSession fbUserSession, C181488gO c181488gO, C135486Wt c135486Wt, EnumC93794aH enumC93794aH, String str) {
        GSX gsxA01;
        int i;
        int i2;
        C1518378o c1518378o = new C1518378o();
        Uri uriA02 = C0C4.A02(new C83953vD(C18N.A0I(this.A04), "SecureUriParser"), str);
        if (uriA02 != null) {
            CharSequence charSequenceA00 = A00(spanned, clickableSpan);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("messageLinkUri", uriA02);
            bundleA0G.putCharSequence("messageLinkText", charSequenceA00);
            c1518378o.A01 = bundleA0G;
            String schemeSpecificPart = uriA02.getSchemeSpecificPart();
            EnumC32458FLa enumC32458FLaA00 = EnumC32458FLa.A00.A00(uriA02);
            AbstractC33406Fp6 abstractC33406Fp6 = AbstractC33406Fp6.$redex_init_class;
            int iOrdinal = enumC32458FLaA00.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    if (charSequenceA00 != null) {
                        c1518378o.A02 = charSequenceA00.toString();
                    }
                    gsxA01 = GSX.A01();
                    gsxA01.A02 = 5;
                    i2 = 2132025813;
                } else if (iOrdinal == 2) {
                    c1518378o.A02 = ((A2L) this.A05.get()).A01(schemeSpecificPart);
                    if (((C34331dm) this.A01.get()).A03(fbUserSession, 29)) {
                        C1518378o.A00(GSX.A02(1), c1518378o, 2132025810);
                        C1518378o.A00(GSX.A02(2), c1518378o, 2132025815);
                        gsxA01 = GSX.A01();
                        i = 6;
                    }
                    C1518378o.A00(GSX.A02(0), c1518378o, 2132025811);
                    MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                    menuDialogFragmentA06.A02 = new C35103Gkd(context, c0x0, fbUserSession, this, c181488gO, c135486Wt, enumC93794aH);
                    if (C0A8.A01(c0x0)) {
                        menuDialogFragmentA06.A0x(c0x0, AbstractC93724aA.A00(1327));
                        return true;
                    }
                } else if (iOrdinal == 3) {
                    c1518378o.A02 = uriA02.toString();
                    gsxA01 = GSX.A01();
                    gsxA01.A02 = 4;
                    i2 = 2132025814;
                } else if (iOrdinal == 11) {
                    C18960nH.A0P("MessageTextLinkHandler", "Unknown link type for URLSpan '%s'", clickableSpan);
                }
                C1518378o.A00(gsxA01, c1518378o, i2);
                C1518378o.A00(GSX.A02(0), c1518378o, 2132025811);
                MenuDialogFragment menuDialogFragmentA062 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                menuDialogFragmentA062.A02 = new C35103Gkd(context, c0x0, fbUserSession, this, c181488gO, c135486Wt, enumC93794aH);
                if (C0A8.A01(c0x0)) {
                }
            } else {
                c1518378o.A02 = schemeSpecificPart;
                GSX gsxA012 = GSX.A01();
                gsxA012.A02 = 3;
                C1518378o.A00(gsxA012, c1518378o, 2132025812);
                gsxA01 = GSX.A01();
                i = 7;
            }
            gsxA01.A02 = i;
            i2 = 2132025682;
            C1518378o.A00(gsxA01, c1518378o, i2);
            C1518378o.A00(GSX.A02(0), c1518378o, 2132025811);
            MenuDialogFragment menuDialogFragmentA0622 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
            menuDialogFragmentA0622.A02 = new C35103Gkd(context, c0x0, fbUserSession, this, c181488gO, c135486Wt, enumC93794aH);
            if (C0A8.A01(c0x0)) {
            }
        }
        return false;
    }
}
