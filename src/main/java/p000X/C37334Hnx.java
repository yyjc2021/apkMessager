package p000X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.rapidreporting.p101ui.friendselector.FRXFriendsAutoCompleteView;

/* renamed from: X.Hnx */
/* loaded from: classes8.dex */
public final class C37334Hnx extends LinearLayout implements InterfaceC44332Kus, InterfaceC44128KrY, CallerContextable {
    public static final CallerContext A09 = CallerContext.A06(C37334Hnx.class);
    public static final String __redex_internal_original_name = "FRXFriendsSelectorView";
    public View.OnClickListener A00;
    public View A01;
    public ImageView A02;
    public TextView A03;
    public GlyphButton A04;
    public GlyphView A05;
    public JQV A06;
    public FRXFriendsAutoCompleteView A07;
    public boolean A08;

    @Override // p000X.InterfaceC44332Kus
    public void C74() {
        AbstractC1286864n.A06(this.A02, C5LL.A02, A09);
        this.A05.setVisibility(0);
        this.A02.setVisibility(4);
        JQV jqv = this.A06;
        if (jqv != null) {
            C37333Hnw c37333Hnw = jqv.A01;
            AbstractC36440HSv.A1A("frx_tag_selection_screen");
            jqv.A00.A04 = null;
            C37333Hnw.A00(c37333Hnw);
        }
        this.A04.setVisibility(8);
        this.A08 = false;
    }
}
