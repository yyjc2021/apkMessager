package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.Sticker;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJu implements EC8, CallerContextable {
    public static final CallerContext A04 = CallerContext.A06(AJu.class);
    public static final String __redex_internal_original_name = "BSORecentStickersSupplier";
    public final FbUserSession A00;
    public final BlueServiceOperationFactory A01;
    public final AOO A02;
    public final O43 A03;

    public AJu(FbUserSession fbUserSession, BlueServiceOperationFactory blueServiceOperationFactory, EnumC147146tj enumC147146tj) {
        C18Q.A0W(blueServiceOperationFactory, enumC147146tj, fbUserSession);
        this.A01 = blueServiceOperationFactory;
        this.A00 = fbUserSession;
        O43 o43 = new O43();
        o43.A00 = enumC147146tj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = o43;
        AOO aoo = new AOO();
        aoo.A01 = blueServiceOperationFactory;
        aoo.A00 = fbUserSession;
        aoo.A03 = C273318u.A00(69266);
        aoo.A02 = AbstractC165607oQ.A0P();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = aoo;
    }

    @Override // p000X.EC8
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void add(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("sticker", sticker);
        BlueServiceOperationFactory blueServiceOperationFactory = this.A01;
        C1ER.A00(C1EO.A00(bundleA0G, this.A00, A04, blueServiceOperationFactory, AbstractC93724aA.A00(17), -75074657), true);
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        BlueServiceOperationFactory blueServiceOperationFactory = this.A01;
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), this.A00, A04, blueServiceOperationFactory, AbstractC93724aA.A00(39), -1765466549), true);
        C24750yX.A0C(c1ezA00);
        O43 o43 = this.A03;
        C1E5 c1e5 = C1E5.A01;
        C2AH c2ahA02 = C2AA.A02(o43, c1ezA00, c1e5);
        if (C18N.A1X(C1CO.A08(), 36315833979382077L)) {
            C1E6.A0E(this.A02, c2ahA02, c1e5);
        }
        C24750yX.A0F(c2ahA02);
        return c2ahA02;
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void Co0(Object obj) {
    }
}
