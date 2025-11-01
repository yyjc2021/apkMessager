package p000X;

import com.facebook.messenger.app.preload.MessengerLightSharedPreferencesCache;

/* renamed from: X.3Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC72923Ws implements Runnable {
    public static final String __redex_internal_original_name = "MessengerLightSharedPreferencesCache$submitFlush$1";
    public final /* synthetic */ MessengerLightSharedPreferencesCache A00;

    public RunnableC72923Ws(MessengerLightSharedPreferencesCache messengerLightSharedPreferencesCache) {
        this.A00 = messengerLightSharedPreferencesCache;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessengerLightSharedPreferencesCache messengerLightSharedPreferencesCache = this.A00;
        messengerLightSharedPreferencesCache.A05.set(false);
        InterfaceC056402f interfaceC056402f = messengerLightSharedPreferencesCache.A00;
        if (interfaceC056402f == null) {
            C24750yX.A0O("lspPreload");
            throw C0RU.createAndThrow();
        }
        C06F c06fAQD = interfaceC056402f.AQD();
        c06fAQD.A0B("prefs", messengerLightSharedPreferencesCache.A03);
        c06fAQD.A0D();
    }
}
