package com.facebook.smartcapture.facetracker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.C46675MLd;
import p000X.ECI;
import p000X.InterfaceC76673fl;
import p000X.MOX;
import p000X.MRT;
import p000X.Ni1;
import p000X.NiG;
import p000X.NiS;

/* loaded from: classes9.dex */
public final class ARDeliveryFaceTrackerModelsProvider implements FaceTrackerModelsProvider {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(81);
    public VersionedCapability A00;

    @Override // com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider
    public Map B0u(Context context) throws C46675MLd, InterruptedException {
        C24750yX.A0G(context, 0);
        MOX mox = (MOX) AbstractC272018e.A07(context, 131789);
        AtomicReference atomicReference = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        NiG niG = new NiG(this, countDownLatch, atomicReference);
        InterfaceC76673fl interfaceC76673fl = mox.A00;
        ((NiS) C1C7.A03(interfaceC76673fl, ECI.A0F(interfaceC76673fl), 131779)).AlB(new Ni1(niG, mox));
        try {
            countDownLatch.await();
            MRT mrt = (MRT) atomicReference.get();
            if (mrt == null) {
                throw new C46675MLd("Model load failed due to an unspecified error.", null);
            }
            Map map = mrt.A01;
            if (map != null) {
                return map;
            }
            Exception exc = mrt.A00;
            if (exc != null) {
                throw new C46675MLd("Model load failed.", exc);
            }
            throw new C46675MLd("Model load failed due to an unspecified cause.", null);
        } catch (InterruptedException e) {
            AnonymousClass001.A16();
            throw new C46675MLd("Model load was interrupted.", e);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A00);
    }
}
