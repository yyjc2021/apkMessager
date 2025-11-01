package com.facebook.messaging.xma.template.plugins.core.media.dxmalive;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AL7;
import p000X.AL8;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC474926y;
import p000X.AnonymousClass273;
import p000X.C0RG;
import p000X.C118275hO;
import p000X.C119085j7;
import p000X.C138736ef;
import p000X.C181488gO;
import p000X.C18O;
import p000X.C18P;
import p000X.C196179Mm;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C273418w;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C84Y;
import p000X.C84Z;
import p000X.C85Z;
import p000X.C9L7;
import p000X.EnumC45451zD;
import p000X.EnumC49622Gn;
import p000X.InterfaceC22305AjS;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class DxmaLiveMedia {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC22305AjS A02;
    public C181488gO A03;
    public Float A04;

    public final C26T A00(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C26u c26uA01;
        C1GB c1gb;
        C119085j7 c119085j7A0y;
        String strA15;
        C196179Mm c196179Mm;
        C138736ef c138736efAyI = this.A02.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) == null) {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0T();
            c26uA01.A2V();
            c26uA01.A2U();
            AbstractC165617oR.A1D(c26uA01, EnumC45451zD.A04);
            c26uA01.A15(migColorScheme.Az7());
            AL7 al7 = new AL7(migColorScheme);
            AL8 al8 = new AL8(c41681s6);
            C118275hO c118275hOAzx = this.A02.Azx();
            boolean zAreEqual = C24750yX.areEqual(c118275hOAzx != null ? c118275hOAzx.A12() : null, "DXMA_LIVE_ENDED");
            C18P.A1I(al7, al8);
            C9L7 c9l7 = new C9L7();
            c9l7.A01 = al7;
            c9l7.A02 = al8;
            c9l7.A03 = zAreEqual;
            c9l7.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gb = c9l7;
        } else {
            int iA04 = AbstractC165607oQ.A04(c119085j7A0y);
            Integer numValueOf = Integer.valueOf(iA04);
            int iA05 = AbstractC165607oQ.A05(c119085j7A0y);
            float fFloatValue = (numValueOf == null || Integer.valueOf(iA05) == null) ? 1.0f : iA05 / iA04;
            C84Z c84zA07 = C84Z.A07(c41681s6);
            FbUserSession fbUserSession = this.A00;
            c84zA07.A2P(fbUserSession);
            c84zA07.A2Q(migColorScheme);
            C84Y c84y = c84zA07.A01;
            c84y.A09 = strA15;
            c84y.A05 = this.A03.A04.A02("public_channels_is_user_subscribed") ? null : ((C85Z) C273418w.A0D(this.A01)).A00();
            Float f = this.A04;
            if (f != null) {
                fFloatValue = f.floatValue();
            }
            c84y.A00 = fFloatValue;
            c26uA01 = AbstractC165607oQ.A0W(c84zA07.A2N(), c41681s6);
            if (this.A03.A04.A02("public_channels_is_user_subscribed")) {
                c196179Mm = null;
            } else {
                C24750yX.A0G(fbUserSession, 1);
                c196179Mm = new C196179Mm();
                c196179Mm.A00 = fbUserSession;
                c196179Mm.A01 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            c26uA01.A2P(c196179Mm);
            if (this.A03.A04.A02("public_channels_is_user_subscribed")) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
                anonymousClass273A01.A0R();
                anonymousClass273A01.A0T();
                C29Y c29y = C29X.A02;
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD));
                AL7 al72 = new AL7(migColorScheme);
                AL8 al82 = new AL8(c41681s6);
                C118275hO c118275hOAzx2 = this.A02.Azx();
                boolean zAreEqual2 = C24750yX.areEqual(c118275hOAzx2 != null ? c118275hOAzx2.A12() : null, "DXMA_LIVE_ENDED");
                C18P.A1I(al72, al82);
                C9L7 c9l72 = new C9L7();
                c9l72.A01 = al72;
                c9l72.A02 = al82;
                c9l72.A03 = zAreEqual2;
                c9l72.A00 = c29xA0M;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A01.A2P(c9l72);
                c1gb = anonymousClass273A01.A00;
            } else {
                c1gb = null;
            }
        }
        return AbstractC165607oQ.A0X(c26uA01, c1gb);
    }
}
