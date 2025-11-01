package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TLH {
    public final int A00;
    public final C17340kF A01;
    public final C273418w A04;
    public final C273418w A05;
    public static final CallerContext A08 = CallerContext.A0B("BurstLwrKeyframesDocumentCache");
    public static final Map A07 = C05A.A0D(C18O.A0y(Integer.valueOf((int) Long.parseLong("FFFF7057", 16)), 5), C18O.A0y(Integer.valueOf((int) Long.parseLong("FFFFB300", 16)), 1), C18O.A0y(Integer.valueOf((int) Long.parseLong("FFFF311E", 16)), 3));
    public final C17340kF A02 = new C17340kF(6);
    public final Context A06 = C18N.A0D();
    public final C273418w A03 = C273518x.A00(66287);

    public TLH() {
        C273418w c273418wA00 = C273518x.A00(65574);
        this.A05 = c273418wA00;
        this.A04 = C273518x.A00(32821);
        this.A00 = ((Resources) C273418w.A0D(c273418wA00)).getDimensionPixelSize(C01882._name_removed__res_0x7f190132);
        this.A01 = new C56488SAc();
    }
}
