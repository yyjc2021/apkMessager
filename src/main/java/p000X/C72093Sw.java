package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.NotificationCenterInternal;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.3Sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72093Sw implements NotificationCenterInternal.NotificationCallbackInternal, C4BH {

    /* renamed from: $t */
    public final int f318$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C72093Sw(Object obj, Object obj2, int i) {
        this.f318$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
    public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
        C32781af c32781af;
        SettableFuture settableFuture;
        C51742Qx c51742Qx;
        Boolean bool;
        String strA0w;
        if (this.f318$t == 0) {
            if (map == null || (bool = (Boolean) map.get("ACTRegistrationResult")) == null) {
                c32781af = (C32781af) this.A00;
                settableFuture = (SettableFuture) this.A01;
                c51742Qx = C51742Qx.A08;
            } else {
                boolean zBooleanValue = bool.booleanValue();
                c32781af = (C32781af) this.A00;
                settableFuture = (SettableFuture) this.A01;
                c51742Qx = zBooleanValue ? C51742Qx.A09 : C51742Qx.A07;
            }
            C32781af.A03(c32781af, c51742Qx, settableFuture);
            return;
        }
        C139736gO c139736gO = (C139736gO) AbstractC272018e.A05(67786);
        ThreadKey threadKey = (ThreadKey) this.A00;
        if (ThreadKey.A0q(threadKey) && threadKey.A1T()) {
            Object obj = map != null ? map.get("OpenThreadId") : null;
            C24750yX.A0K(obj, AbstractC44809L6o.A00(0));
            long jA07 = AnonymousClass001.A07(obj);
            long j = threadKey.A02;
            if (jA07 == j) {
                C09a c09aA00 = C09a.A00();
                C24750yX.A0C(c09aA00);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(AbstractC10760Rg.A0X("fb-messenger://user/", j, "?use_e2ee=true"));
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                Intent flags = new Intent("android.intent.action.VIEW", uriA04).setFlags(268468224);
                C24750yX.A0C(flags);
                c09aA00.A05().A0B(((C181128ff) this.A01).A02.getContext(), flags);
                c139736gO.A0G(threadKey, null, true);
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("received notification ");
            sbA0k.append(str);
            C18960nH.A0E("InvalidSendsEventHandler", AnonymousClass001.A0Z(threadKey, " for mismatched threadKey:", sbA0k));
            strA0w = AbstractC10760Rg.A0w("Threadkey mismatch.[openThreadIdNumber(", ") != threadKey.otherUserId(", ")]", jA07, j);
        } else {
            StringBuilder sbA0n = AnonymousClass001.A0n("received notification: ");
            sbA0n.append(str);
            sbA0n.append(" for threadKey:");
            sbA0n.append(threadKey);
            C18960nH.A0F("InvalidSendsEventHandler", AnonymousClass001.A0e(" not supporting redirect to e2ee", sbA0n));
            strA0w = "threadKey is not 1:1 open thread";
        }
        c139736gO.A0G(threadKey, strA0w, false);
    }
}
