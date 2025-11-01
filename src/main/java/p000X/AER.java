package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AER implements InterfaceC22120Ag2 {
    public final C0M4 A00;

    public AER() {
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A00 = c18u;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x002a  */
    @Override // p000X.InterfaceC22120Ag2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String ALs(C184128lO c184128lO) {
        String strA0k;
        C24750yX.A0G(c184128lO, 0);
        C118265hN c118265hNBG0 = c184128lO.A01.BG0();
        if (c118265hNBG0 == null) {
            strA0k = c184128lO.A03;
            if (strA0k == null) {
                String str = c184128lO.A02;
                String string = str == null ? ((Context) this.A00.get()).getString(2132034818) : AbstractC93744aC.A0l(((Context) this.A00.get()).getResources(), str, 2132034817);
                C24750yX.A0C(string);
                return string;
            }
        } else {
            C183048jR c183048jRA0x = c118265hNBG0.A0x();
            strA0k = c183048jRA0x != null ? c183048jRA0x.A0k() : null;
            ImmutableList immutableListBGY = c118265hNBG0.BGY();
            if (immutableListBGY == null || !immutableListBGY.contains(C6GL.A0J) || strA0k == null) {
            }
        }
        return strA0k;
    }

    @Override // p000X.InterfaceC22120Ag2
    public boolean D7L() {
        return false;
    }
}
