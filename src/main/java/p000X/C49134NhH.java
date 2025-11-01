package p000X;

import android.content.Context;
import android.os.Bundle;
import java.io.File;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.NhH */
/* loaded from: classes9.dex */
public final class C49134NhH implements OTK {
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ LUU A01;
    public final /* synthetic */ LVK A02;
    public final /* synthetic */ Map A03;

    public C49134NhH(Bundle bundle, LUU luu, LVK lvk, Map map) {
        this.A01 = luu;
        this.A03 = map;
        this.A02 = lvk;
        this.A00 = bundle;
    }

    @Override // p000X.OTK
    public void C5l(File file) {
        if (file != null) {
            this.A03.put("html_source_uri", file.getAbsolutePath());
        }
        LVK lvk = this.A02;
        MWN mwn = lvk.A0B;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A01;
        Context contextA03 = lvk.A03();
        C49055Nfl c49055Nfl = new C49055Nfl();
        c49055Nfl.A00 = contextA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mwn.A00(new C49039NfV(this, 0), c49055Nfl, num, num2);
    }
}
