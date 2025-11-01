package p000X;

import android.content.Context;
import com.facebook.common.util.TriState;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.92C */
/* loaded from: classes5.dex */
public final class C92C extends AbstractC189488wF {
    public TriState A00;
    public Map A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C22692Aps A05;
    public final C36556HYj A06;
    public final Map A07;
    public final Map A08;
    public final AtomicInteger A09;

    public C92C(C79993na c79993na, C80113nm c80113nm, C22692Aps c22692Aps, C36556HYj c36556HYj, Map map, Map map2) {
        super(c79993na, c80113nm);
        this.A07 = map;
        this.A08 = map2;
        this.A06 = c36556HYj;
        this.A05 = c22692Aps;
        this.A09 = new AtomicInteger(0);
        Context contextA0H = C18P.A0H();
        this.A02 = contextA0H;
        C24750yX.A0C(contextA0H);
        this.A04 = C273318u.A01(contextA0H, 69055);
        this.A03 = C273518x.A00(69487);
        this.A00 = TriState.UNSET;
    }
}
