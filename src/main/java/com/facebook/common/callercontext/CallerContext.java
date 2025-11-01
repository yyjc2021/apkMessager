package com.facebook.common.callercontext;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC54002ao;
import p000X.AnonymousClass001;
import p000X.AnonymousClass542;
import p000X.C03T;
import p000X.C0CO;
import p000X.C0RU;
import p000X.C18O;
import p000X.C61592qo;
import p000X.C82733sb;
import p000X.InterfaceC83863v3;

/* loaded from: classes2.dex */
public final class CallerContext implements Parcelable {
    public static boolean A07;
    public static final CallerContext A08 = new CallerContext(null, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, null, null, null, null);
    public static final Parcelable.Creator CREATOR = new C61592qo(5);
    public int A00;
    public final ContextChain A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final Map A06;

    public CallerContext(Parcel parcel) {
        this.A03 = parcel.readString();
        this.A04 = parcel.readString();
        this.A02 = parcel.readString();
        this.A05 = parcel.readString();
        this.A01 = (ContextChain) C18O.A07(parcel, ContextChain.class);
        this.A06 = parcel.readHashMap(HashMap.class.getClassLoader());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CallerContext A00(Context context) {
        if (context == 0) {
            return null;
        }
        Class<?> cls = context.getClass();
        if (!InterfaceC83863v3.class.isAssignableFrom(cls)) {
            return A0C(C03T.A00(cls), XplatRemoteAsset.UNKNOWN);
        }
        InterfaceC83863v3 interfaceC83863v3 = (InterfaceC83863v3) context;
        if (interfaceC83863v3 != null) {
            return A08(interfaceC83863v3.getClass(), interfaceC83863v3.AYw());
        }
        return null;
    }

    public static CallerContext A01(CallerContext callerContext, ContextChain contextChain) {
        if (callerContext != null) {
            return contextChain != null ? new CallerContext(contextChain, callerContext.A03, callerContext.A02, callerContext.A04, callerContext.A05) : callerContext;
        }
        if (contextChain != null) {
            return A04(contextChain);
        }
        return null;
    }

    public static CallerContext A02(CallerContext callerContext, ContextChain contextChain, String str) {
        return new CallerContext(contextChain, callerContext.A03, callerContext.A02, str, callerContext.A05);
    }

    public static CallerContext A03(CallerContext callerContext, String str) {
        return callerContext.A04 != null ? callerContext : new CallerContext(callerContext.A03, callerContext.A02, str, callerContext.A05);
    }

    @NeverInline
    public static CallerContext A04(ContextChain contextChain) {
        return new CallerContext(contextChain, contextChain.A04, (String) null, (String) null, (String) null);
    }

    public static CallerContext A05(ContextChain contextChain, String str) {
        A0F(str);
        return new CallerContext(contextChain, str, (String) null, (String) null, (String) null);
    }

    public static CallerContext A06(Class cls) {
        return new CallerContext((ContextChain) null, cls, (String) null, (String) null, (String) null);
    }

    public static CallerContext A07(Class cls) {
        return new CallerContext(C03T.A00(cls), null, null, null);
    }

    public static CallerContext A08(Class cls, String str) {
        return new CallerContext((ContextChain) null, cls, str, str, str);
    }

    public static CallerContext A09(Class cls, String str) {
        return new CallerContext((ContextChain) null, cls, (String) null, str, (String) null);
    }

    public static CallerContext A0A(Class cls, String str, String str2) {
        return new CallerContext((ContextChain) null, cls, str, str2, str);
    }

    public static CallerContext A0B(String str) {
        A0F(str);
        return new CallerContext((ContextChain) null, str, (String) null, (String) null, (String) null);
    }

    public static CallerContext A0C(String str, String str2) {
        A0F(str);
        return new CallerContext(str, str2, str2, str2);
    }

    @NeverInline
    public static CallerContext A0D(String str, String str2) {
        A0F(str);
        return new CallerContext((ContextChain) null, str, (String) null, str2, (String) null);
    }

    public static CallerContext A0E(String str, String str2, String str3) {
        A0F(str);
        return new CallerContext((ContextChain) null, str, str2, str3, str2);
    }

    public static void A0F(String str) {
        if (str == null || str.isEmpty()) {
            throw AnonymousClass001.A0L("callingClassName for the CallerContext cannot be null nor empty.");
        }
    }

    public String A0G() {
        String str = this.A03;
        return str == null ? "nil" : str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CallerContext) {
            CallerContext callerContext = (CallerContext) obj;
            if (AbstractC54002ao.A01(this.A03, callerContext.A03) && AbstractC54002ao.A01(this.A02, callerContext.A02) && AbstractC54002ao.A01(this.A04, callerContext.A04) && AbstractC54002ao.A01(this.A05, callerContext.A05) && AbstractC54002ao.A01(this.A01, callerContext.A01) && AbstractC54002ao.A01(this.A06, callerContext.A06)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iA00;
        boolean z = A07;
        if (!z || (iA00 = this.A00) == 0) {
            String str = this.A03;
            iA00 = AnonymousClass542.A00(this.A06, AnonymousClass542.A00(this.A01, AnonymousClass542.A00(this.A05, AnonymousClass542.A00(this.A04, AnonymousClass542.A00(this.A02, str != null ? str.hashCode() : 0)))));
            if (z) {
                this.A00 = iA00;
            }
        }
        return iA00;
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, this.A03, "Calling Class Name");
        C82733sb.A00(c82733sbA00, this.A02, "Analytics Tag");
        C82733sb.A00(c82733sbA00, this.A04, "Feature tag");
        C82733sb.A00(c82733sbA00, this.A05, "Module Analytics Tag");
        C82733sb.A00(c82733sbA00, this.A01, "Context Chain");
        C82733sb.A00(c82733sbA00, this.A06, "Request Tags");
        return c82733sbA00.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A01, i);
        parcel.writeMap(this.A06);
    }

    public CallerContext(ContextChain contextChain, Class cls, String str, String str2, String str3) {
        if (cls != null) {
            this.A03 = C03T.A00(cls);
            this.A02 = str;
            this.A04 = str2;
            this.A05 = str3;
            this.A01 = contextChain;
            this.A06 = null;
            return;
        }
        C0CO.A02(cls);
        throw C0RU.createAndThrow();
    }

    public CallerContext(ContextChain contextChain, String str, String str2, String str3, String str4, Map map) {
        this.A03 = str;
        this.A02 = str2;
        this.A05 = str4;
        this.A04 = str3;
        this.A01 = contextChain;
        this.A06 = map;
    }

    public CallerContext(ContextChain contextChain, String str, String str2, String str3, String str4) {
        this.A03 = str;
        this.A02 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A01 = contextChain;
        this.A06 = null;
    }

    public CallerContext(String str, String str2, String str3, String str4) {
        this.A03 = str;
        this.A02 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A01 = null;
        this.A06 = null;
    }
}
