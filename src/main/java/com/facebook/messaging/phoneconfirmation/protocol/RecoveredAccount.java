package com.facebook.messaging.phoneconfirmation.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC29281Ij;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.C0FA;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RecoveredAccount implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(1);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05 = null;
    public String A06;
    public boolean A07;

    public RecoveredAccount(String str, String str2, String str3, String str4, String str5, int i, boolean z) {
        this.A00 = i;
        this.A01 = str;
        this.A02 = str2;
        this.A04 = str3;
        this.A03 = str4;
        this.A06 = str5;
        this.A07 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static RecoveredAccount A00(AbstractC38141kx abstractC38141kx, int i) {
        if (AbstractC29281Ij.A0A(C0FA.A0J(abstractC38141kx.A0G("account_id"), ""))) {
            return null;
        }
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "account_id", "");
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "firstname", "");
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "lastname", "");
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "profilepic", "");
        boolean zA0L = C0FA.A0L(abstractC38141kx.A0G("is_twofac_user"), false);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "email", "");
        RecoveredAccount recoveredAccount = new RecoveredAccount();
        recoveredAccount.A00 = i;
        recoveredAccount.A01 = strA0q;
        recoveredAccount.A02 = strA0q2;
        recoveredAccount.A04 = strA0q3;
        recoveredAccount.A03 = "";
        recoveredAccount.A06 = strA0q4;
        recoveredAccount.A07 = zA0L;
        recoveredAccount.A05 = strA0q5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return recoveredAccount;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A05);
    }
}
