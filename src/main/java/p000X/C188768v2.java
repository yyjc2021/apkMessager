package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* renamed from: X.8v2 */
/* loaded from: classes5.dex */
public final class C188768v2 implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final InterfaceC22046Aei A01;
    public final InterfaceC21904AcO A02;
    public final InterfaceC22290AjA A03;
    public final InterfaceC22151Agb A04;
    public final InterfaceC22189AhI A05;
    public final InterfaceC22076AfC A06;
    public final InterfaceC147926v3 A07;
    public final C08Q A08;
    public final boolean A09;

    @NeverInline
    public C188768v2(InterfaceC22046Aei interfaceC22046Aei, InterfaceC21904AcO interfaceC21904AcO, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22151Agb interfaceC22151Agb, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, InterfaceC147926v3 interfaceC147926v3, C08Q c08q, boolean z) {
        C24750yX.A0G(interfaceC22046Aei, 8);
        this.A03 = interfaceC22290AjA;
        this.A07 = interfaceC147926v3;
        this.A04 = interfaceC22151Agb;
        this.A09 = z;
        this.A05 = interfaceC22189AhI;
        this.A06 = interfaceC22076AfC;
        this.A02 = interfaceC21904AcO;
        this.A01 = interfaceC22046Aei;
        this.A08 = c08q;
        this.A00 = AnonymousClass709.A0Y;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C4ZN c4znAsW;
        Boolean boolValueOf;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list);
        C6EA c6ea = (C6EA) ((C131016Ek) interfaceC21908AcS).A00;
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C29Y c29y = C29X.A02;
        Photo photo = c6ea.A00;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A00, 0, photo.A02 | 9221401712017801216L), C0RG.A0C, 0, 9221401712017801216L | photo.A01);
        Map mapAyZ = this.A07.AyZ(fbUserSessionA0G, c6ea, photo);
        InterfaceC22189AhI interfaceC22189AhI = this.A05;
        InterfaceC22076AfC interfaceC22076AfC = this.A06;
        boolean z = this.A09;
        String strA0P = c6ea.A01;
        if (strA0P == null) {
            boolean z2 = c6ea.A0F;
            int i2 = C0424R.string.mapbox_style_light;
            if (z2) {
                i2 = 2132032905;
            }
            strA0P = c44101wk.A0P(i2);
            C24750yX.A0F(strA0P);
        }
        InterfaceC22290AjA interfaceC22290AjA = this.A03;
        int iB5R = interfaceC22290AjA.B5R(context);
        InterfaceC22151Agb interfaceC22151Agb = this.A04;
        if (interfaceC22151Agb != null) {
            c4znAsW = interfaceC22151Agb.AsW(c6ea);
            boolValueOf = Boolean.valueOf(interfaceC22151Agb.D7o(c6ea));
        } else {
            c4znAsW = null;
            boolValueOf = null;
        }
        int iBMQ = interfaceC22290AjA.BMQ(context, c6ea);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        C24750yX.A0D(interfaceC84623wX);
        ContextChain contextChain = new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "VitoStickerAssetMessageRenderer");
        InterfaceC21904AcO interfaceC21904AcO = this.A02;
        InterfaceC22046Aei interfaceC22046Aei = this.A01;
        C2ZY c2zy = c6ea.A04;
        C08Q c08q = this.A08;
        String str = c6ea.A08;
        return new C1728385h(fbUserSessionA0G, contextChain, interfaceC84623wX, null, null, c4znAsW, c29xA00, C6BA.A01, null, null, interfaceC22046Aei, interfaceC21904AcO, c2zy, photo, interfaceC22189AhI, interfaceC22076AfC, null, null, AnonymousClass277.RIGHT, boolValueOf, null, strA0P, null, null, c6ea.A0A, str, null, mapAyZ, null, null, c08q, iB5R, iBMQ, false, z, false, false, false, false, false, false, true);
    }
}
