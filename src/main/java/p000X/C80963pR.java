package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.3pR */
/* loaded from: classes3.dex */
public final class C80963pR implements TextWatcher, C44G {
    public final InterfaceC17960lN A00;
    public final Set A01;
    public final Set A02;

    @NeverInline
    public C80963pR() {
        Set setA02 = C272118f.A02(80);
        C24750yX.A0C(setA02);
        this.A01 = setA02;
        Set setA022 = C272118f.A02(116);
        C24750yX.A0C(setA022);
        this.A02 = setA022;
        this.A00 = (InterfaceC17960lN) C272118f.A01(131160);
    }

    @Override // p000X.C44G
    public void Caf(MotionEvent motionEvent) {
        long jNow = this.A00.now();
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((C4KR) it.next()).CaX(jNow);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Iterator it = this.A02.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onBeforeTextChanged");
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        long jNow = this.A00.now();
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((C4KR) it.next()).CZK(jNow);
        }
    }
}
