package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.Closeable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C46814MRe;
import p000X.C48761NRv;
import redex.C$StoreFenceHelper;

@KeepName
/* loaded from: classes9.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final C46814MRe A09;
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(68);
    public int A00;
    public Bundle A01;
    public boolean A02 = false;
    public int[] A03;
    public final int A04;
    public final int A05;
    public final Bundle A06;
    public final CursorWindow[] A07;
    public final String[] A08;

    static {
        C46814MRe c46814MRe = new C46814MRe();
        c46814MRe.A00 = AnonymousClass001.A0t();
        c46814MRe.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A09 = c46814MRe;
    }

    public DataHolder(Bundle bundle, CursorWindow[] cursorWindowArr, String[] strArr, int i, int i2) {
        this.A04 = i;
        this.A08 = strArr;
        this.A07 = cursorWindowArr;
        this.A05 = i2;
        this.A06 = bundle;
    }

    public static final void A00(DataHolder dataHolder, String str, int i) {
        boolean z;
        Bundle bundle = dataHolder.A01;
        if (bundle == null || !bundle.containsKey(str)) {
            throw AnonymousClass001.A0L("No such column: ".concat(String.valueOf(str)));
        }
        synchronized (dataHolder) {
            z = dataHolder.A02;
        }
        if (z) {
            throw AnonymousClass001.A0L("Buffer is closed.");
        }
        if (i < 0 || i >= dataHolder.A00) {
            throw new CursorIndexOutOfBoundsException(i, dataHolder.A00);
        }
    }

    public int A01(int i) {
        int length;
        int i2 = 0;
        if (i < 0 || i >= this.A00) {
            throw new IllegalStateException();
        }
        while (true) {
            int[] iArr = this.A03;
            length = iArr.length;
            if (i2 >= length) {
                break;
            }
            if (i < iArr[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == length ? i2 - 1 : i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.A02) {
                this.A02 = true;
                int i = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.A07;
                    if (i >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i].close();
                    i++;
                }
            }
        }
    }

    public final void finalize() {
        boolean z;
        int iA03 = C0DX.A03(-1964817035);
        try {
            if (this.A07.length > 0) {
                synchronized (this) {
                    z = this.A02;
                }
                if (!z) {
                    close();
                    Log.e("DataBuffer", AbstractC10760Rg.A0k("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ", toString(), ")"));
                }
            }
            C0DX.A09(1933100537, iA03);
        } catch (Throwable th) {
            C0DX.A09(1213328606, iA03);
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String[] strArr = this.A08;
        int iA00 = AbstractC44811L6q.A00(parcel);
        if (strArr != null) {
            int iA01 = AbstractC48712Cu.A01(parcel, 1);
            parcel.writeStringArray(strArr);
            AbstractC48712Cu.A05(parcel, iA01);
        }
        AbstractC48712Cu.A0E(parcel, this.A07, 2, i);
        AbstractC48712Cu.A06(parcel, 3, this.A05);
        AbstractC48712Cu.A02(this.A06, parcel, 4);
        AbstractC48712Cu.A06(parcel, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, this.A04);
        AbstractC48712Cu.A05(parcel, iA00);
        if ((i & 1) != 0) {
            close();
        }
    }
}
