package com.facebook.messaging.navigation.plugins.drawerfoldersections.chatsfoldersection;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import p000X.BRK;
import p000X.C0RG;
import p000X.C124205t1;
import p000X.C18Q;
import p000X.C1C7;
import p000X.C1Y5;
import p000X.C22598AoH;
import p000X.C24750yX;
import p000X.C25648C0d;
import p000X.C271818c;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2TA;
import p000X.C32640FSv;
import p000X.C33658FtM;
import p000X.C34831en;
import p000X.C35001Git;
import p000X.C35235Gnu;
import p000X.C4FL;
import p000X.CKX;
import p000X.HNK;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ChatsDrawerFolderImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C4FL A03;
    public final C25648C0d A04;
    public final HNK A05;
    public final C32640FSv A06;
    public final C22598AoH A07;

    public ChatsDrawerFolderImplementation(Context context, FbUserSession fbUserSession, CKX ckx, C22598AoH c22598AoH) {
        C18Q.A0W(context, fbUserSession, c22598AoH);
        C24750yX.A0G(ckx, 4);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A07 = c22598AoH;
        this.A05 = new C35235Gnu(this, 0);
        this.A02 = C273518x.A00(99777);
        C271818c.A00(68049).get();
        CKX ckx2 = C34831en.A00() ? CKX.A0G : CKX.A0D;
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession2 = this.A01;
        String str = C124205t1.A00() ? "AllChatsMenuRedesign" : "AllChats";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C33658FtM c33658FtM = (C33658FtM) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_folderitem_HomeDrawerFolderItemInterfaceSpec", str, new Object[]{this.A00, this.A05, fbUserSession2, ckx2});
        C32640FSv c32640FSv = new C32640FSv();
        c32640FSv.A00 = c33658FtM;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c32640FSv;
        this.A04 = (C25648C0d) C1C7.A05(fbUserSession, 82691);
        this.A03 = new C35001Git(this, 4);
    }

    public final BRK A00() {
        Integer num = C0RG.A0u;
        C32640FSv c32640FSv = this.A06;
        ArrayList arrayListApF = c32640FSv.A00.A00.ApF(C2TA.A01);
        C24750yX.A0C(arrayListApF);
        return new BRK(null, num, C0RG.A01, null, null, null, arrayListApF, true);
    }
}
