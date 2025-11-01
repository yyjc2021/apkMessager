package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47418Mhn;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C48761NRv;
import p000X.InterfaceC33531cC;
import p000X.OGT;

@Deprecated
/* loaded from: classes9.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements InterfaceC33531cC, ReflectedParcelable {
    public static final GoogleSignInOptions A0B;
    public static final GoogleSignInOptions A0C;
    public static final Scope A0D = new Scope("profile");
    public static final Scope A0E = new Scope("email");
    public static final Scope A0F = new Scope("openid");
    public static final Scope A0G;
    public static final Scope A0H;
    public static final Comparator A0I;
    public static final Parcelable.Creator CREATOR;
    public Account A00;
    public String A01;
    public String A02;
    public String A03;
    public ArrayList A04;
    public boolean A05;
    public Map A06;
    public final int A07;
    public final ArrayList A08;
    public final boolean A09;
    public final boolean A0A;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        A0G = scope;
        A0H = new Scope("https://www.googleapis.com/auth/games");
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashMap mapA0w = AnonymousClass001.A0w();
        hashSetA0x.add(A0F);
        hashSetA0x.add(A0D);
        A0C = AbstractC47418Mhn.A00(null, null, null, null, mapA0w, hashSetA0x, false, false, false);
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        hashSetA0x2.add(scope);
        hashSetA0x2.addAll(Arrays.asList(new Scope[0]));
        A0B = AbstractC47418Mhn.A00(null, null, null, null, mapA0w2, hashSetA0x2, false, false, false);
        CREATOR = C48761NRv.A01(60);
        A0I = new OGT();
    }

    public GoogleSignInOptions(Account account, String str, String str2, String str3, ArrayList arrayList, Map map, int i, boolean z, boolean z2, boolean z3) {
        this.A07 = i;
        this.A08 = arrayList;
        this.A00 = account;
        this.A05 = z;
        this.A09 = z2;
        this.A0A = z3;
        this.A01 = str;
        this.A02 = str2;
        this.A04 = AnonymousClass001.A0v(map.values());
        this.A06 = map;
        this.A03 = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[Catch: ClassCastException -> 0x007c, TryCatch #0 {ClassCastException -> 0x007c, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x0016, B:11:0x0028, B:13:0x0032, B:15:0x0036, B:17:0x003a, B:19:0x0042, B:21:0x004a, B:29:0x0063, B:31:0x0069, B:33:0x006f, B:22:0x004f, B:25:0x0058), top: B:40:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f A[Catch: ClassCastException -> 0x007c, TryCatch #0 {ClassCastException -> 0x007c, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x0016, B:11:0x0028, B:13:0x0032, B:15:0x0036, B:17:0x003a, B:19:0x0042, B:21:0x004a, B:29:0x0063, B:31:0x0069, B:33:0x006f, B:22:0x004f, B:25:0x0058), top: B:40:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        String str;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.A04.isEmpty() && googleSignInOptions.A04.isEmpty()) {
                ArrayList arrayList = this.A08;
                int size = arrayList.size();
                ArrayList arrayList2 = googleSignInOptions.A08;
                if (size == AnonymousClass001.A0v(arrayList2).size() && arrayList.containsAll(AnonymousClass001.A0v(arrayList2))) {
                    Account account = this.A00;
                    if (account == null) {
                        if (googleSignInOptions.A00 == null) {
                            str = this.A01;
                            if (TextUtils.isEmpty(str)) {
                                if (!str.equals(googleSignInOptions.A01)) {
                                    return false;
                                }
                            } else if (TextUtils.isEmpty(googleSignInOptions.A01)) {
                            }
                            if (this.A0A == googleSignInOptions.A0A && this.A05 == googleSignInOptions.A05 && this.A09 == googleSignInOptions.A09) {
                                if (!TextUtils.equals(this.A03, googleSignInOptions.A03)) {
                                    return true;
                                }
                            }
                        }
                    } else if (account.equals(googleSignInOptions.A00)) {
                        str = this.A01;
                        if (TextUtils.isEmpty(str)) {
                        }
                        if (this.A0A == googleSignInOptions.A0A) {
                            if (!TextUtils.equals(this.A03, googleSignInOptions.A03)) {
                            }
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public int hashCode() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayList = this.A08;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayListA0t.add(((Scope) arrayList.get(i)).A01);
        }
        Collections.sort(arrayListA0t);
        return ((((((((((((arrayListA0t.hashCode() + 31) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A01)) * 31) + (this.A0A ? 1 : 0)) * 31) + (this.A05 ? 1 : 0)) * 31) + (this.A09 ? 1 : 0)) * 31) + C18P.A05(this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA02 = AbstractC44813L6s.A02(parcel, this.A07);
        AbstractC48712Cu.A0C(parcel, AnonymousClass001.A0v(this.A08), 2);
        AbstractC48712Cu.A09(parcel, this.A00, 3, i);
        AbstractC48712Cu.A08(parcel, 4, this.A05);
        AbstractC48712Cu.A08(parcel, 5, this.A09);
        AbstractC48712Cu.A08(parcel, 6, this.A0A);
        AbstractC48712Cu.A0A(parcel, this.A01, 7);
        AbstractC48712Cu.A0A(parcel, this.A02, 8);
        AbstractC48712Cu.A0C(parcel, this.A04, 9);
        AbstractC48712Cu.A0A(parcel, this.A03, 10);
        AbstractC48712Cu.A05(parcel, iA02);
    }
}
