package com.facebook.bugreporter.core.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.flatbuffers.Flattenable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C48677NGu;
import p000X.ECH;
import p000X.FN1;
import p000X.L85;

/* loaded from: classes9.dex */
public final class BugReport implements Parcelable, Flattenable {
    public static final Parcelable.Creator CREATOR = L85.A00(71);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public Uri A08;
    public Uri A09;
    public BugReportExtraData A0A;
    public FN1 A0B;
    public ImmutableList A0C;
    public ImmutableList A0D;
    public ImmutableList A0E;
    public ImmutableList A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public ImmutableMap A0I;
    public ImmutableMap A0J;
    public ImmutableMap A0K;
    public ImmutableMap A0L;
    public AttachmentCounter A0M;
    public AttachmentCounter A0N;
    public AttachmentCounter A0O;
    public AttachmentCounter A0P;
    public BugReportAttachment A0Q;
    public Boolean A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public String A0f;
    public String A0g;
    public String A0h;
    public String A0i;
    public String A0j;
    public String A0k;
    public String A0l;
    public String A0m;
    public String A0n;
    public String A0o;
    public String A0p;
    public String A0q;
    public String A0r;
    public String A0s;
    public String A0t;
    public String A0u;
    public String A0v;
    public String A0w;
    public String A0x;
    public String A0y;
    public String A0z;
    public String A10;
    public String A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public boolean A15;

