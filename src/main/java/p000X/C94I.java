package p000X;

import android.content.Context;

/* renamed from: X.94I, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C94I implements InterfaceC22120Ag2 {
    public final Context A00;

    public C94I(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    @Override // p000X.InterfaceC22120Ag2
    public String ALs(C184128lO c184128lO) {
        String strA0f;
        C118265hN c118265hNBG0;
        String strA0t;
        if (this instanceof C184448lw) {
            return (c184128lO == null || (c118265hNBG0 = c184128lO.A01.BG0()) == null || (strA0t = c118265hNBG0.A0t(-2061635299)) == null) ? "" : strA0t;
        }
        C24750yX.A0G(c184128lO, 0);
        String str = c184128lO.A02;
        Context context = this.A00;
        boolean z = this instanceof C184458lx;
        if (str == null) {
            strA0f = context.getString(z ? 2132035650 : ((this instanceof C8lY) || (this instanceof C8lW)) ? 2132035653 : this instanceof C184208lX ? 2132035652 : this instanceof C184358ln ? 2132035656 : this instanceof C184338ll ? 2132035655 : this instanceof C184438lv ? 2132035658 : this instanceof C184428lu ? 2132035654 : this instanceof C184308li ? 2132032860 : this instanceof C184198lV ? 2132035646 : this instanceof C184298lh ? 2132024244 : this instanceof C184408ls ? 2132023576 : this instanceof C184278lf ? 2132020287 : 2132035651);
        } else {
            strA0f = C18O.A0f(context, str, z ? 2132029871 : ((this instanceof C8lY) || (this instanceof C8lW)) ? 2132029874 : this instanceof C184208lX ? 2132029873 : this instanceof C184358ln ? 2132029878 : this instanceof C184338ll ? 2132029877 : this instanceof C184438lv ? 2132029881 : this instanceof C184428lu ? 2132029875 : this instanceof C184308li ? 2132031444 : this instanceof C184198lV ? 2132029867 : this instanceof C184298lh ? 2132024243 : this instanceof C184408ls ? 2132023575 : this instanceof C184278lf ? 2132020286 : 2132029872);
        }
        C24750yX.A0F(strA0f);
        return strA0f;
    }

    @Override // p000X.InterfaceC22120Ag2
    public boolean D7L() {
        return false;
    }
}
