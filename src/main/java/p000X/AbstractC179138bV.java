package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.threadview.model.mustache.MustacheActionMetadata;

/* renamed from: X.8bV */
/* loaded from: classes5.dex */
public abstract class AbstractC179138bV {
    public static final boolean A00(FbUserSession fbUserSession, C181488gO c181488gO) {
        String str;
        String str2;
        String strA0t;
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C118275hO c118275hOAzx;
        C24750yX.A0G(c181488gO, 0);
        C24750yX.A0G(fbUserSession, 1);
        Message message = c181488gO.A03;
        C58462jc c58462jcA0x = (message == null || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOAzx = c118265hNBG0.Azx()) == null) ? null : c118275hOAzx.A0x();
        EnumC179148bW enumC179148bWA00 = null;
        if (c58462jcA0x != null && (strA0t = c58462jcA0x.A0t(-1342911918)) != null) {
            enumC179148bWA00 = AbstractC203389kh.A00(EnumC179148bW.A06, strA0t);
        }
        boolean z = enumC179148bWA00 == EnumC179148bW.A02;
        MustacheActionMetadata mustacheActionMetadata = message.A0u;
        if (!z) {
            return !(mustacheActionMetadata == null || (str = mustacheActionMetadata.A01) == null || str.length() == 0);
        }
        if (mustacheActionMetadata != null && (str2 = mustacheActionMetadata.A01) != null && str2.length() != 0) {
            C272118f.A01(148063);
            if (C18N.A1X(C1CO.A03(), 72340752641890128L)) {
                return true;
            }
        }
        return false;
    }
}
