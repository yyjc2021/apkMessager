package com.facebook.common.binderhooker;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.common.activitythreadhook.ActivityThreadBinderHooker$ApplicationThreadBinderHook;
import java.io.FileDescriptor;
import p000X.AnonymousClass001;
import p000X.C09990Nr;
import p000X.C0DX;
import p000X.C16270gl;
import p000X.C16280gm;

/* loaded from: classes.dex */
public abstract class BinderHook extends Binder implements IInterface {

    /* renamed from: ML */
    public static final C09990Nr f3510ML = C09990Nr.A00("BinderHook");
    public C16270gl mCurrentHookedData;
    public final Object mLock;
    public final String mName;
    public boolean mShouldTransparentlyConvert;

    public static int callOriginalBinderOnTransactFromHookedData(C16270gl c16270gl, int i, Parcel parcel, Parcel parcel2, int i2) {
        C16280gm c16280gm;
        if (c16270gl == null || (c16280gm = c16270gl.A01) == null) {
            f3510ML.A08("Do not have snapshot of current hooked data, so can't call original binder. This can have serious issues. HookData: %s", c16270gl);
            return 523;
        }
        if (parcel != null) {
            parcel.setDataPosition(0);
        }
        if (parcel2 != null) {
            parcel2.setDataPosition(0);
        }
        return NativeBinderHooker.callOriginalBinderOnTransact(c16280gm.A00, i, parcel, parcel2, i2);
    }

    public static C16280gm getHookedBinderDataFrom(C16270gl c16270gl) {
        if (c16270gl == null) {
            return null;
        }
        return c16270gl.A01;
    }

    public static Binder getHookedBinderFrom(C16270gl c16270gl) {
        if (c16270gl == null) {
            return null;
        }
        return c16270gl.A00;
    }

    public static String hookBinderToString(Binder binder) {
        if (binder == null) {
            return "<Null Binder>";
        }
        String interfaceDescriptor = binder.getInterfaceDescriptor();
        return interfaceDescriptor == null ? "<No Interface Desc>" : interfaceDescriptor;
    }

    public BinderHook(String str) {
        int iA03 = C0DX.A03(389790626);
        this.mLock = AnonymousClass001.A0S();
        this.mCurrentHookedData = null;
        this.mShouldTransparentlyConvert = false;
        this.mName = AnonymousClass001.A0X(this);
        C0DX.A09(-1655867106, iA03);
    }

    private Binder getHookedBinderIfShouldCall() {
        int iA03 = C0DX.A03(931153262);
        Binder hookedBinder = getHookedBinder();
        C0DX.A09(-1067414401, iA03);
        return hookedBinder;
    }

    private Binder getHookedBinder_native() {
        int iA03 = C0DX.A03(2109027204);
        Binder hookedBinder = getHookedBinder();
        C0DX.A09(-443399799, iA03);
        return hookedBinder;
    }

    public static long getHookedDataPtrFrom(C16270gl c16270gl) {
        C16280gm hookedBinderDataFrom = getHookedBinderDataFrom(c16270gl);
        if (hookedBinderDataFrom == null) {
            return 0L;
        }
        return hookedBinderDataFrom.A00;
    }

    private long getHookedDataPtr_native() {
        int iA03 = C0DX.A03(579033870);
        long hookedDataPtr = getHookedDataPtr();
        C0DX.A09(-2094432216, iA03);
        return hookedDataPtr;
    }

    private Binder getNotWrappedHookedBinder() {
        int iA03 = C0DX.A03(-1066733307);
        Binder hookedBinderFrom = getHookedBinderFrom(this.mCurrentHookedData);
        C0DX.A09(1452682522, iA03);
        return hookedBinderFrom;
    }

    private long getNotWrappedHookedDataPtr() {
        int iA03 = C0DX.A03(-791329220);
        long hookedDataPtrFrom = getHookedDataPtrFrom(this.mCurrentHookedData);
        C0DX.A09(1118293812, iA03);
        return hookedDataPtrFrom;
    }

