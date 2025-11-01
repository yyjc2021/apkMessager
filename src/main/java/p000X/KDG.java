package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01914;

/* loaded from: classes8.dex */
public final class KDG implements InterfaceC44447Kwp {
    public int A00;
    public Context A01;
    public Resources A02;
    public FbUserSession A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C40634JMc A07;
    public C6HZ A08;
    public C6HV A09;
    public EditorToolsIcon A0A;
    public EditorToolsIcon A0B;
    public EditorToolsIcon A0C;
    public Integer A0D;
    public boolean A0E;

    public static void A00(FbUserSession fbUserSession, KDG kdg) {
        EditorToolsIcon editorToolsIcon;
        int i;
        kdg.A05.get();
        boolean zA03 = C81463qK.A03(fbUserSession, kdg.A09);
        int i2 = kdg.A00;
        if (zA03) {
            if (i2 == 1) {
                editorToolsIcon = kdg.A0A;
                kdg.A02(EnumC34131dQ.A7T, editorToolsIcon);
                i = 2132033931;
            } else if (i2 == 3) {
                editorToolsIcon = kdg.A0A;
                kdg.A02(EnumC34131dQ.A7U, editorToolsIcon);
                i = 2132033932;
            } else {
                if (i2 != 5) {
                    throw C18O.A0V("Unsupported gravity: ", i2);
                }
                editorToolsIcon = kdg.A0A;
                kdg.A02(EnumC34131dQ.A7V, editorToolsIcon);
                i = 2132033933;
            }
        } else if (i2 == 1) {
            editorToolsIcon = kdg.A0A;
            editorToolsIcon.A0I(C01914.text_align_center_icon);
            i = 2132033931;
        } else if (i2 == 3) {
            editorToolsIcon = kdg.A0A;
            editorToolsIcon.A0I(C01914.text_align_left_icon);
            i = 2132033932;
        } else {
            if (i2 != 5) {
                throw C18O.A0V("Unsupported gravity: ", i2);
            }
            editorToolsIcon = kdg.A0A;
            editorToolsIcon.A0I(C01914.text_align_right_icon);
            i = 2132033933;
        }
        CharSequence text = kdg.A02.getText(i);
        C24750yX.A0G(text, 0);
        editorToolsIcon.A04.setContentDescription(text);
        AbstractC36435HSq.A1S(editorToolsIcon);
    }

    public static void A01(FbUserSession fbUserSession, KDG kdg) {
        EditorToolsIcon editorToolsIcon;
        int i;
        kdg.A05.get();
        boolean zA03 = C81463qK.A03(fbUserSession, kdg.A09);
        int iIntValue = kdg.A0D.intValue();
        if (zA03) {
            if (iIntValue == 0) {
                editorToolsIcon = kdg.A0B;
                kdg.A02(EnumC34131dQ.A7X, editorToolsIcon);
                i = 2132033936;
            } else {
                if (iIntValue != 1) {
                    return;
                }
                editorToolsIcon = kdg.A0B;
                kdg.A02(EnumC34131dQ.A7W, editorToolsIcon);
                i = 2132033937;
            }
        } else if (iIntValue == 0) {
            editorToolsIcon = kdg.A0B;
            editorToolsIcon.A0I(C01892.msgr_ic_text_regular_style);
            i = 2132033936;
        } else {
            if (iIntValue != 1) {
                return;
            }
            editorToolsIcon = kdg.A0B;
            editorToolsIcon.A0I(C01892.msgr_ic_text_solid_style);
            i = 2132033937;
        }
        CharSequence text = kdg.A02.getText(i);
        C24750yX.A0G(text, 0);
        editorToolsIcon.A04.setContentDescription(text);
    }

    private void A02(EnumC34131dQ enumC34131dQ, EditorToolsIcon editorToolsIcon) {
        AbstractC36436HSr.A1K(enumC34131dQ, AbstractC36435HSq.A0q(this.A04), editorToolsIcon);
        editorToolsIcon.A0J(-1);
    }

    @Override // p000X.InterfaceC44447Kwp
    public void BSC() {
        this.A0A.A0F();
        this.A0B.A0F();
        EditorToolsIcon editorToolsIcon = this.A0C;
        if (editorToolsIcon != null) {
            editorToolsIcon.A0F();
        }
    }

    @Override // p000X.InterfaceC44447Kwp
    public void D9M() {
        this.A0A.A0G();
        this.A0B.A0G();
        EditorToolsIcon editorToolsIcon = this.A0C;
        if (editorToolsIcon != null && this.A08 != C6HZ.A06) {
            editorToolsIcon.A0G();
        }
        if (this.A0E || AbstractC36435HSq.A0I(this.A02) == 2) {
            return;
        }
        this.A0A.A0H();
        this.A0B.A0H();
        EditorToolsIcon editorToolsIcon2 = this.A0C;
        if (editorToolsIcon2 != null && this.A08 != C6HZ.A06) {
            editorToolsIcon2.A0H();
        }
        ((C470925g) this.A06.get()).A01("editor_tools_text_sub_text_timeout", 2500L);
        this.A0E = true;
    }
}
