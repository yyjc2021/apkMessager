package com.facebook.avatar.autogen.download;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.models.interfaces.ModelLoaderBase;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C19p;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C46675MLd;
import p000X.C49927O4m;
import p000X.L85;

/* loaded from: classes9.dex */
public final class MsgrModelDownloader implements FaceTrackerModelsProvider {
    public static final Parcelable.Creator CREATOR = L85.A00(51);
    public Context A00;
    public C273418w A01;
    public Executor A02;

    @Override // com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider
    public Map B0u(Context context) throws C46675MLd, InterruptedException {
        FbUserSession fbUserSession = C19p.A07;
        ModelLoaderBase modelLoaderBase = (ModelLoaderBase) AbstractC29061Hl.A06(C273418w.A04(this.A01), 131258);
        Executor executor = this.A02;
        C24750yX.A0I(modelLoaderBase, executor);
        HashMap mapA0w = AnonymousClass001.A0w();
        CountDownLatch countDownLatch = new CountDownLatch(3);
        C1E6.A0E(new C49927O4m(countDownLatch, mapA0w, "FaceDetectorWithBundledImage", "bc_face_detector", 0), modelLoaderBase.load("face_detection_autogen_frame_selection", 4L), executor);
        C1E6.A0E(new C49927O4m(countDownLatch, mapA0w, "E2eLandmarksModel", "bc_landmarks_detector", 0), modelLoaderBase.load("face_landmarks_autogen_frame_selection", 5L), executor);
        C1E6.A0E(new C49927O4m(countDownLatch, mapA0w, "ModelWithOptimizedSize", "blur_model", 0), modelLoaderBase.load("blur_autogen_frame_selection", 3L), executor);
        countDownLatch.await();
        if (mapA0w.size() >= 3) {
            return mapA0w;
        }
        throw new C46675MLd("Failed to download autogen models", null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeValue(this.A00);
    }
}
