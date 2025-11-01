package com.facebook.messaging.photos.editing;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Window;
import com.facebook.resources.p103ui.FbEditText;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC36441HSw;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C40224J5n;
import p000X.C40660JNc;
import p000X.C40662JNe;
import p000X.C40911JXo;
import p000X.C42161Jyg;
import p000X.InterfaceC44302KuN;
import p000X.JNY;

/* loaded from: classes8.dex */
public class LayerEditText extends FbEditText {
    public InterfaceC44302KuN A00;
    public ArrayList A01;
    public ArrayList A02;
    public boolean A03;

    public LayerEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private void A00() {
        Context context = getContext();
        if (!(context instanceof Activity) || this.A03) {
            return;
        }
        Window window = ((Activity) context).getWindow();
        if (hasFocus() && hasWindowFocus()) {
            Preconditions.checkNotNull(window);
            window.addFlags(1024);
        } else {
            Preconditions.checkNotNull(window);
            window.clearFlags(1024);
        }
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher textWatcher) {
        super.addTextChangedListener(textWatcher);
        ArrayList arrayListA0t = this.A02;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A02 = arrayListA0t;
        }
        arrayListA0t.add(textWatcher);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-160643992);
        super.onAttachedToWindow();
        Context context = getContext();
        if (context instanceof Activity) {
            Window window = ((Activity) context).getWindow();
            Preconditions.checkNotNull(window);
            this.A03 = AnonymousClass001.A1N(window.getAttributes().flags & 1024);
        }
        C0DX.A0C(2070968889, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA06 = C0DX.A06(1039067277);
        super.onFocusChanged(z, i, rect);
        if (!z) {
            Editable text = getText();
            for (Object obj : text.getSpans(0, text.length(), UnderlineSpan.class)) {
                text.removeSpan(obj);
            }
            AbstractC36441HSw.A0S(this, false);
        }
        A00();
        C0DX.A0C(1927157086, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        InterfaceC44302KuN interfaceC44302KuN;
        if (i != 4 || keyEvent.getAction() != 1 || (interfaceC44302KuN = this.A00) == null) {
            return super.onKeyPreIme(i, keyEvent);
        }
        interfaceC44302KuN.Bqt();
        return true;
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        C40911JXo c40911JXo;
        CharSequence charSequenceSubSequence;
        super.onSelectionChanged(i, i2);
        ArrayList arrayList = this.A01;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C40224J5n c40224J5n = ((JNY) it.next()).A00;
                C40662JNe c40662JNe = c40224J5n.A04;
                if (c40662JNe != null) {
                    String string = null;
                    if (c40224J5n.A05) {
                        LayerEditText layerEditText = c40224J5n.A01;
                        Editable text = layerEditText.getText();
                        int selectionEnd = layerEditText.getSelectionEnd() - 1;
                        int i3 = selectionEnd + 1;
                        C42161Jyg[] c42161JygArr = (C42161Jyg[]) text.getSpans(selectionEnd, i3, C42161Jyg.class);
                        if (c42161JygArr.length > 0) {
                            C42161Jyg c42161Jyg = c42161JygArr[0];
                            int spanStart = text.getSpanStart(c42161Jyg) + 1;
                            String string2 = text.subSequence(spanStart, text.getSpanEnd(c42161Jyg)).toString();
                            String strA00 = c42161Jyg.A03.A0a.A00();
                            C24750yX.A0C(strA00);
                            if (!string2.equals(strA00.replace(' ', '\u00a0'))) {
                                text.removeSpan(c42161Jyg);
                            }
                            charSequenceSubSequence = text.subSequence(spanStart, i3);
                        } else {
                            while (selectionEnd >= 0 && text.charAt(selectionEnd) != ' ') {
                                if (text.charAt(selectionEnd) == '@') {
                                    charSequenceSubSequence = text.subSequence(selectionEnd + 1, i3);
                                } else {
                                    selectionEnd--;
                                }
                            }
                        }
                        string = charSequenceSubSequence.toString();
                        break;
                    }
                    C40660JNc c40660JNc = c40662JNe.A00.A0A;
                    if (c40660JNc != null && (c40911JXo = c40660JNc.A00.A0Q) != null) {
                        c40911JXo.A00(string);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-2116174310);
        super.onSizeChanged(i, i2, i3, i4);
        setPivotX(i / 2);
        setPivotY(i2 / 2);
        C0DX.A0C(-2062633390, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        int iA06 = C0DX.A06(-753295073);
        super.onWindowFocusChanged(z);
        A00();
        C0DX.A0C(732596866, iA06);
    }

    public LayerEditText(Context context) {
        super(context);
    }

    public LayerEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
