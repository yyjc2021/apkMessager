package p000X;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.FileDescriptor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.15y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC266315y extends Binder {
    public static boolean A03;
    public Context A00;
    public IBinder A01;
    public Function0 A02;

    @Override // android.os.Binder, android.os.IBinder
    public void dump(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
        C24750yX.A0G(fileDescriptor, 0);
        this.A01.dump(fileDescriptor, strArr);
    }

    @Override // android.os.Binder, android.os.IBinder
    public void dumpAsync(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
        C24750yX.A0G(fileDescriptor, 0);
        this.A01.dumpAsync(fileDescriptor, strArr);
    }

    @Override // android.os.Binder, android.os.IBinder
    public void linkToDeath(IBinder.DeathRecipient deathRecipient, int i) throws RemoteException {
        C24750yX.A0G(deathRecipient, 0);
        this.A01.linkToDeath(deathRecipient, i);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        C24750yX.A0G(parcel, 1);
        try {
            throw new C266716c(AbstractC10760Rg.A0k("Attempted to look up interface descriptor: ", this.A01.getInterfaceDescriptor(), " in the STUB file for GlobalSecureAIDLTrustedCallerMap, which is completely empty. This file being included usually indicates an issue with global Metagen setup. @SecureAIDL and related functionality will not work without global Metagen - please check that it is being enabled correctly."));
        } catch (AbstractC266516a unused) {
            this.A02.invoke();
            return this.A01.transact(i, parcel, parcel2, i2);
        } catch (C266716c e) {
            if (!A03) {
                C18960nH.A0I("IdentityCheckingBinder", "StubGlobalMapException was thrown. Falling back to using default identity check in IdentityCheckingBinder.", e);
                A03 = true;
            }
            this.A02.invoke();
            return this.A01.transact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.Binder, android.os.IBinder
    public IInterface queryLocalInterface(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.queryLocalInterface(str);
    }

    @Override // android.os.Binder, android.os.IBinder
    public boolean unlinkToDeath(IBinder.DeathRecipient deathRecipient, int i) {
        C24750yX.A0G(deathRecipient, 0);
        return this.A01.unlinkToDeath(deathRecipient, i);
    }

    @Override // android.os.Binder, android.os.IBinder
    public String getInterfaceDescriptor() {
        return this.A01.getInterfaceDescriptor();
    }

    @Override // android.os.Binder, android.os.IBinder
    public boolean isBinderAlive() {
        return this.A01.isBinderAlive();
    }

    @Override // android.os.Binder, android.os.IBinder
    public boolean pingBinder() {
        return this.A01.pingBinder();
    }
}
