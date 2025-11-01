package com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.messagecontent;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93764aE;
import p000X.C0X0;
import p000X.C178368a2;
import p000X.C178398a6;
import p000X.C178488aG;
import p000X.C178498aH;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C6ZT;
import p000X.C6ZV;
import p000X.C8a5;
import p000X.C9KY;
import p000X.EnumC182458iJ;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22325Ajm;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class PostSendFrictionMessageContentImplementation {
    public static final C8a5 A00(C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC165037nE interfaceC165037nE, InterfaceC22325Ajm interfaceC22325Ajm, C6ZT c6zt, C181488gO c181488gO, EnumC182458iJ enumC182458iJ, C6ZV c6zv, Capabilities capabilities) {
        SparseArray sparseArray;
        C24750yX.A0G(interfaceC22325Ajm, 2);
        AbstractC93764aE.A14(c181488gO, enumC182458iJ, capabilities);
        AbstractC165637oT.A1O(interfaceC165037nE, c0x0);
        AbstractC165617oR.A1V(abstractC90674Kz, 10, fbUserSession);
        C178398a6 c178398a6A05 = C8a5.A05(c41681s6);
        c178398a6A05.A2Q(fbUserSession);
        c178398a6A05.A2X(c181488gO);
        c178398a6A05.A2Y(enumC182458iJ);
        c178398a6A05.A2Z(capabilities);
        c178398a6A05.A2W(C178368a2.A06);
        C178498aH c178498aHA05 = C178488aG.A05(c41681s6);
        c178498aHA05.A2P(fbUserSession);
        C9KY c9ky = new C9KY();
        c9ky.A00 = fbUserSession;
        c9ky.A02 = c181488gO;
        c9ky.A01 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c178498aHA05.A2Q(c9ky);
        c178498aHA05.A2S(c181488gO);
        c178498aHA05.A2R(interfaceC22325Ajm);
        c178398a6A05.A2S(c178498aHA05.A2N());
        c178398a6A05.A2T(interfaceC187048r6);
        c178398a6A05.A2V(interfaceC22325Ajm);
        C8a5 c8a5 = c178398a6A05.A01;
        c8a5.A0K = c6zv;
        c8a5.A0G = c6zt;
        c178398a6A05.A2U(interfaceC165037nE);
        String str = c181488gO.A03.A1f;
        if (str == null) {
            sparseArray = null;
        } else {
            sparseArray = new SparseArray(1);
            sparseArray.put(R.id._name_removed__res_0x7f0b0df1, str);
        }
        c178398a6A05.A1S(sparseArray);
        c178398a6A05.A2P(c0x0);
        c178398a6A05.A2R(abstractC90674Kz);
        c178398a6A05.A2F(false);
        return c178398a6A05.A2N();
    }
}
