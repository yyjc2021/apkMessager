package p000X;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.support.v4.app.INotificationSideChannel$Stub$Proxy;
import android.util.Log;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NRE implements ServiceConnection, Handler.Callback {
    public Context A00;
    public Handler A01;
    public HandlerThread A02;
    public Map A03;
    public Set A04;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(MU8 mu8) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            mu8.A03.size();
        }
        ArrayDeque arrayDeque = mu8.A03;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (!mu8.A04) {
            Intent intentA08 = AnonymousClass001.A08("android.support.BIND_NOTIFICATION_SIDE_CHANNEL");
            ComponentName componentName = mu8.A01;
            Intent component = intentA08.setComponent(componentName);
            Context context = this.A00;
            boolean zBindService = context.bindService(component, this, 33);
            mu8.A04 = zBindService;
            if (zBindService) {
                mu8.A00 = 0;
            } else {
                Log.w("NotifManCompat", AnonymousClass001.A0Z(componentName, "Unable to bind to listener ", AnonymousClass001.A0k()));
                context.unbindService(this);
            }
            if (mu8.A04) {
                if (mu8.A02 != null) {
                    while (true) {
                        OR8 or8 = (OR8) arrayDeque.peek();
                        if (or8 == null) {
                            break;
                        }
                        try {
                            INotificationSideChannel iNotificationSideChannel = mu8.A02;
                            C48868NcP c48868NcP = (C48868NcP) or8;
                            String str = c48868NcP.A02;
                            int i = c48868NcP.A00;
                            String str2 = c48868NcP.A03;
                            Notification notification = c48868NcP.A01;
                            INotificationSideChannel$Stub$Proxy iNotificationSideChannel$Stub$Proxy = (INotificationSideChannel$Stub$Proxy) iNotificationSideChannel;
                            int iA03 = C0DX.A03(-2076004475);
                            Parcel parcelObtain = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken(INotificationSideChannel.A00);
                                parcelObtain.writeString(str);
                                parcelObtain.writeInt(i);
                                parcelObtain.writeString(str2);
                                if (notification != null) {
                                    parcelObtain.writeInt(1);
                                    notification.writeToParcel(parcelObtain, 0);
                                } else {
                                    parcelObtain.writeInt(0);
                                }
                                AbstractC44811L6q.A0v(iNotificationSideChannel$Stub$Proxy.A00, parcelObtain);
                                parcelObtain.recycle();
                                C0DX.A09(-969527797, iA03);
                                arrayDeque.remove();
                            } catch (Throwable th) {
                                parcelObtain.recycle();
                                C0DX.A09(1140712066, iA03);
                                throw th;
                            }
                        } catch (DeadObjectException unused) {
                        } catch (RemoteException e) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("RemoteException communicating with ");
                            Log.w("NotifManCompat", AnonymousClass001.A0b(mu8.A01, sbA0k), e);
                        }
                    }
                    if (arrayDeque.isEmpty()) {
                        return;
                    }
                }
            }
        }
        Handler handler = this.A01;
        ComponentName componentName2 = mu8.A01;
        if (handler.hasMessages(3, componentName2)) {
            return;
        }
        int i2 = mu8.A00 + 1;
        mu8.A00 = i2;
        if (i2 <= 6) {
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName2), (1 << (i2 - 1)) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            return;
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Giving up on delivering ");
        ArrayDeque arrayDeque2 = mu8.A03;
        sbA0k2.append(arrayDeque2.size());
        sbA0k2.append(" tasks to ");
        sbA0k2.append(componentName2);
        sbA0k2.append(" after ");
        sbA0k2.append(mu8.A00);
        Log.w("NotifManCompat", AnonymousClass001.A0e(" retries", sbA0k2));
        arrayDeque2.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.support.v4.app.INotificationSideChannel] */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Set set;
        MU8 mu8;
        INotificationSideChannel$Stub$Proxy iNotificationSideChannel$Stub$Proxy;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                C46778MPk c46778MPk = (C46778MPk) message.obj;
                ComponentName componentName = c46778MPk.A00;
                IBinder iBinder = c46778MPk.A01;
                mu8 = (MU8) this.A03.get(componentName);
                if (mu8 == null) {
                    return true;
                }
                if (iBinder == null) {
                    iNotificationSideChannel$Stub$Proxy = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(INotificationSideChannel.A00);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof INotificationSideChannel)) {
                        INotificationSideChannel$Stub$Proxy iNotificationSideChannel$Stub$Proxy2 = new INotificationSideChannel$Stub$Proxy();
                        int iA03 = C0DX.A03(219225009);
                        iNotificationSideChannel$Stub$Proxy2.A00 = iBinder;
                        C0DX.A09(-1334049216, iA03);
                        iNotificationSideChannel$Stub$Proxy = iNotificationSideChannel$Stub$Proxy2;
                    } else {
                        iNotificationSideChannel$Stub$Proxy = (INotificationSideChannel) iInterfaceQueryLocalInterface;
                    }
                }
                mu8.A02 = iNotificationSideChannel$Stub$Proxy;
                mu8.A00 = 0;
            } else {
                if (i == 2) {
                    MU8 mu82 = (MU8) this.A03.get(message.obj);
                    if (mu82 == null) {
                        return true;
                    }
                    if (mu82.A04) {
                        this.A00.unbindService(this);
                        mu82.A04 = false;
                    }
                    mu82.A02 = null;
                    return true;
                }
                if (i != 3) {
                    return false;
                }
                mu8 = (MU8) this.A03.get(message.obj);
                if (mu8 == null) {
                    return true;
                }
            }
            A00(mu8);
            return true;
        }
        Object obj = message.obj;
        Context context = this.A00;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (C55322dd.A05) {
            if (string != null) {
                if (!string.equals(C55322dd.A03)) {
                    String[] strArrSplit = string.split(":", -1);
                    HashSet hashSet = new HashSet(strArrSplit.length);
                    for (String str : strArrSplit) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                        if (componentNameUnflattenFromString != null) {
                            hashSet.add(componentNameUnflattenFromString.getPackageName());
                        }
                    }
                    C55322dd.A04 = hashSet;
                    C55322dd.A03 = string;
                }
                set = C55322dd.A04;
            } else {
                set = C55322dd.A04;
            }
        }
        if (!set.equals(this.A04)) {
            this.A04 = set;
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(AbstractC76803hP.A03().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (set.contains(((PackageItemInfo) resolveInfo.serviceInfo).packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(((PackageItemInfo) serviceInfo).packageName, ((PackageItemInfo) serviceInfo).name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Permission present on component ");
                        sbA0k.append(componentName2);
                        Log.w("NotifManCompat", AnonymousClass001.A0e(", not adding listener record.", sbA0k));
                    } else {
                        hashSetA0x.add(componentName2);
                    }
                }
            }
            Iterator it = hashSetA0x.iterator();
            while (it.hasNext()) {
                ComponentName componentName3 = (ComponentName) it.next();
                Map map = this.A03;
                if (!map.containsKey(componentName3)) {
                    MU8 mu83 = new MU8();
                    mu83.A04 = false;
                    mu83.A03 = new ArrayDeque();
                    mu83.A00 = 0;
                    mu83.A01 = componentName3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(componentName3, mu83);
                }
            }
            Iterator itA12 = AnonymousClass001.A12(this.A03);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!hashSetA0x.contains(entryA13.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        entryA13.getKey();
                    }
                    MU8 mu84 = (MU8) entryA13.getValue();
                    if (mu84.A04) {
                        this.A00.unbindService(this);
                        mu84.A04 = false;
                    }
                    mu84.A02 = null;
                    itA12.remove();
                }
            }
        }
        Iterator itA0u = C18O.A0u(this.A03);
        while (itA0u.hasNext()) {
            MU8 mu85 = (MU8) itA0u.next();
            mu85.A03.add(obj);
            A00(mu85);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Handler handler = this.A01;
        C46778MPk c46778MPk = new C46778MPk();
        c46778MPk.A00 = componentName;
        c46778MPk.A01 = iBinder;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        handler.obtainMessage(1, c46778MPk).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.A01.obtainMessage(2, componentName).sendToTarget();
    }
}
