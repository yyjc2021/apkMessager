package p000X;

import android.view.View;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class SM3 extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(11);
    public final AbstractC37117Hio A00;

    public SM3(View view, AbstractC37117Hio abstractC37117Hio, NMM nmm) {
        super(view, nmm, abstractC37117Hio);
        this.A00 = abstractC37117Hio;
    }

    @Override // p000X.NMM
    public List A0q() {
        return Collections.singletonList(this.A00.getCurrent());
    }

    public /* synthetic */ SM3(View view, AbstractC37117Hio abstractC37117Hio, C59241Tkk c59241Tkk, NMM nmm) {
        this(view, abstractC37117Hio, nmm);
    }
}
