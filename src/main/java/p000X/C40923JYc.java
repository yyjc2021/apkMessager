package p000X;

import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.JYc */
/* loaded from: classes8.dex */
public final class C40923JYc {
    public final C40145J2j A00;
    public final EditText A01;

    public C40923JYc(EditText editText) {
        this.A01 = editText;
        C40145J2j c40145J2j = new C40145J2j();
        c40145J2j.A00 = editText;
        C42149JyU c42149JyU = new C42149JyU();
        c42149JyU.A00 = editText;
        c42149JyU.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c40145J2j.A01 = c42149JyU;
        editText.addTextChangedListener(c42149JyU);
        if (C37156Hja.A02 == null) {
            synchronized (C37156Hja.A01) {
                if (C37156Hja.A02 == null) {
                    C37156Hja.A02 = new C37156Hja();
                }
            }
        }
        editText.setEditableFactory(C37156Hja.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c40145J2j;
    }

    public KeyListener A00(KeyListener keyListener) {
        boolean z = keyListener instanceof NumberKeyListener;
        if ((!z) && !(keyListener instanceof C42154JyZ)) {
            if (keyListener == null) {
                return null;
            }
            if (!z) {
                C42154JyZ c42154JyZ = new C42154JyZ();
                c42154JyZ.A00 = keyListener;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42154JyZ;
            }
        }
        return keyListener;
    }

    public InputConnection A01(EditorInfo editorInfo, InputConnection inputConnection) {
        C40145J2j c40145J2j = this.A00;
        if (inputConnection == null) {
            return null;
        }
        if (inputConnection instanceof C37267Hm8) {
            return inputConnection;
        }
        EditText editText = c40145J2j.A00;
        C37267Hm8 c37267Hm8 = new C37267Hm8(inputConnection, false);
        c37267Hm8.A00 = editText;
        if (C53770Qaj.A09 != null) {
            C53770Qaj c53770QajA00 = C53770Qaj.A00();
            if (c53770QajA00.A01() == 1 && editorInfo != null) {
                Bundle bundleA0G = editorInfo.extras;
                if (bundleA0G == null) {
                    bundleA0G = C18N.A0G();
                    editorInfo.extras = bundleA0G;
                }
                C51405Osc c51405Osc = c53770QajA00.A01.A02.A02;
                int iA02 = c51405Osc.A02(4);
                bundleA0G.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA02 != 0 ? c51405Osc.A04.getInt(iA02 + c51405Osc.A00) : 0);
                editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37267Hm8;
    }

    public void A02(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.A01.getContext().obtainStyledAttributes(attributeSet, AbstractC1072351x.A08, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            C42149JyU c42149JyU = this.A00.A01;
            if (c42149JyU.A02 != z) {
                if (c42149JyU.A01 != null) {
                    C53770Qaj c53770QajA00 = C53770Qaj.A00();
                    AbstractC52803Pte abstractC52803Pte = c42149JyU.A01;
                    C06D.A03(abstractC52803Pte, "initCallback cannot be null");
                    ReadWriteLock readWriteLock = c53770QajA00.A06;
                    readWriteLock.writeLock().lock();
                    try {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Set<C52421Pn2> set = c53770QajA00.A05;
                        for (C52421Pn2 c52421Pn2 : set) {
                            if (c52421Pn2.A00 == abstractC52803Pte) {
                                arrayListA0t.add(c52421Pn2);
                            }
                        }
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            set.remove((C52421Pn2) it.next());
                        }
                    } finally {
                        readWriteLock.writeLock().unlock();
                    }
                }
                c42149JyU.A02 = z;
                if (z) {
                    C42149JyU.A00(c42149JyU.A00, C53770Qaj.A00().A01());
                }
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
