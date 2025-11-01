package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hu0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37627Hu0 extends C0X5 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public JN0 A0G;
    public JN1 A0H;
    public C6HV A0I;
    public ImmutableList A0J;
    public ImmutableList A0K;
    public boolean A0L;
    public String[] A0M;

    public static ArtItem A00(EnumC39878IwN enumC39878IwN) {
        G64 g64 = new G64();
        g64.A06 = enumC39878IwN;
        g64.A0F = enumC39878IwN.name;
        return new ArtItem(g64);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C37627Hu0 c37627Hu0) {
        C6HV c6hv;
        C273418w.A0G(c37627Hu0.A07);
        String strA00 = JE0.A00(C0RG.A01);
        String str = c37627Hu0.A0M[c37627Hu0.A03];
        if (str == null) {
            str = "";
        }
        ArtPickerCategory artPickerCategory = new ArtPickerCategory(C8I3.EFFECT, strA00, str, "", "", false, false);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList immutableList = c37627Hu0.A0J;
        Iterable iterableBuild = immutableList;
        if (immutableList == null) {
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            JN1 jn1 = c37627Hu0.A0H;
            if (jn1 == null) {
                iterableBuild = builderA0x2.build();
            } else {
                C40622JLq c40622JLq = jn1.A00.A0I;
                if (c40622JLq == null || (c6hv = c40622JLq.A00.A0e) == null) {
                    c6hv = C6HV.A1A;
                }
                if (C6HV.A00.A08(c6hv)) {
                    C273418w.A0G(c37627Hu0.A0C);
                    FbUserSession fbUserSession = c37627Hu0.A05;
                    if (C81463qK.A02(fbUserSession, c37627Hu0.A0I) && c37627Hu0.A0L) {
                        A02(EnumC39884IwT.APP_SWITCH_TO_FACEBOOK, builderA0x2);
                    }
                    AbstractC165617oR.A19(c37627Hu0.A0D, fbUserSession, 0);
                    if (C18N.A1X(C1CO.A03(), 72341328167508750L)) {
                        A02(EnumC39884IwT.ADD_YOURS, builderA0x2);
                    }
                    if (C18N.A1X(AbstractC165617oR.A0Q(c37627Hu0.A0D), 72341328169016093L)) {
                        G64 g64 = new G64();
                        EnumC39884IwT enumC39884IwT = EnumC39884IwT.MUSIC;
                        g64.A03 = enumC39884IwT;
                        g64.A0F = enumC39884IwT.name;
                        builderA0x2.add((Object) new ArtItem(g64));
                    }
                    builderA0x2.add((Object) A00(EnumC39878IwN.LOCATION));
                    A02(EnumC39884IwT.MENTION, builderA0x2);
                    A02(EnumC39884IwT.POLL, builderA0x2);
                    if (C18N.A1X(C273418w.A09(c37627Hu0.A0E), 36323204142223368L) && C18N.A1X(C1CO.A08(), 36323204142288905L)) {
                        A02(EnumC39884IwT.MUSIC, builderA0x2);
                    }
                    ImmutableList immutableListBuild = builderA0x2.build();
                    c37627Hu0.A0J = immutableListBuild;
                    iterableBuild = immutableListBuild;
                }
            }
        }
        if (iterableBuild == null) {
            iterableBuild = C17700kr.A00;
        }
        builderA0x.addAll(iterableBuild);
        ImmutableList immutableList2 = c37627Hu0.A0K;
        Iterable iterable = immutableList2;
        if (immutableList2 == null) {
            ArtItem artItemA00 = A00(EnumC39878IwN.DATE);
            ArtItem artItemA002 = A00(EnumC39878IwN.TIME);
            ArtItem artItemA003 = A00(EnumC39878IwN.BATTERY);
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) artItemA00);
            builder.add((Object) artItemA002);
            builder.add((Object) artItemA003);
            ImmutableList immutableListBuild2 = builder.build();
            c37627Hu0.A0K = immutableListBuild2;
            iterable = immutableListBuild2;
        }
        if (iterable == null) {
            iterable = C17700kr.A00;
        }
        ImmutableList immutableListA02 = C1C4.A02(builderA0x, iterable);
        ArtPickerSection artPickerSection = new ArtPickerSection();
        artPickerSection.A00 = artPickerCategory;
        Preconditions.checkNotNull(immutableListA02);
        artPickerSection.A01 = immutableListA02;
        C37491Hrm c37491Hrm = (C37491Hrm) C273418w.A0D(c37627Hu0.A09);
        c37491Hrm.A01 = artPickerSection;
        C37491Hrm.A00(c37491Hrm);
    }

    public static void A02(EnumC39884IwT enumC39884IwT, ImmutableList.Builder builder) {
        G64 g64 = new G64();
        g64.A03 = enumC39884IwT;
        g64.A0F = enumC39884IwT.name;
        builder.add((Object) new ArtItem(g64));
    }

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return this.A0M[i];
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A01;
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        String str;
        String strValueOf;
        C6HV c6hv;
        C6HV c6hv2;
        View view;
        C24750yX.A0G(viewGroup, 0);
        if (i == this.A02) {
            float f = RecyclerView.A1F;
            Context context = viewGroup.getContext();
            RecyclerView recyclerView = new RecyclerView(context);
            AbstractC22359AkK.A19(recyclerView);
            recyclerView.A1G(new GridLayoutManager(context, 4));
            Context context2 = this.A04;
            AbstractC36441HSw.A0K(context2, context2.getResources(), recyclerView, C01882._name_removed__res_0x7f190014, C01882._name_removed__res_0x7f190014);
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e);
            int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e);
            C37533HsS c37533HsS = new C37533HsS();
            c37533HsS.A01 = 4;
            c37533HsS.A00 = dimensionPixelOffset;
            c37533HsS.A02 = dimensionPixelOffset2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            recyclerView.A1E(c37533HsS);
            ((C37528HsN) C28231Dh.A01(context2, 114802)).A06 = new JN5(this);
            recyclerView.A19((C4K7) C28231Dh.A01(context2, 114802));
            view = recyclerView;
        } else if (i == this.A03) {
            float f2 = RecyclerView.A1F;
            Context context3 = viewGroup.getContext();
            RecyclerView recyclerView2 = new RecyclerView(context3);
            AbstractC22359AkK.A19(recyclerView2);
            recyclerView2.A1G(new GridLayoutManager(context3, 4));
            Context context4 = this.A04;
            AbstractC36441HSw.A0K(context4, context4.getResources(), recyclerView2, C01882._name_removed__res_0x7f190014, C01882._name_removed__res_0x7f190014);
            FbUserSession fbUserSession = this.A05;
            C0M4 c0m4 = AbstractC1277960g.A00.A00;
            float fA08 = C18N.A08((InterfaceC90164Io) c0m4.get(), 36605014126632385L);
            float fA082 = C18N.A08((InterfaceC90164Io) c0m4.get(), 36605014126763459L);
            int iA04 = AbstractC81593qX.A04(C18N.A0F(context4), fA08);
            int iA042 = AbstractC81593qX.A04(C18N.A0F(context4), fA082);
            C37533HsS c37533HsS2 = new C37533HsS();
            c37533HsS2.A01 = 4;
            c37533HsS2.A00 = iA04;
            c37533HsS2.A02 = iA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            recyclerView2.A1E(c37533HsS2);
            recyclerView2.A19((C4K7) C273418w.A0D(this.A09));
            ((C37491Hrm) C273418w.A0D(this.A09)).A00 = new JN6(this);
            A01(this);
            JN1 jn1 = this.A0H;
            if (jn1 != null) {
                C40622JLq c40622JLq = jn1.A00.A0I;
                if (c40622JLq == null || (c6hv = c40622JLq.A00.A0e) == null) {
                    c6hv = C6HV.A1A;
                }
                str = c6hv.ordinal() == 27 ? "166667797470062" : "115585325837951";
                if (c40622JLq == null || (c6hv2 = c40622JLq.A00.A0e) == null) {
                    c6hv2 = C6HV.A1A;
                }
                strValueOf = String.valueOf(c6hv2);
            } else {
                str = "115585325837951";
                strValueOf = "";
            }
            C273418w.A0G(this.A06);
            C201629hV c201629hVA01 = AbstractC209839ye.A01(EnumC39767Iua.A04, "MONTAGE", strValueOf, null, str, null, C41733Jme.A00, C41733Jme.A01, null, 0, true, false);
            C197189Qr c197189QrA0k = ((HTL) AbstractC272018e.A07(context4, 532)).A0k(context4, fbUserSession);
            ((AbstractC36548HYb) c197189QrA0k).A00 = new C37825HyK(this);
            c197189QrA0k.A0A(c201629hVA01);
            G3C g3c = (G3C) C273418w.A0D(this.A0B);
            KJX kjxA01 = KJX.A01(this, 10);
            C24750yX.A0G(fbUserSession, 0);
            ListenableFuture listenableFuture = g3c.A00;
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
            }
            g3c.A00 = null;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A05("page_size", 100);
            SettableFuture settableFutureA06 = AbstractC36438HSt.A0f(fbUserSession).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I77.class, null, "FetchSavedStickersInitialPage", null, "fbandroid", null, 704644191, 0, 2881476495L, 2881476495L, false, true)));
            KJ7 kj7 = new KJ7((Function1) new HK8(fbUserSession, g3c, str, 9), 1);
            C0M4 c0m42 = g3c.A03.A00;
            C2AH c2ahA02 = C2AA.A02(kj7, settableFutureA06, (Executor) c0m42.get());
            g3c.A00 = c2ahA02;
            C1E6.A0E(kjxA01, c2ahA02, (Executor) c0m42.get());
            view = recyclerView2;
        } else if (i == this.A00) {
            float f3 = RecyclerView.A1F;
            C37609Hti c37609Hti = new C37609Hti(AbstractC93734aB.A0B(viewGroup));
            c37609Hti.A19((C4K7) C273418w.A0D(this.A08));
            AbstractC22359AkK.A19(c37609Hti);
            Context context5 = this.A04;
            AbstractC36441HSw.A0K(context5, context5.getResources(), c37609Hti, C01882._name_removed__res_0x7f190037, C01882._name_removed__res_0x7f190037);
            ((C37516HsB) C273418w.A0D(this.A08)).A01 = new JN4(this);
            C37516HsB c37516HsB = (C37516HsB) C273418w.A0D(this.A08);
            List<EmojiSet> listAKC = AbstractC165627oS.A0y(this.A0A).AKC();
            ImmutableList.Builder builder = ImmutableList.builder();
            for (EmojiSet emojiSet : listAKC) {
                if (!emojiSet.A00()) {
                    EmojiSet emojiSet2 = new EmojiSet(new EmojiSet.Metadata(EnumC681738u.A08, AnonymousClass001.A0t()), emojiSet.A01, emojiSet.A00, emojiSet.A02);
                    J4L j4l = new J4L();
                    j4l.A01 = null;
                    j4l.A02 = emojiSet2;
                    j4l.A00 = 1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) j4l);
                    for (Emoji emoji : emojiSet.A03.A01) {
                        J4L j4l2 = new J4L();
                        j4l2.A01 = emoji;
                        j4l2.A02 = null;
                        j4l2.A00 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) j4l2);
                    }
                }
            }
            c37516HsB.A02 = C1C4.A01(builder);
            c37516HsB.A07();
            view = c37609Hti;
        } else {
            view = new View(viewGroup.getContext());
        }
        viewGroup.addView(view);
        return view;
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        AbstractC93754aD.A1K(viewGroup, obj);
        viewGroup.removeView((View) obj);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, view, obj);
        if (view == obj) {
            return zA0Q;
        }
        return false;
    }
}
