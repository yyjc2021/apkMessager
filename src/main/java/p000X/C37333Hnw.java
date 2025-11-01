package p000X;

import android.content.Context;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebook.rapidreporting.model.Tag;
import com.facebook.rapidreporting.p101ui.friendselector.FRXFriendsAutoCompleteView;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.widget.FlowLayout;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hnw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37333Hnw extends LinearLayout implements InterfaceC44127KrX {
    public int A00;
    public TextWatcher A01;
    public View.OnFocusChangeListener A02;
    public View A03;
    public View A04;
    public EditText A05;
    public LinearLayout A06;
    public LinearLayout A07;
    public LinearLayout A08;
    public LinearLayout A09;
    public LinearLayout A0A;
    public TextView A0B;
    public TextView A0C;
    public FbUserSession A0D;
    public GlyphView A0E;
    public JL2 A0F;
    public C0M4 A0G;
    public LithoView A0H;
    public LithoView A0I;
    public DialogStateData A0J;
    public FbProgressBar A0K;
    public C5LB A0L;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006e A[EDGE_INSN: B:52:0x006e->B:31:0x006e BREAK  A[LOOP:1: B:15:0x0031->B:54:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C37333Hnw c37333Hnw) {
        boolean z;
        Iterator it;
        Tag tag;
        DialogStateData dialogStateData = c37333Hnw.A0J;
        Iterator it2 = dialogStateData.A0J.iterator();
        loop0: while (true) {
            if (!it2.hasNext()) {
                C38022I4p c38022I4p = dialogStateData.A02;
                if (c38022I4p == null || !c38022I4p.getBooleanValue(-1287561932)) {
                }
                it = c37333Hnw.A0J.A0J.iterator();
                while (true) {
                    if (it.hasNext()) {
                        break;
                    }
                    Tag tag2 = (Tag) it.next();
                    if (tag2.A0B) {
                        C4GG c4ggA0p = AbstractC36437HSs.A0p(tag2.A08);
                        while (true) {
                            if (!c4ggA0p.hasNext()) {
                                tag = tag2;
                                break;
                            } else {
                                tag = (Tag) c4ggA0p.next();
                                if (tag.A0B) {
                                    break;
                                }
                            }
                        }
                        String str = tag.A07;
                        if ("profile_impersonation".equals(str) || ("profile_impersonation_friend".equals(str) && tag.A04 == null)) {
                            z = false;
                        }
                    }
                }
                c37333Hnw.A0H.setEnabled(z);
            }
            Tag tag3 = (Tag) it2.next();
            if (!tag3.A0B || !tag3.A0A) {
                C4GG c4ggA0p2 = AbstractC36437HSs.A0p(tag3.A08);
                while (c4ggA0p2.hasNext()) {
                    Tag tag4 = (Tag) c4ggA0p2.next();
                    if (tag4.A0B && tag4.A0A) {
                        break loop0;
                    }
                }
            } else {
                break;
            }
        }
        z = !AbstractC29281Ij.A0A(dialogStateData.A08) || dialogStateData.A0A;
        it = c37333Hnw.A0J.A0J.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        c37333Hnw.A0H.setEnabled(z);
    }

    public static void A01(C37333Hnw c37333Hnw, ImmutableList immutableList, String str, List list) {
        Context context = c37333Hnw.getContext();
        C37324Hnb c37324Hnb = new C37324Hnb(context);
        c37324Hnb.A03 = AnonymousClass001.A0t();
        c37324Hnb.A04 = false;
        Context context2 = c37324Hnb.getContext();
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e0790, c37324Hnb);
        c37324Hnb.A00 = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        c37324Hnb.A00.setOrientation(1);
        c37324Hnb.A01 = ECF.A0D(c37324Hnb, R.id._name_removed__res_0x7f0b1645);
        c37324Hnb.A02 = (FlowLayout) c37324Hnb.findViewById(R.id._name_removed__res_0x7f0b1644);
        c37324Hnb.A03 = list;
        if (!AbstractC29281Ij.A0A(str)) {
            TextView textView = c37324Hnb.A01;
            AbstractC33476FqF.A00(context2, textView, immutableList, str, C01872._name_removed__res_0x7f180095);
            textView.setVisibility(0);
        }
        List list2 = c37324Hnb.A03;
        if (list2 != null && !list2.isEmpty()) {
            List list3 = c37324Hnb.A03;
            for (int i = 0; i < list3.size(); i++) {
                FlowLayout flowLayout = c37324Hnb.A02;
                Tag tag = (Tag) list3.get(i);
                TextView textView2 = (TextView) LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e06d1, (ViewGroup) flowLayout, false);
                textView2.setText(tag.A06);
                textView2.setTag(tag);
                textView2.setSelected(tag.A0B);
                K08.A00(textView2, c37333Hnw, tag, c37324Hnb, 21);
                AbstractC36435HSq.A1S(textView2);
                flowLayout.addView(textView2);
                if (c37324Hnb.A04 && tag.A0B) {
                    AbstractC49542Gf.A06(textView2, 500L);
                }
                if (!ImmutableList.copyOf((Collection) ((Tag) list3.get(i)).A08).isEmpty() || ((Tag) list3.get(i)).A01 != null || ((Tag) list3.get(i)).A09) {
                    c37324Hnb.A04 = true;
                }
            }
            c37324Hnb.A02.setVisibility(0);
        }
        c37333Hnw.A08.addView(c37324Hnb);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Tag tag2 = (Tag) it.next();
            if (tag2.A0B) {
                if (!ImmutableList.copyOf((Collection) tag2.A08).isEmpty()) {
                    A01(c37333Hnw, null, tag2.A05, ImmutableList.copyOf((Collection) tag2.A08));
                } else if ("FRIEND_SELECTOR".equals(tag2.A03)) {
                    tag2.A04 = null;
                    String str2 = tag2.A02;
                    FbUserSession fbUserSession = c37333Hnw.A0D;
                    C37334Hnx c37334Hnx = new C37334Hnx(context);
                    c37334Hnx.A08 = false;
                    c37334Hnx.A00 = new K07(c37334Hnx, 43);
                    Context context3 = c37334Hnx.getContext();
                    View.inflate(context3, C01932._name_removed__res_0x7f1e0247, c37334Hnx);
                    c37334Hnx.setOrientation(1);
                    c37334Hnx.A03 = AbstractC165607oQ.A0B(c37334Hnx, R.id._name_removed__res_0x7f0b0915);
                    if (!AbstractC29281Ij.A0A(str2)) {
                        c37334Hnx.A03.setText(str2);
                        c37334Hnx.A03.setVisibility(0);
                    }
                    c37334Hnx.A07 = (FRXFriendsAutoCompleteView) c37334Hnx.requireViewById(R.id._name_removed__res_0x7f0b0911);
                    c37334Hnx.A02 = AbstractC36435HSq.A0k(c37334Hnx, R.id._name_removed__res_0x7f0b0914);
                    c37334Hnx.A05 = (GlyphView) c37334Hnx.findViewById(R.id._name_removed__res_0x7f0b0913);
                    FRXFriendsAutoCompleteView fRXFriendsAutoCompleteView = c37334Hnx.A07;
                    fRXFriendsAutoCompleteView.A00 = fbUserSession;
                    fRXFriendsAutoCompleteView.A02 = c37334Hnx;
                    c37334Hnx.A01 = c37334Hnx.findViewById(R.id._name_removed__res_0x7f0b0916);
                    c37334Hnx.A07.A03 = c37334Hnx;
                    GlyphButton glyphButton = (GlyphButton) c37334Hnx.requireViewById(R.id._name_removed__res_0x7f0b0912);
                    c37334Hnx.A04 = glyphButton;
                    glyphButton.setOnClickListener(c37334Hnx.A00);
                    c37334Hnx.C74();
                    AbstractC165617oR.A11(c37334Hnx.A01, context3.getColor(C01872._name_removed__res_0x7f18014f));
                    c37334Hnx.A04.setVisibility(c37334Hnx.A08 ? 0 : 8);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c37334Hnx.A06 = new JQV(tag2, c37333Hnw);
                    c37333Hnw.A08.addView(c37334Hnx);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1243398645);
        super.onDetachedFromWindow();
        AbstractC1072652a.A01(this.A05);
        C0DX.A0C(694833272, iA06);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View view = this.A03;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = this.A07.getMeasuredHeight();
        view.setLayoutParams(layoutParams);
    }
}
