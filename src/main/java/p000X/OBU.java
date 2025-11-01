package p000X;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class OBU implements Runnable {
    public static final String __redex_internal_original_name = "MarkFolderSeenHelper$submitMarkFolderSeen$1";
    public final /* synthetic */ AnonymousClass651 A00;
    public final /* synthetic */ EnumC28011By A01;

    public OBU(AnonymousClass651 anonymousClass651, EnumC28011By enumC28011By) {
        this.A00 = anonymousClass651;
        this.A01 = enumC28011By;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass651 anonymousClass651 = this.A00;
        EnumC28011By enumC28011By = this.A01;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("folderName", enumC28011By.dbName);
        C1EZ c1ezA0E = AbstractC44810L6p.A0E(ECH.A0A(anonymousClass651.A03).newInstance(C18M.A00(1517), bundleA0G, AbstractC93744aC.A0C(anonymousClass651), anonymousClass651.A00));
        C24750yX.A0C(c1ezA0E);
        C273418w.A0J(anonymousClass651.A05, LFk.A00(anonymousClass651, 17), c1ezA0E);
    }
}
