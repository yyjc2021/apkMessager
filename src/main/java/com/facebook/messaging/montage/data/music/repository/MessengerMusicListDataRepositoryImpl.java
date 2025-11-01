package com.facebook.messaging.montage.data.music.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C18O;
import p000X.C18P;
import p000X.C22372AkY;
import p000X.C22380Akg;
import p000X.C22440Alf;
import p000X.C23649BGk;
import p000X.C24750yX;
import p000X.C27147Cpe;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27573Cxr;
import p000X.C29004Dku;
import p000X.C58472je;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MessengerMusicListDataRepositoryImpl {
    public final C273418w A00 = C273518x.A00(82709);

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C22440Alf A00(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, String[] strArr) {
        C29004Dku c29004DkuA00;
        Object obj;
        if (C29004Dku.A02(17, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 17);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C27147Cpe c27147Cpe = (C27147Cpe) C273418w.A0D(this.A00);
            String strA0i = C18P.A0i();
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
            c29004DkuA00.A01 = this;
            c29004DkuA00.A00 = 1;
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(66);
            C24750yX.A0G(objArrCopyOf, 0);
            List listAsList = Arrays.asList(objArrCopyOf);
            C24750yX.A0C(listAsList);
            c58472jeA0H.A0B("song_ids", listAsList);
            C24750yX.A0G(str, 0);
            c58472jeA0H.A0A("product", str);
            C84793wt c84793wtA0F = C18O.A0F(AbstractC22358AkJ.A0P(c58472jeA0H), new C84783ws(C23649BGk.class, null, "FetchMessengerMusicSong", null, "fbandroid", null, -499409404, 0, 598775269L, 598775269L, false, true));
            C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(c27147Cpe.A01);
            C24750yX.A0F(c84793wtA0F);
            objA00 = C22372AkY.A00(C22440Alf.A00(c27147Cpe, c27573CxrA0X.A01(context, fbUserSession, c84793wtA0F, strA0i), 21), 11);
            obj = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            obj = c29004DkuA00.A01;
            C0AX.A01(objA00);
        }
        C22380Akg c22380Akg = new C22380Akg(obj, null, 21);
        C24750yX.A0G(objA00, 0);
        return C22440Alf.A00(c22380Akg, objA00, 16);
    }
}
