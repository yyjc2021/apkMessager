package p000X;

import com.facebook.messaging.avatar.hotlike.plugins.impl.HotLikeAvatarExtensionImplementation;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AIz */
/* loaded from: classes5.dex */
public final class C21369AIz implements InterfaceC22129AgF {
    public final /* synthetic */ HotLikeAvatarExtensionImplementation A00;
    public final /* synthetic */ String A01;

    @NeverInline
    public C21369AIz(HotLikeAvatarExtensionImplementation hotLikeAvatarExtensionImplementation, String str) {
        this.A00 = hotLikeAvatarExtensionImplementation;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC22129AgF
    public void CWZ() {
        HotLikeAvatarExtensionImplementation.A01(this.A00, this.A01);
    }

    @Override // p000X.InterfaceC22129AgF
    public void CWa(C141146iw c141146iw, String str, String str2) {
        AbstractC93754aD.A1K(c141146iw, str2);
        HotLikeAvatarExtensionImplementation.A00(c141146iw, this.A00, str2);
    }
}
