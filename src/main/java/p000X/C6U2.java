package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6U2 */
/* loaded from: classes4.dex */
public final class C6U2 implements InterfaceC22216Aht {
    public final FbUserSession A00;
    public final C273418w A03;
    public final C273418w A05;
    public final Context A06;
    public final C273418w A02 = C273518x.A00(16710);
    public final C273418w A01 = C273318u.A00(100646);
    public final C273418w A04 = C273318u.A00(83174);

    public C6U2(FbUserSession fbUserSession, Context context) {
        this.A06 = context;
        this.A00 = fbUserSession;
        this.A05 = C273318u.A01(context, 98730);
        this.A03 = C273318u.A01(context, 66735);
    }

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsx = new GSX();
        gsx.A02 = FN2.A0L.f1747id;
        gsx.A04 = parcelable;
        gsx.A03 = 2132021516;
        gsx.A01 = ((C45761zk) C273418w.A0D(this.A02)).A01();
        gsx.A00 = C01872._name_removed__res_0x7f1802b7;
        gsx.A06 = "delete_album";
        return new MenuDialogItem(gsx);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Delete album";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0L;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        C18O.A1P(view, 1, message);
        ((C34360GJv) C273418w.A0D(this.A01)).A01(FN2.A0L.name());
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            return false;
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (c118285hPA11 = c118275hOA0y.A11()) == null) {
            return true;
        }
        String strA0q = c118285hPA11.A0q();
        String strA0t = c118285hPA11.A0t(-815576439);
        if (strA0t == null || strA0q == null) {
            return true;
        }
        SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey, C0RG.A01, strA0q, Long.parseLong(strA0t));
        C27612Cya c27612Cya = new C27612Cya(view, sharedAlbumArgs);
        C22470AmA c22470AmA = (C22470AmA) C273418w.A0D(this.A04);
        FbUserSession fbUserSession = this.A00;
        C22470AmA.A06(EnumC26024CNy.ALBUM_VIEWER_GRID, threadKey, c22470AmA, "menu_option_delete", "click", null, sharedAlbumArgs.A00);
        c27612Cya.A01(AbstractC93734aB.A0B(view), fbUserSession, new C22371AkX(25, view, this));
        return true;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C2A9 c2a9A04;
        C24750yX.A0G(message, 1);
        if (!z && (c2a9A04 = message.A04()) != C2A9.A0M && c2a9A04 != C2A9.A0A && C2A7.A0t(message)) {
            if (((C32869Fdh) C273418w.A0D(this.A05)).A00(this.A00, message.A0V, threadSummary)) {
                return true;
            }
        }
        return false;
    }
}
