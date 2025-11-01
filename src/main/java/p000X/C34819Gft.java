package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gft */
/* loaded from: classes7.dex */
public final class C34819Gft implements InterfaceC44506Kxo, LifecycleObserver {
    public Context A00;
    public FbUserSession A01;
    public C34200GCd A02;
    public C34818Gfs A03;
    public C34818Gfs A04;
    public C273418w A05;
    public C273418w A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        boolean z;
        if (this.A07) {
            return;
        }
        new C41681s6(context);
        C34818Gfs c34818Gfs = this.A03;
        C34200GCd c34200GCd = this.A02;
        int iA04 = AbstractC93754aD.A04(fbUserSession, c34200GCd, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        if (!C18N.A1V(c1do, interfaceC90164IoA08, 36316778871467547L)) {
            C1BN.A0G(AbstractC93744aC.A0f(c34818Gfs.A03, 65552));
            z = C18N.A1V(c1do, C1CO.A08(), 36317483246367312L);
        }
        FEa fEa = new FEa();
        ECF.A1J(context, fEa);
        BitSet bitSetA16 = ECG.A16(4);
        fEa.A01 = "";
        bitSetA16.set(iA04);
        fEa.A00 = JC6.A00(C18N.A0F(context), (C113595Um) C273418w.A0D(c34818Gfs.A06), c34200GCd.A00, c34200GCd.A01, c34200GCd.A02);
        bitSetA16.set(3);
        fEa.A02 = z;
        bitSetA16.set(0);
        fEa.A03 = false;
        bitSetA16.set(1);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"fetchAnimatedStickers", "fetchComposerBannerPose", "postId", "previewImageWidth"}, 4);
        LoggingConfiguration loggingConfigurationA00 = LoggingConfiguration.A00(this.A02.A03).A00();
        this.A07 = true;
        ((C145246qI) C273418w.A0D(this.A06)).A09(context, lifecycleOwner, AbstractC22352AkD.A0L(context), loggingConfigurationA00, fEa);
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // p000X.InterfaceC44506Kxo
    public void ByW(Context context, LifecycleOwner lifecycleOwner) {
        A00(context, lifecycleOwner, this.A01);
    }

    @Override // p000X.InterfaceC44506Kxo
    public View Byl(Context context, LifecycleOwner lifecycleOwner, C40588JKe c40588JKe) {
        FbUserSession fbUserSession = this.A01;
        A00(context, lifecycleOwner, fbUserSession);
        C34818Gfs c34818Gfs = this.A04;
        int i = this.A02.A02;
        C24750yX.A0G(fbUserSession, 0);
        if (c34818Gfs.A02 != null) {
            C273418w.A0G(c34818Gfs.A05);
            Context context2 = (Context) AbstractC93744aC.A0f(c34818Gfs.A03, 66026);
            C34006Fzv c34006Fzv = new C34006Fzv(fbUserSession, c34818Gfs);
            C24750yX.A0G(context2, 2);
            C32770FbH c32770FbH = new C32770FbH();
            c32770FbH.A02 = fbUserSession;
            c32770FbH.A01 = context2;
            c32770FbH.A00 = i;
            c32770FbH.A03 = c34006Fzv;
            c32770FbH.A05 = C273318u.A01(context2, 100757);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c34818Gfs.A02 = c32770FbH;
            C118805ie c118805ie = c32770FbH.A04;
            if (c118805ie != null) {
                c118805ie.A00();
            }
            boolean zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 2342159788085030425L);
            FU2 fu2 = (FU2) C273418w.A0D(c32770FbH.A05);
            int i2 = c32770FbH.A00;
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            String str = ((FbUserSessionImpl) fbUserSession).A02;
            C06T c06tA02 = anonymousClass067.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "user_id");
            GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
            graphQlQueryParamSetA0E.A05(AbstractC22351AkC.A00(78), Integer.valueOf(JC6.A00((Resources) AbstractC93744aC.A0f(fu2.A00, 98349), (C113595Um) C273418w.A0D(fu2.A01), 4.0f, 0.0f, i2)));
            graphQlQueryParamSetA0E.A04("fetch_animated_image", Boolean.valueOf(zA1V));
            c32770FbH.A04 = ((LAK) AbstractC29061Hl.A04(c32770FbH.A01, fbUserSession, 131277)).A00(C18O.A0F(graphQlQueryParamSetA0E, new C85253y2(C30694EaT.class, "AvatarStickerSubscription", "airbender_sticker_subscribe", -2130321579, 2970785274L, 2970785274L)), null, EDM.A00(c32770FbH, 1));
        }
        return ((C145246qI) C273418w.A0D(this.A06)).A05(new C35716Gzk(c40588JKe, this));
    }

    @Override // p000X.InterfaceC44506Kxo
    public void Cxb(C34200GCd c34200GCd) {
        this.A02 = c34200GCd;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.A07 = false;
    }
}
