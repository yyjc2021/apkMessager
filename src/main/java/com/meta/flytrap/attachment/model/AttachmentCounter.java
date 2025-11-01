package com.meta.flytrap.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2WO;
import p000X.C42123Jvq;
import p000X.C47R;
import p000X.ECJ;
import p000X.OIL;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes9.dex */
public final class AttachmentCounter implements Parcelable {
    public static final SerialDescriptor A01;
    public ArrayList A00;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C42123Jvq(7);

    public final class Companion {
        public static final AttachmentCounter A00() {
            SerialDescriptor serialDescriptor = AttachmentCounter.A01;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            AttachmentCounter attachmentCounter = new AttachmentCounter();
            attachmentCounter.A00 = arrayListA0t;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return attachmentCounter;
        }

        public final C47R serializer(C47R c47r) {
            C24750yX.A0G(c47r, 0);
            OIL oil = new OIL();
            oil.A01 = c47r;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return oil;
        }
    }

    static {
        C2WO c2woA0p = ECJ.A0p("com.meta.flytrap.attachment.model.AttachmentCounter", null, 1);
        c2woA0p.A00("stack");
        A01 = c2woA0p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("AttachmentCounter(count=", ')', this.A00.size());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Iterator itA0q = AbstractC44815L6u.A0q(parcel, this.A00);
        while (itA0q.hasNext()) {
            parcel.writeParcelable((Parcelable) itA0q.next(), i);
        }
    }
}
