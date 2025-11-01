package com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.BNN;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18O;
import p000X.C22481AmL;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28014DIl;
import p000X.C28018DIp;
import p000X.C42811uK;
import p000X.C58472je;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C95214d3;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MusicSongDetailsDataSourceImpl {
    public final C273418w A00 = AbstractC165607oQ.A0K();

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, FbUserSession fbUserSession, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(27, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 27);
            }
        }
        Object objA0F = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(66);
            c58472jeA0H.A0B("song_ids", C24750yX.A07(str3));
            C24750yX.A0G(str2, 0);
            c58472jeA0H.A0A("product", str2);
            C84793wt c84793wtA0F = C18O.A0F(AbstractC22358AkJ.A0P(c58472jeA0H), new C84783ws(BNN.class, null, "FetchMusicSongDetails", null, "fbandroid", null, 310257652, 0, 2016754285L, 2016754285L, false, true));
            C24750yX.A0F(c84793wtA0F);
            c23000AvB.A00 = 1;
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c23000AvB);
            C95214d3 c95214d3A08 = AbstractC22354AkF.A08(context);
            c95214d3A08.A09(fbUserSession, new C28014DIl(c42811uKA0w, 23), new C28018DIp(c42811uKA0w, 23), c84793wtA0F, str, C273418w.A0E(this.A00));
            c42811uKA0w.BUr(new C22481AmL(str, c95214d3A08, 41));
            objA0F = c42811uKA0w.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA0F);
        }
        return ((AbstractC1519679d) objA0F).A03;
    }
}
