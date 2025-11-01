package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxO */
/* loaded from: classes8.dex */
public final class C37782HxO extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PaymentServerDrivenNuxFragment";
    public I8B A00;
    public I8B A01;
    public C49716Nva A02;
    public FbUserSession A03;
    public TRk A04;
    public final C6UO A05 = AbstractC36440HSv.A0Q();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = ECJ.A09(this);
        this.A04 = (TRk) AbstractC272018e.A05(115215);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        C6UO c6uo = this.A05;
        AnonymousClass066.A00(this.A03);
        MZp mZpA04 = C45074LNr.A04("back_click");
        AbstractC36438HSt.A1T(EnumC46592MHa.SERVER_DRIVEN, mZpA04);
        c6uo.A06(mZpA04);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0179  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int integer;
        Context context;
        int i;
        int i2;
        int i3;
        Tree result;
        TreeBuilderJNI treeBuilderJNI;
        String strA0n;
        int iA02 = C0DX.A02(1614288260);
        C58462jc c58462jc = (C58462jc) NQ3.A02(this.mArguments, "nux_step_key");
        if (c58462jc == null) {
            IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("NUX_STEP must be passed into PaymentServerDrivenNuxFragment");
            C0DX.A08(1994484640, iA02);
            throw illegalArgumentExceptionA0L;
        }
        CallerContext callerContext = C39227Ijt.A0D;
        C39227Ijt c39227Ijt = new C39227Ijt(C0DE.A06(getContext(), R.attr._name_removed__res_0x7f040a90, C01942._name_removed__res_0x7f1f036f), null, 0);
        c39227Ijt.A05 = AbstractC36440HSv.A0Q();
        c39227Ijt.A0E(C01932._name_removed__res_0x7f1e05f8);
        c39227Ijt.A02 = AbstractC36436HSr.A0S(c39227Ijt, R.id._name_removed__res_0x7f0b1712);
        c39227Ijt.A0C = (ThreadTileView) AbstractC07540Bh.A02(c39227Ijt, R.id._name_removed__res_0x7f0b16dc);
        c39227Ijt.A0A = AbstractC93764aE.A0P(c39227Ijt, R.id._name_removed__res_0x7f0b1707);
        c39227Ijt.A00 = AbstractC36436HSr.A0O(c39227Ijt, R.id._name_removed__res_0x7f0b0279);
        c39227Ijt.A09 = AbstractC93764aE.A0P(c39227Ijt, R.id._name_removed__res_0x7f0b15d0);
        c39227Ijt.A06 = (AbstractC46369Lyd) AbstractC07540Bh.A02(c39227Ijt, R.id._name_removed__res_0x7f0b0d24);
        c39227Ijt.A03 = (FacepileView) AbstractC07540Bh.A02(c39227Ijt, R.id._name_removed__res_0x7f0b0806);
        c39227Ijt.A0B = (TextWithEntitiesView) AbstractC07540Bh.A02(c39227Ijt, R.id._name_removed__res_0x7f0b06d9);
        c39227Ijt.A07 = (AbstractC46369Lyd) AbstractC07540Bh.A02(c39227Ijt, R.id._name_removed__res_0x7f0b13ed);
        c39227Ijt.A01 = AbstractC36436HSr.A0O(c39227Ijt, R.id._name_removed__res_0x7f0b0c68);
        c39227Ijt.A08 = AbstractC93764aE.A0P(c39227Ijt, R.id._name_removed__res_0x7f0b0c69);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (bundle == null) {
            C6UO c6uo = this.A05;
            AnonymousClass066.A00(this.A03);
            MZp mZpA04 = C45074LNr.A04("init");
            AbstractC36438HSt.A1T(EnumC46592MHa.SERVER_DRIVEN, mZpA04);
            c6uo.A06(mZpA04);
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jc, C58462jc.class, -1324468009, -2047160641);
        while (c4ggA0T.hasNext()) {
            HT4 ht4 = (HT4) AbstractC93734aB.A0V(c4ggA0T).A0P(C58462jc.class, -1596593834);
            if (ht4 != null && (strA0n = ht4.A0n()) != null) {
                builderA0x.add((Object) strA0n);
            }
        }
        String str = null;
        String str2 = null;
        ImmutableList.m410of();
        ImmutableList.m410of();
        EnumC46592MHa enumC46592MHa = EnumC46592MHa.SERVER_DRIVEN;
        TRk tRk = this.A04;
        String strA0t = c58462jc.A0t(1108728155);
        ImmutableMap immutableMap = TRk.A01;
        boolean zContainsKey = immutableMap.containsKey(strA0t);
        Context context2 = tRk.A00;
        if (zContainsKey) {
            integer = context2.getResources().getInteger(AnonymousClass001.A01(immutableMap.get(strA0t)));
        } else {
            context2.getResources();
            integer = 0;
        }
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -1956048599, -405533999);
        String strA0n2 = ht4A0J == null ? null : ht4A0J.A0n();
        String strA0q = c58462jc.A0q();
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C4GG c4ggA0T2 = AbstractC36440HSv.A0T(c58462jc, C38021I4o.class, 1233233363, 59585574);
        while (c4ggA0T2.hasNext()) {
            TreeJNI treeJNI = (TreeJNI) c4ggA0T2.next();
            if (treeJNI == null) {
                result = null;
            } else if (treeJNI.isValidGraphServicesJNIModel()) {
                result = treeJNI.reinterpret(C38021I4o.class, 59585574);
            } else if ((treeJNI instanceof Tree) && treeJNI.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("P2PBubbleTextComponent", C64Z.class, 59585574, treeJNI)) != null) {
                result = treeBuilderJNI.getResult(C38021I4o.class, 59585574);
            }
            builderA0x2.add((Object) result);
        }
        ImmutableList immutableListBuild = builderA0x2.build();
        C2N6.A07(immutableListBuild, "bodyComponents");
        String strA0i = c58462jc.A0i();
        ImmutableList immutableListBuild2 = builderA0x.build();
        C2N6.A07(immutableListBuild2, "facepileUris");
        GraphQLTextWithEntities graphQLTextWithEntities = (GraphQLTextWithEntities) AbstractC41082Jbr.A01(c58462jc.A0L(432371099, I2N.class, -516810980), GraphQLTextWithEntities.class, -618821372);
        C4GG it = c58462jc.A1E().iterator();
        while (it.hasNext()) {
            I8B i8b = (I8B) it.next();
            boolean zEquals = "PRIMARY".equals(i8b.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(22), 109780401));
            String strA0q2 = i8b.A0q();
            if (zEquals) {
                str = strA0q2;
                this.A00 = i8b;
            } else {
                str2 = strA0q2;
                this.A01 = i8b;
            }
        }
        FbUserSession fbUserSession = this.A03;
        AnonymousClass066.A00(fbUserSession);
        C2N6.A07(immutableListBuild, "bodyComponents");
        C2N6.A07(immutableListBuild2, "facepileUris");
        c39227Ijt.A04 = enumC46592MHa;
        if (strA0n2 != null) {
            FbDraweeView fbDraweeView = c39227Ijt.A02;
            context = c39227Ijt.getContext();
            AbstractC36437HSs.A1J(fbDraweeView, context.getResources().getDimensionPixelSize(2132344848), AbstractC36437HSs.A09(context, 2132344848));
            fbDraweeView.setVisibility(0);
            fbDraweeView.A08(C0C4.A04(strA0n2), C39227Ijt.A0D);
        } else {
            FbDraweeView fbDraweeView2 = c39227Ijt.A02;
            context = c39227Ijt.getContext();
            AbstractC36437HSs.A1J(fbDraweeView2, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001c), AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f19001c));
            AbstractC36436HSr.A0y(context, fbDraweeView2, C01903.p2p_payment_icon);
            fbDraweeView2.setImageLevel(integer);
            fbDraweeView2.setVisibility(0);
        }
        BetterTextView betterTextView = c39227Ijt.A0A;
        betterTextView.setVisibility(AbstractC36441HSw.A01(betterTextView, strA0q));
        BetterTextView betterTextView2 = c39227Ijt.A09;
        betterTextView2.setVisibility(AbstractC36441HSw.A01(betterTextView2, strA0i));
        AbstractC46369Lyd abstractC46369Lyd = c39227Ijt.A06;
        if (AbstractC29281Ij.A0A(str)) {
            i = 8;
        } else {
            abstractC46369Lyd.A0V(str);
            i = 0;
        }
        abstractC46369Lyd.setVisibility(i);
        Integer num = C0RG.A01;
        C2KC.A01(abstractC46369Lyd, num);
        AbstractC46369Lyd abstractC46369Lyd2 = c39227Ijt.A07;
        if (AbstractC29281Ij.A0A(str2)) {
            i2 = 8;
        } else {
            abstractC46369Lyd2.A0V(str2);
            i2 = 0;
        }
        abstractC46369Lyd2.setVisibility(i2);
        C2KC.A01(abstractC46369Lyd2, num);
        int i4 = 8;
        c39227Ijt.A01.setVisibility(8);
        boolean zIsEmpty = immutableListBuild2.isEmpty();
        FacepileView facepileView = c39227Ijt.A03;
        if (!zIsEmpty) {
            facepileView.A06(immutableListBuild2);
            int iA0J = AbstractC36435HSq.A0J(c39227Ijt.getResources(), C01882._name_removed__res_0x7f19000b);
            if (facepileView.A07 != iA0J) {
                facepileView.A07 = iA0J;
                facepileView.requestLayout();
                facepileView.invalidate();
            }
            i4 = 0;
        }
        facepileView.setVisibility(i4);
        if (immutableListBuild.isEmpty()) {
            c39227Ijt.A00.setVisibility(8);
        } else {
            int iA07 = AbstractC36436HSr.A07(context.getResources());
            ViewGroup viewGroup2 = c39227Ijt.A00;
            viewGroup2.setVisibility(0);
            C4GG it2 = immutableListBuild.iterator();
            while (it2.hasNext()) {
                C38021I4o c38021I4o = (C38021I4o) it2.next();
                C39240IkD c39240IkD = new C39240IkD(context);
                C39240IkD.A00(c38021I4o, c39240IkD, AbstractC33465Fq4.A00(context, c38021I4o.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 94842723)));
                c39240IkD.A00.setPadding(0, 0, AbstractC36437HSs.A0S(c39240IkD).getDimensionPixelSize(2132344837), 0);
                c39240IkD.setPadding(0, iA07, 0, 0);
                viewGroup2.addView(c39240IkD);
            }
        }
        TextWithEntitiesView textWithEntitiesView = c39227Ijt.A0B;
        if (graphQLTextWithEntities == null) {
            i3 = 8;
        } else {
            textWithEntitiesView.A02(fbUserSession, graphQLTextWithEntities, textWithEntitiesView.getTextSize());
            AbstractC36439HSu.A1E(textWithEntitiesView);
            i3 = 0;
        }
        textWithEntitiesView.setVisibility(i3);
        C0DX.A08(742598783, iA02);
        return c39227Ijt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((InterfaceC44319Kue) view).D0p(new KFB(this));
    }
}
