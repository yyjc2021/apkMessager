package com.facebook.graphql.executor;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphservice.interfaces.Summary;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC1519679d;
import p000X.AbstractC29301Ir;
import p000X.AnonymousClass001;
import p000X.C0AF;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C51T;
import p000X.EnumC94414bQ;
import p000X.InterfaceC39441nf;
import p000X.NQ3;

/* loaded from: classes4.dex */
public class GraphQLResult extends AbstractC1519679d implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(6);
    public C0AF A00;
    public Set A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final Map A05;
    public final Map A06;
    public final boolean A07;
    public final Class A08;
    public final transient long A09;
    public final transient long A0A;

    /* JADX WARN: Illegal instructions before constructor call */
    public GraphQLResult(Parcel parcel) {
        Object objA01;
        int i = parcel.readInt();
        if (i == 1) {
            objA01 = NQ3.A05(parcel);
        } else {
            if (i != 0) {
                throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Unknown value ", i));
            }
            objA01 = NQ3.A01(parcel);
        }
        super((EnumC94414bQ) parcel.readSerializable(), null, objA01, parcel.readLong());
        Class cls = (Class) parcel.readSerializable();
        this.A08 = cls;
        ClassLoader classLoader = cls != null ? cls.getClassLoader() : null;
        ArrayList arrayListA0p = C18O.A0p(parcel, String.class);
        this.A01 = arrayListA0p != null ? ImmutableSet.A08(arrayListA0p) : null;
        this.A06 = parcel.readHashMap(classLoader);
        this.A05 = parcel.readHashMap(classLoader);
        this.A09 = -1L;
        this.A0A = -1L;
        this.A07 = C51T.A0L(parcel);
        this.A03 = parcel.readString();
        this.A02 = parcel.readString();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A04 = arrayListA0t;
        parcel.readList(arrayListA0t, classLoader);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Object obj = super.A03;
        boolean z = true;
        if (obj instanceof List) {
            parcel.writeInt(1);
            NQ3.A0A(parcel, (List) obj);
        } else {
            if (obj != null && !(obj instanceof InterfaceC39441nf)) {
                z = false;
            }
            Preconditions.checkState(z);
            parcel.writeInt(0);
            NQ3.A09(parcel, (InterfaceC39441nf) obj);
        }
        parcel.writeSerializable(super.A01);
        parcel.writeLong(super.A00);
        parcel.writeSerializable(this.A08);
        Set set = this.A01;
        parcel.writeList(set == null ? null : AbstractC29301Ir.A02(set));
        parcel.writeMap(this.A06);
        parcel.writeMap(this.A05);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeList(this.A04);
    }

    public GraphQLResult(C0AF c0af, EnumC94414bQ enumC94414bQ, Summary summary, Object obj, String str, String str2, List list, Map map, Map map2, Set set, long j, long j2, long j3, boolean z) {
        super(enumC94414bQ, summary, obj, j);
        this.A08 = obj == null ? null : obj.getClass();
        this.A01 = set;
        this.A06 = map;
        this.A05 = map2;
        this.A0A = j2;
        this.A09 = j3;
        this.A07 = z;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = c0af;
        this.A04 = list;
    }

    public GraphQLResult(EnumC94414bQ enumC94414bQ, Summary summary, Object obj, long j) {
        this(null, enumC94414bQ, summary, obj, null, null, null, null, null, null, j, -1L, -1L, true);
    }
}
