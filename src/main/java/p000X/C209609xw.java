package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.9xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209609xw {
    public ArrayList A01;
    public boolean A02;
    public final List A05 = AnonymousClass001.A0t();
    public final Handler A03 = AnonymousClass001.A09();
    public final C273418w A04 = C273318u.A00(67873);
    public AvatarAudioMessagePose A00 = AvatarAudioMessagePose.A0D;

    public final Integer A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (C24750yX.areEqual(this.A00, AvatarAudioMessagePose.A0D)) {
            return null;
        }
        C273418w.A0G(this.A04);
        if (C181788h1.A00(fbUserSession)) {
            return Integer.valueOf(this.A00.A00);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(AvatarAudioMessagePose avatarAudioMessagePose) {
        boolean z;
        C24750yX.A0G(avatarAudioMessagePose, 0);
        if (C24750yX.areEqual(this.A00, avatarAudioMessagePose)) {
            return;
        }
        this.A00 = avatarAudioMessagePose;
        for (InterfaceC22102Afk interfaceC22102Afk : this.A05) {
            AvatarAudioMessagePose avatarAudioMessagePose2 = this.A00;
            if (this.A02) {
                z = true;
                if (C24750yX.areEqual(avatarAudioMessagePose2, AvatarAudioMessagePose.A0D)) {
                    z = false;
                }
            }
            interfaceC22102Afk.CT5(avatarAudioMessagePose2, z);
        }
    }

    public final void A02(boolean z) {
        AvatarAudioMessagePose avatarAudioMessagePose;
        this.A02 = false;
        if (z) {
            ArrayList arrayList = this.A01;
            if (arrayList == null) {
                this.A02 = true;
                return;
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                avatarAudioMessagePose = (AvatarAudioMessagePose) arrayList.get(1);
            }
        } else {
            avatarAudioMessagePose = AvatarAudioMessagePose.A0D;
        }
        A01(avatarAudioMessagePose);
    }
}
