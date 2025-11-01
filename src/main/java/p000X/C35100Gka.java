package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gka, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35100Gka implements InterfaceC21950Ad9 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MenuDialogFragment A01;
    public final /* synthetic */ C32696FXn A02;

    public C35100Gka(FbUserSession fbUserSession, MenuDialogFragment menuDialogFragment, C32696FXn c32696FXn) {
        this.A02 = c32696FXn;
        this.A00 = fbUserSession;
        this.A01 = menuDialogFragment;
    }

    @Override // p000X.InterfaceC21950Ad9
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        int i;
        C24750yX.A0G(menuDialogItem, 0);
        ThreadSummary threadSummary = (ThreadSummary) obj;
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        int i2 = menuDialogItem.A02;
        int i3 = 3;
        if (i2 != 3) {
            FbUserSession fbUserSession = this.A00;
            if (i2 == 0) {
                i = ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS;
            } else if (i2 == 1) {
                i = i3 * ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS;
            } else if (i2 != 2) {
                i = 0;
                C18960nH.A0N("MessageReminderMenuItemCreator", "Bad getDelaySeconds item ID %d", Integer.valueOf(i2));
            } else {
                i3 = 24;
                i = i3 * ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS;
            }
            ((C32864Fdc) C273418w.A0D(this.A02.A02)).A00(fbUserSession, threadKeyA0b, i);
            return true;
        }
        C32707FZm c32707FZm = (C32707FZm) C273418w.A0D(this.A02.A01);
        FbUserSession fbUserSession2 = this.A00;
        MenuDialogFragment menuDialogFragment = this.A01;
        C24750yX.A0G(menuDialogFragment, 2);
        Context contextA09 = ECF.A09(menuDialogFragment);
        DialogC39080Ifr dialogC39080Ifr = new DialogC39080Ifr(contextA09, fbUserSession2, new H5U(contextA09, fbUserSession2, threadKeyA0b, c32707FZm), contextA09.getString(2132021612), c32707FZm.A03);
        dialogC39080Ifr.setTitle(2132034121);
        C39209IjF c39209IjF = dialogC39080Ifr.A00;
        C24750yX.A0C(c39209IjF);
        c39209IjF.A03.A02 = C273418w.A00(c32707FZm.A01) - 60000;
        c39209IjF.A03.A01 = C273418w.A00(c32707FZm.A01) + 31536000000L;
        dialogC39080Ifr.show();
        return true;
    }
}
