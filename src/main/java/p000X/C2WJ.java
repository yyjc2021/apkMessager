package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import fxcache.model.FxCalAccountLinkageInfo;
import java.util.Map;
import java.util.concurrent.Executor;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;

/* renamed from: X.2WJ */
/* loaded from: classes2.dex */
public final class C2WJ extends C4KO implements C4H3 {
    public FxCalAccountLinkageInfo A00;
    public FxCalAccountLinkageInfoForSwitcher A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC76223ei A05;
    public final MailboxCallback A06;

    public C2WJ() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
        this.A00 = new FxCalAccountLinkageInfo(C17700kr.A00, C2WR.A0D, System.currentTimeMillis());
        C47R[] c47rArr2 = FxCalAccountLinkageInfoForSwitcher.A03;
        this.A01 = FxCalAccountLinkageInfoForSwitcher.Companion.A00();
        this.A03 = C273318u.A00(67718);
        this.A02 = C273318u.A00(68663);
        this.A04 = C273518x.A00(16437);
        this.A05 = new C62622sW(this, 1);
        this.A06 = new C62522sM(this, 2);
    }

    public static final void A00(C2WJ c2wj) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC272018e.A08(contextA00, null, 65605);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C62912sz(mailboxFeature, mailboxFutureImpl, 5))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback((Executor) c2wj.A04.A00.get(), c2wj.A06);
    }

    @Override // p000X.C4KO
    public /* bridge */ /* synthetic */ AbstractC90454Kb A0E() {
        return (AbstractC90454Kb) this.A03.A00.get();
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfo A0F() {
        return this.A00;
    }

    @Override // p000X.C4KO
    public String A0G() {
        return "msgr_android_linking_cache_fx_internal";
    }

    @Override // p000X.C4KO
    public /* bridge */ /* synthetic */ HTC A0L() {
        return (HTC) this.A02.A00.get();
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfoForSwitcher A0M() {
        return this.A01;
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfoForSwitcher A0N() {
        C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
        return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
    }

    @Override // p000X.C4KO
    public synchronized void A0O() {
        AG0();
    }

    @Override // p000X.C4KO
    public void A0P() {
    }

    @Override // p000X.C4KO
    public synchronized void A0Q(FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
    }

    @Override // p000X.C4KO
    public void A0R(FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
        this.A00 = fxCalAccountLinkageInfo;
    }

    @Override // p000X.C4KO
    public void A0S(String str, Map map) {
    }

    @Override // p000X.C4KO
    public void A0T(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
    }

    @Override // p000X.C4KO
    public void A0U(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
        this.A01 = fxCalAccountLinkageInfoForSwitcher;
    }

    @Override // p000X.C4H3
    public synchronized void AG0() {
        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
        this.A00 = new FxCalAccountLinkageInfo(C17700kr.A00, C2WR.A08, System.currentTimeMillis());
    }
}
