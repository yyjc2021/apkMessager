package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Objects;

/* loaded from: classes8.dex */
public final class KE5 implements InterfaceC89264Eg {
    public final FbUserSession A00;
    public final /* synthetic */ KDF A01;

    public KE5(FbUserSession fbUserSession, KDF kdf) {
        this.A01 = kdf;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC89264Eg
    public void CaE(String str) {
        if (Objects.equal(str, "editor_tools_doodle_sub_text_timeout")) {
            KDF kdf = this.A01;
            kdf.A07.A03.A00();
            kdf.A08.A03.A00();
            kdf.A09.A03.A00();
            kdf.A06.A03.A00();
        }
    }
}
