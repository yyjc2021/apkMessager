package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.cutover.plugins.readonlycomposerblock.ReadOnlyThreadComposerBlockImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.pagesurface.sharebubble.PageShareView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class GaF implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1785$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public GaF(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1785$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj4;
        this.A00 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        int iA05;
        ThreadKey threadKey;
        int i;
        Throwable thA0O;
        int i2;
        I8V i8vBHs;
        switch (this.f1785$t) {
            case 0:
                iA05 = C0DX.A05(-1359313317);
                ReadOnlyThreadComposerBlockImplementation readOnlyThreadComposerBlockImplementation = (ReadOnlyThreadComposerBlockImplementation) this.A03;
                User user = readOnlyThreadComposerBlockImplementation.A05;
                if (user != null) {
                    Context context = readOnlyThreadComposerBlockImplementation.A00;
                    C34234GDz c34234GDz = (C34234GDz) AbstractC93744aC.A0c(context, 1, 100213);
                    Bundle bundleA0G = C18N.A0G();
                    EnumC28021Bz enumC28021Bz = (EnumC28021Bz) this.A02;
                    bundleA0G.putSerializable("extra_thread_view_source", enumC28021Bz);
                    if (AbstractC31971Xk.A00(context)) {
                        ThreadKey threadKey2 = (ThreadKey) this.A01;
                        if (threadKey2 != null) {
                            C139736gO.A06((C139736gO) this.A00, threadKey2, EnumC28021Bz.A0q.toString(), null);
                        }
                        c34234GDz.A02(bundleA0G, readOnlyThreadComposerBlockImplementation.A01, threadKey2, user, "ReadOnlyThreadComposer");
                    } else if (!AbstractC40721qH.A00(context)) {
                        Object obj = this.A01;
                        FbUserSession fbUserSession = readOnlyThreadComposerBlockImplementation.A01;
                        C18O.A1M(user, 0, fbUserSession);
                        C03G c03g = new C03G();
                        Uri uriA0A = c34234GDz.A08.A0A(user.A17);
                        C24750yX.A0C(uriA0A);
                        c03g.element = uriA0A;
                        SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(c34234GDz.A05)).A04(fbUserSession, user, true);
                        if (obj != null && enumC28021Bz != EnumC28021Bz.A1p) {
                            ((C1OF) C273418w.A0D(c34234GDz.A01)).A0B(fbUserSession, ImmutableList.m411of(obj), "ThreadCutoverViewOpenHelper");
                        }
                        C273418w.A0J(c34234GDz.A02, new C30357EJp(3, bundleA0G, c34234GDz, fbUserSession, c03g), settableFutureA04);
                    } else if (Build.VERSION.SDK_INT >= 30) {
                        c34234GDz.A03(bundleA0G, readOnlyThreadComposerBlockImplementation.A01, readOnlyThreadComposerBlockImplementation.A02, user);
                    }
                } else {
                    ThreadSummary threadSummary = readOnlyThreadComposerBlockImplementation.A02;
                    if (((threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : threadKey.A06) == C2M9.A0D) {
                        Context context2 = readOnlyThreadComposerBlockImplementation.A00;
                        C112695Px c112695Px = (C112695Px) C273318u.A05(context2, 82912);
                        C34234GDz c34234GDz2 = (C34234GDz) AbstractC165627oS.A12(context2, 100213);
                        FbUserSession fbUserSession2 = readOnlyThreadComposerBlockImplementation.A01;
                        ThreadSummary threadSummaryA03 = c112695Px.A03(fbUserSession2, threadSummary);
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putSerializable("extra_thread_view_source", (EnumC28021Bz) this.A02);
                        ThreadKey threadKey3 = threadSummaryA03 != null ? threadSummaryA03.A0i : null;
                        C24750yX.A0G(fbUserSession2, 0);
                        if (threadKey3 != null) {
                            Uri uriA09 = c34234GDz2.A08.A09(threadKey3);
                            C24750yX.A0C(uriA09);
                            c34234GDz2.A01(C34234GDz.A00(uriA09, null), bundleA0G2);
                        }
                    }
                }
                i = 1892462089;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-1111825891);
                PageShareView pageShareView = (PageShareView) this.A03;
                C6ZP c6zp = C6ZO.A09;
                CallToAction callToActionA00 = AbstractC121895oX.A00((C121885oW) this.A00);
                String strA0m = ((HT4) this.A02).A0m();
                if (strA0m == null) {
                    thA0O = AnonymousClass001.A0O();
                    i2 = -1000187744;
                    break;
                } else {
                    pageShareView.A0G(new C209359xQ(c6zp.A00(EnumC32459FLb.A0L, callToActionA00, strA0m), null, AbstractC93724aA.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)));
                    GIE gie = (GIE) C273418w.A0D(pageShareView.A07);
                    C118265hN c118265hN = (C118265hN) this.A01;
                    GIE.A00(c118265hN, gie, "page_share_xma_card_tapped", null);
                    gie.A00.A02(Pi8.A02, C0RG.A01, "messenger_page_share_attachment", null, ECL.A01((c118265hN == null || (i8vBHs = c118265hN.BHs()) == null) ? null : i8vBHs.A0m()));
                    i = -584644414;
                    C0DX.A0B(i, iA05);
                    return;
                }
            case 2:
                iA05 = C0DX.A05(-1827350702);
                FbUserSession fbUserSession3 = (FbUserSession) this.A02;
                C41681s6 c41681s6 = (C41681s6) this.A01;
                C6YB c6yb = (C6YB) this.A03;
                MigColorScheme migColorScheme = c6yb.A01;
                C6Y4 c6y4 = c6yb.A00;
                C6YA c6ya = (C6YA) this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                C27334Css c27334Css = c6ya.A04;
                if (c27334Css != null) {
                    builder.add((Object) c27334Css);
                }
                ImmutableList immutableList = c6ya.A07;
                if (immutableList != null) {
                    builder.addAll(immutableList);
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                CharSequence charSequence = c6ya.A09;
                if ((charSequence != null && charSequence.length() != 0) || (charSequence = c6ya.A0A) != null) {
                    AbstractC33402Fp2.A00(null, fbUserSession3, c41681s6, c6y4, migColorScheme, charSequence, C0RG.A00, immutableListA01);
                    i = 2105508994;
                    C0DX.A0B(i, iA05);
                    return;
                } else {
                    thA0O = AnonymousClass001.A0L("Required value was null.");
                    i2 = 1457049059;
                    break;
                }
                break;
            default:
                iA05 = C0DX.A05(1258318017);
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                C41681s6 c41681s62 = (C41681s6) this.A00;
                C6YD c6yd = (C6YD) this.A03;
                AbstractC33401Fp1.A00(fbUserSession4, c41681s62, c6yd.A00, c6yd.A01, ((C6YC) this.A02).A00);
                i = -1225103054;
                C0DX.A0B(i, iA05);
                return;
        }
        C0DX.A0B(i2, iA05);
        throw thA0O;
    }
}
