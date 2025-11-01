package p000X;

import androidx.lifecycle.LiveData;

/* loaded from: classes9.dex */
public final class ND8 {
    public boolean A00 = false;
    public final Object A01;

    public ND8(Object obj) {
        this.A01 = obj;
    }

    public static void A00(LiveData liveData, Object obj) {
        liveData.postValue(new ND8(obj));
    }
}
