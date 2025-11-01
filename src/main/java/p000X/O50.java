package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.p2p.datamodel.GeneralP2pPaymentCustomConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.datamodel.P2pPaymentMemoViewConfig;
import com.facebook.payments.p2p.interfaces.P2pPaymentCustomConfig;
import com.facebook.payments.p2p.model.MarketplaceTransactionDisclaimerScreenDataParcelable;
import com.facebook.payments.p2p.model.P2pPromotionScreenInfoParcelable;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O50 implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ViewGroup A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C62082rd A03;
    public final /* synthetic */ LithoView A04;
    public final /* synthetic */ P2pPaymentConfig A05;
    public final /* synthetic */ NxT A06;
    public final /* synthetic */ C46373Lyq A07;

    public O50(Context context, ViewGroup viewGroup, FbUserSession fbUserSession, C62082rd c62082rd, LithoView lithoView, P2pPaymentConfig p2pPaymentConfig, NxT nxT, C46373Lyq c46373Lyq) {
        this.A06 = nxT;
        this.A05 = p2pPaymentConfig;
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A03 = c62082rd;
        this.A04 = lithoView;
        this.A07 = c46373Lyq;
        this.A01 = viewGroup;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        this.A06.A00.softReport("Failed to initialize core flow on receipt", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableList immutableList;
        P2pPaymentCustomConfig p2pPaymentCustomConfig = (P2pPaymentCustomConfig) obj;
        P2pPaymentConfig p2pPaymentConfig = this.A05;
        C2N6.A06(p2pPaymentConfig);
        boolean z = p2pPaymentConfig.A0P;
        String str = p2pPaymentConfig.A0F;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = p2pPaymentConfig.A05;
        String str2 = p2pPaymentConfig.A0G;
        ImmutableList immutableList2 = p2pPaymentConfig.A0C;
        ImmutableList immutableList3 = p2pPaymentConfig.A0D;
        String str3 = p2pPaymentConfig.A0H;
        boolean z2 = p2pPaymentConfig.A0Q;
        LBG lbg = p2pPaymentConfig.A07;
        String str4 = p2pPaymentConfig.A0I;
        CurrencyAmount currencyAmount = p2pPaymentConfig.A03;
        P2pPaymentMemoViewConfig p2pPaymentMemoViewConfig = p2pPaymentConfig.A08;
        CurrencyAmount currencyAmount2 = p2pPaymentConfig.A04;
        MGg mGg = p2pPaymentConfig.A06;
        MarketplaceTransactionDisclaimerScreenDataParcelable marketplaceTransactionDisclaimerScreenDataParcelable = p2pPaymentConfig.A0A;
        P2pPromotionScreenInfoParcelable p2pPromotionScreenInfoParcelable = p2pPaymentConfig.A0B;
        String str5 = p2pPaymentConfig.A0J;
        EnumC39957Ixe enumC39957Ixe = p2pPaymentConfig.A00;
        String str6 = p2pPaymentConfig.A0K;
        String str7 = p2pPaymentConfig.A0L;
        String str8 = p2pPaymentConfig.A0M;
        String str9 = p2pPaymentConfig.A0N;
        TriState triState = p2pPaymentConfig.A01;
        Boolean bool = p2pPaymentConfig.A0E;
        ThreadKey threadKey = p2pPaymentConfig.A02;
        HashSet hashSetA0y = C18N.A0y(p2pPaymentConfig.A0O);
        if (p2pPaymentCustomConfig != null && (p2pPaymentCustomConfig instanceof GeneralP2pPaymentCustomConfig) && (immutableList = ((GeneralP2pPaymentCustomConfig) p2pPaymentCustomConfig).A05) != null) {
            immutableList3 = immutableList;
        }
        P2pPaymentConfig p2pPaymentConfig2 = new P2pPaymentConfig(enumC39957Ixe, triState, threadKey, currencyAmount, currencyAmount2, paymentsDecoratorAnimation, mGg, lbg, p2pPaymentMemoViewConfig, p2pPaymentCustomConfig, marketplaceTransactionDisclaimerScreenDataParcelable, p2pPromotionScreenInfoParcelable, immutableList2, immutableList3, bool, str, str2, str3, str4, str5, str6, str7, str8, str9, hashSetA0y, z, z2);
        NxT nxT = this.A06;
        MY2 my2 = nxT.A07;
        Context context = this.A00;
        FbUserSession fbUserSession = this.A02;
        C62082rd c62082rd = this.A03;
        P2pPaymentData p2pPaymentData = nxT.A08;
        N1Y n1y = new N1Y(this);
        C47810Mod c47810Mod = new C47810Mod(this);
        MYY myy = new MYY();
        myy.A00 = c47810Mod;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        my2.A04 = p2pPaymentData;
        my2.A03 = p2pPaymentConfig2;
        C4GG it = my2.A05.iterator();
        while (it.hasNext()) {
            ((N3y) it.next()).A0G(context, null, fbUserSession, c62082rd, myy, p2pPaymentConfig2, p2pPaymentData, n1y);
        }
        n1y.A01();
        ImmutableList immutableList4 = my2.A05;
        if (!immutableList4.isEmpty()) {
            ListenableFuture listenableFutureA0E = ((N3y) C18N.A0p(immutableList4)).A0E(fbUserSession);
            for (int i = 1; i < immutableList4.size(); i++) {
                listenableFutureA0E = ECI.A0n(my2.A02, new O4T(fbUserSession, (N3y) immutableList4.get(i), my2, 5), listenableFutureA0E);
            }
        }
        ViewGroup viewGroup = this.A01;
        viewGroup.removeAllViews();
        Integer num = C0RG.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        while (true) {
            ImmutableList immutableList5 = my2.A05;
            if (i2 >= immutableList5.size()) {
                break;
            }
            N3y n3y = (N3y) immutableList5.get(i2);
            View viewA0D = n3y.A0D(context, viewGroup);
            if (viewA0D != null && n3y.A0F() == num) {
                arrayListA0t.add(viewA0D);
                my2.A00.put(i2, viewA0D);
            }
            i2++;
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            AbstractC44814L6t.A19(viewGroup, it2);
        }
        LithoView lithoView = this.A04;
        C41681s6 c41681s6 = lithoView.A0A;
        C26u c26uA0N = AbstractC44814L6t.A0N(c41681s6);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A2L("");
        C0M4 c0m4 = nxT.A02;
        c22824AsIA05.A2R(ECF.A0v(c0m4));
        c22824AsIA05.A2T(context.getString(2132031661));
        c22824AsIA05.A0s(context.getResources().getDimension(2132344837));
        c22824AsIA05.A0r(context.getResources().getDimension(2132344832));
        c22824AsIA05.A2M(true);
        c22824AsIA05.A01.A03 = new ViewOnClickListenerC48816NbT(this, p2pPaymentConfig2, 30);
        c26uA0N.A2P(c22824AsIA05.A2N());
        C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s6);
        c24068BZpA05.A2Q(fbUserSession);
        c24068BZpA05.A2L("");
        c24068BZpA05.A2R(ECF.A0v(c0m4));
        c24068BZpA05.A2T(context.getString(2132031660));
        c24068BZpA05.A2M(true);
        c24068BZpA05.A01.A03 = new ViewOnClickListenerC48816NbT(this, p2pPaymentConfig2, 31);
        c26uA0N.A2P(c24068BZpA05.A2N());
        lithoView.A10(c26uA0N.A00);
    }
}