    private BinderHook getWrappedObjToUse() {
        C0DX.A09(886191166, C0DX.A03(2099686188));
        return null;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i;
        int iA03 = C0DX.A03(239049395);
        IBinder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall == null || !(hookedBinderIfShouldCall instanceof IInterface)) {
            i = 1475318014;
        } else {
            hookedBinderIfShouldCall = ((IInterface) hookedBinderIfShouldCall).asBinder();
            i = -809780118;
        }
        C0DX.A09(i, iA03);
        return hookedBinderIfShouldCall;
    }

    public void clearHookedBinderData() {
        int iA03 = C0DX.A03(-1575160925);
        BinderHook wrappedObjToUse = getWrappedObjToUse();
        if (wrappedObjToUse != null) {
            Object[] objArr = {this.mName, wrappedObjToUse.getName()};
            wrappedObjToUse.clearHookedBinderData();
            C0DX.A09(967941669, iA03);
            return;
        }
        C16270gl c16270gl = this.mCurrentHookedData;
        Object[] objArr2 = {this.mName, hookBinderToString(getHookedBinderFrom(c16270gl)), c16270gl};
        synchronized (this.mLock) {
            try {
                this.mCurrentHookedData = null;
            } catch (Throwable th) {
                C0DX.A09(2104934050, iA03);
                throw th;
            }
        }
        C0DX.A09(615164817, iA03);
    }

    @Override // android.os.Binder, android.os.IBinder
    public void dump(FileDescriptor fileDescriptor, String[] strArr) {
        int i;
        int iA03 = C0DX.A03(-829322259);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            hookedBinderIfShouldCall.dump(fileDescriptor, strArr);
            i = 612626007;
        } else {
            super.dump(fileDescriptor, strArr);
            i = -1741515878;
        }
        C0DX.A09(i, iA03);
    }

    @Override // android.os.Binder, android.os.IBinder
    public void dumpAsync(FileDescriptor fileDescriptor, String[] strArr) {
        int i;
        int iA03 = C0DX.A03(1585412868);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            hookedBinderIfShouldCall.dumpAsync(fileDescriptor, strArr);
            i = -211636046;
        } else {
            super.dumpAsync(fileDescriptor, strArr);
            i = 341877525;
        }
        C0DX.A09(i, iA03);
    }

    public Binder getHookedBinder() {
        Binder notWrappedHookedBinder;
        int i;
        int iA03 = C0DX.A03(-1116733962);
        BinderHook wrappedObjToUse = getWrappedObjToUse();
        if (wrappedObjToUse != null) {
            notWrappedHookedBinder = wrappedObjToUse.getHookedBinder();
            i = 375020093;
        } else {
            notWrappedHookedBinder = getNotWrappedHookedBinder();
            i = -286122783;
        }
        C0DX.A09(i, iA03);
        return notWrappedHookedBinder;
    }

    public long getHookedDataPtr() {
        long notWrappedHookedDataPtr;
        int i;
        int iA03 = C0DX.A03(1102772852);
        BinderHook wrappedObjToUse = getWrappedObjToUse();
        if (wrappedObjToUse != null) {
            notWrappedHookedDataPtr = wrappedObjToUse.getHookedDataPtr();
            i = -2068253736;
        } else {
            notWrappedHookedDataPtr = getNotWrappedHookedDataPtr();
            i = 726620739;
        }
        C0DX.A09(i, iA03);
        return notWrappedHookedDataPtr;
    }

    @Override // android.os.Binder, android.os.IBinder
    public String getInterfaceDescriptor() {
        String interfaceDescriptor;
        int i;
        int iA03 = C0DX.A03(-1236743041);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            interfaceDescriptor = hookedBinderIfShouldCall.getInterfaceDescriptor();
            i = 660187571;
        } else {
            interfaceDescriptor = super.getInterfaceDescriptor();
            i = -2079079549;
        }
        C0DX.A09(i, iA03);
        return interfaceDescriptor;
    }

    public String getName() {
        int iA03 = C0DX.A03(-697685446);
        String str = this.mName;
        C0DX.A09(190782397, iA03);
        return str;
    }

    @Override // android.os.Binder, android.os.IBinder
    public boolean isBinderAlive() {
        boolean zIsBinderAlive;
        int i;
        int iA03 = C0DX.A03(1770720429);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            zIsBinderAlive = hookedBinderIfShouldCall.isBinderAlive();
            i = 2127871636;
        } else {
            zIsBinderAlive = super.isBinderAlive();
            i = -1892620096;
        }
        C0DX.A09(i, iA03);
        return zIsBinderAlive;
    }

    public boolean isHooked() {
        boolean zA1S;
        int i;
        int iA03 = C0DX.A03(1872862619);
        BinderHook wrappedObjToUse = getWrappedObjToUse();
        if (wrappedObjToUse != null) {
            zA1S = wrappedObjToUse.isHooked();
            i = 1688011406;
        } else {
            zA1S = AnonymousClass001.A1S(this.mCurrentHookedData);
            i = 1366081844;
        }
        C0DX.A09(i, iA03);
        return zA1S;
    }

    @Override // android.os.Binder, android.os.IBinder
    public void linkToDeath(IBinder.DeathRecipient deathRecipient, int i) {
        int i2;
        int iA03 = C0DX.A03(1929404028);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            hookedBinderIfShouldCall.linkToDeath(deathRecipient, i);
            i2 = 602389253;
        } else {
            super.linkToDeath(deathRecipient, i);
            i2 = -837496000;
        }
        C0DX.A09(i2, iA03);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        boolean zA1P;
        int i3;
        int iA03 = C0DX.A03(-40174759);
        BinderHook wrappedObjToUse = getWrappedObjToUse();
        if (wrappedObjToUse != null) {
            zA1P = wrappedObjToUse.onTransact(i, parcel, parcel2, i2);
            i3 = -1056663244;
        } else {
            C16270gl c16270gl = this.mCurrentHookedData;
            ActivityThreadBinderHooker$ApplicationThreadBinderHook activityThreadBinderHooker$ApplicationThreadBinderHook = (ActivityThreadBinderHooker$ApplicationThreadBinderHook) this;
            int iA032 = C0DX.A03(2126590221);
            activityThreadBinderHooker$ApplicationThreadBinderHook.A01.A01(activityThreadBinderHooker$ApplicationThreadBinderHook.A00, i, parcel);
            C0DX.A09(1764171646, iA032);
            if (parcel != null) {
                parcel.setDataPosition(0);
            }
            if (parcel2 != null) {
                parcel2.setDataPosition(0);
            }
            int iCallOriginalBinderOnTransactFromHookedData = callOriginalBinderOnTransactFromHookedData(c16270gl, i, parcel, parcel2, i2);
            if (iCallOriginalBinderOnTransactFromHookedData == 523) {
                zA1P = super.onTransact(i, parcel, parcel2, i2);
                i3 = 807025287;
            } else {
                zA1P = AnonymousClass001.A1P(iCallOriginalBinderOnTransactFromHookedData, 213);
                i3 = 90620012;
            }
        }
        C0DX.A09(i3, iA03);
        return zA1P;
    }

    @Override // android.os.Binder, android.os.IBinder
    public boolean pingBinder() {
        boolean zPingBinder;
        int i;
        int iA03 = C0DX.A03(-678205118);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            zPingBinder = hookedBinderIfShouldCall.pingBinder();
            i = 508227447;
        } else {
            zPingBinder = super.pingBinder();
            i = -983658150;
        }
        C0DX.A09(i, iA03);
        return zPingBinder;
    }

    @Override // android.os.Binder, android.os.IBinder
    public IInterface queryLocalInterface(String str) {
        IInterface iInterfaceQueryLocalInterface;
        int i;
        int iA03 = C0DX.A03(1370005925);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            iInterfaceQueryLocalInterface = hookedBinderIfShouldCall.queryLocalInterface(str);
            i = -1504908781;
        } else {
            iInterfaceQueryLocalInterface = super.queryLocalInterface(str);
            i = 336920254;
        }
        C0DX.A09(i, iA03);
        return iInterfaceQueryLocalInterface;
    }

    public void setHookedBinderData(Binder binder, long j) {
        int iA03 = C0DX.A03(1207019107);
        BinderHook wrappedObjToUse = getWrappedObjToUse();
        if (wrappedObjToUse != null) {
            Object[] objArr = {this.mName, wrappedObjToUse.getName()};
            wrappedObjToUse.setHookedBinderData(binder, j);
            C0DX.A09(-2048462348, iA03);
            return;
        }
        Object[] objArr2 = {this.mName, hookBinderToString(binder), Long.valueOf(j)};
        synchronized (this.mLock) {
            try {
                this.mCurrentHookedData = new C16270gl(binder, j);
            } catch (Throwable th) {
                C0DX.A09(597954832, iA03);
                throw th;
            }
        }
        C0DX.A09(-43519876, iA03);
    }

    public void setShouldTransparentlyConvert(boolean z) {
        int iA03 = C0DX.A03(1589894280);
        this.mShouldTransparentlyConvert = z;
        C0DX.A09(-944215316, iA03);
    }

    public String toString() {
        int iA03 = C0DX.A03(-2021918421);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[BinderHook ");
        sbA0k.append(this.mName);
        sbA0k.append('(');
        sbA0k.append(AnonymousClass001.A0Y(this));
        sbA0k.append(')');
        sbA0k.append(" Hooked Data: ");
        C16270gl c16270gl = this.mCurrentHookedData;
        sbA0k.append(c16270gl != null ? c16270gl.toString() : "Not Hooked");
        BinderHook wrappedObjToUse = getWrappedObjToUse();
        if (wrappedObjToUse != null) {
            sbA0k.append(" wrap: ");
            AnonymousClass001.A1H(sbA0k, wrappedObjToUse);
        }
        String strA0g = AnonymousClass001.A0g(sbA0k, ']');
        C0DX.A09(2065824159, iA03);
        return strA0g;
    }

    @Override // android.os.Binder, android.os.IBinder
    public boolean unlinkToDeath(IBinder.DeathRecipient deathRecipient, int i) {
        boolean zUnlinkToDeath;
        int i2;
        int iA03 = C0DX.A03(1080247057);
        Binder hookedBinderIfShouldCall = getHookedBinderIfShouldCall();
        if (hookedBinderIfShouldCall != null) {
            zUnlinkToDeath = hookedBinderIfShouldCall.unlinkToDeath(deathRecipient, i);
            i2 = -2145363977;
        } else {
            zUnlinkToDeath = super.unlinkToDeath(deathRecipient, i);
            i2 = -799434936;
        }
        C0DX.A09(i2, iA03);
        return zUnlinkToDeath;
    }

    public BinderHook() {
        this(null);
        C0DX.A09(-1194310546, C0DX.A03(-376421738));
    }
}
