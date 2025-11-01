package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.folders.FolderCounts;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.GcA */
/* loaded from: classes7.dex */
public final class C34598GcA implements C44B {
    public InterfaceC76673fl A00;

    @Override // p000X.C44B
    public Map Ail() {
        InterfaceC76673fl interfaceC76673fl = this.A00;
        FbUserSession fbUserSessionA0F = ECI.A0F(interfaceC76673fl);
        C34601GcD c34601GcD = (C34601GcD) C1C7.A03(interfaceC76673fl, fbUserSessionA0F, 99715);
        C36611i3 c36611i3 = (C36611i3) C1C7.A03(interfaceC76673fl, fbUserSessionA0F, 16671);
        EnumC28011By enumC28011By = EnumC28011By.A0M;
        c36611i3.A00.get();
        FolderCounts folderCountsApG = ((InterfaceC90534Kk) c36611i3.A03.get()).ApG(enumC28011By);
        C41361rQ c41361rQ = (C41361rQ) C1C7.A03(interfaceC76673fl, fbUserSessionA0F, 16697);
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put("MessengerLauncherBadgesController.getBadgeCount", Integer.toString(c41361rQ.A00()));
        builderA15.put("MessengerLauncherBadgesController.getBadgingSource", (!C18P.A1Q(69576) ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "UnreadThreadsOnClient" : "None");
        ECG.A1Q(builderA15, folderCountsApG, "folderCounts");
        builderA15.putAll(c34601GcD.Ail());
        return builderA15.build();
    }
}
