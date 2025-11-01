package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;

/* loaded from: classes8.dex */
public final class KDF implements InterfaceC44447Kwp {
    public Context A00;
    public Resources A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C40633JMb A05;
    public EditorToolsIcon A06;
    public EditorToolsIcon A07;
    public EditorToolsIcon A08;
    public EditorToolsIcon A09;
    public EditorToolsIcon A0A;
    public boolean A0B;

    @Override // p000X.InterfaceC44447Kwp
    public void BSC() {
        this.A07.A0F();
        this.A08.A0F();
        this.A09.A0F();
        this.A06.A0F();
    }

    @Override // p000X.InterfaceC44447Kwp
    public void D9M() {
        EditorToolsIcon editorToolsIcon = this.A07;
        editorToolsIcon.A0G();
        this.A08.A0G();
        this.A09.A0G();
        this.A06.A0G();
        if (!this.A0B && AbstractC36435HSq.A0I(this.A01) != 2) {
            this.A07.A0H();
            this.A08.A0H();
            this.A09.A0H();
            this.A06.A0H();
            ((C470925g) this.A04.get()).A01("editor_tools_doodle_sub_text_timeout", 2500L);
            this.A0B = true;
        }
        EditorToolsIcon editorToolsIcon2 = this.A0A;
        if (editorToolsIcon2 != null) {
            editorToolsIcon2.setSelected(false);
            this.A0A.A0J(-1);
        }
        editorToolsIcon.A0J(-16777216);
        editorToolsIcon.setSelected(true);
        this.A0A = editorToolsIcon;
    }
}
