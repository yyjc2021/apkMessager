package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.google.common.base.Objects;

/* loaded from: classes8.dex */
public final class KE6 implements InterfaceC89264Eg {
    public final FbUserSession A00;
    public final /* synthetic */ KDG A01;

    public KE6(FbUserSession fbUserSession, KDG kdg) {
        this.A01 = kdg;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC89264Eg
    public void CaE(String str) {
        if (Objects.equal(str, "editor_tools_text_sub_text_timeout")) {
            KDG kdg = this.A01;
            kdg.A0A.A03.A00();
            kdg.A0B.A03.A00();
            EditorToolsIcon editorToolsIcon = kdg.A0C;
            if (editorToolsIcon != null) {
                editorToolsIcon.A0H();
            }
        }
    }
}
