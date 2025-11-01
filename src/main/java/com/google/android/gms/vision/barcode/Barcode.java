package com.google.android.gms.vision.barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class Barcode extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(56);
    public int A00;
    public int A01;
    public CalendarEvent A02;
    public ContactInfo A03;
    public DriverLicense A04;
    public Email A05;
    public GeoPoint A06;
    public Phone A07;
    public Sms A08;
    public UrlBookmark A09;
    public WiFi A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public byte[] A0E;
    public Point[] A0F;

    public final class Address extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(55);
        public int A00;
        public String[] A01;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A06(parcel, 2, this.A00);
            String[] strArr = this.A01;
            if (strArr != null) {
                int iA01 = AbstractC48712Cu.A01(parcel, 3);
                parcel.writeStringArray(strArr);
                AbstractC48712Cu.A05(parcel, iA01);
            }
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class CalendarDateTime extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(57);
        public int A00;
        public int A01;
        public int A02;
        public int A03;
        public int A04;
        public int A05;
        public String A06;
        public boolean A07;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A06(parcel, 2, this.A05);
            AbstractC48712Cu.A06(parcel, 3, this.A03);
            AbstractC48712Cu.A06(parcel, 4, this.A00);
            AbstractC48712Cu.A06(parcel, 5, this.A01);
            AbstractC48712Cu.A06(parcel, 6, this.A02);
            AbstractC48712Cu.A06(parcel, 7, this.A04);
            AbstractC48712Cu.A08(parcel, 8, this.A07);
            AbstractC48712Cu.A0A(parcel, this.A06, 9);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class CalendarEvent extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(59);
        public CalendarDateTime A00;
        public CalendarDateTime A01;
        public String A02;
        public String A03;
        public String A04;
        public String A05;
        public String A06;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A0A(parcel, this.A06, 2);
            AbstractC48712Cu.A0A(parcel, this.A02, 3);
            AbstractC48712Cu.A0A(parcel, this.A03, 4);
            AbstractC48712Cu.A0A(parcel, this.A04, 5);
            AbstractC48712Cu.A0A(parcel, this.A05, 6);
            AbstractC48712Cu.A09(parcel, this.A01, 7, i);
            AbstractC48712Cu.A09(parcel, this.A00, 8, i);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class ContactInfo extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(58);
        public PersonName A00;
        public String A01;
        public String A02;
        public Address[] A03;
        public Email[] A04;
        public Phone[] A05;
        public String[] A06;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A09(parcel, this.A00, 2, i);
            AbstractC48712Cu.A0A(parcel, this.A01, 3);
            AbstractC48712Cu.A0A(parcel, this.A02, 4);
            AbstractC48712Cu.A0E(parcel, this.A05, 5, i);
            AbstractC48712Cu.A0E(parcel, this.A04, 6, i);
            String[] strArr = this.A06;
            if (strArr != null) {
                int iA01 = AbstractC48712Cu.A01(parcel, 7);
                parcel.writeStringArray(strArr);
                AbstractC48712Cu.A05(parcel, iA01);
            }
            AbstractC48712Cu.A0E(parcel, this.A03, 8, i);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class DriverLicense extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(61);
        public String A00;
        public String A01;
        public String A02;
        public String A03;
        public String A04;
        public String A05;
        public String A06;
        public String A07;
        public String A08;
        public String A09;
        public String A0A;
        public String A0B;
        public String A0C;
        public String A0D;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A0A(parcel, this.A05, 2);
            AbstractC48712Cu.A0A(parcel, this.A07, 3);
            AbstractC48712Cu.A0A(parcel, this.A0D, 4);
            AbstractC48712Cu.A0A(parcel, this.A0B, 5);
            AbstractC48712Cu.A0A(parcel, this.A08, 6);
            AbstractC48712Cu.A0A(parcel, this.A02, 7);
            AbstractC48712Cu.A0A(parcel, this.A00, 8);
            AbstractC48712Cu.A0A(parcel, this.A01, 9);
            AbstractC48712Cu.A0A(parcel, this.A03, 10);
            AbstractC48712Cu.A0A(parcel, this.A0C, 11);
            AbstractC48712Cu.A0A(parcel, this.A09, 12);
            AbstractC48712Cu.A0A(parcel, this.A06, 13);
            AbstractC48712Cu.A0A(parcel, this.A04, 14);
            AbstractC48712Cu.A0A(parcel, this.A0A, 15);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class Email extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(60);
        public int A00;
        public String A01;
        public String A02;
        public String A03;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A06(parcel, 2, this.A00);
            AbstractC48712Cu.A0A(parcel, this.A01, 3);
            AbstractC48712Cu.A0A(parcel, this.A03, 4);
            AbstractC48712Cu.A0A(parcel, this.A02, 5);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class GeoPoint extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(63);
        public double A00;
        public double A01;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            double d = this.A00;
            parcel.writeInt(524290);
            parcel.writeDouble(d);
            double d2 = this.A01;
            parcel.writeInt(524291);
            parcel.writeDouble(d2);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class PersonName extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(62);
        public String A00;
        public String A01;
        public String A02;
        public String A03;
        public String A04;
        public String A05;
        public String A06;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A0A(parcel, this.A01, 2);
            AbstractC48712Cu.A0A(parcel, this.A05, 3);
            AbstractC48712Cu.A0A(parcel, this.A04, 4);
            AbstractC48712Cu.A0A(parcel, this.A00, 5);
            AbstractC48712Cu.A0A(parcel, this.A03, 6);
            AbstractC48712Cu.A0A(parcel, this.A02, 7);
            AbstractC48712Cu.A0A(parcel, this.A06, 8);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class Phone extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(65);
        public int A00;
        public String A01;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A06(parcel, 2, this.A00);
            AbstractC48712Cu.A0A(parcel, this.A01, 3);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class Sms extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(64);
        public String A00;
        public String A01;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A0A(parcel, this.A00, 2);
            AbstractC48712Cu.A0A(parcel, this.A01, 3);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class UrlBookmark extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(67);
        public String A00;
        public String A01;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A0A(parcel, this.A00, 2);
            AbstractC48712Cu.A0A(parcel, this.A01, 3);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public final class WiFi extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = NRw.A01(66);
        public int A00;
        public String A01;
        public String A02;

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A0A(parcel, this.A02, 2);
            AbstractC48712Cu.A0A(parcel, this.A01, 3);
            AbstractC48712Cu.A06(parcel, 4, this.A00);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 2, this.A00);
        AbstractC48712Cu.A0A(parcel, this.A0C, 3);
        AbstractC48712Cu.A0A(parcel, this.A0B, 4);
        AbstractC48712Cu.A06(parcel, 5, this.A01);
        AbstractC48712Cu.A0E(parcel, this.A0F, 6, i);
        AbstractC48712Cu.A09(parcel, this.A05, 7, i);
        AbstractC48712Cu.A09(parcel, this.A07, 8, i);
        AbstractC48712Cu.A09(parcel, this.A08, 9, i);
        AbstractC48712Cu.A09(parcel, this.A0A, 10, i);
        AbstractC48712Cu.A09(parcel, this.A09, 11, i);
        AbstractC48712Cu.A09(parcel, this.A06, 12, i);
        AbstractC48712Cu.A09(parcel, this.A02, 13, i);
        AbstractC48712Cu.A09(parcel, this.A03, 14, i);
        AbstractC48712Cu.A09(parcel, this.A04, 15, i);
        AbstractC48712Cu.A0D(parcel, this.A0E, 16);
        AbstractC48712Cu.A08(parcel, 17, this.A0D);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
