package com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.datasource.MusicSongDetailsDataSourceImpl;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C31572Eox;
import p000X.C31573Eoy;
import p000X.C31574Eoz;
import p000X.C31575Ep0;
import p000X.C31576Ep1;
import p000X.C31577Ep2;
import p000X.C31578Ep3;
import p000X.C43307Kcp;
import p000X.ECF;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class MusicSongDetailsRepositoryImpl {
    public final C273418w A00 = C273518x.A00(82678);

    @NeverInline
    public MusicSongDetailsRepositoryImpl() {
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) throws NumberFormatException {
        C43307Kcp c43307Kcp;
        String strA0t;
        HT4 ht4A0N;
        String strA0k;
        HT4 ht4A0J;
        String strA0k2;
        HT4 ht4A0J2;
        String strA0n;
        HT4 ht4A0J3;
        String strA0o;
        HT4 ht4A0J4;
        if (C43307Kcp.A01(14, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 14);
            }
        }
        Object objA00 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MusicSongDetailsDataSourceImpl musicSongDetailsDataSourceImpl = (MusicSongDetailsDataSourceImpl) C273418w.A0D(this.A00);
            String strA0i = C18P.A0i();
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            objA00 = musicSongDetailsDataSourceImpl.A00(context, fbUserSession, strA0i, str, str2, c43307Kcp);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) objA00;
        HT4 ht42 = (ht4 == null || (ht4A0J4 = C18N.A0J(ht4, C31578Ep3.class, 669404575, -747584823)) == null) ? null : (HT4) AbstractC12100Xa.A0a(AbstractC165607oQ.A0x(ht4A0J4, C31577Ep2.class, 109620734, 579946302), 0);
        if (ht42 == null || (strA0t = ht42.A0t(1025801609)) == null || (ht4A0N = ECF.A0N(ht42, C31576Ep1.class, 1865817491)) == null || (strA0k = ht4A0N.A0k()) == null || (ht4A0J = C18N.A0J(ht42, C31575Ep0.class, -2060497896, -228228720)) == null || (strA0k2 = ht4A0J.A0k()) == null || (ht4A0J2 = C18N.A0J(ht42, C31572Eox.class, -58807444, 207038327)) == null || (strA0n = ht4A0J2.A0n()) == null || (ht4A0J3 = C18N.A0J(ht42, C31574Eoz.class, -1559577924, 1541817408)) == null || (strA0o = ht4A0J3.A0o()) == null) {
            return null;
        }
        ImmutableList immutableListA0Y = ht42.A0Y(357304895);
        C24750yX.A0C(immutableListA0Y);
        Number number = (Number) AbstractC12100Xa.A0a(immutableListA0Y, 0);
        Long lA0b = number != null ? C18O.A0b(number) : null;
        ImmutableList immutableListA0Y2 = ht42.A0Y(357304895);
        C24750yX.A0C(immutableListA0Y2);
        Number number2 = (Number) AbstractC12100Xa.A0a(immutableListA0Y2, 1);
        Long lA0b2 = number2 != null ? C18O.A0b(number2) : null;
        ImmutableList immutableListA0Y3 = ht42.A0Y(357304895);
        C24750yX.A0C(immutableListA0Y3);
        Number number3 = (Number) AbstractC12100Xa.A0a(immutableListA0Y3, 2);
        Long lA0b3 = number3 != null ? C18O.A0b(number3) : null;
        long j = Long.parseLong(strA0t);
        HT4 ht4A0J5 = C18N.A0J(ht42, C31573Eoy.class, -386955096, -1232745273);
        return new MusicData(lA0b, lA0b2, lA0b3, strA0k, strA0k2, strA0n, ht4A0J5 != null ? ht4A0J5.A0n() : null, strA0o, "", null, null, j, ECF.A07(ht42, -478065615), ht42.getBooleanValue(1630845353), ht42.getBooleanValue(1988432185), false);
    }
}
