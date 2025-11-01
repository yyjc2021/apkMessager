package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.service.models.FetchStickerTagsParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.6uV */
/* loaded from: classes4.dex */
public final class C147596uV extends C48Q implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A06(C147596uV.class);
    public static final String __redex_internal_original_name = "StickerTagsLoader";
    public final FbUserSession A00;
    public final C0M4 A01;

    public C147596uV(FbUserSession fbUserSession) {
        super((Executor) C272118f.A01(16398));
        this.A01 = new C271918d(65947);
        this.A00 = fbUserSession;
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        ImmutableList immutableListA0c;
        String str;
        Object objA04 = C1C7.A04(this.A00, 66663);
        C139266fc c139266fc = (C139266fc) objA04;
        synchronized (objA04) {
            immutableListA0c = c139266fc.A04;
            if (immutableListA0c == null) {
                immutableListA0c = C18N.A0c();
            }
        }
        synchronized (objA04) {
            str = c139266fc.A05;
        }
        if (TextUtils.isEmpty(str)) {
            return C48Q.A03;
        }
        C52458Pni c52458Pni = new C52458Pni();
        c52458Pni.A00 = immutableListA0c;
        c52458Pni.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C36801iO(C0RG.A0C, c52458Pni);
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj) {
        C155757Pa c155757Pa = (C155757Pa) obj;
        Bundle bundleA0G = C18N.A0G();
        EnumC28211Dd enumC28211Dd = EnumC28211Dd.A04;
        Preconditions.checkNotNull(c155757Pa);
        Integer num = c155757Pa.A00;
        C24750yX.A0G(num, 2);
        FetchStickerTagsParams fetchStickerTagsParams = new FetchStickerTagsParams();
        fetchStickerTagsParams.A00 = enumC28211Dd;
        fetchStickerTagsParams.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("fetchStickerTagsParam", fetchStickerTagsParams);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) this.A01.get();
        return C2AA.A01(new C51006OiQ(this, 1), C1ER.A00(C1EO.A00(bundleA0G, this.A00, A02, blueServiceOperationFactory, "fetch_sticker_tags", -630089256), true));
    }
}
