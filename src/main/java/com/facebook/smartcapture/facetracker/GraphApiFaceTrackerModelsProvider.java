package com.facebook.smartcapture.facetracker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.client.methods.HttpGet;
import p000X.AbstractC22360AkL;
import p000X.AbstractC28041Cc;
import p000X.AbstractC44814L6t;
import p000X.AbstractC85523yc;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C1UK;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C2q2;
import p000X.C44839L7x;
import p000X.C46675MLd;
import p000X.C48c;
import p000X.C49472Nos;
import p000X.C50270OJh;
import p000X.C60192oE;
import p000X.ECG;
import p000X.L9S;

/* loaded from: classes9.dex */
public final class GraphApiFaceTrackerModelsProvider implements Parcelable, FaceTrackerModelsProvider, CallerContextable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(84);
    public static final C28051Cd A00 = C18O.A0K(AbstractC28041Cc.A00, "loggedOutFTModel/");

    @Override // com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider
    public Map B0u(Context context) throws C46675MLd, IOException {
        C1UK c1uk = (C1UK) ECG.A0q();
        L9S l9sA0F = AbstractC44814L6t.A0F();
        C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            Object objA05 = c1uk.A05(CallerContext.A06(GraphApiFaceTrackerModelsProvider.class), new C49472Nos(), null, null);
            C24750yX.A0C(objA05);
            Iterator itA12 = AnonymousClass001.A12((Map) objA05);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String str = (String) entryA13.getKey();
                String str2 = (String) entryA13.getValue();
                C28051Cd c28051CdA0K = C18O.A0K(A00, str);
                String strA0q = AbstractC93754aD.A0q(fbSharedPreferencesA0W, c28051CdA0K);
                if (strA0q.length() != 0) {
                    File fileA0G = AnonymousClass001.A0G(strA0q);
                    if (fileA0G.exists() && fileA0G.length() > 0) {
                        mapA0w.put(str, strA0q);
                    }
                }
                File fileA08 = l9sA0F.A08(C0RG.A00, "SELFIE_MODEL_", ".bin");
                if (fileA08 == null) {
                    throw AnonymousClass001.A0H("Failed to create temp file");
                }
                C2q2 c2q2A00 = AbstractC85523yc.A00("download_face_tracker_model_logged_out", new C50270OJh(fileA08), new HttpGet(str2));
                c2q2A00.A01(C0RG.A01);
                c2q2A00.A05 = AbstractC93744aC.A0C(this);
                c60192oE.A01(c2q2A00.A00());
                String canonicalPath = fileA08.getCanonicalPath();
                mapA0w.put(str, canonicalPath);
                C48c c48cEdit = fbSharedPreferencesA0W.edit();
                c48cEdit.CkF(c28051CdA0K, canonicalPath);
                c48cEdit.commit();
            }
            return mapA0w;
        } catch (IOException e) {
            throw new C46675MLd("Error downloading models.", e);
        } catch (Exception e2) {
            throw new C46675MLd("authenticityModelDownloads API failed.", e2);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
