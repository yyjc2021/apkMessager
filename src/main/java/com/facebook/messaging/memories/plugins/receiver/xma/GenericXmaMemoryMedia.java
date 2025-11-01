package com.facebook.messaging.memories.plugins.receiver.xma;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.C0RG;
import p000X.C119085j7;
import p000X.C138736ef;
import p000X.C181488gO;
import p000X.C272118f;
import p000X.C29691Dwk;
import p000X.C41681s6;
import p000X.C78543ks;
import p000X.C9NK;
import p000X.InterfaceC22305AjS;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GenericXmaMemoryMedia {
    public FbUserSession A00;
    public InterfaceC22305AjS A01;
    public C181488gO A02;
    public Float A03;

    public final C9NK A00(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C119085j7 c119085j7A0y;
        String strA15;
        Long l = this.A02.A03.A1W;
        String strA0U = l != null ? ((C78543ks) C272118f.A01(32777)).A0U(C0RG.A06, l.longValue()) : null;
        C138736ef c138736efAyI = this.A01.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) == null) {
            return null;
        }
        int iA04 = AbstractC165607oQ.A04(c119085j7A0y);
        Integer numValueOf = Integer.valueOf(iA04);
        int iA05 = AbstractC165607oQ.A05(c119085j7A0y);
        float fFloatValue = (numValueOf == null || Integer.valueOf(iA05) == null) ? 1.0f : iA05 / iA04;
        Float f = this.A03;
        if (f != null) {
            fFloatValue = f.floatValue();
        }
        C29691Dwk c29691Dwk = new C29691Dwk(17, this, c41681s6);
        C9NK c9nk = new C9NK();
        c9nk.A01 = migColorScheme;
        c9nk.A02 = strA15;
        c9nk.A03 = strA0U;
        c9nk.A00 = fFloatValue;
        c9nk.A04 = c29691Dwk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9nk;
    }
}
