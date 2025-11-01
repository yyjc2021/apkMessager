package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204219mg {
    public static final C168337u4 A00(Context context, FbUserSession fbUserSession, C4H5 c4h5, C71W c71w, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA) {
        C18O.A1L(fbUserSession, 0, c4h5);
        C24750yX.A0G(c71w, 5);
        C167377sO c167377sO = new C167377sO(context);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ANC anc = new ANC();
        anc.A01 = c71w;
        anc.A00 = EnumC149266xR.A0q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builderA0x.add((Object) anc);
        ImmutableList immutableListBuild = builderA0x.build();
        C168337u4 c168337u4 = C168337u4.A03;
        C168367u7 c168367u7A00 = C168367u7.A00(C5W3.A0U, new AnonymousClass706(), new C169287vh(null, new C169277vg(), interfaceC22290AjA, null, AnonymousClass277.VERTICAL, true, false, false, false, false, false, false, false, false, false, false));
        C1508770g c1508770g = new C1508770g();
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0e;
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        builderA0x2.add((Object) new ANG());
        C7sP.A00(interfaceC22278Aiy, interfaceC22290AjA, c167377sO, builderA0x2);
        builderA0x2.addAll(immutableListBuild);
        ANE ane = new ANE();
        ane.A00 = c4h5;
        ane.A02 = c71w;
        ane.A01 = EnumC149266xR.A0r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builderA0x2.add((Object) ane);
        c1508770g.A00(anonymousClass709, builderA0x2.build());
        C24750yX.A0F(immutableListBuild);
        return C168377u8.A00(c168367u7A00, c1508770g, immutableListBuild);
    }
}
