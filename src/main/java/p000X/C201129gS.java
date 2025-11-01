package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.9gS */
/* loaded from: classes5.dex */
public final class C201129gS {
    public long A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    public final boolean A00(Context context, EffectItem effectItem) {
        if (SystemClock.elapsedRealtime() - this.A00 < 1000) {
            return false;
        }
        this.A00 = SystemClock.elapsedRealtime();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C209659yG c209659yG = (C209659yG) C273418w.A0D(this.A02);
        C273418w.A0G(this.A03);
        C209219x1 c209219x1 = new C209219x1(effectItem, C0RG.A0u, null, null);
        C24750yX.A0G(fbUserSessionA08, 0);
        C209659yG.A00(fbUserSessionA08, c209219x1, c209659yG, null, C0RG.A0j, c209659yG.A01());
        Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(23));
        intentA08.setType("text/plain");
        intentA08.putExtra(AnonymousClass000.A00(58), AbstractC10760Rg.A0W("https://messenger.com/ar/", effectItem.A01()));
        AbstractC10200Or.A0B(context, Intent.createChooser(intentA08, context.getString(2132021975)));
        return true;
    }
}
