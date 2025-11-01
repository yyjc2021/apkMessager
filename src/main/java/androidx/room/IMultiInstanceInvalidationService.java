package androidx.room;

import android.os.IInterface;

/* loaded from: classes9.dex */
public interface IMultiInstanceInvalidationService extends IInterface {
    public static final String A00 = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    void ACL(int i, String[] strArr);

    int CmA(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str);

    void DGp(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i);
}