    /* JADX WARN: Removed duplicated region for block: B:16:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BugReport(C48677NGu c48677NGu) {
        ImmutableMap immutableMapCopyOf;
        C24750yX.A0G(c48677NGu, 1);
        Uri uri = Uri.EMPTY;
        C24750yX.A0D(uri);
        this.A09 = uri;
        this.A09 = c48677NGu.A09;
        this.A0c = c48677NGu.A0X;
        this.A08 = c48677NGu.A08;
        this.A0J = c48677NGu.A0D;
        this.A0I = c48677NGu.A0C;
        ImmutableList immutableListA0Z = AbstractC44815L6u.A0Z(c48677NGu.A0u);
        C24750yX.A0C(immutableListA0Z);
        this.A0G = immutableListA0Z;
        this.A06 = c48677NGu.A06;
        this.A0Y = c48677NGu.A0T;
        this.A0W = c48677NGu.A0R;
        this.A0d = c48677NGu.A0Y;
        this.A0h = c48677NGu.A0c;
        this.A0U = c48677NGu.A0P;
        this.A0V = c48677NGu.A0Q;
        this.A0g = c48677NGu.A0b;
        this.A0l = c48677NGu.A0g;
        this.A0k = c48677NGu.A0f;
        FN1 fn1 = c48677NGu.A0B;
        this.A0B = fn1 == null ? FN1.A08 : fn1;
        this.A0K = c48677NGu.A0E;
        this.A0a = c48677NGu.A0V;
        this.A03 = c48677NGu.A03;
        this.A11 = c48677NGu.A0t;
        this.A0S = c48677NGu.A0N;
        this.A10 = c48677NGu.A0s;
        this.A14 = c48677NGu.A13;
        this.A0T = c48677NGu.A0O;
        this.A0Z = c48677NGu.A0U;
        this.A0i = c48677NGu.A0d;
        this.A0n = c48677NGu.A0h;
        this.A0z = c48677NGu.A0r;
        this.A12 = c48677NGu.A11;
        this.A0q = c48677NGu.A0i;
        this.A0r = c48677NGu.A0j;
        this.A0u = c48677NGu.A0m;
        this.A0s = c48677NGu.A0k;
        this.A0t = c48677NGu.A0l;
        this.A05 = c48677NGu.A05;
        this.A0A = c48677NGu.A0A;
        this.A02 = c48677NGu.A02;
        this.A01 = c48677NGu.A01;
        this.A00 = c48677NGu.A00;
        this.A0j = c48677NGu.A0e;
        this.A0f = c48677NGu.A0a;
        this.A0b = c48677NGu.A0W;
        Map map = c48677NGu.A10;
        if (map instanceof ImmutableMap) {
            immutableMapCopyOf = map == null ? ImmutableMap.copyOf(map) : RegularImmutableMap.A03;
        } else {
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    if (entryA13.getValue() == null) {
                        Map map2 = c48677NGu.A10;
                        C24750yX.A0F(map2);
                        map2.put(key, StrictModeDI.empty);
                    }
                }
                map = c48677NGu.A10;
                if (map == null) {
                }
            }
        }
        this.A0L = immutableMapCopyOf;
        this.A0e = c48677NGu.A0Z;
        this.A0v = c48677NGu.A0n;
        this.A0w = c48677NGu.A0o;
        this.A0y = c48677NGu.A0q;
        this.A0x = c48677NGu.A0p;
        this.A0R = c48677NGu.A0K;
        this.A15 = c48677NGu.A14;
        this.A0X = c48677NGu.A0S;
        this.A13 = c48677NGu.A12;
        this.A04 = c48677NGu.A04;
        this.A07 = c48677NGu.A07;
        this.A0M = c48677NGu.A0F;
        this.A0N = c48677NGu.A0G;
        this.A0O = c48677NGu.A0H;
        this.A0P = c48677NGu.A0I;
        this.A0D = c48677NGu.A01();
        this.A0H = c48677NGu.A02();
        this.A0Q = c48677NGu.A0J;
        ImmutableList immutableListA0Z2 = AbstractC44815L6u.A0Z(c48677NGu.A0x);
        C24750yX.A0C(immutableListA0Z2);
        this.A0E = immutableListA0Z2;
        ImmutableList immutableListA0Z3 = AbstractC44815L6u.A0Z(c48677NGu.A0v);
        C24750yX.A0C(immutableListA0Z3);
        this.A0C = immutableListA0Z3;
        ImmutableList immutableListA0Z4 = AbstractC44815L6u.A0Z(c48677NGu.A0y);
        C24750yX.A0C(immutableListA0Z4);
        this.A0F = immutableListA0Z4;
        this.A0p = c48677NGu.A0M;
        this.A0o = c48677NGu.A0L;
        if (this.A11 == null && AbstractC44812L6r.A0u(this.A0L).containsKey("userId")) {
            this.A11 = AbstractC165607oQ.A1A(AbstractC44812L6r.A0u(this.A0L), "userId");
        }
        Uri uri2 = this.A09;
        if (uri2 == null) {
            throw AnonymousClass001.A0O();
        }
        if (!AnonymousClass001.A1Q(uri2, "file")) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!uri2.isAbsolute()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        Uri uri3 = this.A08;
        if (uri3 != null) {
            if (!AnonymousClass001.A1Q(uri3, "file")) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (!uri3.isAbsolute()) {
                throw AnonymousClass001.A0P("Check failed.");
            }
        }
    }

    public static final void A00(Parcel parcel, ImmutableMap immutableMap) {
        if (immutableMap == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(immutableMap.size());
        Iterator itA15 = ECH.A15(immutableMap);
        while (itA15.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA15);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String strA0i = AnonymousClass001.A0i(entryA13);
            parcel.writeString(strA0j);
            parcel.writeString(strA0i);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBooleanValue;
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A09, i);
        parcel.writeString(this.A0c);
        parcel.writeParcelable(this.A08, i);
        parcel.writeString(this.A0m);
        parcel.writeString(this.A0W);
        parcel.writeString(this.A0d);
        parcel.writeString(this.A0h);
        parcel.writeString(this.A0U);
        parcel.writeString(this.A0V);
        parcel.writeString(this.A0g);
        parcel.writeString(this.A0l);
        parcel.writeString(this.A0k);
        parcel.writeSerializable(this.A0B);
        parcel.writeString(this.A0a);
        parcel.writeString(this.A10);
        A00(parcel, this.A0J);
        A00(parcel, this.A0I);
        parcel.writeMap(this.A0K);
        parcel.writeInt(this.A03);
        parcel.writeString(this.A11);
        parcel.writeString(this.A0S);
        parcel.writeInt(this.A14 ? 1 : 0);
        parcel.writeString(this.A0T);
        parcel.writeString(this.A0Z);
        parcel.writeString(this.A0i);
        parcel.writeString(this.A0n);
        parcel.writeString(this.A0z);
        parcel.writeInt(this.A12 ? 1 : 0);
        parcel.writeString(this.A0q);
        parcel.writeString(this.A0r);
        parcel.writeString(this.A0u);
        parcel.writeString(this.A0s);
        parcel.writeString(this.A0t);
        parcel.writeLong(this.A05);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeMap(this.A0L);
        parcel.writeString(this.A0e);
        parcel.writeString(this.A0j);
        parcel.writeString(this.A0f);
        parcel.writeString(this.A0b);
        parcel.writeString(this.A0v);
        parcel.writeString(this.A0w);
        parcel.writeString(this.A0y);
        parcel.writeString(this.A0x);
        Boolean bool = this.A0R;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            parcel.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        parcel.writeInt(iBooleanValue);
        parcel.writeInt(this.A15 ? 1 : 0);
        parcel.writeString(this.A0X);
        parcel.writeInt(this.A13 ? 1 : 0);
        parcel.writeLong(this.A06);
        parcel.writeString(this.A0Y);
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A07);
        parcel.writeParcelable(this.A0M, i);
        parcel.writeParcelable(this.A0N, i);
        parcel.writeParcelable(this.A0O, i);
        parcel.writeParcelable(this.A0P, i);
        parcel.writeTypedList(this.A0D);
        parcel.writeTypedList(this.A0H);
        parcel.writeParcelable(this.A0Q, i);
        parcel.writeTypedList(this.A0E);
        parcel.writeTypedList(this.A0C);
        parcel.writeString(this.A0p);
        parcel.writeString(this.A0o);
    }
}
