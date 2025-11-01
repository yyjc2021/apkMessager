package androidx.work.multiprocess;

import android.os.IInterface;

/* loaded from: classes9.dex */
public interface IWorkManagerImplCallback extends IInterface {
    public static final String A00 = "androidx$work$multiprocess$IWorkManagerImplCallback".replace('$', '.');

    void C4b(String error);

    void CYF(byte[] response);
}
