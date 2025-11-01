package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.fbavatar.sticker.fetch.AvatarStickersSingleQueryDataFetch;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FEa extends C4N1 {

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

    public FEa() {
        super("AvatarStickersSingleQueryProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), this.A01, Integer.valueOf(this.A00)});
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("fetchAnimatedStickers", this.A02);
        bundleA0G.putBoolean("fetchComposerBannerPose", this.A03);
        String str = this.A01;
        if (str != null) {
            bundleA0G.putString("postId", str);
        }
        bundleA0G.putInt("previewImageWidth", this.A00);
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return AvatarStickersSingleQueryDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEa fEa = new FEa();
        ECF.A1J(context, fEa);
        BitSet bitSetA16 = ECG.A16(4);
        fEa.A02 = bundle.getBoolean("fetchAnimatedStickers");
        bitSetA16.set(0);
        fEa.A03 = bundle.getBoolean("fetchComposerBannerPose");
        bitSetA16.set(1);
        fEa.A01 = bundle.getString("postId");
        bitSetA16.set(2);
        fEa.A00 = bundle.getInt("previewImageWidth");
        bitSetA16.set(3);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"fetchAnimatedStickers", "fetchComposerBannerPose", "postId", "previewImageWidth"}, 4);
        return fEa;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (this != obj) {
            if (obj instanceof FEa) {
                FEa fEa = (FEa) obj;
                if (this.A02 != fEa.A02 || this.A03 != fEa.A03 || (((str = this.A01) != (str2 = fEa.A01) && (str == null || !str.equals(str2))) || this.A00 != fEa.A00)) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), this.A01, Integer.valueOf(this.A00)});
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        sbA1D.append(" ");
        sbA1D.append("fetchAnimatedStickers");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A02);
        sbA1D.append(" ");
        sbA1D.append("fetchComposerBannerPose");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A03);
        String str = this.A01;
        if (str != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("postId", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str, sbA1D);
        }
        sbA1D.append(" ");
        sbA1D.append("previewImageWidth");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        return AbstractC93734aB.A1A(sbA1D, this.A00);
    }
}
