package com.facebook.rapidreporting.p101ui.friendselector;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R$color.C01872;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import com.facebook.user.model.User;
import p000X.AbstractC1072652a;
import p000X.AbstractC1286864n;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36440HSv;
import p000X.AbstractC37282HmN;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C18M;
import p000X.C18N;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C37333Hnw;
import p000X.C37334Hnx;
import p000X.C5LL;
import p000X.EnumC41571rt;
import p000X.FYK;
import p000X.InterfaceC44128KrY;
import p000X.InterfaceC44332Kus;
import p000X.JQV;

/* loaded from: classes8.dex */
public class FRXFriendsAutoCompleteView extends FbAutoCompleteTextView implements CallerContextable {
    public FbUserSession A00;
    public BlueServiceOperationFactory A01;
    public InterfaceC44332Kus A02;
    public InterfaceC44128KrY A03;
    public User A04;
    public FYK A05;
    public User A06;

    public FRXFriendsAutoCompleteView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A01();
    }

    private void A01() {
        this.A05 = (FYK) AbstractC36437HSs.A0z(this, 99402);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
        this.A01 = blueServiceOperationFactory;
        if (this.A00 != null) {
            C1ER.A00(C1EO.A00(C18N.A0G(), this.A00, AbstractC93744aC.A0C(this), blueServiceOperationFactory, C18M.A00(591), 758801007), true);
        }
        setInputType(getInputType() & (-65537));
        setAdapter((AbstractC37282HmN) this.A05.A00.get());
        setThreshold(3);
        setSingleLine(true);
    }

    @Override // android.widget.AutoCompleteTextView
    public CharSequence convertSelectionToString(Object obj) {
        User user = (User) obj;
        this.A06 = user;
        return user.A0a.A00();
    }

    @Override // android.widget.TextView
    public void onEditorAction(int i) {
        if (i == 6) {
            AbstractC1072652a.A01(this);
            if (this.A04 == null) {
                getEditableText().clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x002a  */
    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFocusChanged(boolean z, int i, Rect rect) {
        InterfaceC44332Kus interfaceC44332Kus;
        int iA06 = C0DX.A06(2016868946);
        super.onFocusChanged(z, i, rect);
        InterfaceC44128KrY interfaceC44128KrY = this.A03;
        if (interfaceC44128KrY != null) {
            C37334Hnx c37334Hnx = (C37334Hnx) interfaceC44128KrY;
            View view = c37334Hnx.A01;
            Context context = c37334Hnx.getContext();
            AbstractC165617oR.A11(view, z ? AbstractC22353AkE.A03(context, EnumC41571rt.A2P) : context.getColor(C01872._name_removed__res_0x7f18014f));
            GlyphButton glyphButton = c37334Hnx.A04;
            if (!z) {
                int i2 = c37334Hnx.A08 ? 0 : 8;
                glyphButton.setVisibility(i2);
                if (z && c37334Hnx.A08) {
                    FRXFriendsAutoCompleteView fRXFriendsAutoCompleteView = c37334Hnx.A07;
                    if (fRXFriendsAutoCompleteView.A04 != null && (interfaceC44332Kus = fRXFriendsAutoCompleteView.A02) != null) {
                        interfaceC44332Kus.C74();
                    }
                    fRXFriendsAutoCompleteView.A04 = null;
                    fRXFriendsAutoCompleteView.getEditableText().clear();
                }
            }
        }
        C0DX.A0C(1189359652, iA06);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i == 4 && this.A04 == null) {
            getEditableText().clear();
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.AutoCompleteTextView
    public void performFiltering(CharSequence charSequence, int i) {
        Editable editableText = getEditableText();
        FYK fyk = this.A05;
        fyk.A02.filter(editableText, null);
        setAdapter((AbstractC37282HmN) fyk.A00.get());
    }

    @Override // android.widget.AutoCompleteTextView
    public void replaceText(CharSequence charSequence) {
        User user = this.A06;
        this.A04 = user;
        InterfaceC44332Kus interfaceC44332Kus = this.A02;
        if (interfaceC44332Kus != null) {
            C37334Hnx c37334Hnx = (C37334Hnx) interfaceC44332Kus;
            c37334Hnx.A02.setVisibility(0);
            c37334Hnx.A05.setVisibility(4);
            AbstractC1286864n.A06(c37334Hnx.A02, C5LL.A02(user.A06(), null), C37334Hnx.A09);
            JQV jqv = c37334Hnx.A06;
            if (jqv != null) {
                String str = user.A17;
                C37333Hnw c37333Hnw = jqv.A01;
                AbstractC36440HSv.A1A("frx_tag_selection_screen");
                jqv.A00.A04 = str;
                C37333Hnw.A00(c37333Hnw);
            }
            c37334Hnx.A04.setVisibility(0);
            c37334Hnx.A08 = true;
        }
        getEditableText().replace(0, getEditableText().length(), charSequence);
        AbstractC1072652a.A01(this);
    }

    public FRXFriendsAutoCompleteView(Context context) {
        super(context);
        A01();
    }

    public FRXFriendsAutoCompleteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A01();
    }
}
