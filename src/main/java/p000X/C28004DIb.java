package p000X;

import com.facebook.games.nativetos.GamingLoginNativeToSFragment;

/* renamed from: X.DIb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28004DIb implements E79 {
    public final /* synthetic */ GamingLoginNativeToSFragment A00;

    public C28004DIb(GamingLoginNativeToSFragment gamingLoginNativeToSFragment) {
        this.A00 = gamingLoginNativeToSFragment;
    }

    @Override // p000X.E79
    public void DJL(String str, String str2, String str3) {
        C27614Cyd c27614Cyd = this.A00.A08;
        if (c27614Cyd == null) {
            C24750yX.A0O("gamingLoginNativeToSContextController");
            throw C0RU.createAndThrow();
        }
        c27614Cyd.A05 = str;
        c27614Cyd.A04 = str2;
        c27614Cyd.A03 = str3;
    }
}
