package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.AdManageBlockingParam;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Gkc */
/* loaded from: classes7.dex */
public final class C35102Gkc implements InterfaceC21950Ad9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ AdManageBlockingParam A03;
    public final /* synthetic */ G4z A04;

    public C35102Gkc(Context context, C0X0 c0x0, FbUserSession fbUserSession, AdManageBlockingParam adManageBlockingParam, G4z g4z) {
        this.A03 = adManageBlockingParam;
        this.A04 = g4z;
        this.A02 = fbUserSession;
        this.A01 = c0x0;
        this.A00 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00d5  */
    @Override // p000X.InterfaceC21950Ad9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) throws NumberFormatException {
        InterfaceC12540aG interfaceC12540aGA03;
        String str;
        String str2;
        C62112rg c62112rgA0A;
        String str3;
        C140926iV c140926iVA0K;
        FbUserSession fbUserSession;
        Context context;
        Uri uriA01;
        String str4;
        C24750yX.A0G(menuDialogItem, 0);
        AdManageBlockingParam adManageBlockingParam = this.A03;
        String str5 = adManageBlockingParam.A04;
        String str6 = adManageBlockingParam.A01;
        int i = menuDialogItem.A02;
        if (i == 0) {
            G4z g4z = this.A04;
            g4z.A01.DGl();
            FbUserSession fbUserSession2 = this.A02;
            C0X0 c0x0 = this.A01;
            EnumC113315Th enumC113315Th = EnumC113315Th.A0B;
            ThreadKey threadKey = adManageBlockingParam.A00;
            if (threadKey != null && (str2 = adManageBlockingParam.A01) != null) {
                ECH.A0J(g4z.A03).D9n(c0x0, fbUserSession2, EnumC113335Tj.A0b, threadKey, enumC113315Th, str2);
            }
            if (str5 != null && str6 != null) {
                interfaceC12540aGA03 = C273418w.A03(((C205539p1) C273418w.A0D(g4z.A05)).A00);
                str = "messenger_ads_hide";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA03, str);
                if (c62112rgA0A.isSampled()) {
                }
            }
        } else if (i == 1) {
            G4z g4z2 = this.A04;
            g4z2.A01.DGl();
            FbUserSession fbUserSession3 = this.A02;
            C0X0 c0x02 = this.A01;
            EnumC113315Th enumC113315Th2 = EnumC113315Th.A0L;
            ThreadKey threadKey2 = adManageBlockingParam.A00;
            if (threadKey2 != null && (str3 = adManageBlockingParam.A01) != null) {
                ECH.A0J(g4z2.A03).D9n(c0x02, fbUserSession3, EnumC113335Tj.A0b, threadKey2, enumC113315Th2, str3);
            }
            if (str5 != null && str6 != null) {
                interfaceC12540aGA03 = C273418w.A03(((C205539p1) C273418w.A0D(g4z2.A05)).A00);
                str = "messenger_ads_report";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA03, str);
                if (c62112rgA0A.isSampled()) {
                    ECF.A1N(c62112rgA0A, str6);
                    c62112rgA0A.A6X("ad_id", C18O.A0c(str5));
                    c62112rgA0A.Beo();
                    return true;
                }
            }
        } else if (i == 2) {
            String str7 = adManageBlockingParam.A05;
            if (str7 != null) {
                G4z g4z3 = this.A04;
                c140926iVA0K = ECH.A0K(g4z3.A04);
                fbUserSession = this.A02;
                context = this.A00;
                uriA01 = C0C4.A01(g4z3.A06, str7);
                if (uriA01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                str4 = "SponsoredMessagesManageMenuController.getMenuDialogListener.DIALOG_WHY";
                c140926iVA0K.A0M(context, uriA01, fbUserSession, str4);
                return true;
            }
        } else {
            if (i != 3) {
                throw new AssertionError();
            }
            String str8 = adManageBlockingParam.A02;
            if (str8 != null) {
                G4z g4z4 = this.A04;
                c140926iVA0K = ECH.A0K(g4z4.A04);
                fbUserSession = this.A02;
                context = this.A00;
                uriA01 = C0C4.A01(g4z4.A06, str8);
                if (uriA01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                str4 = "SponsoredMessagesManageMenuController.getMenuDialogListener.DIALOG_ADHELP";
                c140926iVA0K.A0M(context, uriA01, fbUserSession, str4);
                return true;
            }
        }
        return true;
    }
}
