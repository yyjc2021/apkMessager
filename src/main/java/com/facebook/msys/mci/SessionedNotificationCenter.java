package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1RM;
import p000X.C25040zi;
import p000X.C40411pb;
import p000X.C4BH;
import p000X.InterfaceC89124Do;

/* loaded from: classes2.dex */
public class SessionedNotificationCenter extends NotificationCenterInternal {
    public final AccountSession mAccountSession;

    public SessionedNotificationCenter(AccountSession accountSession) {
        super(true);
        this.mAccountSession = accountSession;
    }

    public synchronized void addObserver(C4BH c4bh, String str, int i, InterfaceC89124Do interfaceC89124Do) {
        super.A01(interfaceC89124Do, c4bh, str, i);
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public native void addObserverNative(String str, int i);

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public AccountSession getAccountSession() {
        return this.mAccountSession;
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public NativeHolder initNativeHolder() {
        throw new C25040zi("This method should never be called because only the account session can creates this object. You must use AccountSession#getSessionedNotificationCenter() instead.");
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public native void postNotificationNative(String str);

    public synchronized void removeEveryObserver(C4BH c4bh) {
        HashSet hashSet;
        HashMap map;
        try {
            if (c4bh == null) {
                C1RM.A00(c4bh);
                throw C0RU.createAndThrow();
            }
            Map map2 = this.A01;
            C40411pb c40411pb = (C40411pb) map2.get(c4bh);
            if (c40411pb != null) {
                synchronized (c40411pb) {
                    try {
                        hashSet = new HashSet(c40411pb.A01);
                        map = new HashMap();
                        Iterator it = c40411pb.A00.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            map.put((InterfaceC89124Do) entryA13.getKey(), C18N.A0y((Collection) entryA13.getValue()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    A00(null, c4bh, (String) it2.next());
                }
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(it3);
                    InterfaceC89124Do interfaceC89124Do = (InterfaceC89124Do) entryA132.getKey();
                    Iterator it4 = ((Set) entryA132.getValue()).iterator();
                    while (it4.hasNext()) {
                        A00(interfaceC89124Do, c4bh, AnonymousClass001.A0h(it4));
                    }
                }
                map2.remove(c4bh);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void removeObserver(C4BH c4bh, String str, InterfaceC89124Do interfaceC89124Do) {
        super.A00(interfaceC89124Do, c4bh, str);
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public native void removeObserverNative(String str);
}
