package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.IInterface;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import p000X.AbstractC102594qe;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AQ;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0PP;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C28929Dj5;
import p000X.C2tq;
import p000X.D2R;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50430OSj;
import p000X.L74;
import p000X.NRV;

/* loaded from: classes9.dex */
public abstract class RemoteExecuteKt {
    public static final C28929Dj5 A00(InterfaceC50430OSj interfaceC50430OSj, ListenableFuture listenableFuture, Executor executor) {
        C24750yX.A0G(executor, 0);
        AbstractC63382tr abstractC63382tr = D2R.A00;
        return D2R.A00(C0AQ.A02(AbstractC102594qe.A00(executor), new C2tq(null)), new L74(listenableFuture, interfaceC50430OSj, null, 37), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.os.IBinder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.os.IBinder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(IInterface iInterface, InterfaceC50430OSj interfaceC50430OSj, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        C03G c03gA0x;
        Object obj;
        ?? r3 = 2;
        if (C22712AqD.A02(2, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(2, interfaceC09350Kg);
            }
        }
        Object objA00 = c22712AqD.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                c03gA0x = AbstractC22352AkD.A0x();
                IBinder iBinderAsBinder = iInterface.asBinder();
                c22712AqD.A01 = iInterface;
                c22712AqD.A02 = interfaceC50430OSj;
                c22712AqD.A03 = c03gA0x;
                c22712AqD.A04 = iBinderAsBinder;
                c22712AqD.A00 = 1;
                C0PP c0ppA15 = AbstractC22357AkI.A15(c22712AqD);
                NRV nrv = new NRV(c0ppA15);
                c03gA0x.element = nrv;
                iBinderAsBinder.linkToDeath(nrv, 0);
                interfaceC50430OSj.ASa(new RemoteExecuteKt$execute$3$1(c0ppA15), iInterface);
                objA00 = c0ppA15.A00();
                r3 = iBinderAsBinder;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                IBinder iBinder = (IBinder) c22712AqD.A04;
                c03gA0x = (C03G) c22712AqD.A03;
                C0AX.A01(objA00);
                r3 = iBinder;
            }
            byte[] bArr = (byte[]) objA00;
            if (r1 != null) {
                try {
                    r3.unlinkToDeath((IBinder.DeathRecipient) obj, 0);
                } catch (NoSuchElementException unused) {
                }
            }
            return bArr;
        } finally {
        }
    }
}
