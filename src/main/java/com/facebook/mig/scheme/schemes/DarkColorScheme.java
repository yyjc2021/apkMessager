package com.facebook.mig.scheme.schemes;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC53852aZ;
import p000X.C33331bj;
import p000X.C61592qo;
import p000X.U9Q;

/* loaded from: classes2.dex */
public class DarkColorScheme extends BaseMigColorScheme {
    public static DarkColorScheme A00;
    public static final Parcelable.Creator CREATOR = new C61592qo(65);

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AcM() {
        return C01942._name_removed__res_0x7f1f0225;
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ajy() {
        return C01942._name_removed__res_0x7f1f0223;
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AlQ(Integer num) {
        return AbstractC53852aZ.A00(this, 654311423);
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int CsG(U9Q u9q) {
        return u9q.AiN();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public Object CsK(C33331bj c33331bj) {
        return c33331bj.A00;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
