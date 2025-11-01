package p000X;

import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Gzy */
/* loaded from: classes7.dex */
public final class C35730Gzy implements InterfaceC36360HPl {
    public FbUserSession A00;
    public C02P A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C1OF A08;
    public C101144ns A09;
    public GSF A0A;
    public C2A7 A0B;
    public C45E A0C;
    public C126235wo A0D;
    public C35718Gzm A0E;
    public C35726Gzu A0F;
    public C35727Gzv A0G;
    public C34589Gc0 A0H;
    public C32948Ffo A0I;

    public static void A00(C35730Gzy c35730Gzy, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((C105114wV) c35730Gzy.A03.get()).A02(str, null, 60, i, 0);
    }

    @Override // p000X.InterfaceC36360HPl
    public void BsR() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.A09.A03.A0W();
        this.A08.A0L("MessagesSyncPayloadHandler");
    }

    @Override // p000X.InterfaceC36360HPl
    public void C8F() {
        C02M.A05("SyncPayloadHandler.createNotif", -720939593);
        try {
            if (this.A01 != C02P.A0X) {
                this.A06.get();
                C34589Gc0 c34589Gc0 = this.A0H;
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator itA0u = C18O.A0u(c34589Gc0.A05);
                while (itA0u.hasNext()) {
                    builder.addAll((Iterable) itA0u.next());
                }
                Iterator<E> it = builder.build().iterator();
                while (it.hasNext()) {
                    NewMessageNotification newMessageNotification = (NewMessageNotification) it.next();
                    this.A0D.A01(this.A00, newMessageNotification);
                    ((C5JV) this.A02.get()).A08(((MessagingNotification) newMessageNotification).A03);
                }
            }
            C02M.A00(1652311395);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.A0H.A08);
            FbUserSession fbUserSession = this.A00;
            C36611i3 c36611i3 = (C36611i3) C1C7.A04(fbUserSession, 16671);
            Iterator<E> it2 = immutableListCopyOf.iterator();
            boolean zA1W = false;
            while (it2.hasNext()) {
                ThreadKey threadKeyA0m = ECF.A0m(it2);
                C1OF.A04(fbUserSession, this.A08, AnonymousClass000.A00(119), "MessagesSyncPayloadHandler.notifyUiForAllReadThreads", AnonymousClass001.A0v(ImmutableList.m411of((Object) threadKeyA0m)));
                ThreadSummary threadSummaryA05 = c36611i3.A05(threadKeyA0m);
                if (threadSummaryA05 != null) {
                    this.A0C.AFz(threadSummaryA05.A0i, "ReadRemotely");
                    zA1W |= C18O.A1W(threadSummaryA05.A0c, EnumC28011By.A0Q);
                }
            }
            if (zA1W) {
                this.A08.A06();
            }
            C34589Gc0 c34589Gc02 = this.A0H;
            HashMap mapA0w = AnonymousClass001.A0w();
            Bundle bundleA0G = C18N.A0G();
            C4GG it3 = ImmutableList.copyOf((Collection) c34589Gc02.A05.keySet()).iterator();
            while (it3.hasNext()) {
                mapA0w.put(it3.next(), bundleA0G);
            }
            Iterator itA0v = C18O.A0v(c34589Gc02.A03);
            while (itA0v.hasNext()) {
                mapA0w.put(itA0v.next(), bundleA0G);
            }
            mapA0w.putAll(c34589Gc02.A07);
            Map map = c34589Gc02.A04;
            mapA0w.putAll(map);
            Iterator itA12 = AnonymousClass001.A12(c34589Gc02.A06);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                BaseBundle baseBundle = (BaseBundle) entryA13.getValue();
                BaseBundle baseBundle2 = (BaseBundle) map.get(key);
                if (baseBundle2 == null || baseBundle2.getLong("sequence_id") <= baseBundle.getLong("sequence_id")) {
                    mapA0w.put(key, baseBundle);
                }
            }
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
            C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMapCopyOf);
            while (c4ggA0S.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(c4ggA0S);
                this.A08.A08((Bundle) entryA132.getValue(), this.A00, (ThreadKey) entryA132.getKey(), "MessagesSyncPayloadHandler.notifyUiForAllUpdatedThreads");
            }
            if (!immutableMapCopyOf.isEmpty()) {
                this.A08.A0N(false);
            }
            C4GG it4 = ImmutableList.copyOf(this.A0H.A03.values()).iterator();
            boolean zContains = false;
            while (it4.hasNext()) {
                C32716Fa1 c32716Fa1 = (C32716Fa1) it4.next();
                this.A08.A0K(c32716Fa1.A00, "MessagesSyncPayloadHandler.notifyUiForAllDeletedMessages", ImmutableList.copyOf((Collection) c32716Fa1.A01), ImmutableList.copyOf((Collection) c32716Fa1.A02));
                if (!zContains) {
                    zContains = ImmutableSet.A08(c32716Fa1.A03).contains(EnumC28011By.A0Q);
                }
            }
            if (zContains) {
                this.A08.A06();
            }
            this.A0H.A01();
        } catch (Throwable th) {
            C02M.A00(548940313);
            throw th;
        }
    }
}
