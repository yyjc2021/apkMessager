package com.meta.metaai.shared.nux.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39908Iwr;
import p000X.InterfaceC30062E6z;
import p000X.JHY;

/* loaded from: classes8.dex */
public final class MetaAINuxArgs implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(81);
    public final MetaAILoggingParams A00;
    public final EnumC39908Iwr A01;
    public final MetaAINuxUiConfig A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public MetaAINuxArgs(MetaAILoggingParams metaAILoggingParams, EnumC39908Iwr enumC39908Iwr, MetaAINuxUiConfig metaAINuxUiConfig, Integer num, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        AbstractC22361AkM.A0y(1, metaAINuxUiConfig, enumC39908Iwr, str);
        AbstractC22360AkL.A1Q(metaAILoggingParams, num);
        this.A02 = metaAINuxUiConfig;
        this.A09 = z;
        this.A06 = z2;
        this.A01 = enumC39908Iwr;
        this.A04 = str;
        this.A05 = str2;
        this.A00 = metaAILoggingParams;
        this.A03 = num;
        this.A08 = z3;
        this.A07 = z4;
        this.A0A = z5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAINuxArgs) {
                MetaAINuxArgs metaAINuxArgs = (MetaAINuxArgs) obj;
                if (!C24750yX.areEqual(this.A02, metaAINuxArgs.A02) || this.A09 != metaAINuxArgs.A09 || this.A06 != metaAINuxArgs.A06 || this.A01 != metaAINuxArgs.A01 || !C24750yX.areEqual(this.A04, metaAINuxArgs.A04) || !C24750yX.areEqual(this.A05, metaAINuxArgs.A05) || !C24750yX.areEqual(this.A00, metaAINuxArgs.A00) || this.A03 != metaAINuxArgs.A03 || this.A08 != metaAINuxArgs.A08 || this.A07 != metaAINuxArgs.A07 || this.A0A != metaAINuxArgs.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A00, (AnonymousClass001.A04(this.A04, AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A06(this.A02), this.A09), this.A06))) + C18P.A05(this.A05)) * 31);
        Integer num = this.A03;
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC36440HSv.A0A(num, JHY.A00(num), iA03), this.A08), this.A07), this.A0A);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAINuxArgs(uiConfig=");
        sbA0k.append(this.A02);
        sbA0k.append(", isUsingMMLLM=");
        sbA0k.append(this.A09);
        sbA0k.append(", isE2EE=");
        sbA0k.append(this.A06);
        sbA0k.append(", intentType=");
        sbA0k.append(this.A01);
        sbA0k.append(", surface=");
        sbA0k.append(this.A04);
        sbA0k.append(", surfaceStringOverride=");
        sbA0k.append(this.A05);
        sbA0k.append(", loggingParams=");
        sbA0k.append(this.A00);
        sbA0k.append(", nuxIllustrationType=");
        sbA0k.append(JHY.A00(this.A03));
        sbA0k.append(", isUkNux=");
        sbA0k.append(this.A08);
        sbA0k.append(", isNuxUKEUBRExpansion=");
        sbA0k.append(this.A07);
        sbA0k.append(", shouldDisableDismissAnimation=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0A);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A02.writeToParcel(parcel, i);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        C18N.A1D(parcel, this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(JHY.A00(this.A03));
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
    }
}
