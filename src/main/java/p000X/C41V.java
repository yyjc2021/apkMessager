package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.combinedexpression.plugins.buttons.composertabbedextensions.CombinedExpressionTabbedExtensionSetConfig;
import com.facebook.messaging.composer.tabbedextensions.TabbedExtensionsSegmentedControlLithoView;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.41V */
/* loaded from: classes3.dex */
public final class C41V {
    public AbstractC90674Kz A00;
    public InterfaceC161447h8 A01;
    public InterfaceC161457h9 A02;
    public EBB A03;
    public C92024Sa A04;
    public ThreadViewColorScheme A05;
    public String A06;
    public String A07;
    public Capabilities A08;
    public final C273418w A09;
    public final C41Y A0A;
    public final C41U A0B;
    public final String A0C;
    public final Context A0D;
    public final C41T A0E;

    public C41V(Context context, C41T c41t, C41U c41u, String str) {
        long j;
        C24750yX.A0G(context, 1);
        this.A0D = context;
        this.A09 = C273518x.A00(68315);
        this.A08 = AbstractC84663wf.A02;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        String str2 = null;
        C41Y c41y = new C41Y((C41W) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_tabbedextensions_ComposerTabbedExtensionSetConfigInterfaceSpec", "All", new Object[]{fbUserSessionA06, context}));
        this.A0A = c41y;
        this.A0C = str;
        this.A0B = c41u;
        this.A0E = c41t;
        this.A05 = ((C84443wC) this.A09.A00.get()).A01();
        c41u.A00.A02 = new InterfaceC76003eL() { // from class: X.41Z
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C41V A01;

            public C41Z(FbUserSession fbUserSessionA062, C41V this) {
                c41v = this;
                fbUserSession = fbUserSessionA062;
            }

            @Override // p000X.InterfaceC76003eL
            public /* bridge */ /* synthetic */ void C98(View view) {
                C41V c41v = c41v;
                FbUserSession fbUserSession2 = fbUserSession;
                C41U c41u2 = c41v.A0B;
                c41u2.A01(c41v.A07);
                c41u2.A00(c41v.A05);
                ((TabbedExtensionsSegmentedControlLithoView) c41u2.A00.A01()).A01 = c41v;
                C41V.A01(fbUserSession2, c41u2, c41v);
            }
        };
        C41X c41x = c41y.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c41x.A03;
        c1ye.A05("messaging.composer.tabbedextensions.ComposerTabbedExtensionSetConfigInterfaceSpec", "getDefaultOptionOnViewCreation");
        try {
            if (str.equals("EXPRESSION") && C41X.A00(c41x)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.composer.combinedexpression.buttons.composertabbedextensions.CombinedExpressionTabbedExtensionSetConfig", "getDefaultOptionOnViewCreation");
                str2 = "STICKERS";
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("BUSINESS_TOOLS") && C41X.A01(c41x)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.businesstools.composertabbedextensions.BusinessToolsTabbedExtensionSetConfig", "getDefaultOptionOnViewCreation");
                try {
                    try {
                        str2 = ((C2AO) C272118f.A01(66068)).A0C() ? "SAVED_REPLIES" : "CATALOG";
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            c1ye.A00();
            String strValueOf = String.valueOf(str2);
            this.A06 = strValueOf;
            this.A07 = strValueOf;
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    private final void A00(FbUserSession fbUserSession) {
        String str = this.A0C;
        Context context = this.A0D;
        Capabilities capabilities = this.A08;
        EBB ebb = this.A03;
        if (ebb == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC161447h8 interfaceC161447h8 = this.A01;
        if (interfaceC161447h8 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC161457h9 interfaceC161457h9 = this.A02;
        if (interfaceC161457h9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC90674Kz abstractC90674Kz = this.A00;
        if (abstractC90674Kz == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C205239oX c205239oX = (C205239oX) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_expression_ComposerExpressionInterfaceSpec", str, new Object[]{fbUserSession, context, capabilities, ebb, interfaceC161447h8, interfaceC161457h9, abstractC90674Kz});
        C92024Sa c92024Sa = new C92024Sa();
        c92024Sa.A00 = c205239oX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c92024Sa;
    }

    public static final void A01(FbUserSession fbUserSession, C41U c41u, C41V c41v) {
        c41v.A00(fbUserSession);
        C92024Sa c92024Sa = c41v.A04;
        if (c92024Sa != null) {
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(c92024Sa.A00.A00.B1f());
            C24750yX.A0C(immutableListCopyOf);
            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) c92024Sa.A00.A00.BHf());
            C24750yX.A0C(immutableListCopyOf2);
            ImmutableList immutableListCopyOf3 = ImmutableList.copyOf((Collection) c92024Sa.A00.A00.As3());
            C24750yX.A0C(immutableListCopyOf3);
            if (immutableListCopyOf2.size() != immutableListCopyOf3.size()) {
                throw AnonymousClass001.A0L(AnonymousClass000.A00(4));
            }
            TabbedExtensionsSegmentedControlLithoView tabbedExtensionsSegmentedControlLithoView = (TabbedExtensionsSegmentedControlLithoView) c41u.A00.A01();
            if (immutableListCopyOf.size() != immutableListCopyOf2.size()) {
                throw AnonymousClass001.A0L(AnonymousClass000.A00(4));
            }
            tabbedExtensionsSegmentedControlLithoView.A04 = immutableListCopyOf;
            tabbedExtensionsSegmentedControlLithoView.A06 = immutableListCopyOf2;
            tabbedExtensionsSegmentedControlLithoView.A05 = immutableListCopyOf3;
            Context context = tabbedExtensionsSegmentedControlLithoView.getContext();
            C24750yX.A0C(context);
            C1BN.A0G(AbstractC272018e.A07(context, 65552));
            TabbedExtensionsSegmentedControlLithoView.A05(tabbedExtensionsSegmentedControlLithoView);
        }
    }

    public final int A02() {
        C1BN.A0G(C273318u.A05(this.A0D, 65552));
        C43961wV c43961wV = this.A0B.A00;
        if (c43961wV.A06()) {
            return c43961wV.A01().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
        }
        return 0;
    }

    public final void A03(FbUserSession fbUserSession, Capabilities capabilities) {
        List listM410of;
        String strA0w;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(capabilities, 1);
        this.A08 = capabilities;
        C41U c41u = this.A0B;
        C43961wV c43961wV = c41u.A00;
        if (c43961wV.A05()) {
            A01(fbUserSession, c41u, this);
        }
        C41Y c41y = this.A0A;
        String str = this.A0C;
        if (c43961wV.A05()) {
            listM410of = ((TabbedExtensionsSegmentedControlLithoView) c43961wV.A01()).A04;
        } else {
            listM410of = ImmutableList.m410of();
            C24750yX.A0C(listM410of);
        }
        C41X c41x = c41y.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c41x.A03;
        c1ye.A05("messaging.composer.tabbedextensions.ComposerTabbedExtensionSetConfigInterfaceSpec", "getDefaultOptionForNewThread");
        try {
            try {
                try {
                    if (str.equals("EXPRESSION") && C41X.A00(c41x)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.composer.combinedexpression.buttons.composertabbedextensions.CombinedExpressionTabbedExtensionSetConfig", "getDefaultOptionForNewThread");
                        CombinedExpressionTabbedExtensionSetConfig combinedExpressionTabbedExtensionSetConfig = c41x.A00;
                        C24750yX.A0G(listM410of, 0);
                        combinedExpressionTabbedExtensionSetConfig.A01.A00.get();
                        strA0w = "STICKERS";
                        if (!listM410of.contains("STICKERS")) {
                            strA0w = !listM410of.isEmpty() ? C18N.A0w(listM410of, 0) : AbstractC180398e1.A00(AbstractC180388e0.A00());
                            if (strA0w == null) {
                                C24750yX.A08();
                                throw C0RU.createAndThrow();
                            }
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("BUSINESS_TOOLS") || !C41X.A01(c41x)) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.businesstools.composertabbedextensions.BusinessToolsTabbedExtensionSetConfig", "getDefaultOptionForNewThread");
                        strA0w = ((C2AO) C272118f.A01(66068)).A0C() ? "SAVED_REPLIES" : "CATALOG";
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    c1ye.A00();
                    if (strA0w.equals(this.A06)) {
                        return;
                    }
                    this.A06 = strA0w;
                    this.A07 = strA0w;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A04(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        if (this.A04 == null) {
            A00(fbUserSession);
        }
        C92024Sa c92024Sa = this.A04;
        if (c92024Sa == null) {
            throw AnonymousClass001.A0O();
        }
        c92024Sa.A00.A00.CZA(str);
    }

    public final void A05(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A04 == null) {
            A00(fbUserSession);
        }
        C92024Sa c92024Sa = this.A04;
        if (c92024Sa == null) {
            throw AnonymousClass001.A0O();
        }
        for (String str2 : c92024Sa.A00.A00.B1f()) {
            if (C24750yX.areEqual(str2, str)) {
                this.A07 = str;
                C41U c41u = this.A0B;
                C43961wV c43961wV = c41u.A00;
                if (!c43961wV.A06()) {
                    c43961wV.A04();
                }
                c41u.A01(this.A07);
                return;
            }
        }
    }
}
