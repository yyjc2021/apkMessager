package com.facebook.payments.p2p.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.p2p.interfaces.P2pPaymentCustomConfig;
import com.facebook.payments.p2p.model.MarketplaceTransactionDisclaimerScreenDataParcelable;
import com.facebook.payments.p2p.model.P2pPromotionScreenInfoParcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.EnumC39957Ixe;
import p000X.LBG;
import p000X.MGg;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class P2pPaymentConfig implements Parcelable {
    public static volatile TriState A0R;
    public static volatile P2pPaymentMemoViewConfig A0S;
    public static volatile ImmutableList A0T;
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(33);
    public EnumC39957Ixe A00;
    public TriState A01;
    public ThreadKey A02;
    public CurrencyAmount A03;
    public CurrencyAmount A04;
    public PaymentsDecoratorAnimation A05;
    public MGg A06;
    public LBG A07;
    public P2pPaymentMemoViewConfig A08;
    public P2pPaymentCustomConfig A09;
    public MarketplaceTransactionDisclaimerScreenDataParcelable A0A;
    public P2pPromotionScreenInfoParcelable A0B;
    public ImmutableList A0C;
    public ImmutableList A0D;
    public Boolean A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public Set A0O;
    public boolean A0P;
    public boolean A0Q;

    public P2pPaymentConfig(EnumC39957Ixe enumC39957Ixe, TriState triState, ThreadKey threadKey, CurrencyAmount currencyAmount, CurrencyAmount currencyAmount2, PaymentsDecoratorAnimation paymentsDecoratorAnimation, MGg mGg, LBG lbg, P2pPaymentMemoViewConfig p2pPaymentMemoViewConfig, P2pPaymentCustomConfig p2pPaymentCustomConfig, MarketplaceTransactionDisclaimerScreenDataParcelable marketplaceTransactionDisclaimerScreenDataParcelable, P2pPromotionScreenInfoParcelable p2pPromotionScreenInfoParcelable, ImmutableList immutableList, ImmutableList immutableList2, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Set set, boolean z, boolean z2) {
        this.A0P = z;
        C2N6.A07(str, "currencyCode");
        this.A0F = str;
        this.A09 = p2pPaymentCustomConfig;
        this.A05 = paymentsDecoratorAnimation;
        this.A0G = str2;
        this.A0C = immutableList;
        this.A0D = immutableList2;
        this.A0H = str3;
        this.A0Q = z2;
        C2N6.A07(lbg, "loggingModule");
        this.A07 = lbg;
        C2N6.A07(str4, "loggingObjectId");
        this.A0I = str4;
        this.A03 = currencyAmount;
        this.A08 = p2pPaymentMemoViewConfig;
        this.A04 = currencyAmount2;
        C2N6.A07(mGg, "p2pFlowStyle");
        this.A06 = mGg;
        this.A0A = marketplaceTransactionDisclaimerScreenDataParcelable;
        this.A0B = p2pPromotionScreenInfoParcelable;
        this.A0J = str5;
        this.A00 = enumC39957Ixe;
        this.A0K = str6;
        this.A0L = str7;
        this.A0M = str8;
        C2N6.A07(str9, "sessionId");
        this.A0N = str9;
        this.A01 = triState;
        this.A0E = bool;
        this.A02 = threadKey;
        this.A0O = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private TriState A00() {
        if (this.A0O.contains("shouldOpenThemePicker")) {
            return this.A01;
        }
        if (A0R == null) {
            synchronized (this) {
                if (A0R == null) {
                    A0R = TriState.UNSET;
                }
            }
        }
        return A0R;
    }

    public P2pPaymentMemoViewConfig A01() {
        if (this.A0O.contains("memoViewData")) {
            return this.A08;
        }
        if (A0S == null) {
            synchronized (this) {
                if (A0S == null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    P2pPaymentMemoViewConfig p2pPaymentMemoViewConfig = new P2pPaymentMemoViewConfig();
                    p2pPaymentMemoViewConfig.A00 = 36;
                    p2pPaymentMemoViewConfig.A01 = 1;
                    p2pPaymentMemoViewConfig.A02 = null;
                    p2pPaymentMemoViewConfig.A03 = null;
                    p2pPaymentMemoViewConfig.A04 = Collections.unmodifiableSet(hashSetA0x);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0S = p2pPaymentMemoViewConfig;
                }
            }
        }
        return A0S;
    }

    public ImmutableList A02() {
        if (this.A0O.contains("enabledActions")) {
            return this.A0C;
        }
        if (A0T == null) {
            synchronized (this) {
                if (A0T == null) {
                    A0T = ImmutableList.m412of((Object) "REQUEST", (Object) "SEND");
                }
            }
        }
        return A0T;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2pPaymentConfig) {
                P2pPaymentConfig p2pPaymentConfig = (P2pPaymentConfig) obj;
                if (this.A0P != p2pPaymentConfig.A0P || !C24750yX.areEqual(this.A0F, p2pPaymentConfig.A0F) || !C24750yX.areEqual(this.A09, p2pPaymentConfig.A09) || this.A05 != p2pPaymentConfig.A05 || !C24750yX.areEqual(this.A0G, p2pPaymentConfig.A0G) || !C24750yX.areEqual(A02(), p2pPaymentConfig.A02()) || !C24750yX.areEqual(this.A0D, p2pPaymentConfig.A0D) || !C24750yX.areEqual(this.A0H, p2pPaymentConfig.A0H) || this.A0Q != p2pPaymentConfig.A0Q || this.A07 != p2pPaymentConfig.A07 || !C24750yX.areEqual(this.A0I, p2pPaymentConfig.A0I) || !C24750yX.areEqual(this.A03, p2pPaymentConfig.A03) || !C24750yX.areEqual(A01(), p2pPaymentConfig.A01()) || !C24750yX.areEqual(this.A04, p2pPaymentConfig.A04) || this.A06 != p2pPaymentConfig.A06 || !C24750yX.areEqual(this.A0A, p2pPaymentConfig.A0A) || !C24750yX.areEqual(this.A0B, p2pPaymentConfig.A0B) || !C24750yX.areEqual(this.A0J, p2pPaymentConfig.A0J) || this.A00 != p2pPaymentConfig.A00 || !C24750yX.areEqual(this.A0K, p2pPaymentConfig.A0K) || !C24750yX.areEqual(this.A0L, p2pPaymentConfig.A0L) || !C24750yX.areEqual(this.A0M, p2pPaymentConfig.A0M) || !C24750yX.areEqual(this.A0N, p2pPaymentConfig.A0N) || A00() != p2pPaymentConfig.A00() || !C24750yX.areEqual(this.A0E, p2pPaymentConfig.A0E) || !C24750yX.areEqual(this.A02, p2pPaymentConfig.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A0E, (C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, (C2N6.A04(this.A0J, C2N6.A04(this.A0B, C2N6.A04(this.A0A, (C2N6.A04(this.A04, C2N6.A04(A01(), C2N6.A04(this.A03, C2N6.A04(this.A0I, (C2N6.A02(C2N6.A04(this.A0H, C2N6.A04(this.A0D, C2N6.A04(A02(), C2N6.A04(this.A0G, (C2N6.A04(this.A09, C2N6.A04(this.A0F, C2N6.A05(this.A0P))) * 31) + AbstractC165647oU.A08(this.A05))))), this.A0Q) * 31) + AbstractC165647oU.A08(this.A07))))) * 31) + AbstractC165647oU.A08(this.A06)))) * 31) + AbstractC165647oU.A08(this.A00))))) * 31) + ECJ.A01(A00())));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeString(this.A0F);
        C18P.A0w(parcel, this.A09, i);
        C18P.A0x(parcel, this.A05);
        C18P.A10(parcel, this.A0G);
        ImmutableList immutableList = this.A0C;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        ImmutableList immutableList2 = this.A0D;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        C18P.A10(parcel, this.A0H);
        parcel.writeInt(this.A0Q ? 1 : 0);
        AbstractC93734aB.A1J(parcel, this.A07);
        parcel.writeString(this.A0I);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A08, i);
        C18P.A0w(parcel, this.A04, i);
        AbstractC93734aB.A1J(parcel, this.A06);
        C18P.A0w(parcel, this.A0A, i);
        C18P.A0w(parcel, this.A0B, i);
        C18P.A10(parcel, this.A0J);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A0K);
        C18P.A10(parcel, this.A0L);
        C18P.A10(parcel, this.A0M);
        parcel.writeString(this.A0N);
        C18P.A0x(parcel, this.A01);
        AbstractC93764aE.A0o(parcel, this.A0E);
        ThreadKey threadKey = this.A02;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0O);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
