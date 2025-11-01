package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Grr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35427Grr implements InterfaceC21978Adb {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C33908Fxx A02;
    public final /* synthetic */ QuickPromotionDefinition.Creative A03;

    public C35427Grr(Context context, FbUserSession fbUserSession, C33908Fxx c33908Fxx, QuickPromotionDefinition.Creative creative) {
        this.A02 = c33908Fxx;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = creative;
    }

    @Override // p000X.InterfaceC21978Adb
    public void Buc() {
        String str;
        GTB gtb = (GTB) C273418w.A0D(this.A02.A00);
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        QuickPromotionDefinition.Action action = this.A03.primaryAction;
        if (action == null || (str = action.url) == null) {
            throw AnonymousClass001.A0O();
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        gtb.A0D(context, uriA04, fbUserSession, EnumC93794aH.A0K);
    }
}
