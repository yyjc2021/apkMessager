package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.StickerTag;
import com.facebook.stickers.service.models.FetchStickerTagsParams;
import com.facebook.stickers.service.models.FetchStickerTagsResult;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.6n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143426n6 {
    public final Context A00;
    public final C0M4 A01 = new C271818c(49534);
    public final C0M4 A02;

    public C143426n6(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        Integer num = C1C7.A00;
        this.A02 = new C29931Lm(fbUserSession, 66705);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FetchStickerTagsResult A00(FbUserSession fbUserSession, C143426n6 c143426n6, FetchStickerTagsParams fetchStickerTagsParams) {
        String str;
        String strA0t;
        HT4 ht4A0J;
        HT4 ht4;
        HT4 ht4A0J2;
        HT4 ht42;
        HT4 ht4A0J3;
        C58462jc c58462jcA0K;
        C64352vo c64352vo = new C64352vo(123);
        switch (fetchStickerTagsParams.A01.intValue()) {
            case 1:
                str = "featured";
                break;
            case 2:
                str = "non_featured";
                break;
            default:
                str = "all";
                break;
        }
        c64352vo.A08("tag_type", str);
        C0M4 c0m4 = c143426n6.A01;
        c64352vo.A07("thumbnail_size", Integer.valueOf(((C142786m3) c0m4.get()).A01.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b)));
        c64352vo.A07("thumbnail_scale_factor", Double.valueOf(((C142786m3) c0m4.get()).A05()));
        c64352vo.A08("thumbnail_format", ((C142786m3) c0m4.get()).A02.booleanValue() ? "image/webp" : "image/png");
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A04 = 0L;
        c84793wtA00.A0F(false);
        HT4 ht43 = (HT4) AbstractC93764aE.A0C(fbUserSession, c84793wtA00).A03;
        ImmutableList immutableListM410of = (ht43 == null || (ht42 = (HT4) ht43.A0O(C58462jc.class, -1053431645)) == null || (ht4A0J3 = C18N.A0J(ht42, C58462jc.class, 1462616927, 1070918051)) == null || (c58462jcA0K = C18N.A0K(ht4A0J3, -2031017509, -2051543151)) == null) ? ImmutableList.m410of() : c58462jcA0K.A1J(2014506204);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (ht43 == null || (ht4 = (HT4) ht43.A0O(C58462jc.class, -1053431645)) == null || (ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1462616927, 1070918051)) == null) {
            strA0t = "";
        } else {
            strA0t = ht4A0J2.A0t(1862906308);
            if (TextUtils.isEmpty(strA0t)) {
            }
        }
        C4GG it = immutableListM410of.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            int intValue = 0;
            String strA0n = "";
            String strA0t2 = "";
            String strA0m = ht4A0V.A0m();
            AnonymousClass066.A00(strA0m);
            C24750yX.A0G(strA0m, 0);
            String strA0l = ht4A0V.A0l();
            AnonymousClass066.A00(strA0l);
            C24750yX.A0G(strA0l, 0);
            boolean booleanValue = ht4A0V.getBooleanValue(-1025689693);
            if (booleanValue && (ht4A0J = C18N.A0J(ht4A0V, C58462jc.class, 2074606664, 1488321070)) != null) {
                strA0t2 = ht4A0V.A0t(1289182537);
                AnonymousClass066.A00(strA0t2);
                C24750yX.A0G(strA0t2, 0);
                intValue = ht4A0V.getIntValue(106006350);
                strA0n = ht4A0J.A0n();
                AnonymousClass066.A00(strA0n);
                C24750yX.A0G(strA0n, 0);
            }
            C24750yX.A0G(strA0m, 1);
            StickerTag stickerTag = new StickerTag();
            stickerTag.A02 = strA0m;
            stickerTag.A03 = strA0l;
            stickerTag.A01 = strA0t2;
            stickerTag.A05 = booleanValue;
            stickerTag.A00 = intValue;
            stickerTag.A04 = strA0n;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) stickerTag);
        }
        return new FetchStickerTagsResult(strA0t, builder.build());
    }
}
