package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.MoreObjects;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class EGI {
    public final EJ2 A00;
    public final EnumC22669ApV A01;
    public final MontageBucketPreview A02;
    public final MontageCard A03;
    public final MigColorScheme A04;
    public final Integer A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public EGI(EnumC22669ApV enumC22669ApV, MontageBucketPreview montageBucketPreview, MontageCard montageCard, MigColorScheme migColorScheme, Integer num, String str, int i, boolean z, boolean z2, boolean z3) {
        String str2;
        this.A01 = enumC22669ApV;
        this.A02 = montageBucketPreview;
        this.A03 = montageCard;
        this.A08 = z;
        this.A04 = migColorScheme;
        this.A06 = z2;
        this.A07 = z3;
        this.A05 = num;
        long j = montageBucketPreview != null ? montageBucketPreview.A03.A00 : 0L;
        AbstractC26449Cdg abstractC26449Cdg = AbstractC26449Cdg.$redex_init_class;
        int iOrdinal = enumC22669ApV.ordinal();
        this.A00 = new EJ2(EnumC32461FLd.A03, null, null, null, str, iOrdinal != 4 ? iOrdinal != 3 ? iOrdinal != 2 ? "" : "seen" : "unseen" : "myday", (montageBucketPreview == null || (str2 = montageBucketPreview.A04.A0J) == null) ? "" : str2, i, 0, j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EGI) {
                EGI egi = (EGI) obj;
                if (this.A01 != egi.A01 || !C24750yX.areEqual(this.A02, egi.A02) || !C24750yX.areEqual(this.A03, egi.A03) || this.A08 != egi.A08 || this.A06 != egi.A06 || this.A07 != egi.A07 || !C24750yX.areEqual(this.A04, egi.A04) || this.A00.A02 != egi.A00.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, this.A03, Boolean.valueOf(this.A08), Boolean.valueOf(this.A06), Boolean.valueOf(this.A07)});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("type", this.A01);
        stringHelper.add("montageThreadInfo", this.A02);
        stringHelper.add("previewCard", this.A03);
        stringHelper.add("isUserOnline", this.A08);
        stringHelper.add("isUnseen", false);
        stringHelper.add("canPlayVideo", this.A06);
        stringHelper.add("storyTilesVisible", this.A07);
        return C24750yX.A03(stringHelper);
    }
}
