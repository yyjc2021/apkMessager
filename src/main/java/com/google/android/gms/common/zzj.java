package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzz;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18M;
import p000X.C1ZW;

/* loaded from: classes3.dex */
public abstract class zzj extends zzz {
    public final int A00;

    public zzj(byte[] bArr) {
        int iA03 = C0DX.A03(-61322954);
        if (bArr.length != 25) {
            C1ZW.A07(false);
            throw C0RU.createAndThrow();
        }
        this.A00 = Arrays.hashCode(bArr);
        C0DX.A09(482561318, iA03);
    }

    public static byte[] A00(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public abstract byte[] A03();

    public final boolean equals(Object obj) {
        int i;
        int iA03 = C0DX.A03(1186965809);
        if (obj == null || !(obj instanceof zzaa)) {
            i = -370635717;
        } else {
            try {
                zzj zzjVar = (zzj) ((zzaa) obj);
                int iA032 = C0DX.A03(-1059546480);
                int i2 = zzjVar.A00;
                C0DX.A09(-959291342, iA032);
                if (i2 == this.A00) {
                    int iA033 = C0DX.A03(-1049053617);
                    ObjectWrapper objectWrapper = new ObjectWrapper(zzjVar.A03());
                    C0DX.A09(694498148, iA033);
                    boolean zEquals = Arrays.equals(A03(), (byte[]) ObjectWrapper.A00(objectWrapper));
                    C0DX.A09(1672189390, iA03);
                    return zEquals;
                }
                i = -814620244;
            } catch (RemoteException e) {
                Log.e(C18M.A00(747), "Failed to get Google certificates from remote", e);
                C0DX.A09(-1550026125, iA03);
                return false;
            }
        }
        C0DX.A09(i, iA03);
        return false;
    }

    public final int hashCode() {
        int iA03 = C0DX.A03(455940741);
        int i = this.A00;
        C0DX.A09(-1649393056, iA03);
        return i;
    }
}
