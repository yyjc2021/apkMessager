package com.facebook.rapidreporting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.guidedaction.GuidedActionItem;
import com.facebook.rapidreporting.util.Range;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18O;
import p000X.C38022I4p;
import p000X.C44839L7x;
import p000X.C4GG;
import p000X.C51T;
import p000X.C58462jc;
import p000X.EnumC39839Ivk;
import p000X.EnumC39965Ixm;
import p000X.HT4;
import p000X.I87;
import p000X.NQ3;
import p000X.SXZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class DialogStateData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(41);
    public C58462jc A00;
    public C58462jc A01;
    public C38022I4p A02;
    public I87 A03;
    public EnumC39839Ivk A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public final DialogConfig A0I;
    public final List A0J;
    public final Set A0K;
    public final List A0L;

    public DialogStateData(Parcel parcel) {
        this.A04 = EnumC39839Ivk.FEEDBACK;
        this.A06 = null;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A0J = arrayListA0t;
        this.A08 = null;
        this.A0E = false;
        this.A0A = true;
        this.A0H = false;
        this.A09 = AnonymousClass001.A0t();
        this.A0G = false;
        this.A0F = false;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        this.A0L = arrayListA0t2;
        this.A0D = false;
        this.A0C = false;
        this.A0B = false;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        this.A0K = hashSetA0x;
        this.A0I = (DialogConfig) C18O.A07(parcel, DialogConfig.class);
        this.A04 = EnumC39839Ivk.values()[parcel.readInt()];
        this.A02 = (C38022I4p) NQ3.A01(parcel);
        this.A00 = (C58462jc) NQ3.A01(parcel);
        this.A06 = parcel.readString();
        parcel.readList(arrayListA0t, Tag.class.getClassLoader());
        this.A08 = parcel.readString();
        this.A0E = A00(parcel);
        this.A0A = A00(parcel);
        this.A0H = A00(parcel);
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        this.A09 = arrayListA0t3;
        parcel.readList(arrayListA0t3, GuidedActionItem.class.getClassLoader());
        this.A0G = A00(parcel);
        this.A0F = C51T.A0L(parcel);
        parcel.readStringList(arrayListA0t2);
        this.A0D = A00(parcel);
        this.A03 = (I87) NQ3.A01(parcel);
        this.A0C = A00(parcel);
        this.A0B = A00(parcel);
        this.A05 = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.readStringList(arrayListCreateStringArrayList);
        hashSetA0x.addAll(arrayListCreateStringArrayList);
    }

    public static boolean A00(Parcel parcel) {
        return ((Boolean) parcel.readValue(Boolean.class.getClassLoader())).booleanValue();
    }

    public ImmutableList A01() {
        HT4 ht4A0J;
        C38022I4p c38022I4p = this.A02;
        if (c38022I4p == null || (ht4A0J = C18N.A0J(c38022I4p, C58462jc.class, -2060497896, 177872488)) == null) {
            return null;
        }
        return Range.A00(ht4A0J.A0c(-938283306, C58462jc.class, -222063131));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A02() {
        boolean z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (GuidedActionItem guidedActionItem : this.A09) {
            SXZ sxz = guidedActionItem.A00;
            if (sxz == SXZ.A0B) {
                z = this.A0D;
            }
            String str = guidedActionItem.A08;
            String str2 = guidedActionItem.A05;
            String str3 = guidedActionItem.A04;
            String str4 = guidedActionItem.A03;
            String str5 = guidedActionItem.A02;
            String str6 = guidedActionItem.A0A;
            String str7 = guidedActionItem.A09;
            boolean z2 = guidedActionItem.A0B;
            boolean z3 = guidedActionItem.A0E;
            boolean z4 = guidedActionItem.A0D;
            String str8 = guidedActionItem.A06;
            GuidedActionItem guidedActionItem2 = new GuidedActionItem();
            guidedActionItem2.A01 = C0RG.A00;
            guidedActionItem2.A08 = str;
            guidedActionItem2.A05 = str2;
            guidedActionItem2.A04 = str3;
            guidedActionItem2.A03 = str4;
            guidedActionItem2.A02 = str5;
            guidedActionItem2.A0A = str6;
            guidedActionItem2.A09 = str7;
            guidedActionItem2.A00 = sxz;
            guidedActionItem2.A0B = z2;
            guidedActionItem2.A0C = z;
            if (z2) {
                guidedActionItem2.A01 = C0RG.A0j;
            }
            if (z) {
                guidedActionItem2.A01 = C0RG.A0N;
            }
            guidedActionItem2.A0E = z3;
            guidedActionItem2.A0D = z4;
            guidedActionItem2.A06 = str8;
            arrayListA0t.add(guidedActionItem2);
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public void A03(C38022I4p c38022I4p) {
        ImmutableList immutableListA0Z = c38022I4p.A0Z(-311781630);
        if (immutableListA0Z != null) {
            this.A0K.addAll(immutableListA0Z);
        }
        this.A02 = c38022I4p;
        List list = this.A0J;
        list.clear();
        C4GG c4ggA0T = AbstractC36440HSv.A0T(c38022I4p, C58462jc.class, -246564796, 2010689673);
        while (c4ggA0T.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0T);
            Tag tag = new Tag();
            tag.A08 = AnonymousClass001.A0t();
            tag.A0A = true;
            HT4 ht4 = (HT4) ht4A0V.A0Q(C58462jc.class, -774249549);
            if (ht4 != null) {
                tag.A06 = ht4.A0k();
            }
            tag.A07 = ht4A0V.A0t(-763807553);
            tag.A0B = ht4A0V.getBooleanValue(1191572123);
            tag.A09 = ht4A0V.getBooleanValue(499069567);
            tag.A00 = ht4A0V.getIntValue(-1165461084);
            tag.A0A = ht4A0V.getBooleanValue(-1916279311);
            tag.A01 = null;
            C4GG c4ggA0T2 = AbstractC36440HSv.A0T(ht4A0V, C58462jc.class, -2079582536, -2130358826);
            while (c4ggA0T2.hasNext()) {
                HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0T2);
                ArrayList arrayList = tag.A08;
                Tag tag2 = new Tag();
                tag2.A08 = AnonymousClass001.A0t();
                tag2.A0A = true;
                HT4 ht42 = (HT4) ht4A0V2.A0Q(C58462jc.class, 1766308393);
                if (ht42 != null) {
                    tag2.A06 = ht42.A0k();
                }
                tag2.A07 = ht4A0V2.A0t(-763807553);
                tag2.A0A = ht4A0V2.getBooleanValue(-1916279311);
                tag2.A0B = ht4A0V2.getBooleanValue(1191572123);
                tag2.A09 = ht4A0V2.getBooleanValue(499069567);
                tag2.A00 = ht4A0V2.getIntValue(-1165461084);
                tag2.A01 = tag;
                Enum enumA0h = ht4A0V2.A0h(EnumC39965Ixm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 628210098);
                if (enumA0h != null) {
                    tag2.A03 = enumA0h.toString();
                }
                HT4 ht4A0J = C18N.A0J(ht4A0V2, C58462jc.class, 1581822347, -1330226816);
                if (ht4A0J != null) {
                    tag2.A02 = ht4A0J.A0k();
                }
                arrayList.add(tag2);
            }
            HT4 ht4A0J2 = C18N.A0J(ht4A0V, C58462jc.class, -1035029999, 879902191);
            if (ht4A0J2 != null) {
                tag.A05 = ht4A0J2.A0k();
            }
            Enum enumA0h2 = ht4A0V.A0h(EnumC39965Ixm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 628210098);
            if (enumA0h2 != null) {
                tag.A03 = enumA0h2.toString();
            }
            HT4 ht4A0J3 = C18N.A0J(ht4A0V, C58462jc.class, 1581822347, -998435837);
            if (ht4A0J3 != null) {
                tag.A02 = ht4A0J3.A0k();
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(tag);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A0I, 0);
        AbstractC93734aB.A1J(parcel, this.A04);
        NQ3.A09(parcel, this.A02);
        NQ3.A09(parcel, this.A00);
        parcel.writeString(this.A06);
        parcel.writeList(this.A0J);
        parcel.writeString(this.A08);
        AbstractC36439HSu.A18(parcel, this.A0E);
        AbstractC36439HSu.A18(parcel, this.A0A);
        AbstractC36439HSu.A18(parcel, this.A0H);
        parcel.writeList(this.A09);
        AbstractC36439HSu.A18(parcel, this.A0G);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeStringList(this.A0L);
        AbstractC36439HSu.A18(parcel, this.A0D);
        NQ3.A09(parcel, this.A03);
        AbstractC36439HSu.A18(parcel, this.A0C);
        AbstractC36439HSu.A18(parcel, this.A0B);
        parcel.writeString(this.A05);
        parcel.writeStringList(AnonymousClass001.A0v(this.A0K));
    }

    public DialogStateData(DialogConfig dialogConfig) {
        this.A04 = EnumC39839Ivk.FEEDBACK;
        this.A06 = null;
        this.A0J = AnonymousClass001.A0t();
        this.A08 = null;
        this.A0E = false;
        this.A0A = true;
        this.A0H = false;
        this.A09 = AnonymousClass001.A0t();
        this.A0G = false;
        this.A0F = false;
        this.A0L = AnonymousClass001.A0t();
        this.A0D = false;
        this.A0C = false;
        this.A0B = false;
        this.A0K = AnonymousClass001.A0x();
        this.A0I = dialogConfig;
    }
}
