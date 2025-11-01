package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.filters.filtereditemsupplier.FilteredItemSupplierImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.inboxlifecycle.InboxFilterStatusBroadcastListenerImplementation;
import com.facebook.messaging.nativepagereply.privatereply.commentview.activity.PrivateReplyCommentViewActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8uW */
/* loaded from: classes5.dex */
public final class C188458uW extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f564$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C188458uW(Object obj, int i) {
        super(0);
        this.f564$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static InterfaceC22349AkA A00(C188458uW c188458uW) {
        return ((C149256xQ) c188458uW.A00).A0W;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        C1Dq c1DqA00;
        InterfaceC09450Kv egr;
        String strA00;
        switch (this.f564$t) {
            case 0:
                C149256xQ c149256xQ = (C149256xQ) this.A00;
                InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
                return new C9XF(interfaceC22349AkA.Ao4(), c149256xQ.Af6(), interfaceC22349AkA.Amx(), (InterfaceC22078AfE) c149256xQ.A0L.getValue());
            case 1:
                C149256xQ c149256xQ2 = (C149256xQ) this.A00;
                InterfaceC22349AkA interfaceC22349AkA2 = c149256xQ2.A0W;
                return new C9XD(interfaceC22349AkA2.Ao4(), interfaceC22349AkA2.BIw(), c149256xQ2.Af6(), false);
            case 2:
                return new C9XA(((C149256xQ) this.A00).Af6());
            case 3:
                C149256xQ c149256xQ3 = (C149256xQ) this.A00;
                InterfaceC22349AkA interfaceC22349AkA3 = c149256xQ3.A0W;
                FbUserSession fbUserSessionAo4 = interfaceC22349AkA3.Ao4();
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = interfaceC22349AkA3.Af7();
                MigColorScheme migColorSchemeAf6 = c149256xQ3.Af6();
                InterfaceC21913AcX interfaceC21913AcX = (InterfaceC21913AcX) c149256xQ3.A0M.getValue();
                InterfaceC22078AfE interfaceC22078AfE = (InterfaceC22078AfE) c149256xQ3.A0L.getValue();
                return new C188598uk(fbUserSessionAo4, migColorSchemeAf6, C83N.A02, interfaceC22349AkA3.Amx(), interfaceC22348Ak9Af7, interfaceC22078AfE, interfaceC21913AcX, interfaceC22349AkA3.AyX(), Integer.valueOf(((C34781ei) C273418w.A0D(c149256xQ3.A00)).A1Q(interfaceC22349AkA3.BIw(), false) ? migColorSchemeAf6.Ab7() : migColorSchemeAf6.BHB()), interfaceC22349AkA3.BDt());
            case 4:
                InterfaceC22349AkA interfaceC22349AkAA00 = A00(this);
                return new AnonymousClass845(interfaceC22349AkAA00.AZ5(), interfaceC22349AkAA00.BIw());
            case 5:
                InterfaceC22349AkA interfaceC22349AkAA002 = A00(this);
                return new AnonymousClass846(interfaceC22349AkAA002.AZ5(), interfaceC22349AkAA002.Ao4(), interfaceC22349AkAA002.BIw());
            case 6:
                InterfaceC22349AkA interfaceC22349AkAA003 = A00(this);
                return new AnonymousClass847(interfaceC22349AkAA003.AZ5(), interfaceC22349AkAA003.Ao4(), interfaceC22349AkAA003.BIw(), interfaceC22349AkAA003.Adn());
            case 7:
                InterfaceC22349AkA interfaceC22349AkAA004 = A00(this);
                Context contextAZ5 = interfaceC22349AkAA004.AZ5();
                InterfaceC90084Ig interfaceC90084IgAr1 = interfaceC22349AkAA004.Ar1();
                FbUserSession fbUserSessionAo42 = interfaceC22349AkAA004.Ao4();
                ThreadKey threadKeyBIw = interfaceC22349AkAA004.BIw();
                C24750yX.A0G(threadKeyBIw, 0);
                return new AnonymousClass848(contextAZ5, fbUserSessionAo42, threadKeyBIw, (threadKeyBIw.A1H() || threadKeyBIw.A18()) ? C21206ACn.A00 : C21207ACo.A00, interfaceC90084IgAr1);
            case 8:
                InterfaceC22349AkA interfaceC22349AkAA005 = A00(this);
                return new AnonymousClass849(interfaceC22349AkAA005.Ao4(), interfaceC22349AkAA005.Ao0(), interfaceC22349AkAA005.BIw());
            case 9:
                InterfaceC22349AkA interfaceC22349AkAA006 = A00(this);
                return new C21462ANq(interfaceC22349AkAA006.AZ5(), interfaceC22349AkAA006.Ao4(), interfaceC22349AkAA006.BIw(), (C208349uq) AbstractC272018e.A05(66233), (C168827uu) C272118f.A01(68506));
            case 10:
                return new C21455ANj((List) this.A00);
            case 11:
                InterfaceC22349AkA interfaceC22349AkAA007 = A00(this);
                return new C84D(interfaceC22349AkAA007.BIw(), interfaceC22349AkAA007.Ar1());
            case 12:
                InterfaceC22349AkA interfaceC22349AkAA008 = A00(this);
                return new C84E(interfaceC22349AkAA008.AZ5(), interfaceC22349AkAA008.Ao4(), interfaceC22349AkAA008.BIw(), interfaceC22349AkAA008.Ar1());
            case 13:
                Set set = C1725083v.A04;
                return new C1725083v(A00(this).Ao4());
            case 14:
                InterfaceC22349AkA interfaceC22349AkAA009 = A00(this);
                return new C84F(interfaceC22349AkAA009.AZ5(), interfaceC22349AkAA009.Ao4(), interfaceC22349AkAA009.BIw(), interfaceC22349AkAA009.Adn());
            case 15:
                return new C84G(A00(this).BIw());
            case 16:
                return new C84H(A00(this).Ao0());
            case 17:
                return new C84I(A00(this).AZ5());
            case 18:
                InterfaceC22349AkA interfaceC22349AkAA0010 = A00(this);
                return new C84J(interfaceC22349AkAA0010.Ao4(), interfaceC22349AkAA0010.AZ5());
            case 19:
                InterfaceC22349AkA interfaceC22349AkAA0011 = A00(this);
                return new C84L(interfaceC22349AkAA0011.Ao4(), interfaceC22349AkAA0011.BIw(), interfaceC22349AkAA0011.Ar1());
            case 20:
                InterfaceC22349AkA interfaceC22349AkAA0012 = A00(this);
                return new C84M(interfaceC22349AkAA0012.Ao4(), interfaceC22349AkAA0012.BIw());
            case 21:
                InterfaceC22349AkA interfaceC22349AkAA0013 = A00(this);
                ThreadKey threadKeyBIw2 = interfaceC22349AkAA0013.BIw();
                if (threadKeyBIw2.A1S()) {
                    return new C21457ANl(interfaceC22349AkAA0013.AZ5(), interfaceC22349AkAA0013.Ao0(), interfaceC22349AkAA0013.Ao4(), threadKeyBIw2);
                }
                return C21458ANm.A00;
            case 22:
                InterfaceC22349AkA interfaceC22349AkAA0014 = A00(this);
                return new C1725283z(interfaceC22349AkAA0014.AZ5(), interfaceC22349AkAA0014.BIw());
            case 23:
                InterfaceC22349AkA interfaceC22349AkAA0015 = A00(this);
                return new AnonymousClass840(interfaceC22349AkAA0015.AZ5(), interfaceC22349AkAA0015.BIw());
            case 24:
                InterfaceC22349AkA interfaceC22349AkAA0016 = A00(this);
                return new AnonymousClass841(interfaceC22349AkAA0016.AZ5(), interfaceC22349AkAA0016.BIw());
            case 25:
                Set set2 = AnonymousClass842.A03;
                InterfaceC22349AkA interfaceC22349AkAA0017 = A00(this);
                return new AnonymousClass842(interfaceC22349AkAA0017.Ao0(), interfaceC22349AkAA0017.BIw(), interfaceC22349AkAA0017.Adn());
            case 26:
                return new AnonymousClass843(A00(this).Ao0());
            case 27:
                return C6BL.A00(A00(this).BIw());
            case 28:
            case 34:
            default:
                MigColorScheme migColorScheme = ((C86F) this.A00).A05.A0E;
                C24750yX.A0C(migColorScheme);
                return new C9XA(migColorScheme);
            case 29:
                C86F c86f = (C86F) this.A00;
                return new C9XB(c86f.A04, c86f.A0B);
            case 30:
                C86F c86f2 = (C86F) this.A00;
                FbUserSession fbUserSession = c86f2.A02;
                InterfaceC22348Ak9 interfaceC22348Ak9 = c86f2.A0B;
                MigColorScheme migColorScheme2 = c86f2.A05.A0E;
                C24750yX.A0C(migColorScheme2);
                InterfaceC21913AcX interfaceC21913AcX2 = (InterfaceC21913AcX) c86f2.A0H.getValue();
                return new C188598uk(fbUserSession, migColorScheme2, C83N.A03, C96P.A00, interfaceC22348Ak9, C21458ANm.A00, interfaceC21913AcX2, c86f2.A0D, null, c86f2.A0I);
            case 31:
                MigColorScheme migColorScheme3 = ((C86F) this.A00).A05.A0E;
                C24750yX.A0C(migColorScheme3);
                return new C9XC(migColorScheme3, C96P.A00, C21458ANm.A00);
            case 32:
                C86F c86f3 = (C86F) this.A00;
                FbUserSession fbUserSession2 = c86f3.A02;
                MigColorScheme migColorScheme4 = c86f3.A05.A0E;
                C24750yX.A0C(migColorScheme4);
                return new C9XD(fbUserSession2, c86f3.A04, migColorScheme4, true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                EnumC45451zD enumC45451zD = CHF.A0I;
                C86F c86f4 = (C86F) this.A00;
                FbUserSession fbUserSession3 = c86f4.A02;
                ThreadKey threadKey = c86f4.A04;
                MigColorScheme migColorScheme5 = c86f4.A05.A0E;
                C24750yX.A0C(migColorScheme5);
                InterfaceC22348Ak9 interfaceC22348Ak92 = c86f4.A0B;
                C2YN c2yn = c86f4.A08;
                return new CHF(fbUserSession3, threadKey, null, migColorScheme5, new AID(), C96P.A00, new C28452Dax(), c2yn, c86f4.A0A, interfaceC22348Ak92, c86f4.A0C, C21458ANm.A00, new C28498Dbo(), null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C86F c86f5 = (C86F) this.A00;
                FbUserSession fbUserSession4 = c86f5.A02;
                InterfaceC22348Ak9 interfaceC22348Ak93 = c86f5.A0B;
                MigColorScheme migColorScheme6 = c86f5.A05.A0E;
                C24750yX.A0C(migColorScheme6);
                InterfaceC21913AcX interfaceC21913AcX3 = (InterfaceC21913AcX) c86f5.A0H.getValue();
                C21458ANm c21458ANm = C21458ANm.A00;
                return new C188598uk(fbUserSession4, migColorScheme6, C83N.A03, C96P.A00, interfaceC22348Ak93, c21458ANm, interfaceC21913AcX3, c86f5.A0D, Integer.valueOf(((C34781ei) C273418w.A0D(c86f5.A03)).A1Q(c86f5.A04, false) ? migColorScheme6.Ab7() : migColorScheme6.BHB()), c86f5.A0I);
            case 36:
                z = ((C25167BrY) this.A00).A02.A05;
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                z = ((C31972Ewc) this.A00).A05;
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                z = ((C31972Ewc) this.A00).A06;
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                F4J f4j = (F4J) this.A00;
                c1DqA00 = C1Dq.A00(C273418w.A0D(f4j.A04));
                egr = new EGR(f4j, 9);
                strA00 = "faq_details_cache_updated";
                c1DqA00.A05(egr, strA00);
                return c1DqA00.A02();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((FbFragmentActivity) this.A00).finish();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC272018e.A05(147905);
                FilteredItemSupplierImplementation filteredItemSupplierImplementation = (FilteredItemSupplierImplementation) this.A00;
                return new C69833Hq(filteredItemSupplierImplementation.A06, filteredItemSupplierImplementation.A05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new DUF(this.A00, 1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                FilterSegmentedControlItemSupplierImplementation filterSegmentedControlItemSupplierImplementation = (FilterSegmentedControlItemSupplierImplementation) this.A00;
                c1DqA00 = C1Dq.A00(AbstractC165627oS.A12(filterSegmentedControlItemSupplierImplementation.A00, 65619));
                egr = new C28352DVv(filterSegmentedControlItemSupplierImplementation, 8);
                strA00 = C18M.A00(1967);
                c1DqA00.A05(egr, strA00);
                return c1DqA00.A02();
            case 44:
                final FilterSegmentedControlViewBinderImplementation filterSegmentedControlViewBinderImplementation = (FilterSegmentedControlViewBinderImplementation) this.A00;
                C49Y c49y = (C49Y) C28231Dh.A01(C41681s6.A00(filterSegmentedControlViewBinderImplementation.A05), 65619);
                final ArrayList arrayListA00 = FilterSegmentedControlViewBinderImplementation.A00(filterSegmentedControlViewBinderImplementation);
                c1DqA00 = new C1Dq((C4DX) c49y);
                egr = new InterfaceC09450Kv() { // from class: X.3Ti
                    @Override // p000X.InterfaceC09450Kv
                    public final void CO9(Context context, Intent intent, C0NL c0nl) {
                        int iA00 = C0D8.A00(-764575559);
                        List list = arrayListA00;
                        FilterSegmentedControlViewBinderImplementation filterSegmentedControlViewBinderImplementation2 = filterSegmentedControlViewBinderImplementation;
                        if (list.contains(((C35331fn) C273418w.A0D(filterSegmentedControlViewBinderImplementation2.A03)).A00)) {
                            C41681s6 c41681s6 = filterSegmentedControlViewBinderImplementation2.A05;
                            C57162hE c57162hE = filterSegmentedControlViewBinderImplementation2.A06;
                            C24750yX.A0C(c41681s6.A0C);
                            C25498Bxa.A06(c41681s6, c57162hE, FilterSegmentedControlViewBinderImplementation.A00(filterSegmentedControlViewBinderImplementation2).indexOf(((C35331fn) C273418w.A0D(filterSegmentedControlViewBinderImplementation2.A03)).A00));
                        }
                        C0D8.A01(-2143499267, iA00);
                    }
                };
                strA00 = C18M.A00(1967);
                c1DqA00.A05(egr, strA00);
                return c1DqA00.A02();
            case 45:
                InboxFilterStatusBroadcastListenerImplementation inboxFilterStatusBroadcastListenerImplementation = (InboxFilterStatusBroadcastListenerImplementation) this.A00;
                c1DqA00 = C1Dq.A00(AbstractC165627oS.A12(inboxFilterStatusBroadcastListenerImplementation.A00, 65619));
                egr = new C21300AGg(inboxFilterStatusBroadcastListenerImplementation, 0);
                strA00 = C18M.A00(1967);
                c1DqA00.A05(egr, strA00);
                return c1DqA00.A02();
            case 46:
                C46226LuE.A00((C46226LuE) this.A00);
                return C0Es.A00;
            case 47:
                return new C3SL(this.A00, 3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((PrivateReplyCommentViewActivity) this.A00).onBackPressed();
                return C0Es.A00;
            case 49:
                ((C2JG) this.A00).A02();
                return C0Es.A00;
        }
    }
}
