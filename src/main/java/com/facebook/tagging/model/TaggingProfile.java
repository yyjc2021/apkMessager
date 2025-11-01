package com.facebook.tagging.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.user.model.Name;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165647oU;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44811L6q;
import p000X.AbstractC56223RyW;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C48206Mvv;
import p000X.C51248OoS;
import p000X.C51T;
import p000X.EnumC28091Ch;
import p000X.EnumC56758SUs;
import p000X.MWB;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class TaggingProfile implements Comparable, Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(50);
    public double A00;
    public long A01;
    public EnumC56758SUs A02;
    public EnumC28091Ch A03;
    public Type A04;
    public Name A05;
    public ImmutableList A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    public enum Type {
        UNKNOWN,
        TEXT,
        SELF,
        USER,
        PAGE,
        FAMILY_NONUSER_MEMBER,
        PRODUCT,
        EMOJI,
        DITTO_USER,
        GROUP,
        GROUPRULE,
        GROUP_RULES_TAGGING_ENTRY,
        EVENT,
        HASHTAG,
        PAGE_WHATSAPP_NUMBER,
        BATCH_MENTIONS
    }

    public TaggingProfile(C48206Mvv c48206Mvv) {
        this.A06 = ImmutableList.m410of();
        this.A05 = c48206Mvv.A05;
        this.A01 = c48206Mvv.A01;
        this.A0A = c48206Mvv.A08;
        this.A08 = null;
        this.A0E = c48206Mvv.A0B;
        this.A04 = c48206Mvv.A04;
        this.A0J = false;
        this.A0C = c48206Mvv.A09;
        this.A0D = c48206Mvv.A0A;
        this.A09 = c48206Mvv.A07;
        this.A0H = c48206Mvv.A0C;
        this.A0P = c48206Mvv.A0G;
        this.A0F = null;
        this.A02 = c48206Mvv.A02;
        this.A0O = false;
        this.A0K = c48206Mvv.A0D;
        this.A0M = c48206Mvv.A0F;
        this.A0L = c48206Mvv.A0E;
        this.A00 = c48206Mvv.A00;
        this.A0I = null;
        this.A07 = null;
        this.A03 = c48206Mvv.A03;
        this.A06 = c48206Mvv.A06;
        this.A0B = null;
        this.A0N = false;
        this.A0G = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public TaggingProfile(EnumC56758SUs enumC56758SUs, EnumC28091Ch enumC28091Ch, Type type, Name name, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, double d, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A06 = ImmutableList.m410of();
        this.A05 = name;
        this.A01 = j;
        this.A0A = str4;
        this.A08 = str2;
        this.A0E = str7;
        this.A04 = type;
        this.A0J = z;
        this.A0C = str5;
        this.A0D = str6;
        this.A09 = str3;
        this.A0H = str9;
        this.A0P = false;
        this.A0F = null;
        this.A02 = enumC56758SUs;
        this.A0O = z6;
        this.A0K = z2;
        this.A0M = z4;
        this.A0L = z3;
        this.A00 = d;
        this.A0I = str10;
        this.A07 = str;
        this.A03 = enumC28091Ch;
        this.A06 = immutableList;
        this.A0B = null;
        this.A0N = z5;
        this.A0G = str8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static Type A00(String str) {
        if (str != null) {
            Preconditions.checkArgument(!C18M.A00(143).equals(str));
            switch (str.hashCode()) {
                case -1932766292:
                    if (str.equals(AbstractC36434HSp.A00(74))) {
                        return Type.HASHTAG;
                    }
                    break;
                case -1038540822:
                    if (str.equals(AbstractC36434HSp.A00(82))) {
                        return Type.PAGE_WHATSAPP_NUMBER;
                    }
                    break;
                case 2479791:
                    if (str.equals("Page")) {
                        return Type.PAGE;
                    }
                    break;
                case 2645995:
                    if (str.equals("User")) {
                        return Type.USER;
                    }
                    break;
                case 67338874:
                    if (str.equals(AbstractC56223RyW.A00(1))) {
                        return Type.EVENT;
                    }
                    break;
                case 69076575:
                    if (str.equals("Group")) {
                        return Type.GROUP;
                    }
                    break;
                case 520931835:
                    if (str.equals("GroupRule")) {
                        return Type.GROUPRULE;
                    }
                    break;
                case 1562753717:
                    if (str.equals("GroupRulesTaggingEntry")) {
                        return Type.GROUP_RULES_TAGGING_ENTRY;
                    }
                    break;
                case 1942302979:
                    if (str.equals(AbstractC36434HSp.A00(182))) {
                        return Type.BATCH_MENTIONS;
                    }
                    break;
            }
        }
        return Type.UNKNOWN;
    }

    public static ArrayList A01(MWB mwb, List list) {
        boolean z = mwb.A0F;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TaggingProfile taggingProfile = (TaggingProfile) it.next();
            if (z || taggingProfile.A04 != Type.SELF) {
                if (mwb.A0B || taggingProfile.A04 != Type.USER) {
                    if (mwb.A0E || taggingProfile.A04 != Type.PAGE) {
                        Type type = taggingProfile.A04;
                        if (type != Type.TEXT && (mwb.A0C || type != Type.GROUP)) {
                            arrayListA0t.add(taggingProfile);
                        }
                    }
                }
            }
        }
        return arrayListA0t;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.valueOf(this.A01).compareTo(Long.valueOf(((TaggingProfile) obj).A01));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof TaggingProfile) && ((TaggingProfile) obj).A01 == this.A01;
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(Long.valueOf(this.A01));
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("%s (%s: %d)", this.A05, this.A04, Long.valueOf(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A05, 0);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A07);
        parcel.writeInt(AbstractC165647oU.A08(this.A04));
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeString(this.A0F);
        C51T.A0F(parcel, this.A02);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        C51T.A0F(parcel, this.A03);
        parcel.writeDouble(this.A00);
        ImmutableList immutableList = this.A06;
        if (immutableList == null) {
            Preconditions.checkNotNull(immutableList);
            throw C0RU.createAndThrow();
        }
        parcel.writeStringList(immutableList);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeString(this.A0G);
    }
}
