package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import java.lang.ref.WeakReference;

/* renamed from: X.8GE */
/* loaded from: classes5.dex */
public final class C8GE extends ContextWrapper {
    public WeakReference A00;
    public final String A01;
    public final C0K4 A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8GE(Context context, String str, boolean z) {
        super(context);
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A03 = z;
        this.A02 = AnonymousClass016.A00(C0RG.A0C, new C186638qM(this, 31));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        Object obj;
        C24750yX.A0G(str, 0);
        if (!str.equals("layout_inflater")) {
            return super.getSystemService(str);
        }
        if (!this.A03) {
            return C18N.A0q(this.A02);
        }
        WeakReference weakReference = this.A00;
        if (weakReference != null && (obj = weakReference.get()) != null) {
            return obj;
        }
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        this.A00 = new WeakReference(layoutInflaterCloneInContext);
        return layoutInflaterCloneInContext;
    }
}
