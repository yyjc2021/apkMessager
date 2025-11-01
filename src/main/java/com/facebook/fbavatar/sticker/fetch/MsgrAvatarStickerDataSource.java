package com.facebook.fbavatar.sticker.fetch;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C1Ae;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29009Dkz;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class MsgrAvatarStickerDataSource {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, ThreadKey threadKey, String str, List list, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2, boolean z3) throws Throwable {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(16, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i2 = c29009Dkz.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(this, interfaceC09350Kg, 16);
            }
        }
        Object objA00 = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c29009Dkz.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(C0RG.A00);
            MsgrAvatarStickerDataSource$stickerRequestPaginated$2 msgrAvatarStickerDataSource$stickerRequestPaginated$2 = new MsgrAvatarStickerDataSource$stickerRequestPaginated$2(fbUserSession, this, threadKey, str, list, null, i, z2, z, z3);
            c29009Dkz.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29009Dkz, abstractC63382trA02, msgrAvatarStickerDataSource$stickerRequestPaginated$2);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C24750yX.A0E(objA00);
        return objA00;
    }
}
