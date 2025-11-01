package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;

/* renamed from: X.1gI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35621gI {
    public final Context A00;
    public final FbUserSession A01;
    public final AbstractC90674Kz A02;
    public final C35611gH A03;
    public final EnumC35341fo A04;

    public C35621gI(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C35611gH c35611gH, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(abstractC90674Kz, 3);
        C24750yX.A0G(enumC35341fo, 4);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = abstractC90674Kz;
        this.A04 = enumC35341fo;
        this.A03 = c35611gH;
    }

    public final C35681gO A00(C35641gK c35641gK) {
        EnumC35341fo enumC35341fo = this.A04;
        String str = AbstractC35361fq.A00(enumC35341fo).itemSupplierRegistry;
        if (str == null) {
            throw AnonymousClass001.A0M(" does not yet support this plugin interface.", C18P.A0q(enumC35341fo));
        }
        C35681gO c35681gO = new C35681gO((C35661gM) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_itemsupplier_ItemSupplierInterfaceSpec", str, new Object[]{this.A00, this.A01, this.A02, this.A03, c35641gK}));
        C24750yX.A0C(Arrays.toString(c35681gO.A00.A00.B1f()));
        return c35681gO;
    }
}
