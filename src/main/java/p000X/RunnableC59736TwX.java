package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.TwX */
/* loaded from: classes11.dex */
public final class RunnableC59736TwX implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ TeX A04;
    public final /* synthetic */ TN2 A05;
    public final /* synthetic */ C4LW A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ Object A08;

    public RunnableC59736TwX(FbUserSession fbUserSession, TeX teX, TN2 tn2, C4LW c4lw, Integer num, Object obj, int i, int i2, int i3) {
        this.A04 = teX;
        this.A06 = c4lw;
        this.A05 = tn2;
        this.A07 = num;
        this.A00 = i;
        this.A08 = obj;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x029d: IGET (r0 I:X.TeX) = (r2 I:X.TwX) X.TwX.A04 X.TeX, block:B:288:0x029d */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.TwX] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r2;
        TNC tnc;
        C4LW c4lw;
        Throwable c56846SYl;
        int i;
        String str;
        String str2;
        List listAYo;
        String str3;
        String str4;
        try {
            TeX teX = this.A04;
            synchronized (teX.A0M) {
                try {
                    if (teX.A06.A00()) {
                        c4lw = this.A06;
                        c56846SYl = AnonymousClass001.A0P("mStatusDelegate is destroyed");
                    } else {
                        if (!teX.A0S) {
                            TN2 tn2 = this.A05;
                            Integer num = this.A07;
                            int i2 = this.A00;
                            Object obj = this.A08;
                            C4LW c4lw2 = this.A06;
                            Pair pair = teX.A02;
                            if (pair != null) {
                                TeX.A02(teX, (C4LW) pair.second, new CancellationException("Cancelled because fetch operation got replaced. Did you call fetch twice before initialization?"));
                            }
                            C57180Si2 c57180Si2 = new C57180Si2();
                            c57180Si2.A01 = tn2;
                            c57180Si2.A02 = num;
                            c57180Si2.A05 = null;
                            c57180Si2.A04 = null;
                            c57180Si2.A00 = i2;
                            c57180Si2.A03 = obj;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            teX.A02 = new Pair(c57180Si2, c4lw2);
                            teX.A0G.markerEnd(8716324, this.A01, (short) 4);
                        }
                        Object obj2 = teX.A0E.get();
                        C58533TMd c58533TMd = (C58533TMd) obj2;
                        synchronized (teX.A0L) {
                            try {
                                tnc = teX.A09;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        String str5 = teX.A0N;
                        TN2 tn22 = this.A05;
                        Integer num2 = this.A07;
                        int i3 = this.A00;
                        Object obj3 = this.A08;
                        synchronized (obj2) {
                            try {
                                if (tn22 == TN2.A03 || tn22 == TN2.A04) {
                                    tn22 = TN2.A05;
                                }
                                if (!c58533TMd.A03 && ((i = tn22.A00) == 0 || tn22.A01 != null)) {
                                    Map map = c58533TMd.A02;
                                    for (C57180Si2 c57180Si22 : map.keySet()) {
                                        if (c57180Si22.A01.A00 != 0) {
                                            if (i == 1) {
                                                str3 = tn22.A01;
                                                str4 = c57180Si22.A05;
                                            } else if (i == 2) {
                                                str3 = tn22.A01;
                                                str4 = c57180Si22.A04;
                                            } else {
                                                continue;
                                            }
                                            if (Objects.equal(str3, str4)) {
                                            }
                                        }
                                    }
                                    if (i != 0) {
                                        if (i == 1) {
                                            str = tn22.A01;
                                            int i4 = 0;
                                            Preconditions.checkNotNull(str);
                                            SZG szg = tnc.A00;
                                            ImmutableList immutableListM410of = szg == null ? ImmutableList.m410of() : ((SAj) szg).A04;
                                            while (true) {
                                                if (i4 >= immutableListM410of.size()) {
                                                    break;
                                                }
                                                if (!str.equals(((SgC) immutableListM410of.get(i4)).A01.A01)) {
                                                    i4++;
                                                } else if (i4 != -1) {
                                                    str2 = i4 == 0 ? null : ((SgC) immutableListM410of.get(i4 - 1)).A02.A01;
                                                }
                                            }
                                            throw AnonymousClass001.A0T(C58533TMd.A01(tnc, str, str5, true));
                                        }
                                        str2 = tn22.A01;
                                        Preconditions.checkNotNull(str2);
                                        SZG szg2 = tnc.A00;
                                        ImmutableList immutableListM410of2 = szg2 == null ? ImmutableList.m410of() : ((SAj) szg2).A04;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= immutableListM410of2.size()) {
                                                break;
                                            }
                                            if (!str2.equals(((SgC) immutableListM410of2.get(i5)).A02.A01)) {
                                                i5++;
                                            } else if (i5 != -1) {
                                                int i6 = i5 + 1;
                                                str = i6 >= immutableListM410of2.size() ? null : ((SgC) immutableListM410of2.get(i6)).A01.A01;
                                            }
                                        }
                                        throw AnonymousClass001.A0T(C58533TMd.A01(tnc, str2, str5, false));
                                    }
                                    c58533TMd.A03();
                                    str2 = null;
                                    str = null;
                                    C57180Si2 c57180Si23 = new C57180Si2();
                                    c57180Si23.A01 = tn22;
                                    c57180Si23.A02 = num2;
                                    c57180Si23.A05 = str;
                                    c57180Si23.A04 = str2;
                                    c57180Si23.A00 = i3;
                                    c57180Si23.A03 = obj3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    map.put(c57180Si23, null);
                                    if (teX.A0A == null || teX.A05 == null) {
                                        teX.A0G.markerEnd(8716324, this.A01, (short) 87);
                                        TeX.A02(teX, this.A06, AnonymousClass001.A0R("Expected connection store and request factory to not be null"));
                                        return;
                                    }
                                    TN2 tn23 = c57180Si23.A01;
                                    TeX.A04(teX, new Tw9(teX, tn23, num2, obj3));
                                    OWC owc = teX.A05.A00;
                                    C84783ws c84783wsAqV = owc.AqV(c57180Si23, obj3);
                                    boolean zEquals = "fbandroid".equals(c84783wsAqV.A07);
                                    Preconditions.checkArgument(zEquals, "ConnectionController only supports the FBANDROID build config");
                                    Preconditions.checkArgument(zEquals, "ConnectionConfiguration provided incorrect GraphQLBuildConfig for its query!");
                                    C84793wt c84793wtA00 = C84793wt.A00(c84783wsAqV);
                                    c84793wtA00.A04 = 0L;
                                    c84793wtA00.A0F(false);
                                    ArrayList arrayList = c84793wtA00.A0C;
                                    arrayList.add("product_cache:controller.connectioncontroller");
                                    if ((owc instanceof InterfaceC60182UCm) && (listAYo = ((InterfaceC60182UCm) owc).AYo(obj3)) != null) {
                                        Iterator it = listAYo.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(AnonymousClass001.A0h(it));
                                        }
                                    }
                                    ((AbstractC91064Mx) c84793wtA00).A01 = this.A02;
                                    c84793wtA00.A01 = CallerContext.A08(TeX.class, "GraphQLRequestFromConnectionController");
                                    arrayList.add(AbstractC10760Rg.A0Z("fetch_location:", Integer.toString(tn23.A00)));
                                    List list = teX.A0O;
                                    if (list != null) {
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            arrayList.add(AnonymousClass001.A0h(it2));
                                        }
                                    }
                                    FbUserSession fbUserSession = this.A03;
                                    String str6 = teX.A0N;
                                    C45191LWl c45191LWl = new C45191LWl(0, fbUserSession, teX, c57180Si23, this.A06, obj3);
                                    synchronized (obj2) {
                                        try {
                                            Map map2 = c58533TMd.A02;
                                            if (map2.containsKey(c57180Si23)) {
                                                c58533TMd.A00.get();
                                                C85303yD c85303yDA03 = C1O9.A02(fbUserSession).A03(c84793wtA00);
                                                map2.put(c57180Si23, new C475727j(c45191LWl, c85303yDA03));
                                                C1E6.A0D(c45191LWl, c85303yDA03);
                                            } else {
                                                c45191LWl.onFailure(new CancellationException(String.format("Operation in %s session not contained in ongoing fetches", str6)));
                                            }
                                        } finally {
                                        }
                                    }
                                    return;
                                }
                                teX.A0G.markerEnd(8716324, this.A01, (short) 4);
                                c4lw = this.A06;
                                c56846SYl = new C56846SYl();
                            } finally {
                            }
                        }
                    }
                    TeX.A02(teX, c4lw, c56846SYl);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (RuntimeException e) {
            OWC owc2 = r2.A04.A07;
            if (owc2 != null) {
                C18960nH.A0M("ConnectionController", "ConnectionControllerImpl error: %s", e, AnonymousClass001.A0Y(owc2));
            } else {
                C18960nH.A0S("ConnectionController", e, "ConnectionControllerImpl error");
            }
        }
    }
}
