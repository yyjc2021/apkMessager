package p000X;

import android.view.View;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.messaging.photos.editing.TextStylesLayout;

/* renamed from: X.Jzf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42222Jzf implements View.OnClickListener {
    public boolean A00 = false;
    public final /* synthetic */ KDG A01;

    public ViewOnClickListenerC42222Jzf(KDG kdg) {
        this.A01 = kdg;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1773259244);
        boolean z = this.A00;
        this.A00 = !z;
        EditorToolsIcon editorToolsIcon = (EditorToolsIcon) view;
        KDG kdg = this.A01;
        C45761zk c45761zkA0q = AbstractC36435HSq.A0q(kdg.A04);
        if (z) {
            AbstractC36436HSr.A1K(EnumC34131dQ.A26, c45761zkA0q, editorToolsIcon);
        } else {
            editorToolsIcon.A04.setImageDrawable(c45761zkA0q.A09(EnumC34131dQ.A7S));
        }
        C40634JMc c40634JMc = kdg.A07;
        boolean z2 = this.A00;
        TextStylesLayout textStylesLayout = C41842JqN.A01(c40634JMc.A00).A11.A0p;
        if (textStylesLayout != null) {
            if (z2) {
                textStylesLayout.A0G();
            } else {
                textStylesLayout.A0F();
            }
        }
        C0DX.A0B(534388902, iA05);
    }
}
