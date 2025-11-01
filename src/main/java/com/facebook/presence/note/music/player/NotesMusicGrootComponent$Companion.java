package com.facebook.presence.note.music.player;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import p000X.AbstractC165627oS;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC43451vZ;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C131276Fw;
import p000X.C167327sI;
import p000X.C24750yX;
import p000X.C28988Dke;
import p000X.C6J1;
import p000X.C6J8;
import p000X.C6J9;
import p000X.EnumC105054wK;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NotesMusicGrootComponent$Companion {
    public static final int A00(PlayerOrigin playerOrigin, String str) {
        C24750yX.A0I(str, playerOrigin);
        C167327sI c167327sIA04 = AbstractC165627oS.A0z().A07(playerOrigin, str).A04();
        if (c167327sIA04 == null) {
            return 0;
        }
        c167327sIA04.Cgd(EnumC105054wK.A1p);
        return c167327sIA04.Ahp();
    }

    public static final C6J9 A01(FbUserSession fbUserSession, String str, String str2) {
        C6J1 c6j1A0Z = AbstractC22363AkO.A0Z(str2, str, AbstractC22361AkM.A1a(fbUserSession, str, str2));
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = new VideoPlayerParams(c6j1A0Z);
        return c6j8.A01();
    }

    public static void A02(MusicData musicData) {
        A00(PlayerOrigin.A0m, String.valueOf(musicData.A01));
    }

    public static final void A03(PlayerOrigin playerOrigin, String str) {
        C24750yX.A0I(str, playerOrigin);
        C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
        c131276FwA0z.A0E();
        C167327sI c167327sIA04 = c131276FwA0z.A07(playerOrigin, str).A04();
        if (c167327sIA04 != null) {
            c167327sIA04.ChJ(EnumC105054wK.A09);
        }
    }

    public static final void A04(PlayerOrigin playerOrigin, String str, int i) {
        AbstractC93754aD.A1K(str, playerOrigin);
        C167327sI c167327sIA04 = AbstractC165627oS.A0z().A07(playerOrigin, str).A04();
        if (c167327sIA04 != null) {
            c167327sIA04.Cub(EnumC105054wK.A09, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[PHI: r0 r2 r3 r9 r10 r12
      0x005a: PHI (r0v4 X.7sI) = (r0v3 X.7sI), (r0v10 X.7sI) binds: [B:19:0x004a, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r2v1 X.6Fw) = (r2v0 X.6Fw), (r2v2 X.6Fw) binds: [B:19:0x004a, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:19:0x004a, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r9v1 com.facebook.video.common.playerorigin.PlayerOrigin) = (r9v0 com.facebook.video.common.playerorigin.PlayerOrigin), (r9v2 com.facebook.video.common.playerorigin.PlayerOrigin) binds: [B:19:0x004a, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v2 java.lang.String) binds: [B:19:0x004a, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r12v1 int) = (r12v0 int), (r12v3 int) binds: [B:19:0x004a, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x006e -> B:13:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(PlayerOrigin playerOrigin, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C28988Dke c28988Dke;
        C131276Fw c131276FwA0z;
        C167327sI c167327sIA04;
        int i2;
        if (interfaceC09350Kg instanceof C28988Dke) {
            c28988Dke = (C28988Dke) interfaceC09350Kg;
            if (c28988Dke.f1412$t == 1) {
                int i3 = c28988Dke.A02;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c28988Dke.A02 = i3 - Integer.MIN_VALUE;
                } else {
                    c28988Dke = new C28988Dke(this, interfaceC09350Kg, 1);
                }
            }
        }
        Object obj = c28988Dke.A06;
        C0AY c0ay = C0AY.A02;
        int i4 = c28988Dke.A02;
        if (i4 == 0) {
            C0AX.A01(obj);
            c131276FwA0z = AbstractC165627oS.A0z();
            c167327sIA04 = c131276FwA0z.A07(playerOrigin, str).A04();
            i2 = 0;
            if (c167327sIA04 == null) {
            }
            c167327sIA04.Cub(EnumC105054wK.A09, i);
            return Boolean.valueOf(z);
        }
        if (i4 != 1) {
            throw AnonymousClass001.A0N();
        }
        i2 = c28988Dke.A01;
        i = c28988Dke.A00;
        c131276FwA0z = (C131276Fw) c28988Dke.A05;
        playerOrigin = (PlayerOrigin) c28988Dke.A04;
        str = (String) c28988Dke.A03;
        C0AX.A01(obj);
        c167327sIA04 = c131276FwA0z.A07(playerOrigin, str).A04();
        i2++;
        if (i2 < 3) {
            boolean z = c167327sIA04 == null;
            return Boolean.valueOf(z);
        }
        if (c167327sIA04 == null) {
            c28988Dke.A03 = str;
            c28988Dke.A04 = playerOrigin;
            c28988Dke.A05 = c131276FwA0z;
            c28988Dke.A00 = i;
            c28988Dke.A01 = i2;
            c28988Dke.A02 = 1;
            if (AbstractC43451vZ.A01(c28988Dke, 100L) == c0ay) {
                return c0ay;
            }
            c167327sIA04 = c131276FwA0z.A07(playerOrigin, str).A04();
            i2++;
            if (i2 < 3) {
            }
        }
        c167327sIA04.Cub(EnumC105054wK.A09, i);
        return Boolean.valueOf(z);
    }
}
