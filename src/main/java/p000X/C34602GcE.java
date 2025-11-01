package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.GcE */
/* loaded from: classes7.dex */
public final class C34602GcE implements OXY {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        InterfaceC76673fl interfaceC76673fl = this.A06;
        C2SM c2sm = (C2SM) C1C7.A03(interfaceC76673fl, fbUserSession, 67783);
        C34600GcC c34600GcC = (C34600GcC) C1C7.A03(interfaceC76673fl, fbUserSession, 99718);
        C124675tw c124675tw = (C124675tw) C1C7.A03(interfaceC76673fl, fbUserSession, 49471);
        int i = Build.VERSION.SDK_INT;
        String strA00 = AbstractC76793hO.A00(129);
        if (i >= 31) {
            int iA00 = ((BubblesSettingsManager) this.A01.get()).A00();
            if (iA00 == 0) {
                strA00 = "Off";
            } else if (iA00 == 1) {
                strA00 = "Selected";
            } else if (iA00 == 2) {
                strA00 = "All";
            }
        }
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put("isMessengerSyncEnabled", Boolean.toString(AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98331))));
        builderA15.put("isChatHeadsEnabled", Boolean.toString(AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98399))));
        builderA15.put("areBubblesSupported", Boolean.toString(((C48202Ak) this.A00.get()).A01()));
        builderA15.put("bubblesPreference", strA00);
        builderA15.put("isMessengerOnlyUser", AbstractC272018e.A09(interfaceC76673fl, 66275).toString());
        builderA15.put("messagesSyncVersion", AbstractC272018e.A09(interfaceC76673fl, 100563).toString());
        builderA15.put("isDeactivatedOnFacebookNotOnMessenger", AbstractC272018e.A09(interfaceC76673fl, 69408).toString());
        builderA15.put("isSpectraAccount", Boolean.toString(((C34421dv) this.A05.get()).A01()));
        builderA15.putAll(((C5VK) this.A02.get()).Ail());
        builderA15.putAll(((C34598GcA) this.A03.get()).Ail());
        builderA15.putAll(((C34599GcB) this.A04.get()).Ail());
        builderA15.putAll(c34600GcC.Ail());
        builderA15.putAll(c124675tw.Ail());
        builderA15.putAll(c2sm.Ail());
        return builderA15.build();
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return C18M.A00(795);
    }
}
