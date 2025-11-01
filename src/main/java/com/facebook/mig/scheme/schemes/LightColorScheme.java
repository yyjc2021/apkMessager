package com.facebook.mig.scheme.schemes;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.orca.R$style.C01942;
import p000X.C33331bj;
import p000X.C61592qo;
import p000X.U9Q;

/* loaded from: classes2.dex */
public final class LightColorScheme extends BaseMigColorScheme {
    public static LightColorScheme A00;
    public static final Parcelable.Creator CREATOR = new C61592qo(66);

    @Deprecated
    public static LightColorScheme A00() {
        LightColorScheme lightColorScheme = A00;
        if (lightColorScheme != null) {
            return lightColorScheme;
        }
        LightColorScheme lightColorScheme2 = new LightColorScheme();
        A00 = lightColorScheme2;
        return lightColorScheme2;
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AcM() {
        return C01942._name_removed__res_0x7f1f0226;
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ajy() {
        return C01942._name_removed__res_0x7f1f0224;
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AlQ(Integer num) {
        return BHB();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int CsG(U9Q u9q) {
        return u9q.Aw8();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public Object CsK(C33331bj c33331bj) {
        return c33331bj.A01;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
