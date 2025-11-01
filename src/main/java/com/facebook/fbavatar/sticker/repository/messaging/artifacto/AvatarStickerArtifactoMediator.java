package com.facebook.fbavatar.sticker.repository.messaging.artifacto;

import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165637oT;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22613AoX;
import p000X.C273418w;
import p000X.C27601CyO;
import p000X.C42811uK;
import p000X.DLw;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class AvatarStickerArtifactoMediator {
    public C27601CyO A00;
    public C27601CyO A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;

    public static final Object A00(AvatarStickerArtifactoMediator avatarStickerArtifactoMediator, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        if (threadKey.A1T()) {
            c42811uKA0u.resumeWith(AbstractC93734aB.A15(threadKey));
        } else {
            AbstractC165637oT.A0Z(threadKey, C273418w.A0D(avatarStickerArtifactoMediator.A02)).A03(new DLw(avatarStickerArtifactoMediator, c42811uKA0u, 0));
        }
        return c42811uKA0u.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        AvatarStickerArtifactoMediator avatarStickerArtifactoMediator;
        if (C22613AoX.A03(13, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C22613AoX.A01(this, threadKey, c22613AoXA00, 1);
            if (this.A00.A01(this.A04, c22613AoXA00, new String[0]) == c0ay) {
                return c0ay;
            }
            avatarStickerArtifactoMediator = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                avatarStickerArtifactoMediator = (AvatarStickerArtifactoMediator) c22613AoXA00.A01;
                C0AX.A01(objA00);
                if (objA00 != null) {
                    c22613AoXA00.A01 = null;
                    c22613AoXA00.A00 = 3;
                    if (avatarStickerArtifactoMediator.A01.A01(avatarStickerArtifactoMediator.A04, c22613AoXA00, new String[]{(String) objA00}) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            threadKey = (ThreadKey) c22613AoXA00.A02;
            avatarStickerArtifactoMediator = (AvatarStickerArtifactoMediator) c22613AoXA00.A01;
            C0AX.A01(objA00);
        }
        C22613AoX.A01(avatarStickerArtifactoMediator, null, c22613AoXA00, 2);
        objA00 = A00(avatarStickerArtifactoMediator, threadKey, c22613AoXA00);
        if (objA00 == c0ay) {
            return c0ay;
        }
        if (objA00 != null) {
        }
        return C0Es.A00;
    }
}
