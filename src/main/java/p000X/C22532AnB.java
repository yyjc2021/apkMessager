package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLoggingEvent;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AnB */
/* loaded from: classes6.dex */
public final class C22532AnB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f957$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22532AnB(int i, Object obj, Object obj2) {
        super(0);
        this.f957$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Function1 function1;
        Object obj;
        A1L a1l;
        FbUserSession fbUserSession;
        Context contextA09;
        Uri uri;
        String str;
        String str2;
        String str3;
        int iA0e;
        int iA0a;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        switch (this.f957$t) {
            case 0:
            case 1:
                List<C4CK> list = ((C52202Sz) this.A01).A0F;
                if (list != null) {
                    RecyclerView recyclerView = (RecyclerView) this.A00;
                    for (C4CK c4ck : list) {
                        recyclerView.A1F(c4ck);
                        if (c4ck instanceof AbstractC52212Ta) {
                            C2IO.A02(null);
                            ((AbstractC52212Ta) c4ck).A00 = null;
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                C45251ym c45251ym = (C45251ym) this.A00;
                C52202Sz c52202Sz = (C52202Sz) this.A01;
                C2TZ.A02(c52202Sz.A08, c52202Sz.A0B, c45251ym, c52202Sz.A0E);
                return C0Es.A00;
            case 3:
                ((C52202Sz) this.A01).A0C.DGg((ViewGroup) this.A00);
                return C0Es.A00;
            case 4:
                C37521HsG c37521HsG = ((KGN) this.A01).A09;
                Object obj2 = this.A00;
                C24750yX.A0G(obj2, 0);
                C2IO.A02(null);
                c37521HsG.A05.remove(obj2);
                return C0Es.A00;
            case 5:
                ((C27557CxW) this.A00).A09.A02((C44Y) this.A01);
                return C0Es.A00;
            case 6:
                AnonymousClass476 anonymousClass476 = (AnonymousClass476) this.A01;
                C24750yX.A0F(anonymousClass476);
                return new C27557CxW(anonymousClass476, (C37521HsG) this.A00);
            case 7:
                AnonymousClass476 anonymousClass4762 = (AnonymousClass476) this.A01;
                C24750yX.A0F(anonymousClass4762);
                return new JXF(anonymousClass4762, (IEx) this.A00);
            case 8:
                return ((C38595IRm) this.A01).A04.Avq(((C479229a) this.A00).A06);
            case 9:
                AnonymousClass476 anonymousClass4763 = (AnonymousClass476) this.A01;
                C24750yX.A0F(anonymousClass4763);
                return new C37560Hst(anonymousClass4763, (C37521HsG) this.A00);
            case 10:
                List<C4CK> list2 = (List) this.A00;
                if (list2 != null) {
                    RecyclerView recyclerView2 = (RecyclerView) this.A01;
                    for (C4CK c4ck2 : list2) {
                        recyclerView2.A1F(c4ck2);
                        if (c4ck2 instanceof AbstractC52212Ta) {
                            C2IO.A02(null);
                            ((AbstractC52212Ta) c4ck2).A00 = null;
                        }
                    }
                }
                return C0Es.A00;
            case 11:
                C27557CxW c27557CxW = (C27557CxW) this.A00;
                RecyclerView recyclerView3 = (RecyclerView) this.A01;
                C24750yX.A0G(recyclerView3, 0);
                AbstractC42311tU.A00();
                C1xM c1xM = c27557CxW.A09;
                recyclerView3.A1K(c1xM.A06);
                c1xM.A02(c27557CxW.A08);
                c27557CxW.A02 = null;
                c27557CxW.A03 = null;
                c27557CxW.A04 = null;
                c27557CxW.A05 = null;
                c27557CxW.A01 = 0;
                return C0Es.A00;
            case 12:
                D53 d53 = (D53) this.A01;
                View view = (View) this.A00;
                C24750yX.A0G(view, 0);
                AnonymousClass476 anonymousClass4764 = d53.A03;
                if (anonymousClass4764 != null) {
                    AbstractC882949k abstractC882949kAvr = anonymousClass4764.Avr();
                    View viewA17 = abstractC882949kAvr.A17(anonymousClass4764.AUL());
                    if (viewA17 != null) {
                        boolean z = abstractC882949kAvr instanceof LinearLayoutManager ? ((LinearLayoutManager) abstractC882949kAvr).A07 : false;
                        if (anonymousClass4764.BCD() == 0) {
                            if (z) {
                                iA0e = view.getWidth() - abstractC882949kAvr.A0Z();
                                iA0a = abstractC882949kAvr.A0d(viewA17);
                            } else {
                                iA0e = abstractC882949kAvr.A0c(viewA17);
                                iA0a = abstractC882949kAvr.A0Y();
                            }
                        } else if (z) {
                            iA0e = view.getHeight() - abstractC882949kAvr.A0X();
                            iA0a = abstractC882949kAvr.A0b(viewA17);
                        } else {
                            iA0e = abstractC882949kAvr.A0e(viewA17);
                            iA0a = abstractC882949kAvr.A0a();
                        }
                        d53.A00 = iA0e - iA0a;
                    } else {
                        d53.A00 = 0;
                    }
                }
                d53.A03 = null;
                d53.A04 = null;
                d53.A02 = null;
                return C0Es.A00;
            case 13:
                ((C44481xR) this.A01).A0M();
                return C0Es.A00;
            case 14:
                return ((Function1) this.A00).invoke(new C120955my(((C120895ms) this.A01).A00));
            case 15:
                return ((Function1) this.A00).invoke(new C120955my(((AnonymousClass655) this.A01).A00));
            case 16:
                Object obj3 = this.A01;
                if (obj3 != null) {
                    ((C58370TBw) AbstractC165617oR.A0o(this.A00)).A00.remove(obj3);
                }
                return C0Es.A00;
            case 17:
                function1 = ((BR3) this.A00).A02;
                obj = this.A01;
                function1.invoke(obj);
                return C0Es.A00;
            case 18:
                ((C120855mo) this.A00).A02(C0RG.A0Y, ((C120825ml) this.A01).A00, 0);
                return C0Es.A00;
            case 19:
                C22925Atx c22925Atx = (C22925Atx) this.A01;
                int iA00 = C2H6.A00(AbstractC480329m.A01((C479229a) this.A00), Double.doubleToRawLongBits(c22925Atx.A00));
                return c22925Atx.A02 ? AbstractC50172Iv.A02(c22925Atx.A01, iA00) : AbstractC50172Iv.A05(iA00, 0);
            case 20:
                F4O.A0F((F4O) this.A01, (MessengerAccountInfo) this.A00, true);
                return C0Es.A00;
            case 21:
                AbstractC167517se.A02((C137236bs) this.A00, new WriteWithAiLoggingEvent((C70z) this.A01));
                return C0Es.A00;
            case 22:
                Context contextA092 = AbstractC22359AkK.A09(this.A01);
                if (contextA092 instanceof Activity) {
                    ((Activity) contextA092).finish();
                }
                AnonymousClass001.A09().postDelayed(new AP2(contextA092), 500L);
                return C0Es.A00;
            case 23:
                C1512972b c1512972b = (C1512972b) this.A01;
                Context contextA0B = AbstractC22353AkE.A0B(this.A00);
                C72W c72w = c1512972b.A07;
                if (c72w != null && (str3 = c72w.A06) != null) {
                    Map mapA0z = AbstractC165637oT.A0z("test_seller_id", null, C18N.A17("current_thread_id", C18O.A0g(c1512972b.A01)), C18N.A17("listing_id", str3));
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) < 0) {
                        throw AbstractC165607oQ.A0z();
                    }
                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHI.A00);
                    }
                    new C48944Ndo(true, AbstractC165597oP.A00(466), null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 3600L, true).A01(contextA0B, new C44971LEw(new C44970LEv(null, null, true, false), false, null, null, null), AbstractC40364JBh.A00(contextA0B, null, true));
                }
                return C0Es.A00;
            case 24:
                Da1 da1 = (Da1) this.A01;
                FbUserSession fbUserSession2 = da1.A01;
                AbstractC140736iB.A00(da1.A00, fbUserSession2, (ThreadSummary) this.A00);
                AbstractC171637zj.A01(fbUserSession2, da1.A02, null, 1087);
                return C0Es.A00;
            case 25:
                C166387pw c166387pw = (C166387pw) this.A01;
                ThreadSummary threadSummary = (ThreadSummary) this.A00;
                C166387pw.A01(c166387pw, threadSummary);
                C166387pw.A00(c166387pw, threadSummary);
                return C0Es.A00;
            case 26:
                InterfaceC875945w interfaceC875945w = ((ANW) this.A01).A03;
                C113955Wf c113955Wf = (C113955Wf) this.A00;
                OnXmaCtaClicked.A00(c113955Wf.A04, interfaceC875945w, c113955Wf, AbstractC93734aB.A10());
                return C0Es.A00;
            case 27:
                C9OS c9os = (C9OS) this.A01;
                boolean z2 = C9OS.A0H;
                c9os.A0D.invoke();
                a1l = A1L.A00;
                fbUserSession = c9os.A04;
                contextA09 = AbstractC22353AkE.A09((C2H4) this.A00);
                uri = c9os.A01;
                str = null;
                str2 = null;
                a1l.A00(contextA09, uri, fbUserSession, str, str2);
                return C0Es.A00;
            case 28:
                C9OS c9os2 = (C9OS) this.A01;
                boolean z3 = C9OS.A0H;
                c9os2.A0E.invoke();
                a1l = A1L.A00;
                fbUserSession = c9os2.A04;
                contextA09 = AbstractC22359AkK.A09(this.A00);
                uri = c9os2.A02;
                str = c9os2.A08;
                str2 = c9os2.A07;
                a1l.A00(contextA09, uri, fbUserSession, str, str2);
                return C0Es.A00;
            case 29:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 30:
                Object objInvoke = this.A00;
                if (objInvoke == null) {
                    return C273318u.A05(((C07) this.A01).A00, 82349);
                }
                return objInvoke;
            case 34:
                C28334DVc c28334DVc = C28334DVc.A00;
                C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o((C49352Fl) this.A00, AbstractC22353AkE.A0o(C28327DUv.A00, 3, false), C29967E3i.A00(this.A01, 5));
                long jA06 = AbstractC22357AkI.A06();
                return new C2G1(AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, jA06), 0, jA06), c28334DVc, c49402FqA0o);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            default:
                Function0 function02 = (Function0) this.A00;
                if (function02 == null || (objInvoke = function02.invoke()) == null) {
                    return AbstractC22359AkK.A0H(this.A01);
                }
                return objInvoke;
            case 36:
                ((C2JG) this.A00).A03(AbstractC12100Xa.A0g(((C25195Bs0) this.A01).A07));
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25197Bs2 c25197Bs2 = (C25197Bs2) this.A01;
                c25197Bs2.A05.A0F(null, c25197Bs2.A04);
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C25197Bs2 c25197Bs22 = (C25197Bs2) this.A01;
                c25197Bs22.A05.A0G(null, c25197Bs22.A04);
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25197Bs2 c25197Bs23 = (C25197Bs2) this.A01;
                c25197Bs23.A05.A0H(null, c25197Bs23.A04, C29154Do1.A00, C29155Do2.A00);
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC22354AkF.A1Y(((C23949BSm) this.A00).A00, ((C25203BsF) this.A01).A0A, !r0.A03);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                BSQ bsq = ((C25177Bri) this.A01).A01.A00;
                InterfaceC44551KyX interfaceC44551KyX = (InterfaceC44551KyX) this.A00;
                if (bsq == null) {
                    interfaceC44551KyX.cancel();
                    return null;
                }
                if (interfaceC44551KyX.BV1()) {
                    return null;
                }
                interfaceC44551KyX.start();
                return null;
            case 49:
                function1 = ((C25177Bri) this.A01).A06;
                obj = this.A00;
                function1.invoke(obj);
                return C0Es.A00;
        }
    }
}
