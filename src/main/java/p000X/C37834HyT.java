package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.StickerSearchParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.HyT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37834HyT extends C48Q implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A06(C37834HyT.class);
    public static final String __redex_internal_original_name = "StickerSearchLoader";
    public final Context A00;
    public final C0M4 A01;
    public final Executor A02;

    public C37834HyT() {
        super((Executor) C272118f.A01(16398));
        this.A01 = C271918d.A00(65947);
        this.A00 = AbstractC272018e.A00();
        this.A02 = (Executor) C272118f.A01(16398);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    @Override // p000X.C48Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        ImmutableList immutableListM410of;
        J2N j2n;
        Integer num;
        C40163J3c c40163J3c = (C40163J3c) obj;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this.A00);
        if (c40163J3c != null) {
            C139266fc c139266fc = (C139266fc) C1C7.A04(fbUserSessionA0N, 66663);
            EnumC147146tj enumC147146tj = c40163J3c.A00;
            String str = c40163J3c.A01;
            synchronized (c139266fc) {
                C24750yX.A0I(enumC147146tj, str);
                immutableListM410of = (ImmutableList) c139266fc.A06.A05(AbstractC10760Rg.A0b(enumC147146tj.name(), str, '_'));
                if (immutableListM410of == null) {
                    immutableListM410of = C18N.A0c();
                }
            }
            if (immutableListM410of.isEmpty()) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                C4GG it = immutableListM410of.iterator();
                while (it.hasNext()) {
                    if (((Sticker) it.next()).A0A == EnumC143496nE.AVATAR) {
                    }
                }
                j2n = new J2N();
                j2n.A00 = immutableListM410of;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                num = C0RG.A0C;
            }
            j2n = new J2N();
            j2n.A00 = immutableListM410of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            num = C0RG.A01;
            break;
        }
        return new C36801iO(num, j2n);
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj) {
        C40163J3c c40163J3c = (C40163J3c) obj;
        Preconditions.checkNotNull(c40163J3c);
        Bundle bundleA0G = C18N.A0G();
        String str = c40163J3c.A01;
        String strA00 = C7V2.A00(c40163J3c.A00);
        C24750yX.A0G(str, 1);
        StickerSearchParams stickerSearchParams = new StickerSearchParams();
        stickerSearchParams.A01 = str;
        stickerSearchParams.A00 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable(AbstractC93724aA.A00(1615), stickerSearchParams);
        return C2AA.A02(new C42725KIx(11), C1ER.A00(C1EO.A00(bundleA0G, AbstractC93754aD.A0N(this.A00), A03, (BlueServiceOperationFactory) this.A01.get(), C18M.A00(582), -1846772924), true), this.A02);
    }
}
