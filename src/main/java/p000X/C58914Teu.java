package p000X;

import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatar.AvatarSearchSuggestedRow;

/* renamed from: X.Teu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58914Teu implements InterfaceC162157iH {
    public final /* synthetic */ AvatarSearchSuggestedRow A00;

    public C58914Teu(AvatarSearchSuggestedRow avatarSearchSuggestedRow) {
        this.A00 = avatarSearchSuggestedRow;
    }

    @Override // p000X.InterfaceC162157iH
    public void CYE(boolean z) {
        if (z) {
            AnonymousClass001.A09().post(new TtS(this.A00));
        }
    }
}
