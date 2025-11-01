package com.facebook.messaging.livelocation.bindings;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;
import com.facebook.messaging.livelocation.bindings.MessengerLiveLocationBooterService;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import p000X.AbstractServiceC44822L7e;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C117245fE;
import p000X.C19p;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273618z;
import p000X.C4M7;
import p000X.C90884Ma;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC36417HRx;

/* loaded from: classes3.dex */
public class MessengerLiveLocationBooterService extends AbstractServiceC44822L7e {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC12750aj A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public MessengerLiveLocationBooterService() {
        super(MessengerLiveLocationBooterService.class.getSimpleName());
        this.A03 = new C271818c(115531);
        this.A04 = new C271818c(67309);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
        this.A02 = new C90884Ma(this, 13);
        this.A00 = new C271918d(this, 49296);
        this.A01 = new C271918d(32959);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A09(final Intent intent) {
        ((C273618z) this.A04.get()).A02();
        final FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        if (intent == null || intent.getAction() == null) {
            return;
        }
        InterfaceC12750aj interfaceC12750aj = this.A02;
        if (interfaceC12750aj != null) {
            if (interfaceC12750aj.get() == null) {
                return;
            }
            interfaceC12750aj = this.A00;
            if (interfaceC12750aj != null) {
                if (!((C117245fE) interfaceC12750aj.get()).A01()) {
                    return;
                }
                interfaceC12750aj = this.A01;
                if (interfaceC12750aj != null) {
                    ((C4M7) interfaceC12750aj.get()).A01(fbUserSessionA02).A00(new InterfaceC36417HRx() { // from class: X.5kF
                        @Override // p000X.HRT
                        public void onError(Throwable th) {
                            C18960nH.A08(MessengerLiveLocationBooterService.class, "get finite session error", th, C18N.A1Z());
                        }

                        @Override // p000X.InterfaceC36417HRx
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                            Integer num;
                            AbstractCollection abstractCollection = (AbstractCollection) obj;
                            if (abstractCollection == null || abstractCollection.isEmpty()) {
                                return;
                            }
                            MessengerLiveLocationBooterService messengerLiveLocationBooterService = this;
                            FbUserSession fbUserSession = fbUserSessionA02;
                            Intent intent2 = intent;
                            Intent intentA0E = C18N.A0E(messengerLiveLocationBooterService, LiveLocationForegroundService.class);
                            intentA0E.putExtra(AbstractC36434HSp.A00(30), "ACTION_START_SHARING");
                            boolean zEqualsIgnoreCase = intent2.getAction() == null ? false : intent2.getAction().equalsIgnoreCase("android.intent.action.BOOT_COMPLETED");
                            String strA00 = AbstractC36434HSp.A00(37);
                            if (zEqualsIgnoreCase) {
                                num = C0RG.A00;
                            } else if (intent2.getAction() != null && intent2.getAction().equalsIgnoreCase("android.intent.action.MY_PACKAGE_REPLACED")) {
                                num = C0RG.A01;
                            } else {
                                if (intent2.getAction() == null || !intent2.getAction().equalsIgnoreCase("MAYBE_START_LIVE_LOCATION_SHARING_INTENT_ACTION")) {
                                    C18960nH.A0B(MessengerLiveLocationBooterService.class, "invalid action %s", intent2.getAction());
                                    return;
                                }
                                num = C0RG.A0C;
                            }
                            intentA0E.putExtra(strA00, AbstractC47205MeE.A00(num));
                            ((C4UV) messengerLiveLocationBooterService.A03.get()).A00(messengerLiveLocationBooterService, intentA0E, fbUserSession);
                        }
                    });
                    return;
                }
            }
        }
        Preconditions.checkNotNull(interfaceC12750aj);
        throw C0RU.createAndThrow();
    }
}
