package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.Tree;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.TwY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59737TwY implements Runnable {
    public static final String __redex_internal_original_name = "DatabaseConnectionStore$6";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ TN2 A02;
    public final /* synthetic */ C58565TSt A03;
    public final /* synthetic */ SAj A04;
    public final /* synthetic */ SAj A05;
    public final /* synthetic */ TDW A06;
    public final /* synthetic */ ImmutableList A07;
    public final /* synthetic */ Integer A08;
    public final /* synthetic */ Integer A09;

    public RunnableC59737TwY(FbUserSession fbUserSession, TN2 tn2, C58565TSt c58565TSt, SAj sAj, SAj sAj2, TDW tdw, ImmutableList immutableList, Integer num, Integer num2, int i) {
        this.A03 = c58565TSt;
        this.A07 = immutableList;
        this.A00 = i;
        this.A05 = sAj;
        this.A04 = sAj2;
        this.A08 = num;
        this.A02 = tn2;
        this.A09 = num2;
        this.A01 = fbUserSession;
        this.A06 = tdw;
    }

    @Override // java.lang.Runnable
    public void run() throws CloneNotSupportedException {
        long[] jArr;
        C58565TSt c58565TSt = this.A03;
        C58891TeW c58891TeW = c58565TSt.A06;
        ImmutableList immutableList = this.A07;
        int i = this.A00;
        SAj sAj = this.A05;
        SAj sAj2 = this.A04;
        c58891TeW.BzH(sAj, sAj2, immutableList, i);
        if (this.A08 == C0RG.A01) {
            c58891TeW.BoK(this.A02, this.A09, !immutableList.isEmpty());
        }
        FbUserSession fbUserSession = this.A01;
        TDW tdw = this.A06;
        long[] jArr2 = tdw.A04;
        if (jArr2 != null) {
            for (long j : jArr2) {
                c58565TSt.A0A.A0E(String.valueOf(j));
            }
        }
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            AbstractC57319SlI abstractC57319SlI = (AbstractC57319SlI) it.next();
            if (abstractC57319SlI.A03 == EnumC56739STw.INSERT && (jArr = tdw.A05) != null) {
                int length = jArr.length;
                int i2 = abstractC57319SlI.A00;
                if (length != i2) {
                    if (C18N.A1X(C1CO.A08(), 36311672157244993L)) {
                        C58565TSt.A02(fbUserSession, c58565TSt, sAj2);
                        return;
                    }
                    return;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    if (abstractC57319SlI instanceof SAg) {
                        throw AnonymousClass001.A0P("DeleteChanges don't exist in the new state");
                    }
                    int i4 = abstractC57319SlI.A01 + i3;
                    ImmutableList immutableList2 = sAj2.A05;
                    Preconditions.checkElementIndex(i4, immutableList2.size());
                    Object obj = immutableList2.get(i4);
                    if ((obj instanceof Tree) && ((Tree) obj).isValidGraphServicesJNIModelWithLogging()) {
                        C95214d3 c95214d3 = c58565TSt.A0A;
                        long j2 = tdw.A05[i3];
                        c95214d3.A0D(fbUserSession, new C59392TnZ(c58565TSt, j2), obj, String.valueOf(j2), c58565TSt.A0G, false);
                    }
                }
                return;
            }
        }
    }
}
