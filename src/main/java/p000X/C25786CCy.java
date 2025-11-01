package p000X;

import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSProfileCardComponent;

/* renamed from: X.CCy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25786CCy extends AbstractC41993JtO {
    public L02 A00;

    @Override // p000X.AbstractC41993JtO
    public void A07(C118825ig c118825ig) {
        C28292DTm c28292DTm;
        L02 l02 = this.A00;
        String string = l02.getString(38);
        String string2 = l02.getString(36);
        String string3 = l02.getString(35);
        if (string == null || string2 == null || string3 == null || (c28292DTm = (C28292DTm) AbstractC42032JuC.A01(c118825ig).A00(C28292DTm.class)) == null) {
            return;
        }
        C27091Coi c27091Coi = c28292DTm.A00;
        GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent = c27091Coi.A01;
        gamingLoginNativeToSProfileCardComponent.A0B.invoke(string);
        gamingLoginNativeToSProfileCardComponent.A0A.invoke(string2);
        C27614Cyd c27614Cyd = c27091Coi.A00;
        c27614Cyd.A05 = string;
        c27614Cyd.A04 = string2;
        c27614Cyd.A03 = string3;
    }
}
