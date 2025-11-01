package com.facebook.messaging.send.trigger;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18960nH;
import p000X.C4GG;
import p000X.C51R;
import p000X.C51T;
import p000X.QBY;

/* loaded from: classes4.dex */
public final class NavigationTrigger implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(60);
    public String A00;
    public final C51R A01;
    public final ImmutableList A02;
    public final ImmutableMap A03;
    public final ImmutableMap A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public NavigationTrigger(Parcel parcel) {
        this.A09 = C51T.A0L(parcel);
        this.A05 = parcel.readString();
        this.A08 = parcel.readString();
        this.A07 = parcel.readString();
        String string = parcel.readString();
        this.A06 = string != null ? A07(string) : null;
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        this.A02 = ImmutableList.copyOf((Collection) arrayList);
        this.A00 = parcel.readString();
        this.A03 = RegularImmutableMap.A03;
        HashMap map = new HashMap();
        C51T.A0I(parcel, map);
        this.A04 = ImmutableMap.copyOf((Map) map);
        this.A01 = C51R.values()[parcel.readInt()];
    }

    @NeverInline
    public static NavigationTrigger A00(C51R c51r, String str) {
        return new NavigationTrigger(c51r, null, str, null, null, null, null, null, null, false);
    }

    @NeverInline
    public static NavigationTrigger A01(ImmutableList immutableList, String str, String str2) {
        if (str == null) {
            return null;
        }
        return new NavigationTrigger(C51R.A9L, immutableList, str, null, null, str2, null, null, null, true);
    }

    public static NavigationTrigger A02(ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, boolean z) {
        return new NavigationTrigger(C51R.A9L, immutableList, str, str2, str3, str4, str5, null, null, z);
    }

    public static NavigationTrigger A03(String str) {
        return new NavigationTrigger(C51R.A9L, null, str, null, null, null, null, null, null, false);
    }

    public static NavigationTrigger A04(String str) {
        return new NavigationTrigger(C51R.A9L, null, "", null, null, str, null, null, null, true);
    }

    public static NavigationTrigger A05(String str) {
        if (str == null) {
            return null;
        }
        return new NavigationTrigger(C51R.A9L, null, str, null, null, null, null, null, null, true);
    }

    public static NavigationTrigger A06(String str, String str2) {
        return new NavigationTrigger(C51R.A9L, null, str, null, str2, null, null, null, null, false);
    }

    public static String A07(String str) {
        if (str != null) {
            if (QBY.A00.contains(str)) {
                return str;
            }
            C18960nH.A0E("NavigationTrigger", "Unrecognized entry point value. Please use Strings defined in MessengerEntryPointTag.java instead.");
        }
        return null;
    }

    public String A08() {
        return this.A05;
    }

    public String A09() {
        return this.A06;
    }

    public String A0A() {
        String str = this.A06;
        if (str == null) {
            return null;
        }
        StringBuilder sbA0o = AnonymousClass001.A0o(str);
        C4GG it = this.A02.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!strA0h.startsWith(AbstractC76793hO.A00(11)) && !strA0h.startsWith(AbstractC76793hO.A00(10)) && !strA0h.startsWith(AbstractC76793hO.A00(33)) && !strA0h.startsWith("attribution_id_v2")) {
                sbA0o.append(":");
                sbA0o.append(strA0h);
            }
        }
        return sbA0o.toString();
    }

    public String A0B() {
        return this.A07;
    }

    public String A0C() {
        if (this.A09) {
            return this.A05;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(2);
        sb.append(":");
        sb.append(this.A05);
        String str = this.A08;
        if (str != null) {
            sb.append(":");
            sb.append(str);
        }
        return sb.toString();
    }

    public String A0D() {
        return this.A08;
    }

    public String A0E() {
        return this.A00;
    }

    public boolean A0F() {
        return this.A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NavigationTrigger)) {
            return false;
        }
        NavigationTrigger navigationTrigger = (NavigationTrigger) obj;
        return this.A09 == navigationTrigger.A09 && Objects.equal(this.A05, navigationTrigger.A05) && Objects.equal(this.A08, navigationTrigger.A08) && Objects.equal(this.A03, navigationTrigger.A03) && Objects.equal(this.A07, navigationTrigger.A07) && this.A06 == navigationTrigger.A06 && Objects.equal(this.A02, navigationTrigger.A02) && Objects.equal(this.A00, navigationTrigger.A00) && this.A01 == navigationTrigger.A01;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A09), this.A05, this.A08, this.A03, this.A07, this.A06, this.A02, this.A00, this.A01});
    }

    public String toString() {
        return this.A06 != null ? A0A() : A0C();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        String str = this.A06;
        if (str == null) {
            str = null;
        }
        parcel.writeString(str);
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            Preconditions.checkNotNull(immutableList);
            throw C0RU.createAndThrow();
        }
        parcel.writeStringList(immutableList);
        parcel.writeString(this.A00);
        C51T.A0J(parcel, this.A04);
        parcel.writeInt(this.A01.ordinal());
    }

    public NavigationTrigger(C51R c51r, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, Map map, Map map2, boolean z) {
        ImmutableMap immutableMapCopyOf;
        ImmutableMap immutableMapCopyOf2;
        if (str != null) {
            this.A05 = str;
            this.A08 = str2;
            this.A07 = str3;
            this.A09 = z;
            if (map == null) {
                immutableMapCopyOf = RegularImmutableMap.A03;
            } else {
                immutableMapCopyOf = ImmutableMap.copyOf(map);
            }
            this.A03 = immutableMapCopyOf;
            if (map2 == null) {
                immutableMapCopyOf2 = RegularImmutableMap.A03;
            } else {
                immutableMapCopyOf2 = ImmutableMap.copyOf(map2);
            }
            this.A04 = immutableMapCopyOf2;
            this.A06 = str4;
            this.A02 = immutableList == null ? ImmutableList.m410of() : immutableList;
            this.A00 = str5;
            this.A01 = c51r;
            return;
        }
        Preconditions.checkNotNull(str);
        throw C0RU.createAndThrow();
    }
}
