package com.facebook.payments.p2p.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.orca.R$drawable.C01903;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class P2pPaymentMemoViewConfig implements Parcelable {
    public static volatile Integer A05;
    public static volatile Integer A06;
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(35);
    public int A00;
    public int A01;
    public Integer A02;
    public Integer A03;
    public Set A04;

    public int A00() {
        Integer num;
        if (this.A04.contains("mediaButtonIconRes")) {
            num = this.A02;
        } else {
            if (A05 == null) {
                synchronized (this) {
                    if (A05 == null) {
                        A05 = Integer.valueOf(C01903.fb_ic_camera_24);
                    }
                }
            }
            num = A05;
        }
        return num.intValue();
    }

    public int A01() {
        Integer num;
        if (this.A04.contains("memoHintRes")) {
            num = this.A03;
        } else {
            if (A06 == null) {
                synchronized (this) {
                    if (A06 == null) {
                        A06 = 2132029982;
                    }
                }
            }
            num = A06;
        }
        return num.intValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2pPaymentMemoViewConfig) {
                P2pPaymentMemoViewConfig p2pPaymentMemoViewConfig = (P2pPaymentMemoViewConfig) obj;
                if (this.A00 != p2pPaymentMemoViewConfig.A00 || this.A01 != p2pPaymentMemoViewConfig.A01 || A00() != p2pPaymentMemoViewConfig.A00() || A01() != p2pPaymentMemoViewConfig.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((this.A00 + 31) * 31) + this.A01) * 31) + A00()) * 31) + A01();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C18P.A0y(parcel, this.A02);
        C18P.A0y(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
