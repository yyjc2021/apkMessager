package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Objects;

/* loaded from: classes8.dex */
public final class KE4 implements InterfaceC89264Eg {
    public final FbUserSession A00;
    public final /* synthetic */ KDE A01;

    public KE4(FbUserSession fbUserSession, KDE kde) {
        this.A01 = kde;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC89264Eg
    public void CaE(String str) {
        if (Objects.equal(str, "editor_tools_color_adjustment_sub_text_timeout")) {
            KDE kde = this.A01;
            kde.A07.A03.A00();
            kde.A05.A03.A00();
            kde.A06.A03.A00();
            kde.A08.A03.A00();
            kde.A0A.A03.A00();
        }
    }
}
