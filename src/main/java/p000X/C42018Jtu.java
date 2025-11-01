package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jtu */
/* loaded from: classes8.dex */
public final class C42018Jtu {
    public int A00;
    public int A01;
    public Context A02;
    public EditText A03;
    public FbUserSession A04;
    public InterfaceC90234Iy A05;
    public C41683Jli A06;
    public C40679JNw A07;
    public C146606sq A08;
    public C5VY A09;
    public InterfaceC44601KzL A0A;
    public InterfaceC44342Kv3 A0B;
    public C41864Jqk A0C;
    public EnumC39902Iwl A0D;
    public C41576Jjs A0E;
    public C40189J4d A0F;
    public C6Hx A0G;
    public C43961wV A0H;
    public C6XG A0I;
    public ImmutableList A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public WeakReference A0N;
    public List A0O;
    public ScheduledExecutorService A0P;
    public ScheduledFuture A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;

    private J8U A00(C40293J8o c40293J8o, Integer num) {
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(this);
        J8U j8u = new J8U();
        j8u.A02 = weakReferenceA1C;
        j8u.A00 = c40293J8o;
        j8u.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j8u;
    }

    private String A01() {
        String strA0p;
        EditText editText = this.A03;
        if (editText == null) {
            C40679JNw c40679JNw = this.A07;
            if (c40679JNw == null) {
                strA0p = null;
            } else {
                EditText editText2 = c40679JNw.A00;
                strA0p = String.valueOf(editText2 != null ? editText2.getText() : null);
            }
        } else {
            strA0p = AbstractC22356AkH.A0p(editText);
        }
        return (this.A0D == EnumC39902Iwl.STICKER && AbstractC29281Ij.A09(strA0p) && !C18N.A1X(C1CO.A08(), 36321168327918946L)) ? "Happy" : strA0p;
    }

    public static void A02(C42018Jtu c42018Jtu) {
        View view;
        ContentSearchResultsView contentSearchResultsView = (ContentSearchResultsView) c42018Jtu.A0H.A01();
        contentSearchResultsView.A0A.A0F("");
        if (C18O.A1T(contentSearchResultsView.A02.getChildCount())) {
            view = contentSearchResultsView.A02;
        } else {
            contentSearchResultsView.A0A.A0G(true);
            view = contentSearchResultsView.A0A;
        }
        view.setVisibility(0);
        contentSearchResultsView.A0B.setVisibility(8);
    }

    public static void A03(C42018Jtu c42018Jtu, JS7 js7, Integer num, boolean z) throws Resources.NotFoundException {
        if (Objects.equal(c42018Jtu.A01(), c42018Jtu.A0K) || c42018Jtu.A0T) {
            c42018Jtu.A0T = false;
            InterfaceC44601KzL interfaceC44601KzL = c42018Jtu.A0A;
            if (interfaceC44601KzL != null) {
                interfaceC44601KzL.CCi(js7.A01.size());
            }
            ImmutableList immutableList = js7.A01;
            c42018Jtu.A06(num, immutableList, z);
            C41683Jli c41683Jli = c42018Jtu.A06;
            String str = c42018Jtu.A0K;
            int i = c42018Jtu.A0D.mValue;
            int size = immutableList.size();
            C24750yX.A0G(str, 0);
            Map map = c41683Jli.A03;
            if (map.containsKey(c41683Jli.A00)) {
                JUB jub = (JUB) map.get(c41683Jli.A00);
                C24750yX.A0F(jub);
                jub.A00 = i;
                jub.A07 = str;
                jub.A01 = size;
                jub.A05 = c41683Jli.A01.now();
            }
        }
    }

