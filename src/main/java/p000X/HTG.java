package p000X;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import com.facebook.messaging.montage.viewer.reaction.MontageReactionBadgeUserTileView;

/* loaded from: classes8.dex */
public class HTG extends HTH {
    public final PointF A00;
    public final InterfaceC84623wX A01;
    public final C27803D5d A02;
    public final EnumC1287164q A03;
    public final JZA A04;
    public final C53V A05;
    public final C2C8 A06;
    public final C78303kQ A07;
    public final C49272Fd A08;
    public final EnumC48592Cb A09;
    public final C4ZN A0A;
    public final Boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public HTG(HTF htf) {
        super(htf);
        this.A07 = htf.A07;
        this.A09 = htf.A09;
        this.A08 = htf.A08;
        this.A0A = htf.A0A;
        this.A06 = htf.A06;
        this.A05 = htf.A05;
        this.A02 = htf.A02;
        this.A04 = htf.A04;
        this.A01 = htf.A01;
        this.A00 = htf.A00;
        this.A0E = htf.A0E;
        this.A0D = htf.A0D;
        this.A03 = htf.A03;
        this.A0B = htf.A0B;
        this.A0C = htf.A0C;
    }

    public static C64U A00(View view) {
        Object objAK9 = C1075053c.A01().AK9(null);
        C24750yX.A0K(objAK9, AbstractC22351AkC.A00(4));
        C53G c53gA00 = C53T.A00(C53F.A0P);
        AnonymousClass540 anonymousClass540 = C5LL.A02;
        Resources resources = view.getResources();
        C24750yX.A0C(resources);
        return new C64U(resources, (C7n7) objAK9, null, c53gA00, anonymousClass540, MontageReactionBadgeUserTileView.A03);
    }

    public static C53F A01(InterfaceC84623wX interfaceC84623wX, C53G c53g) {
        c53g.A01(interfaceC84623wX);
        return new C53F(c53g);
    }

    public C82733sb A02() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, super.A00, "priority");
        C82733sb.A00(c82733sbA00, super.A01, "cacheChoice");
        C82733sb.A00(c82733sbA00, super.A02, "diskCacheId");
        C82733sb.A00(c82733sbA00, this.A07, "resizeOptions");
        C82733sb.A00(c82733sbA00, this.A09, "downsampleOverride");
        C82733sb.A00(c82733sbA00, this.A08, "rotationOptions");
        C82733sb.A00(c82733sbA00, this.A0A, "postprocessor");
        C82733sb.A00(c82733sbA00, this.A06, "imageDecodeOptions");
        C82733sb.A00(c82733sbA00, this.A05, "roundingOptions");
        C82733sb.A00(c82733sbA00, this.A02, "animatedOptions");
        C82733sb.A00(c82733sbA00, this.A04, "borderOptions");
        C82733sb.A00(c82733sbA00, this.A01, "actualImageScaleType");
        C82733sb.A00(c82733sbA00, this.A00, "actualImageFocusPoint");
        c82733sbA00.A01("localThumbnailPreviewsEnabled", this.A0E);
        c82733sbA00.A01("loadThumbnailOnly", this.A0D);
        C82733sb.A00(c82733sbA00, this.A03, "bitmapConfig");
        C82733sb.A00(c82733sbA00, this.A0B, C18M.A00(2025));
        c82733sbA00.A01("isFirstFrameThumbnailEnabled", this.A0C);
        return c82733sbA00;
    }

    public final boolean A03(HTG htg) {
        C24750yX.A0G(htg, 0);
        return AbstractC54002ao.A01(this.A07, htg.A07) && AbstractC54002ao.A01(this.A09, htg.A09) && AbstractC54002ao.A01(this.A08, htg.A08) && AbstractC54002ao.A01(this.A0A, htg.A0A) && AbstractC54002ao.A01(this.A06, htg.A06) && AbstractC54002ao.A01(this.A05, htg.A05) && AbstractC54002ao.A01(this.A02, htg.A02) && AbstractC54002ao.A01(this.A04, htg.A04) && AbstractC54002ao.A01(this.A01, htg.A01) && AbstractC54002ao.A01(this.A00, htg.A00) && this.A0E == htg.A0E && this.A0D == htg.A0D && this.A0B == htg.A0B && AbstractC54002ao.A01(this.A03, htg.A03) && this.A0C == htg.A0C && AbstractC54002ao.A01(super.A00, ((HTH) htg).A00) && AbstractC54002ao.A01(super.A01, ((HTH) htg).A01) && AbstractC54002ao.A01(super.A02, ((HTH) htg).A02);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return A03((HTG) obj);
    }

    @Override // p000X.HTH
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        C78303kQ c78303kQ = this.A07;
        int iHashCode2 = (iHashCode + (c78303kQ != null ? c78303kQ.hashCode() : 0)) * 31;
        EnumC48592Cb enumC48592Cb = this.A09;
        int iHashCode3 = (iHashCode2 + (enumC48592Cb != null ? enumC48592Cb.hashCode() : 0)) * 31;
        C49272Fd c49272Fd = this.A08;
        int iHashCode4 = (iHashCode3 + (c49272Fd != null ? c49272Fd.hashCode() : 0)) * 31;
        C4ZN c4zn = this.A0A;
        int iHashCode5 = (iHashCode4 + (c4zn != null ? c4zn.hashCode() : 0)) * 31;
        C2C8 c2c8 = this.A06;
        int iHashCode6 = (iHashCode5 + (c2c8 != null ? c2c8.hashCode() : 0)) * 31;
        C53V c53v = this.A05;
        int iHashCode7 = (iHashCode6 + (c53v != null ? c53v.hashCode() : 0)) * 31;
        C27803D5d c27803D5d = this.A02;
        int iHashCode8 = (iHashCode7 + (c27803D5d != null ? c27803D5d.hashCode() : 0)) * 31;
        JZA jza = this.A04;
        int iHashCode9 = (((iHashCode8 + (jza != null ? jza.hashCode() : 0)) * 31) + this.A01.hashCode()) * 31;
        PointF pointF = this.A00;
        int iHashCode10 = (((((iHashCode9 + (pointF != null ? pointF.hashCode() : 0)) * 31) + (this.A0E ? 1 : 0)) * 31) + (this.A0D ? 1 : 0)) * 31;
        EnumC1287164q enumC1287164q = this.A03;
        int iHashCode11 = (iHashCode10 + (enumC1287164q != null ? enumC1287164q.hashCode() : 0)) * 31;
        Boolean bool = this.A0B;
        return ((iHashCode11 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.A0C ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DecodedImageOptions{");
        sbA0k.append(A02());
        return AnonymousClass001.A0f(sbA0k);
    }
}
