package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.p070ui.searchbar.ExpressionSearchBarView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.FetchStickerSuggestionsParams;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iiu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39196Iiu extends CustomFrameLayout {
    public int A00;
    public ScrollView A01;
    public C0X0 A02;
    public LifecycleOwner A03;
    public RecyclerView A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public ThreadKey A0F;
    public ExpressionSearchBarView A0G;
    public MigColorScheme A0H;
    public InterfaceC44608KzS A0I;
    public InterfaceC44608KzS A0J;
    public C37507Hs2 A0K;
    public InterfaceC30094E8g A0L;
    public StickerGridView A0M;
    public StickerGridView A0N;
    public C147596uV A0O;
    public BetterTextView A0P;
    public Capabilities A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public ListenableFuture A0T;
    public Integer A0U;
    public Integer A0V;
    public String A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public C37817Hxz A0b;
    public String A0c;
    public ScheduledFuture A0d;

    private final void A00() {
        C37817Hxz c37817Hxz = this.A0b;
        if (c37817Hxz != null) {
            c37817Hxz.dispose();
        }
        ScheduledFuture scheduledFuture = this.A0d;
        if (scheduledFuture != null && scheduledFuture.isCancelled() && scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        ListenableFuture listenableFuture = this.A0T;
        if (listenableFuture != null && listenableFuture.isCancelled() && listenableFuture.isDone()) {
            listenableFuture.cancel(true);
        }
    }

    public static final void A01(FbUserSession fbUserSession, C39196Iiu c39196Iiu) {
        A06(fbUserSession, c39196Iiu, false);
        A02(fbUserSession, c39196Iiu);
        ((C48Q) C273418w.A0D(c39196Iiu.A0B)).AEA();
        c39196Iiu.A00();
    }

    public static final void A02(FbUserSession fbUserSession, C39196Iiu c39196Iiu) {
        StickerGridView stickerGridView;
        C5VY c5vy;
        ImmutableList immutableList = c39196Iiu.A0R;
        ImmutableList immutableList2 = c39196Iiu.A0S;
        Integer num = null;
        if (!c39196Iiu.A0a || immutableList == null) {
            if (immutableList2 != null) {
                stickerGridView = c39196Iiu.A0N;
                String string = c39196Iiu.getContext().getString(2132034689);
                C37489Hrk c37489Hrk = stickerGridView.A05;
                if (c37489Hrk == null) {
                    throw AnonymousClass001.A0O();
                }
                boolean z = c37489Hrk.A0K;
                Capabilities capabilities = c39196Iiu.A0Q;
                if (capabilities != null && ((C146606sq) C273418w.A0D(c39196Iiu.A06)).A06(c39196Iiu.A0F, capabilities)) {
                    num = C0RG.A01;
                }
                stickerGridView.A0e(c39196Iiu.A0L, StickerGridView.A00(immutableList2, num), string, null, z);
                c5vy = C5VY.A0H;
            }
            c39196Iiu.A0M.A0Y();
            Integer num2 = C0RG.A00;
            A03(fbUserSession, c39196Iiu, num2);
            c39196Iiu.A0M.setVisibility(8);
            A03(fbUserSession, c39196Iiu, num2);
        }
        stickerGridView = c39196Iiu.A0N;
        String string2 = c39196Iiu.getContext().getString(2132033747);
        C37489Hrk c37489Hrk2 = stickerGridView.A05;
        if (c37489Hrk2 == null) {
            throw AnonymousClass001.A0O();
        }
        stickerGridView.A0i(immutableList, string2, null, c37489Hrk2.A0K);
        c5vy = C5VY.A0G;
        stickerGridView.A0g(c5vy);
        c39196Iiu.A0M.A0Y();
        Integer num22 = C0RG.A00;
        A03(fbUserSession, c39196Iiu, num22);
        c39196Iiu.A0M.setVisibility(8);
        A03(fbUserSession, c39196Iiu, num22);
    }

    public static final void A03(FbUserSession fbUserSession, C39196Iiu c39196Iiu, Integer num) {
        K0A k0a;
        if (!c39196Iiu.A0A() || num == c39196Iiu.A0V) {
            return;
        }
        c39196Iiu.A0V = num;
        Integer num2 = C0RG.A0C;
        BetterTextView betterTextView = c39196Iiu.A0P;
        if (num == num2) {
            betterTextView.setTextColor(c39196Iiu.A0H.B7L());
            k0a = new K0A(c39196Iiu, fbUserSession, 75);
        } else {
            ECG.A1B(betterTextView, c39196Iiu.A0H);
            k0a = null;
        }
        betterTextView.setOnClickListener(k0a);
        betterTextView.setVisibility(num == C0RG.A00 ? 8 : 0);
    }

    public static final void A04(FbUserSession fbUserSession, C39196Iiu c39196Iiu, String str) {
        C41954JsP c41954JsP = (C41954JsP) C273418w.A0D(c39196Iiu.A09);
        boolean zA0U = C24750yX.A0U(fbUserSession, str);
        String str2 = c41954JsP.A00;
        if (str2 != null) {
            C40593JKj c40593JKj = (C40593JKj) C273418w.A0D(c41954JsP.A02);
            String strA01 = ((C1D3) C273418w.A0D(c41954JsP.A01)).A01();
            boolean zA02 = C41954JsP.A02(c41954JsP);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40593JKj.A00), C18M.A00(1004));
            C37672Hul c37672Hul = new C37672Hul();
            c37672Hul.A07("search_query", str);
            c37672Hul.A07("search_locale", strA01);
            Long lA0Z = C18O.A0Z();
            c37672Hul.A06("result_size", lA0Z);
            AbstractC36437HSs.A1M(c37672Hul, zA02);
            c37672Hul.A06("total_avatar_stickers", lA0Z);
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7h(c37672Hul, "event_data");
                c62112rgA0A.A7f("avatar_session_id", str2);
                c62112rgA0A.A7f("product", "search");
                c62112rgA0A.Beo();
            }
        }
        ((C41954JsP) C273418w.A0D(c39196Iiu.A09)).A06.clear();
        ((C48Q) C273418w.A0D(c39196Iiu.A0B)).AEA();
        C48Q c48q = (C48Q) C273418w.A0D(c39196Iiu.A0B);
        EnumC147146tj enumC147146tj = EnumC147146tj.A06;
        C40163J3c c40163J3c = new C40163J3c();
        c40163J3c.A01 = str;
        c40163J3c.A00 = enumC147146tj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48q.DCN(c40163J3c);
        A05(fbUserSession, c39196Iiu, str, zA0U);
    }

    public static final void A05(FbUserSession fbUserSession, C39196Iiu c39196Iiu, String str, boolean z) {
        J7X j7x;
        int iA1r;
        int iA1t;
        if (c39196Iiu.A0A()) {
            c39196Iiu.A00();
            String strA00 = Cg0.A00(str);
            if (strA00 == null) {
                c39196Iiu.A0M.A0Y();
                A03(fbUserSession, c39196Iiu, C0RG.A00);
                return;
            }
            StickerGridView stickerGridView = c39196Iiu.A0M;
            if (stickerGridView.getVisibility() != 0) {
                if (stickerGridView.getVisibility() != 0) {
                    stickerGridView.setVisibility(0);
                    GridLayoutManager gridLayoutManager = stickerGridView.A01;
                    if (gridLayoutManager != null && (j7x = stickerGridView.A06) != null && j7x.A00 != null && (iA1r = gridLayoutManager.A1r()) <= (iA1t = gridLayoutManager.A1t())) {
                        while (true) {
                            j7x.A00(iA1r);
                            if (iA1r == iA1t) {
                                break;
                            } else {
                                iA1r++;
                            }
                        }
                    }
                }
                A03(fbUserSession, c39196Iiu, C0RG.A01);
            }
            c39196Iiu.A0Z = z;
            C37817Hxz c37817Hxz = new C37817Hxz(fbUserSession, c39196Iiu, strA00);
            c39196Iiu.A0b = c37817Hxz;
            ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(c39196Iiu.A0E);
            RunnableC43129KYz runnableC43129KYz = new RunnableC43129KYz(fbUserSession, c37817Hxz, c39196Iiu, strA00, z);
            C273418w.A0G(c39196Iiu.A06);
            c39196Iiu.A0d = scheduledExecutorServiceA0z.schedule(runnableC43129KYz, 200L, TimeUnit.MILLISECONDS);
        }
    }

    public static final void A06(FbUserSession fbUserSession, C39196Iiu c39196Iiu, boolean z) {
        ExpressionSearchBarView expressionSearchBarView = c39196Iiu.A0G;
        expressionSearchBarView.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        c39196Iiu.A04.setVisibility(z ? 8 : 0);
        if (z) {
            EditText editText = expressionSearchBarView.A02;
            if (AbstractC22356AkH.A0p(editText).length() > 0) {
                A04(fbUserSession, c39196Iiu, AbstractC22356AkH.A0p(editText));
            }
        }
    }

    public static final void A07(C39196Iiu c39196Iiu) {
        int i = c39196Iiu.A0A() ? 2132032670 : 2132032697;
        C37507Hs2 c37507Hs2 = c39196Iiu.A0K;
        c37507Hs2.A00 = i;
        c37507Hs2.A08(0);
        String str = c39196Iiu.A0c;
        Context context = c39196Iiu.getContext();
        if (C24750yX.areEqual(str, context.getString(i))) {
            return;
        }
        c39196Iiu.A0c = context.getString(i);
        A09(c39196Iiu, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(C39196Iiu c39196Iiu, Sticker sticker, int i) {
        boolean z;
        Long lA0g;
        C41954JsP c41954JsP = (C41954JsP) C273418w.A0D(c39196Iiu.A09);
        int size = c39196Iiu.A0N.A0V().size();
        int i2 = c39196Iiu.A00;
        String strA0p = AbstractC22356AkH.A0p(c39196Iiu.A0G.A02);
        ThreadKey threadKey = c39196Iiu.A0F;
        if (threadKey != null) {
            z = threadKey.A1T();
        }
        synchronized (c41954JsP) {
            C24750yX.A0G(sticker, 0);
            String str = c41954JsP.A00;
            if (str != null) {
                Set set = c41954JsP.A06;
                String str2 = sticker.A0D;
                if (!set.contains(str2)) {
                    set.add(str2);
                    C0M4 c0m4 = c41954JsP.A04.A00;
                    c0m4.get();
                    boolean zA00 = C174048Ar.A00(sticker);
                    FbUserSession fbUserSession = C19p.A07;
                    FbUserSession fbUserSessionA04 = C273418w.A04(c41954JsP.A05);
                    C40593JKj c40593JKj = (C40593JKj) C273418w.A0D(c41954JsP.A02);
                    Integer num = C0RG.A01;
                    if (strA0p == null) {
                        strA0p = "";
                    }
                    Integer numA01 = C41954JsP.A01(sticker);
                    String strA00 = sticker.A00();
                    long jLongValue = (strA00 == null || (lA0g = AbstractC18180ln.A0g(strA00)) == null) ? 0L : lA0g.longValue();
                    long j = i2;
                    boolean zA02 = C41954JsP.A02(c41954JsP);
                    if (!z || zA00) {
                        str2 = null;
                    }
                    c0m4.get();
                    Boolean boolValueOf = Boolean.valueOf(C174048Ar.A01(sticker));
                    C24750yX.A0G(fbUserSessionA04, 0);
                    AbstractC22360AkL.A1N(num, numA01);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40593JKj.A00), C18M.A00(1001));
                    C37669Hui c37669Hui = new C37669Hui();
                    c37669Hui.A06("sticker_template_id", Long.valueOf(jLongValue));
                    AbstractC42029Ju9.A08(c37669Hui, numA01, C18O.A0Z(), i);
                    c37669Hui.A06("total_avatar_stickers", Long.valueOf(j));
                    AbstractC36437HSs.A1M(c37669Hui, zA02);
                    AbstractC36438HSt.A1G(c37669Hui, size);
                    c37669Hui.A07("sticker_template_name", null);
                    c37669Hui.A07("search_query", strA0p);
                    c37669Hui.A07("sticker_id", str2);
                    c37669Hui.A03("is_social_sticker", boolValueOf);
                    c37669Hui.A03("is_instant_avatar_sticker", Boolean.valueOf(zA00));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC42029Ju9.A03(c37669Hui, c62112rgA0A, num, str);
                        c62112rgA0A.Beo();
                    }
                }
            }
        }
    }

    public static final void A09(C39196Iiu c39196Iiu, boolean z) {
        ExpressionSearchBarView expressionSearchBarView;
        List listA07;
        Integer num = (c39196Iiu.A0A() && !c39196Iiu.A0Y && c39196Iiu.A0X) ? C0RG.A01 : C0RG.A0C;
        if (z || c39196Iiu.A0U != num) {
            c39196Iiu.A0U = num;
            if (num == C0RG.A01) {
                expressionSearchBarView = c39196Iiu.A0G;
                C273418w.A0G(c39196Iiu.A08);
                listA07 = C41113JcM.A00();
            } else {
                String str = c39196Iiu.A0c;
                if (str == null) {
                    return;
                }
                expressionSearchBarView = c39196Iiu.A0G;
                listA07 = C24750yX.A07(str);
            }
            C24750yX.A0G(listA07, 0);
            AnimatedHintsTextLayout animatedHintsTextLayout = expressionSearchBarView.A06;
            animatedHintsTextLayout.A05();
            animatedHintsTextLayout.A06(listA07);
        }
    }

    private final boolean A0A() {
        Capabilities capabilities = this.A0Q;
        if (capabilities != null) {
            return ((C146606sq) C273418w.A0D(this.A06)).A05(this.A0F, capabilities);
        }
        return false;
    }

    public final void A0U() {
        C41954JsP c41954JsP = (C41954JsP) C273418w.A0D(this.A09);
        if (c41954JsP.A00 == null) {
            String strA0i = C18P.A0i();
            c41954JsP.A00 = strA0i;
            C40593JKj c40593JKj = (C40593JKj) C273418w.A0D(c41954JsP.A02);
            EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
            EnumC39821IvS enumC39821IvS = EnumC39821IvS.A04;
            boolean zA02 = C41954JsP.A02(c41954JsP);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40593JKj.A00), C18M.A00(1002));
            C37670Huj c37670Huj = new C37670Huj();
            AbstractC42029Ju9.A05(c37670Huj, enumC39761IuU, enumC39821IvS);
            AbstractC36437HSs.A1M(c37670Huj, zA02);
            if (c62112rgA0A.isSampled()) {
                AbstractC36439HSu.A1I(c37670Huj, c62112rgA0A, strA0i);
                c62112rgA0A.Beo();
            }
        }
        StickerGridView stickerGridView = this.A0N;
        GridLayoutManager gridLayoutManager = stickerGridView.A01;
        int iA1r = gridLayoutManager != null ? gridLayoutManager.A1r() : -1;
        GridLayoutManager gridLayoutManager2 = stickerGridView.A01;
        int iA1t = gridLayoutManager2 != null ? gridLayoutManager2.A1t() : -1;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (iA1r != -1 && iA1t != -1) {
            ArrayList arrayListA0V = stickerGridView.A0V();
            while (iA1r < iA1t && iA1r < arrayListA0V.size()) {
                AbstractC36437HSs.A1X(Integer.valueOf(iA1r), arrayListA0V.get(iA1r), arrayListA0t);
                iA1r++;
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object obj = pair.second;
            C24750yX.A0B(obj);
            Object obj2 = pair.first;
            C24750yX.A0B(obj2);
            A08(this, (Sticker) obj, AnonymousClass001.A01(obj2));
        }
        this.A0M.A0W();
        stickerGridView.A0W();
    }

    public final void A0V(MigColorScheme migColorScheme) {
        this.A0H = migColorScheme;
        this.A0M.A0c(migColorScheme);
        this.A0N.A0c(migColorScheme);
        ExpressionSearchBarView expressionSearchBarView = this.A0G;
        if (!migColorScheme.equals(expressionSearchBarView.A00)) {
            ExpressionSearchBarView.A00(expressionSearchBarView, migColorScheme);
            expressionSearchBarView.A00 = migColorScheme;
        }
        C37507Hs2 c37507Hs2 = this.A0K;
        c37507Hs2.A01 = migColorScheme;
        c37507Hs2.A08(0);
    }

    public final void A0W(String str) {
        this.A0a = true;
        C42361K4p c42361K4p = (C42361K4p) C273418w.A0D(this.A0D);
        String string = Locale.US.toString();
        J0U j0u = new J0U();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(string, 1);
        FetchStickerSuggestionsParams fetchStickerSuggestionsParams = new FetchStickerSuggestionsParams();
        fetchStickerSuggestionsParams.A00 = string;
        fetchStickerSuggestionsParams.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC93724aA.A00(1167), fetchStickerSuggestionsParams);
        try {
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, ((C19p) C272118f.A01(66011)).A02(), c42361K4p.A00, (BlueServiceOperationFactory) c42361K4p.A03.get(), AbstractC93724aA.A00(82), -2003987035), true);
            C37820Hy2 c37820Hy2 = new C37820Hy2(j0u, c42361K4p, 8);
            C4G2 c4g2 = c42361K4p.A02;
            if (c4g2 != null) {
                c4g2.CD3(c1ezA00, j0u);
            }
            C1E6.A0C(c42361K4p.A04, c37820Hy2, c1ezA00);
            c42361K4p.A01 = new C475727j(c37820Hy2, c1ezA00);
        } catch (Exception e) {
            C4G2 c4g22 = c42361K4p.A02;
            if (c4g22 != null) {
                c4g22.CCM(j0u, e);
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.A01.canScrollVertically(i);
    }
}
