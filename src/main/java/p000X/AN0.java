package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AN0 implements InterfaceC22152Agc {
    public final AnonymousClass709 A00 = AnonymousClass709.A0Z;
    public final TypedValue A01 = new TypedValue();
    public final InterfaceC21904AcO A02;
    public final InterfaceC22290AjA A03;
    public final InterfaceC147926v3 A04;
    public final boolean A05;

    @NeverInline
    public AN0(InterfaceC21904AcO interfaceC21904AcO, InterfaceC22290AjA interfaceC22290AjA, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        this.A03 = interfaceC22290AjA;
        this.A04 = interfaceC147926v3;
        this.A05 = z;
        this.A02 = interfaceC21904AcO;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list);
        C6EA c6ea = (C6EA) ((C131016Ek) interfaceC21908AcS).A00;
        Photo photo = c6ea.A00;
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C29Y c29y = C29X.A02;
        TypedValue typedValue = this.A01;
        if (typedValue.data == 0) {
            context.getResources().getValue(C01882._name_removed__res_0x7f19010e, typedValue, true);
        }
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(AbstractC120875mq.A00(c29y, typedValue.getFloat()), C0RG.A0C, 0, photo.A01 | 9221401712017801216L), C0RG.A00, 0, photo.A02 | 9221401712017801216L), C0RG.A15, 0, AbstractC165617oR.A08(c44101wk, 2132344848)), C0RG.A0j, 0, AbstractC165617oR.A08(c44101wk, 2132344848));
        Map mapAyZ = this.A04.AyZ(fbUserSessionA0G, c6ea, photo);
        String strA08 = AbstractC480029j.A08(new C479229a(c44101wk), 2132023217);
        InterfaceC22290AjA interfaceC22290AjA = this.A03;
        int iB5R = interfaceC22290AjA.B5R(context);
        int iBMQ = interfaceC22290AjA.BMQ(context, c6ea);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        C24750yX.A0D(interfaceC84623wX);
        boolean z = this.A05;
        return new C1728385h(fbUserSessionA0G, new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "StickerAssetMessageRepliedToRenderer"), interfaceC84623wX, null, null, null, c29xA00, C6BA.A01, null, null, AbstractC148466w3.A00, this.A02, C2ZY.A05, photo, null, null, null, null, AnonymousClass277.RIGHT, null, null, strA08, null, null, null, null, null, mapAyZ, null, null, null, iB5R, iBMQ, false, z, false, false, false, false, false, false, true);
    }
}
