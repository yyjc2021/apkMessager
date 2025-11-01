package p000X;

import android.view.View;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;

/* renamed from: X.JzU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42211JzU implements View.OnClickListener {
    public final /* synthetic */ KDF A00;

    public ViewOnClickListenerC42211JzU(KDF kdf) {
        this.A00 = kdf;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        Integer num;
        DoodleControlsLayout doodleControlsLayout;
        int iA05 = C0DX.A05(2119833181);
        KDF kdf = this.A00;
        if (view != kdf.A0A) {
            if (view == kdf.A07) {
                num = C0RG.A00;
            } else if (view == kdf.A08) {
                num = C0RG.A01;
            } else if (view == kdf.A09) {
                num = C0RG.A0C;
            } else {
                if (view == kdf.A06) {
                    num = C0RG.A0N;
                }
                if (view instanceof EditorToolsIcon) {
                    EditorToolsIcon editorToolsIcon = (EditorToolsIcon) view;
                    EditorToolsIcon editorToolsIcon2 = kdf.A0A;
                    if (editorToolsIcon2 != null) {
                        editorToolsIcon2.setSelected(false);
                        kdf.A0A.A0J(-1);
                    }
                    editorToolsIcon.A0J(-16777216);
                    editorToolsIcon.setSelected(true);
                    kdf.A0A = editorToolsIcon;
                }
            }
            C39192IiH c39192IiH = C41842JqN.A01(kdf.A05.A00).A11.A0m;
            if (c39192IiH != null && (doodleControlsLayout = c39192IiH.A02) != null) {
                doodleControlsLayout.A0W(num);
            }
            if (view instanceof EditorToolsIcon) {
            }
        }
        C0DX.A0B(44312944, iA05);
    }
}
