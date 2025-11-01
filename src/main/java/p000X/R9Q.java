package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.function.Consumer;

/* loaded from: classes10.dex */
public final class R9Q implements InterfaceC152187Aa {
    public final LruCache A00;
    public final C273418w A01;
    public final Context A02;
    public final C4C8 A03;

    public R9Q() {
        Context contextA0D = C18N.A0D();
        this.A02 = contextA0D;
        this.A01 = C273318u.A01(contextA0D, 69070);
        this.A00 = new LruCache(20);
        this.A03 = (C4C8) AbstractC272018e.A05(16425);
    }

    @Override // p000X.InterfaceC152187Aa
    public void Ch9(C139376fn c139376fn, Consumer consumer) {
        String str;
        C52419Pn0 c52419Pn0;
        C24750yX.A0G(c139376fn, 0);
        C131986Jb c131986Jb = c139376fn.A0D;
        if (c131986Jb.A08 == EnumC131996Jc.DASH_LIVE || (str = c131986Jb.A0K) == null) {
            return;
        }
        synchronized (C52419Pn0.class) {
            c52419Pn0 = C52419Pn0.A01;
        }
        if (c52419Pn0 != null) {
            synchronized (c52419Pn0) {
                if (!TextUtils.isEmpty(str)) {
                    c52419Pn0.A00.remove(str);
                }
            }
        }
        RVO rvo = new RVO(C1BN.A03(), c139376fn, this, str, consumer);
        if (C18N.A1X(C1CO.A08(), 36312995033848151L)) {
            this.A03.Chn(rvo);
        } else {
            rvo.run();
        }
    }

    @Override // p000X.InterfaceC152187Aa
    public boolean D8H(Exception exc) {
        return (exc instanceof C127345zI) && ((C127345zI) exc).responseCode == 403;
    }
}
