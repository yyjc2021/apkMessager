package p000X;

import android.view.View;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;

/* renamed from: X.JzS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42209JzS implements View.OnClickListener {
    public final /* synthetic */ KDE A00;

    public ViewOnClickListenerC42209JzS(KDE kde) {
        this.A00 = kde;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        EnumC39885IwU enumC39885IwU;
        int iA05 = C0DX.A05(88753282);
        KDE kde = this.A00;
        if (view != kde.A09) {
            if (view == kde.A07) {
                enumC39885IwU = EnumC39885IwU.PRESET;
            } else if (view == kde.A05) {
                enumC39885IwU = EnumC39885IwU.BRIGHTNESS;
            } else if (view == kde.A06) {
                enumC39885IwU = EnumC39885IwU.CONTRAST;
            } else if (view == kde.A08) {
                enumC39885IwU = EnumC39885IwU.SATURATION;
            } else if (view == kde.A0A) {
                enumC39885IwU = EnumC39885IwU.TEMPERATURE;
            }
            C42349K4c c42349K4cA01 = C41842JqN.A01(kde.A04.A00);
            C39191IiG c39191IiG = c42349K4cA01.A11.A0l;
            if (c39191IiG != null) {
                c39191IiG.A0V(enumC39885IwU);
            }
            c42349K4cA01.A02.setVisibility(enumC39885IwU == EnumC39885IwU.PRESET ? 0 : 8);
            if (view instanceof EditorToolsIcon) {
                EditorToolsIcon editorToolsIcon = (EditorToolsIcon) view;
                EditorToolsIcon editorToolsIcon2 = kde.A09;
                if (editorToolsIcon2 != null) {
                    editorToolsIcon2.setSelected(false);
                    kde.A09.A0J(-1);
                }
                editorToolsIcon.A0J(-16777216);
                editorToolsIcon.setSelected(true);
                kde.A09 = editorToolsIcon;
            }
        }
        C0DX.A0B(-1166207819, iA05);
    }
}