    public static void A04(C42018Jtu c42018Jtu, Integer num) throws Resources.NotFoundException {
        if (Objects.equal(c42018Jtu.A01(), c42018Jtu.A0K)) {
            InterfaceC44601KzL interfaceC44601KzL = c42018Jtu.A0A;
            if (interfaceC44601KzL != null) {
                interfaceC44601KzL.CCK();
            }
            c42018Jtu.A0K = null;
            c42018Jtu.A06(num, ImmutableList.m410of(), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:355:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v26, types: [X.4AW, X.8v3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C42018Jtu c42018Jtu, boolean z, boolean z2) throws Resources.NotFoundException {
        String strA00;
        ImmutableList immutableListBuild;
        ImmutableList immutableListM410of;
        EnumC39902Iwl enumC39902Iwl;
        EnumC39902Iwl enumC39902Iwl2;
        InterfaceC44601KzL interfaceC44601KzL;
        EnumC39902Iwl enumC39902Iwl3;
        ListenableFuture listenableFutureDCL;
        List list;
        J8U j8uA00;
        ImmutableList immutableListA00;
        KJI kji;
        String str;
        BTP btp;
        FbUserSession fbUserSession;
        ImmutableList.Builder builderA0x;
        if (c42018Jtu.A0R) {
            return;
        }
        ThreadKey threadKeyAi0 = null;
        if (!z2) {
            c42018Jtu.A0L = null;
        }
        String strA01 = c42018Jtu.A01();
        FbUserSession fbUserSession2 = c42018Jtu.A04;
        C4A5 c4a5A03 = C1CO.A03();
        Integer num = AbstractC29281Ij.A09(strA01) ? C0RG.A0C : C0RG.A00;
        Integer num2 = C0RG.A0C;
        if (num == num2 && z2 && !C18N.A1X(c4a5A03, 72343097695413804L)) {
            return;
        }
        EnumC39902Iwl enumC39902Iwl4 = c42018Jtu.A0D;
        EnumC39902Iwl enumC39902Iwl5 = EnumC39902Iwl.STICKER;
        if (enumC39902Iwl4 != enumC39902Iwl5) {
            if (enumC39902Iwl4 == EnumC39902Iwl.GIF_STICKER_FROM_GIPHY) {
                immutableListBuild = JK5.A04;
                strA00 = AbstractC165597oP.A00(323);
            } else if (enumC39902Iwl4 == EnumC39902Iwl.GIF_FOR_AR_PLATFORM) {
                immutableListBuild = JK5.A01;
                strA00 = "FB_AR_PLATFORM";
            } else if (enumC39902Iwl4 == EnumC39902Iwl.GIF_SUPPORTED_IN_E2EE) {
                immutableListBuild = JK5.A02;
            } else if (enumC39902Iwl4 == EnumC39902Iwl.GENERATED_STICKER) {
                immutableListBuild = JK5.A05;
            } else {
                if (enumC39902Iwl4 == EnumC39902Iwl.ANIMATION) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                    if (mobileConfigUnsafeContext.Ac4(72343097694496290L)) {
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        if (mobileConfigUnsafeContext.Ac4(72343097694561827L)) {
                            builderA0x2.addAll(JK5.A04);
                        }
                        if (mobileConfigUnsafeContext.Ac4(72343097694627364L)) {
                            builderA0x2.addAll(JK5.A06);
                        }
                        immutableListBuild = builderA0x2.build();
                    }
                }
                strA00 = null;
                immutableListBuild = null;
            }
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            int iA08 = c42018Jtu.A0D != EnumC39902Iwl.GIF_STICKER_FROM_GIPHY ? C18N.A08(interfaceC90164IoA08, 36593529384666699L) : 40;
            immutableListM410of = ImmutableList.m410of();
            enumC39902Iwl = c42018Jtu.A0D;
            enumC39902Iwl2 = EnumC39902Iwl.STICKER_SUGGESTIONS;
            if (enumC39902Iwl != enumC39902Iwl2 && (immutableListM410of = c42018Jtu.A0J) == null) {
                C41576Jjs c41576Jjs = c42018Jtu.A0E;
                fbUserSession = c42018Jtu.A04;
                int i = c42018Jtu.A00;
                ImmutableList immutableList = (ImmutableList) (!C18N.A1X(C1CO.A08(), 2342157550406869533L) ? JK5.A08 : JK5.A07).get(enumC39902Iwl);
                builderA0x = AbstractC93734aB.A0x();
                C24750yX.A0C(ImmutableList.m410of());
                C24750yX.A0G(immutableList, 0);
                builderA0x.add((Object) new C21067A0y(null, immutableList, i, -1));
                c41576Jjs.A00.get();
                if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320725946680057L) && enumC39902Iwl == enumC39902Iwl5) {
                    C24750yX.A0C(ImmutableList.m410of());
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) C9YX.A05);
                    C24750yX.A0G(immutableListM411of, 0);
                    builderA0x.add((Object) new C21067A0y(num2, immutableListM411of, -1, -1));
                }
                immutableListM410of = builderA0x.build();
            }
            C42701u9 c42701u9A02 = null;
            C24750yX.A0C(ImmutableList.m410of());
            ImmutableList immutableList2 = JK5.A00;
            C24750yX.A0G(immutableList2, 0);
            int i2 = c42018Jtu.A00;
            ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) new C21067A0y(null, immutableList2, i2, -1));
            ImmutableList.m410of();
            ImmutableList.m410of();
            C2N6.A07(immutableListM411of2, "appIconParams");
            C2N6.A07(immutableListM410of, "mediaParams");
            C2N6.A07(num, "queryType");
            String str2 = c42018Jtu.A0L;
            String str3 = c42018Jtu.A0M;
            C2N6.A07(str3, "searchInterfaceType");
            EnumC39902Iwl enumC39902Iwl6 = c42018Jtu.A0D;
            C2N6.A07(enumC39902Iwl6, "searchType");
            C40293J8o c40293J8o = new C40293J8o();
            c40293J8o.A02 = immutableListBuild;
            C2N6.A07(immutableListM411of2, "appIconParams");
            c40293J8o.A03 = immutableListM411of2;
            c40293J8o.A00 = iA08;
            String str4 = strA00;
            c40293J8o.A06 = str4;
            C2N6.A07(immutableListM410of, "mediaParams");
            c40293J8o.A04 = immutableListM410of;
            c40293J8o.A07 = strA01;
            C2N6.A07(num, "queryType");
            c40293J8o.A05 = num;
            c40293J8o.A08 = str2;
            C2N6.A07(str3, "searchInterfaceType");
            c40293J8o.A09 = str3;
            C2N6.A07(enumC39902Iwl6, "searchType");
            c40293J8o.A01 = enumC39902Iwl6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Pair pair = (Pair) c42018Jtu.A0N.get();
            if (!Objects.equal(strA01, c42018Jtu.A0K) && pair != null && Objects.equal(c40293J8o, pair.first)) {
                A03(c42018Jtu, (JS7) pair.second, num, false);
                return;
            }
            c42018Jtu.A0K = strA01;
            C41864Jqk c41864Jqk = c42018Jtu.A0C;
            interfaceC44601KzL = c42018Jtu.A0A;
            if (interfaceC44601KzL != null) {
                interfaceC44601KzL.CCc();
                threadKeyAi0 = c42018Jtu.A0A.Ai0();
            }
            enumC39902Iwl3 = c42018Jtu.A0D;
            if (enumC39902Iwl3 == EnumC39902Iwl.GIF_KEYBOARD_TINCAN) {
                if (enumC39902Iwl3 == EnumC39902Iwl.AVATAR_STICKER) {
                    String str5 = c42018Jtu.A0K;
                    String str6 = C9YS.A03.value;
                    J8U j8uA002 = c42018Jtu.A00(c40293J8o, num);
                    if (C18N.A1X(C1CO.A08(), 36321168327722335L) && AbstractC29281Ij.A09(str5) && threadKeyAi0 != null) {
                        InterfaceC880948m interfaceC880948m = c41864Jqk.A05;
                        if (interfaceC880948m != null) {
                            interfaceC880948m.ADv(null);
                        }
                        C40734JQd c40734JQd = c41864Jqk.A09;
                        C24750yX.A0H(fbUserSession2, 0, str6);
                        Context contextA00 = FbInjector.A00();
                        C40979Ja9 c40979Ja9 = (C40979Ja9) C1C7.A02(null, fbUserSession2, 115560);
                        C24750yX.A0F(contextA00);
                        C142776m2 c142776m2 = (C142776m2) C273318u.A05(contextA00, 49533);
                        Executor executorA0E = C273418w.A0E(c40734JQd.A01);
                        Executor executorA0E2 = C273418w.A0E(c40734JQd.A00);
                        AbstractC93754aD.A1M(executorA0E, executorA0E2);
                        K5X k5x = new K5X();
                        k5x.A02 = fbUserSession2;
                        k5x.A00 = iA08;
                        k5x.A01 = i2;
                        k5x.A05 = str6;
                        k5x.A09 = executorA0E;
                        k5x.A08 = executorA0E2;
                        k5x.A03 = j8uA002;
                        k5x.A04 = AnonymousClass001.A0S();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C24750yX.A0G(c142776m2, 0);
                        k5x.A08.execute(new KVI(c142776m2, k5x));
                        C273418w.A0G(c40979Ja9.A02);
                        if (C141816kF.A02()) {
                            c40979Ja9.A04(threadKeyAi0, null);
                            c42701u9A02 = AbstractC42681u7.A02(null, null, new C22471AmB(c40979Ja9, k5x, threadKeyAi0, null, 35), AbstractC93754aD.A10(), 3);
                        } else {
                            c40979Ja9.A03(k5x, threadKeyAi0);
                            c40979Ja9.A04(threadKeyAi0, null);
                        }
                        c41864Jqk.A05 = c42701u9A02;
                    } else {
                        if (AbstractC29281Ij.A09(str5)) {
                            str5 = "Happy";
                        }
                        C4AW c4aw = c41864Jqk.A00;
                        if (c4aw != null) {
                            c4aw.dispose();
                            c41864Jqk.A00 = null;
                        }
                        C40734JQd c40734JQd2 = c41864Jqk.A09;
                        C24750yX.A0G(fbUserSession2, 0);
                        AbstractC272018e.A05(115555);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        if (C18N.A1X(C1CO.A08(), 36317483246957137L)) {
                            arrayListA0t.add("WEBP");
                        }
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str5, "query");
                        C06T.A00(c06tA0Q, "SEARCH", AbstractC165597oP.A00(41));
                        C06T.A00(c06tA0Q, "AVATAR_STICKER", C18M.A00(565));
                        C06T.A00(c06tA0Q, "MEDIA_SOURCE", "group_by");
                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(56);
                        Integer numValueOf = Integer.valueOf(i2);
                        c58472jeA0H.A09(Property.ICON_TEXT_FIT_HEIGHT, numValueOf);
                        c58472jeA0H.A09(Property.ICON_TEXT_FIT_WIDTH, numValueOf);
                        c58472jeA0H.A0B("file_types", arrayListA0t);
                        AbstractC36436HSr.A1J(c06tA0Q, c58472jeA0H, AbstractC165597oP.A00(205));
                        C06T.A00(c06tA0Q, Integer.valueOf(iA08), ECE.A00(187));
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "request");
                        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I5K.class, null, "MediaStoreQuery", null, "fbandroid", null, 1406630850, 0, 1680753915L, 1680753915L, false, true));
                        C24750yX.A0G(str6, 1);
                        c41864Jqk.A00 = new C188778v3(new C28532DcM(j8uA002, c40734JQd2, str6, 4), 0);
                        C95214d3 c95214d3 = (C95214d3) c41864Jqk.A07.get();
                        C4AW c4aw2 = c41864Jqk.A00;
                        c4aw2.getClass();
                        C42441K7r c42441K7r = new C42441K7r(c4aw2, 0);
                        C4AW c4aw3 = c41864Jqk.A00;
                        c4aw3.getClass();
                        c95214d3.A08(fbUserSession2, new C49374Nmy((Object) c4aw3, 18), c42441K7r, c84793wtA0F);
                    }
                } else if (enumC39902Iwl3 == EnumC39902Iwl.GENERATED_STICKER) {
                    C43961wV c43961wV = c42018Jtu.A0H;
                    if (!c43961wV.A06()) {
                        c43961wV.A04();
                    }
                    if (C18N.A1X(C146606sq.A00(c42018Jtu.A08), 36319566307278269L) && ((str = c42018Jtu.A0K) == null || str.trim().isEmpty())) {
                        C40226J5p c40226J5p = (C40226J5p) C1C7.A04(fbUserSession2, 115596);
                        synchronized (c40226J5p) {
                            btp = c40226J5p.A04;
                        }
                        if (btp != null) {
                            c42018Jtu.A0T = false;
                            InterfaceC44601KzL interfaceC44601KzL2 = c42018Jtu.A0A;
                            if (interfaceC44601KzL2 != null) {
                                interfaceC44601KzL2.CCi(((AbstractCollection) btp.A01).size());
                            }
                            c42018Jtu.A06(num2, JFR.A00((ImmutableList) btp.A01), false);
                        } else {
                            j8uA00 = c42018Jtu.A00(c40293J8o, num);
                            C41864Jqk.A00(c41864Jqk);
                            FbInjector.A00();
                            listenableFutureDCL = ((C71T) c41864Jqk.A06.get()).A03(fbUserSession2, 0L);
                        }
                    } else {
                        String str7 = c42018Jtu.A0K;
                        j8uA00 = c42018Jtu.A00(c40293J8o, num);
                        C41864Jqk.A00(c41864Jqk);
                        String strA002 = Cg0.A00(str7);
                        if (strA002 == null) {
                            immutableListA00 = ImmutableList.m410of();
                            j8uA00.A01(new JS7(immutableListA00, ImmutableList.m410of(), null));
                        } else {
                            FbInjector.A00();
                            listenableFutureDCL = ((C71T) c41864Jqk.A06.get()).A04(fbUserSession2, threadKeyAi0, null, strA002, null, null, z);
                        }
                    }
                    c41864Jqk.A04 = listenableFutureDCL;
                    ?? c188778v3 = new C188778v3(new KJI(j8uA00, c41864Jqk, 18), 0);
                    c41864Jqk.A01 = c188778v3;
                    kji = c188778v3;
                    C1E6.A0E(kji, listenableFutureDCL, c41864Jqk.A0A);
                } else if (enumC39902Iwl3 == enumC39902Iwl2) {
                    if (num != num2 || (list = c42018Jtu.A0O) == null || list.isEmpty()) {
                        J8U j8uA003 = c42018Jtu.A00(c40293J8o, num);
                        new Throwable("No sticker suggestions inventory.");
                        j8uA003.A00();
                    } else {
                        j8uA00 = c42018Jtu.A00(c40293J8o, num);
                        immutableListA00 = JFR.A00(c42018Jtu.A0O);
                        j8uA00.A01(new JS7(immutableListA00, ImmutableList.m410of(), null));
                    }
                } else if (enumC39902Iwl3 == EnumC39902Iwl.GIF_SUPPORTED_IN_E2EE) {
                    Context context = c42018Jtu.A02;
                    String str8 = c42018Jtu.A0K;
                    JS5 js5 = new JS5(c42018Jtu, c40293J8o, num);
                    C71P c71p = c41864Jqk.A03;
                    if (c71p == null) {
                        C18P.A1I(context, fbUserSession2);
                        c71p = new C71P(fbUserSession2, context);
                        c41864Jqk.A03 = c71p;
                    }
                    listenableFutureDCL = c71p.A00.DCL(str8);
                    kji = new KJI(js5, c41864Jqk, 19);
                    C1E6.A0E(kji, listenableFutureDCL, c41864Jqk.A0A);
                } else if (enumC39902Iwl3 == enumC39902Iwl5 && AbstractC29281Ij.A09(strA01) && C18N.A1X(interfaceC90164IoA08, 36321168327918946L)) {
                    J8U j8uA004 = c42018Jtu.A00(c40293J8o, num);
                    C0M4 c0m4 = c41864Jqk.A08;
                    ((C34704Gdw) c0m4.get()).A00 = new C42359K4n(j8uA004, c41864Jqk, 6);
                    ((C34704Gdw) c0m4.get()).A00(new JFN());
                } else {
                    String str9 = c42018Jtu.A0K;
                    EnumC39902Iwl enumC39902Iwl7 = c42018Jtu.A0D;
                    J8U j8uA005 = c42018Jtu.A00(c40293J8o, num);
                    String str10 = c42018Jtu.A0L;
                    C475727j c475727j = c41864Jqk.A02;
                    if (c475727j != null) {
                        c475727j.A00(true);
                        c41864Jqk.A02 = null;
                    }
                    ImmutableList immutableList3 = (ImmutableList) C41864Jqk.A0C.get(enumC39902Iwl7);
                    if (immutableList3 != null) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A03();
                        if (mobileConfigUnsafeContext2.Ac4(72343097694037534L)) {
                            iA08 = (int) mobileConfigUnsafeContext2.AxI(num == num2 ? 72624572670805658L : 72624572670674585L);
                        }
                        C18O.A1L(num, 0, C0RG.A00);
                        AbstractC93754aD.A1M(immutableListM410of, immutableListM411of2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C37820Hy2 c37820Hy2 = new C37820Hy2(j8uA005, c41864Jqk, 9);
                        C24750yX.A0G(fbUserSession2, 0);
                        C64352vo c64352voA01 = A4l.A01(immutableListBuild, immutableListM411of2, immutableListM410of, immutableList3, num, str4, str9, str10, str3, iA08);
                        C84793wt c84793wtA00 = C84793wt.A00(C64352vo.A00(129));
                        GraphQlQueryParamSet graphQlQueryParamSet = c64352voA01.A00;
                        Preconditions.checkNotNull(graphQlQueryParamSet);
                        c84793wtA00.A03().A03(graphQlQueryParamSet);
                        c84793wtA00.A0C(1800L);
                        C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession2);
                        AbstractC93734aB.A1N(c84793wtA00, 881081412356415L);
                        C475727j c475727j2 = new C475727j(c37820Hy2, C2AA.A01(KJ6.A00, c1obA0f.A03(c84793wtA00)));
                        c41864Jqk.A02 = c475727j2;
                        C1E6.A0E(c37820Hy2, c475727j2.A01, c41864Jqk.A0A);
                    }
                }
                if (c42018Jtu.A0D != enumC39902Iwl2) {
                    C41683Jli c41683Jli = c42018Jtu.A06;
                    String str11 = c42018Jtu.A0K;
                    C24750yX.A0G(str11, 0);
                    if (str11.length() >= 1) {
                        c41683Jli.A00 = str11;
                        JUB jub = new JUB();
                        jub.A07 = str11;
                        jub.A06 = c41683Jli.A01.now();
                        c41683Jli.A03.put(str11, jub);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        immutableListBuild = JK5.A05;
        strA00 = null;
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        if (c42018Jtu.A0D != EnumC39902Iwl.GIF_STICKER_FROM_GIPHY) {
        }
        immutableListM410of = ImmutableList.m410of();
        enumC39902Iwl = c42018Jtu.A0D;
        enumC39902Iwl2 = EnumC39902Iwl.STICKER_SUGGESTIONS;
        if (enumC39902Iwl != enumC39902Iwl2) {
            C41576Jjs c41576Jjs2 = c42018Jtu.A0E;
            fbUserSession = c42018Jtu.A04;
            int i3 = c42018Jtu.A00;
            ImmutableList immutableList4 = (ImmutableList) (!C18N.A1X(C1CO.A08(), 2342157550406869533L) ? JK5.A08 : JK5.A07).get(enumC39902Iwl);
            builderA0x = AbstractC93734aB.A0x();
            C24750yX.A0C(ImmutableList.m410of());
            C24750yX.A0G(immutableList4, 0);
            builderA0x.add((Object) new C21067A0y(null, immutableList4, i3, -1));
            c41576Jjs2.A00.get();
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320725946680057L)) {
                C24750yX.A0C(ImmutableList.m410of());
                ImmutableList immutableListM411of3 = ImmutableList.m411of((Object) C9YX.A05);
                C24750yX.A0G(immutableListM411of3, 0);
                builderA0x.add((Object) new C21067A0y(num2, immutableListM411of3, -1, -1));
            }
            immutableListM410of = builderA0x.build();
        }
        C42701u9 c42701u9A022 = null;
        C24750yX.A0C(ImmutableList.m410of());
        ImmutableList immutableList22 = JK5.A00;
        C24750yX.A0G(immutableList22, 0);
        int i22 = c42018Jtu.A00;
        ImmutableList immutableListM411of22 = ImmutableList.m411of((Object) new C21067A0y(null, immutableList22, i22, -1));
        ImmutableList.m410of();
        ImmutableList.m410of();
        C2N6.A07(immutableListM411of22, "appIconParams");
        C2N6.A07(immutableListM410of, "mediaParams");
        C2N6.A07(num, "queryType");
        String str22 = c42018Jtu.A0L;
        String str32 = c42018Jtu.A0M;
        C2N6.A07(str32, "searchInterfaceType");
        EnumC39902Iwl enumC39902Iwl62 = c42018Jtu.A0D;
        C2N6.A07(enumC39902Iwl62, "searchType");
        C40293J8o c40293J8o2 = new C40293J8o();
        c40293J8o2.A02 = immutableListBuild;
        C2N6.A07(immutableListM411of22, "appIconParams");
        c40293J8o2.A03 = immutableListM411of22;
        c40293J8o2.A00 = iA08;
        String str42 = strA00;
        c40293J8o2.A06 = str42;
        C2N6.A07(immutableListM410of, "mediaParams");
        c40293J8o2.A04 = immutableListM410of;
        c40293J8o2.A07 = strA01;
        C2N6.A07(num, "queryType");
        c40293J8o2.A05 = num;
        c40293J8o2.A08 = str22;
        C2N6.A07(str32, "searchInterfaceType");
        c40293J8o2.A09 = str32;
        C2N6.A07(enumC39902Iwl62, "searchType");
        c40293J8o2.A01 = enumC39902Iwl62;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Pair pair2 = (Pair) c42018Jtu.A0N.get();
        if (!Objects.equal(strA01, c42018Jtu.A0K)) {
        }
        c42018Jtu.A0K = strA01;
        C41864Jqk c41864Jqk2 = c42018Jtu.A0C;
        interfaceC44601KzL = c42018Jtu.A0A;
        if (interfaceC44601KzL != null) {
        }
        enumC39902Iwl3 = c42018Jtu.A0D;
        if (enumC39902Iwl3 == EnumC39902Iwl.GIF_KEYBOARD_TINCAN) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A06(Integer num, List list, boolean z) throws Resources.NotFoundException {
        int i;
        Resources resources;
        int i2;
        String string;
        String strA0p;
        ContentSearchResultsView contentSearchResultsView = (ContentSearchResultsView) this.A0H.A01();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72343097694234144L)) {
            int iAxI = (int) mobileConfigUnsafeContext.AxI(72624572671002267L);
            AbstractC882949k abstractC882949k = ((RecyclerView) contentSearchResultsView.A0B).A0K;
            if (abstractC882949k != null && (abstractC882949k instanceof StaggeredGridLayoutManager)) {
                ((StaggeredGridLayoutManager) abstractC882949k).A1q(iAxI);
            }
        }
        if (this.A0S && (!list.isEmpty() || C18N.A1X(C146606sq.A00(this.A08), 36319566307278269L))) {
            EditText editText = this.A03;
            if (editText == null) {
                C40679JNw c40679JNw = this.A07;
                if (c40679JNw == null) {
                    strA0p = null;
                } else {
                    EditText editText2 = c40679JNw.A00;
                    strA0p = String.valueOf(editText2 != null ? editText2.getText() : null);
                }
            } else {
                strA0p = AbstractC22356AkH.A0p(editText);
            }
            if (AbstractC29281Ij.A0A(strA0p)) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                builderA0x.add((Object) new ExternalMediaGraphQLResult(null, null, EnumC39774Iuh.A02, ImmutableList.m410of(), C9YS.A03.value, ""));
                list = C1C4.A02(builderA0x, list);
            }
        }
        EnumC39902Iwl enumC39902Iwl = this.A0D;
        EnumC39902Iwl enumC39902Iwl2 = EnumC39902Iwl.GENERATED_STICKER;
        if (enumC39902Iwl == enumC39902Iwl2 || enumC39902Iwl == EnumC39902Iwl.STICKER_SUGGESTIONS) {
            i = list.isEmpty() ? 8 : 0;
        }
        contentSearchResultsView.setVisibility(i);
        EnumC39902Iwl enumC39902Iwl3 = this.A0D;
        contentSearchResultsView.A08 = enumC39902Iwl3;
        C37529HsO c37529HsO = contentSearchResultsView.A07;
        c37529HsO.A0B = enumC39902Iwl3;
        c37529HsO.A0D = this.A0I;
        if (z) {
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            builderA0x2.addAll(c37529HsO.A0F);
            ImmutableList immutableListA02 = C1C4.A02(builderA0x2, list);
            c37529HsO.A0F = immutableListA02;
            c37529HsO.A0E = num;
            c37529HsO.A01 = AnonymousClass001.A05(immutableListA02);
            ((C4K7) c37529HsO).A01.A02(c37529HsO.A0F.size() - list.size(), list.size());
        } else {
            c37529HsO.A0F = list;
            c37529HsO.A0E = num;
            c37529HsO.A01 = 0;
            c37529HsO.A07();
        }
        if (!z) {
            contentSearchResultsView.A0B.A0w(0);
        }
        contentSearchResultsView.A0A.A0G(false);
        if (C18O.A1T(contentSearchResultsView.A02.getChildCount())) {
            contentSearchResultsView.A02.setVisibility(8);
        }
        if (!list.isEmpty()) {
            contentSearchResultsView.A0B.setVisibility(0);
            contentSearchResultsView.A0A.setVisibility(8);
            return;
        }
        EnumC39902Iwl enumC39902Iwl4 = contentSearchResultsView.A08;
        if (enumC39902Iwl4 == EnumC39902Iwl.ANIMATION) {
            resources = contentSearchResultsView.A01;
            i2 = 2132023247;
        } else if (enumC39902Iwl4 == EnumC39902Iwl.STICKER || enumC39902Iwl4 == EnumC39902Iwl.AVATAR_STICKER) {
            resources = contentSearchResultsView.A01;
            i2 = 2132033474;
        } else {
            if (enumC39902Iwl4 == enumC39902Iwl2) {
                string = "";
                contentSearchResultsView.A0A.A0F(string);
                contentSearchResultsView.A0B.setVisibility(8);
                contentSearchResultsView.A0A.setVisibility(0);
            }
            resources = contentSearchResultsView.A01;
            i2 = 2132020799;
        }
        string = resources.getString(i2);
        contentSearchResultsView.A0A.A0F(string);
        contentSearchResultsView.A0B.setVisibility(8);
        contentSearchResultsView.A0A.setVisibility(0);
    }

    public void A07() throws Resources.NotFoundException {
        this.A0U = true;
        C40189J4d c40189J4d = this.A0F;
        if (!c40189J4d.A02) {
            C43961wV c43961wV = c40189J4d.A01;
            c43961wV.A01().getLayoutParams().height = c40189J4d.A00;
            c43961wV.A04();
            c40189J4d.A02 = true;
        }
        A02(this);
        A05(this, false, false);
    }

    public void A08(C0X0 c0x0) {
        C37529HsO c37529HsO = ((ContentSearchResultsView) this.A0H.A01()).A07;
        if (c37529HsO != null) {
            c37529HsO.A04 = c0x0;
        }
    }

    public void A09(LifecycleOwner lifecycleOwner) {
        C37529HsO c37529HsO = ((ContentSearchResultsView) this.A0H.A01()).A07;
        if (c37529HsO != null) {
            c37529HsO.A05 = lifecycleOwner;
        }
    }

    public void A0A(MigColorScheme migColorScheme) {
        ContentSearchResultsView contentSearchResultsView = (ContentSearchResultsView) this.A0H.A01();
        int iBCT = migColorScheme.BCT();
        AbstractC165617oR.A11(contentSearchResultsView.A0A, 0);
        contentSearchResultsView.A0A.setTextColor(iBCT);
        int iAoq = migColorScheme.Aoq();
        C37529HsO c37529HsO = contentSearchResultsView.A07;
        c37529HsO.A02 = iAoq;
        c37529HsO.A07();
        C37529HsO c37529HsO2 = contentSearchResultsView.A07;
        Preconditions.checkNotNull(c37529HsO2);
        c37529HsO2.A07 = migColorScheme;
        c37529HsO2.A0C = new C5NW(migColorScheme);
        this.A0G.A01 = migColorScheme.BHB();
    }
}
