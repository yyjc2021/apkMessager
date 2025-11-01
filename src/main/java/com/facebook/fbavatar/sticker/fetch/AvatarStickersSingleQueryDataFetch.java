package com.facebook.fbavatar.sticker.fetch;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC165637oT;
import p000X.AbstractC22351AkC;
import p000X.AbstractC84813wv;
import p000X.C1279360w;
import p000X.C152567Br;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C4XT;
import p000X.C64352vo;
import p000X.ECK;
import p000X.EnumC680238d;
import p000X.FEa;
import p000X.InterfaceC164817mo;
import p000X.InterfaceC90164Io;

/* loaded from: classes7.dex */
public final class AvatarStickersSingleQueryDataFetch extends C4XT {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;
    public FEa A04;
    public C1279360w A05;

    public static AvatarStickersSingleQueryDataFetch create(C1279360w c1279360w, FEa fEa) {
        AvatarStickersSingleQueryDataFetch avatarStickersSingleQueryDataFetch = new AvatarStickersSingleQueryDataFetch();
        avatarStickersSingleQueryDataFetch.A05 = c1279360w;
        avatarStickersSingleQueryDataFetch.A02 = fEa.A02;
        avatarStickersSingleQueryDataFetch.A03 = fEa.A03;
        avatarStickersSingleQueryDataFetch.A01 = fEa.A01;
        avatarStickersSingleQueryDataFetch.A00 = fEa.A00;
        avatarStickersSingleQueryDataFetch.A04 = fEa;
        return avatarStickersSingleQueryDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A05;
        int i = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        String str = this.A01;
        C24750yX.A0G(c1279360w, 0);
        AbstractC165637oT.A12(c1279360w.A00);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C64352vo c64352voA00 = C64352vo.A00(18);
        c64352voA00.A07(AbstractC22351AkC.A00(78), Integer.valueOf(i));
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        c64352voA00.A07("avatar_stickers_connection_first", Integer.valueOf((int) mobileConfigUnsafeContext.AxI(36592880851747939L)));
        c64352voA00.A06("fetch_animated_image", Boolean.valueOf(mobileConfigUnsafeContext.AcD(C1DO.A0A, 2342159788085030425L)));
        c64352voA00.A06("fetch_animated_stickers", Boolean.valueOf(z));
        c64352voA00.A06("fetch_composer_banner_pose", Boolean.valueOf(z2));
        c64352voA00.A07("scale", Double.valueOf(Double.parseDouble(AbstractC84813wv.A01().serverValue)));
        if (str != null) {
            c64352voA00.A08("post_id", str);
        }
        C152567Br c152567Br = new C152567Br(c64352voA00, null);
        c152567Br.A01(0L);
        c152567Br.A0B = false;
        return ECK.A0h(c1279360w, c152567Br, 309734833625258L);
    }
}
