package com.facebook.messaging.model.platformmetadata.types.quickreply;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AbstractC165647oU;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0FA;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C2L6;
import p000X.C8Y2;
import p000X.C8Y3;
import p000X.C8Y4;

/* loaded from: classes5.dex */
public final class QuickReplyItem implements Parcelable {
    public static final Double A0E = Double.valueOf(-1.0d);
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.8Y6
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            C8Y2 c8y2;
            C2L6 c2l6A0v;
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (TextUtils.isEmpty(string2)) {
                c8y2 = C8Y2.UNSET_OR_UNRECOGNIZED_QUICK_REPLY_TYPE;
            } else {
                C8Y2[] c8y2ArrValues = C8Y2.values();
                int length = c8y2ArrValues.length;
                for (int i = 0; i < length; i++) {
                    c8y2 = c8y2ArrValues[i];
                    if (Objects.equal(c8y2.dbValue, string2.toUpperCase())) {
                        break;
                    }
                }
                c8y2 = C8Y2.UNSET_OR_UNRECOGNIZED_QUICK_REPLY_TYPE;
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Bundle bundle = parcel.readBundle();
            if (bundle == null || bundle.keySet().isEmpty()) {
                c2l6A0v = null;
            } else {
                c2l6A0v = AbstractC93734aB.A0v();
                Iterator<String> it = bundle.keySet().iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    CharSequence charSequence = bundle.getCharSequence(strA0h);
                    if (charSequence != null) {
                        c2l6A0v.A0r(strA0h, charSequence.toString());
                    }
                }
            }
            int i2 = parcel.readInt();
            boolean z = parcel.readBoolean();
            ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
            UserKey userKey = (UserKey) C18O.A07(parcel, UserKey.class);
            CallToAction callToAction = (CallToAction) C18O.A07(parcel, CallToAction.class);
            QuickReplyLoggingType quickReplyLoggingType = (QuickReplyLoggingType) C18O.A07(parcel, QuickReplyLoggingType.class);
            double d = parcel.readDouble();
            String string5 = parcel.readString();
            boolean z2 = parcel.readBoolean();
            C8Y4 c8y4A00 = i2 == -1 ? null : C8Y4.A00(i2);
            Double dValueOf = d == -1.0d ? null : Double.valueOf(d);
            if (AbstractC29281Ij.A0A(string5)) {
                string5 = null;
            }
            QuickReplyItem quickReplyItem = new QuickReplyItem(callToAction, quickReplyLoggingType, c8y2, c8y4A00, threadKey, userKey, c2l6A0v, dValueOf, string5, string4, string3, string, z2, z);
            synchronized (AnonymousClass085.A00) {
            }
            return quickReplyItem;
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new QuickReplyItem[i];
        }
    };
    public final CallToAction A00;
    public final QuickReplyLoggingType A01;
    public final C8Y2 A02;
    public final C8Y4 A03;
    public final ThreadKey A04;
    public final UserKey A05;
    public final AbstractC38141kx A06;
    public final Double A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;

    public QuickReplyItem(C8Y3 c8y3) {
        this.A0B = c8y3.A0B;
        this.A02 = c8y3.A02;
        this.A0A = c8y3.A0A;
        this.A09 = c8y3.A09;
        this.A06 = c8y3.A06;
        this.A03 = c8y3.A03;
        this.A0D = c8y3.A0D;
        this.A04 = c8y3.A04;
        this.A05 = c8y3.A05;
        this.A00 = c8y3.A00;
        this.A01 = c8y3.A01;
        this.A07 = c8y3.A07;
        this.A08 = c8y3.A08;
        this.A0C = c8y3.A0C;
    }

    public QuickReplyItem(CallToAction callToAction, QuickReplyLoggingType quickReplyLoggingType, C8Y2 c8y2, C8Y4 c8y4, ThreadKey threadKey, UserKey userKey, AbstractC38141kx abstractC38141kx, Double d, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.A0B = str4;
        this.A02 = c8y2;
        this.A0A = str3;
        this.A09 = str2;
        this.A06 = abstractC38141kx;
        this.A03 = c8y4;
        this.A0D = z2;
        this.A04 = threadKey;
        this.A05 = userKey;
        this.A00 = callToAction;
        this.A01 = quickReplyLoggingType;
        this.A07 = d;
        this.A08 = str;
        this.A0C = z;
    }

    public C2L6 A00() {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        String str = this.A0B;
        if (str != null) {
            c2l6A0v.A0r("title", str);
        }
        C8Y2 c8y2 = this.A02;
        if (c8y2 != null) {
            c2l6A0v.A0r(TraceFieldType.ContentType, c8y2.dbValue);
        }
        String str2 = this.A0A;
        if (str2 != null) {
            c2l6A0v.A0r("payload", str2);
        }
        String str3 = this.A09;
        if (str3 != null) {
            c2l6A0v.A0r("image_url", str3);
        }
        AbstractC38141kx abstractC38141kx = this.A06;
        if (abstractC38141kx != null) {
            c2l6A0v.A0i(abstractC38141kx, "data");
        }
        c2l6A0v.A0n("view_type", AbstractC165647oU.A08(this.A03));
        c2l6A0v.A0s("is_localized", this.A0D);
        return c2l6A0v;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof QuickReplyItem)) {
            return false;
        }
        QuickReplyItem quickReplyItem = (QuickReplyItem) obj;
        return Objects.equal(this.A0B, quickReplyItem.A0B) && Objects.equal(this.A02, quickReplyItem.A02) && Objects.equal(this.A0A, quickReplyItem.A0A) && Objects.equal(this.A09, quickReplyItem.A09) && Objects.equal(this.A06, quickReplyItem.A06) && Objects.equal(this.A03, quickReplyItem.A03) && this.A0D == quickReplyItem.A0D && Objects.equal(this.A04, quickReplyItem.A04) && Objects.equal(this.A05, quickReplyItem.A05) && Objects.equal(this.A00, quickReplyItem.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A0B, this.A02, this.A0A, this.A09, this.A06, this.A03, Boolean.valueOf(this.A0D), this.A04, this.A05, this.A00, this.A01, this.A07, this.A08});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0B);
        C8Y2 c8y2 = this.A02;
        parcel.writeString(c8y2 == null ? "" : c8y2.dbValue);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        AbstractC38141kx abstractC38141kx = this.A06;
        Bundle bundleA0G = C18N.A0G();
        if (abstractC38141kx instanceof C2L6) {
            Iterator itA0P = abstractC38141kx.A0P();
            while (itA0P.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0P);
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(strA0h);
                if (abstractC38141kxA0G == null || abstractC38141kxA0G.A0a() || abstractC38141kxA0G.A0b() || abstractC38141kxA0G.A0c()) {
                    bundleA0G.putCharSequence(strA0h, C0FA.A0J(abstractC38141kxA0G, null));
                } else {
                    C18960nH.A0N("QuickReplyItem::convertToBundle", "Unexpected value type: %s", abstractC38141kxA0G.A0I());
                }
            }
        }
        parcel.writeBundle(bundleA0G);
        parcel.writeInt(AbstractC165647oU.A08(this.A03));
        parcel.writeBoolean(this.A0D);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        Double d = this.A07;
        if (d == null) {
            d = A0E;
        }
        parcel.writeDouble(d.doubleValue());
        String str = this.A08;
        parcel.writeString(str != null ? str : "");
        parcel.writeBoolean(this.A0C);
    }
}
