package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.xma.standarddxma.plugins.bodyextra.StandardDxmaBodyExtraImplementation;
import redex.C$StoreFenceHelper;

/* renamed from: X.9ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203439ko {
    public static StandardDxmaBodyExtraImplementation A00(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO) {
        C24750yX.A0J(c181488gO, fbUserSession);
        StandardDxmaBodyExtraImplementation standardDxmaBodyExtraImplementation = new StandardDxmaBodyExtraImplementation();
        standardDxmaBodyExtraImplementation.A01 = interfaceC22305AjS;
        standardDxmaBodyExtraImplementation.A02 = c181488gO;
        standardDxmaBodyExtraImplementation.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return standardDxmaBodyExtraImplementation;
    }
}
