package p000X;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* renamed from: X.JyZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42154JyZ implements KeyListener {
    public KeyListener A00;

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i) {
        this.A00.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.A00.getInputType();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[RETURN] */
    @Override // android.text.method.KeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean zA01;
        if (i != 67) {
            if (i == 112) {
                zA01 = C53972Qk9.A01(editable, keyEvent, true);
            }
            return !this.A00.onKeyDown(view, editable, i, keyEvent);
        }
        zA01 = C53972Qk9.A01(editable, keyEvent, false);
        if (zA01) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        } else if (!this.A00.onKeyDown(view, editable, i, keyEvent)) {
        }
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.A00.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.A00.onKeyUp(view, editable, i, keyEvent);
    }
}
