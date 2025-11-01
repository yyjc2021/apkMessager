package com.facebook.primitive.textinput;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.view.inputmethod.InputConnectionCompat;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93734aB;
import p000X.C0AH;
import p000X.C24750yX;
import p000X.InterfaceC44124KrU;
import p000X.JRE;
import p000X.K2W;

/* loaded from: classes8.dex */
public final class TextInputView extends EditText implements InterfaceC44124KrU {
    public JRE A00;
    public String[] A01;
    public boolean A02;

    public /* synthetic */ TextInputView(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        super(context, null);
    }

    public final boolean A00() {
        return Build.VERSION.SDK_INT >= 29 ? isSingleLine() : this.A02;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArr;
        C24750yX.A0G(editorInfo, 0);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null || this.A00 == null || ((strArr = this.A01) != null && strArr.length == 0)) {
            return inputConnectionOnCreateInputConnection;
        }
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(this);
        editorInfo.contentMimeTypes = this.A01;
        InputConnection inputConnectionCreateWrapper = InputConnectionCompat.createWrapper(this, inputConnectionOnCreateInputConnection, editorInfo);
        C0AH.A0C(this, new K2W(weakReferenceA1C), this.A01);
        return inputConnectionCreateWrapper;
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
    }

    @Override // android.widget.EditText
    @NeverInline
    public void setSelection(int i, int i2) {
        int length = length();
        if (i > length) {
            i = length;
        }
        int length2 = length();
        if (i2 > length2) {
            i2 = length2;
        }
        super.setSelection(i, i2);
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
        this.A02 = z;
    }

    public TextInputView(Context context) {
        super(context, null);
    }

    @Override // android.widget.EditText
    @NeverInline
    public void setSelection(int i) {
        int length = length();
        if (i > length) {
            i = length;
        }
        super.setSelection(i);
    }

    public TextInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
