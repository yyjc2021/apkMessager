package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.p092ui.P2pPaymentMemoView;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Id2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38958Id2 extends N3y {
    public Context A00;
    public C62082rd A01;
    public MYY A02;
    public P2pPaymentData A03;
    public P2pPaymentMemoView A04;
    public final C38956Id0 A06 = (C38956Id0) AbstractC272018e.A05(115210);
    public final C0M4 A05 = AbstractC36437HSs.A0h();
    public final C6UO A07 = AbstractC36440HSv.A0Q();
    public final JOK A08 = new JOK(this);

    @Override // p000X.N3y
    public ListenableFuture A08() {
        return this.A06.A08();
    }

    @Override // p000X.N3y
    public ListenableFuture A09(FbUserSession fbUserSession, String str) {
        return this.A06.A09(fbUserSession, str);
    }

    @Override // p000X.N3y
    public void A0A(int i, int i2, Intent intent) {
        Message message;
        ImmutableList immutableList;
        if (intent != null && intent.getStringExtra("ShareType") != null && intent.getStringExtra("ShareType").equals(ECE.A00(382)) && (message = (Message) intent.getParcelableExtra("message")) != null && (immutableList = message.A18) != null && !immutableList.isEmpty()) {
            immutableList.get(0);
            AbstractC93744aC.A17(this.A00);
            C6UO c6uo = this.A07;
            MZp mZpA04 = C45074LNr.A04("custom");
            mZpA04.A01(MLA.A0a);
            mZpA04.A02(ML3.MEMO);
            mZpA04.A05("capture_media");
            mZpA04.A06(this.A03.A0B);
            mZpA04.A04(this.A03.A06);
            mZpA04.A00(this.A03.A00());
            mZpA04.A0B(this.A03.A04 != null);
            c6uo.A06(mZpA04);
        }
        this.A06.A0A(i, i2, intent);
    }

    @Override // p000X.N3y
    public boolean A0C() {
        return this.A06.A0C();
    }

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A04;
    }

    @Override // p000X.N3y
    public ListenableFuture A0E(FbUserSession fbUserSession) {
        return this.A06.A0E(fbUserSession);
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A0C;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A00 = context;
        this.A01 = c62082rd;
        this.A03 = p2pPaymentData;
        this.A02 = myy;
        C38956Id0 c38956Id0 = this.A06;
        c38956Id0.A0G(context, bundle, fbUserSession, c62082rd, myy, p2pPaymentConfig, p2pPaymentData, n1y);
        P2pPaymentMemoView p2pPaymentMemoView = c38956Id0.A03;
        this.A04 = p2pPaymentMemoView;
        if (p2pPaymentMemoView != null) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            this.A04.A06.setVisibility(AbstractC165627oS.A01(mobileConfigUnsafeContext.Ac4(36310512520724872L) ? 1 : 0));
            this.A04.A07.setVisibility(mobileConfigUnsafeContext.Ac4(36310512520790409L) ? 0 : 8);
            this.A04.A06.setImageResource(C01892.msgr_ic_camera);
        }
        c38956Id0.A02 = this.A08;
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        this.A03 = p2pPaymentData;
        P2pPaymentMemoView p2pPaymentMemoView = this.A04;
        if (p2pPaymentMemoView != null) {
            MediaResource mediaResource = p2pPaymentData.A05;
            if (mediaResource != null) {
                Uri uri = mediaResource.A0G;
                C53G c53gA0E = AbstractC165607oQ.A0E();
                AbstractC165607oQ.A1J(c53gA0E, AbstractC36436HSr.A01(p2pPaymentMemoView.getResources()));
                C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
                CallerContext callerContext = P2pPaymentMemoView.A0A;
                ImageView imageView = p2pPaymentMemoView.A05;
                AbstractC1286864n.A01(uri, imageView, c53fA0G, callerContext);
                p2pPaymentMemoView.A07.setVisibility(8);
                p2pPaymentMemoView.A06.setVisibility(8);
                imageView.setVisibility(0);
            }
            this.A06.A0H(p2pPaymentData);
            this.A04.A07.A02(p2pPaymentData.A03 == null ? -7829368 : C41962JsX.A00(this.A00));
        }
    }
}
