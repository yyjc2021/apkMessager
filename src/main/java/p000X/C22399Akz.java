package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.EditAttachmentEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.RemoveAttachmentEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akz */
/* loaded from: classes6.dex */
public final class C22399Akz extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f879$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22399Akz(Object obj, int i) {
        super(1);
        this.f879$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C22399Akz c22399Akz) {
        C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
        BtW btW = (BtW) c22399Akz.A00;
        c49412FrA0g.A01(Integer.valueOf(btW.A01), AbstractC22354AkF.A0r(), C29068Dmd.A00);
        c49412FrA0g.A01(Float.valueOf(btW.A00), AbstractC22355AkG.A0o(), C29069Dme.A00);
        AbstractC22355AkG.A1U(c49412FrA0g, btW, new Object[]{Boolean.valueOf(btW.A05), Boolean.valueOf(btW.A06), Boolean.valueOf(btW.A03), Boolean.valueOf(btW.A04)}, 25);
        return C0Es.A00;
    }

    public static Object A01(Object obj, C22399Akz c22399Akz) {
        C1OX c1ox = (C1OX) obj;
        C24750yX.A0G(c1ox, 0);
        C28410DZv c28410DZv = (C28410DZv) c22399Akz.A00;
        Context context = c28410DZv.A00;
        c1ox.A00(new C143926nz(c28410DZv.A01, c28410DZv.A02, c28410DZv.A04, c28410DZv.A0I, c28410DZv.A0R), new C22399Akz(c28410DZv, 37));
        FbUserSession fbUserSession = c28410DZv.A03;
        c1ox.A00(new C144056oC(fbUserSession, context), new C22399Akz(c28410DZv, 38));
        c1ox.A00(new C144206oR(), new C22399Akz(c28410DZv, 39));
        c1ox.A00(new C144166oN(fbUserSession, context), new C22399Akz(c28410DZv, 40));
        return C0Es.A00;
    }

    @NeverInline
    private final void A02(Uri uri) {
        C24750yX.A0G(uri, 0);
        C137236bs c137236bs = ((C1512972b) this.A00).A05;
        EditAttachmentEvent editAttachmentEvent = new EditAttachmentEvent();
        editAttachmentEvent.A00 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, editAttachmentEvent);
    }

    private final void A03(C30501Oc c30501Oc) {
        C24750yX.A0G(c30501Oc, 0);
        C28410DZv c28410DZv = (C28410DZv) this.A00;
        EnumC28021Bz enumC28021Bz = c28410DZv.A0M;
        HeterogeneousMap heterogeneousMap = c28410DZv.A0Q;
        C24750yX.A0G(heterogeneousMap, 2);
        C3UC c3uc = new C3UC();
        c3uc.A00 = enumC28021Bz;
        c3uc.A01 = heterogeneousMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30501Oc.A00(c3uc);
        C3UC c3uc2 = new C3UC();
        c3uc2.A00 = enumC28021Bz;
        c3uc2.A01 = heterogeneousMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30501Oc.A00(c3uc2);
        InterfaceC90574Ko interfaceC90574Ko = C30511Od.A00;
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(new C143946o1(c28410DZv.A0S));
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(new C143996o6(c28410DZv.A03, c28410DZv.A0H));
        AbstractC22360AkL.A1L(c30501Oc, interfaceC90574Ko);
        AbstractC22360AkL.A1L(c30501Oc, interfaceC90574Ko);
    }

    private final void A04(C30501Oc c30501Oc) {
        C24750yX.A0G(c30501Oc, 0);
        InterfaceC90574Ko interfaceC90574Ko = C30511Od.A00;
        c30501Oc.A00(interfaceC90574Ko);
        C28410DZv c28410DZv = (C28410DZv) this.A00;
        FbUserSession fbUserSession = c28410DZv.A03;
        ThreadKey threadKey = c28410DZv.A0H;
        C18P.A1I(fbUserSession, threadKey);
        C28401DZm c28401DZm = new C28401DZm();
        c28401DZm.A00 = fbUserSession;
        c28401DZm.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30501Oc.A00(c28401DZm);
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(new C87Q(fbUserSession, threadKey));
        AbstractC22360AkL.A1L(c30501Oc, interfaceC90574Ko);
        c30501Oc.A00(new C135086Ve(fbUserSession));
        C28397DZi c28397DZi = new C28397DZi();
        c28397DZi.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30501Oc.A00(c28397DZi);
    }

    private final void A05(C30501Oc c30501Oc) {
        C24750yX.A0G(c30501Oc, 0);
        FbUserSession fbUserSession = ((C28410DZv) this.A00).A03;
        c30501Oc.A00(new C144196oQ(fbUserSession));
        C24750yX.A0G(fbUserSession, 1);
        C28398DZj c28398DZj = new C28398DZj();
        c28398DZj.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30501Oc.A00(c28398DZj);
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03b6  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        View view;
        int iAeX;
        int iAeX2;
        Function0 function0;
        C4b5 c4b5A0F;
        Object obj2;
        View.OnClickListener onClickListener;
        QuickPerformanceLogger qPLInstance;
        C170877yM c170877yM;
        int i;
        C137236bs c137236bs;
        ComposerEvent removeAttachmentEvent;
        C30501Oc c30501OcA0f;
        InterfaceC90574Ko c144296oa;
        C30511Od c30511Od;
        FbUserSession fbUserSession;
        Context context;
        ThreadKey threadKey;
        switch (this.f879$t) {
            case 0:
                ((C2JG) this.A00).A03(new JYT(((JYT) obj).A00));
                return C0Es.A00;
            case 1:
                return A00(obj, this);
            case 2:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C22520Amy c22520Amy = (C22520Amy) this.A00;
                c49412Fr.A01(Boolean.valueOf(c22520Amy.A09), false, C29071Dmg.A00);
                c49412Fr.A01(Boolean.valueOf(c22520Amy.A08), false, C29072Dmh.A00);
                Float fValueOf = Float.valueOf(c22520Amy.A03);
                C29073Dmi c29073Dmi = C29073Dmi.A00;
                Float fValueOf2 = Float.valueOf(-1.0f);
                c49412Fr.A01(fValueOf, fValueOf2, c29073Dmi);
                c49412Fr.A01(Float.valueOf(c22520Amy.A04), fValueOf2, C29074Dmj.A00);
                c49412Fr.A01(Float.valueOf(c22520Amy.A01), fValueOf2, C29075Dmk.A00);
                c49412Fr.A01(Float.valueOf(c22520Amy.A02), fValueOf2, C29076Dml.A00);
                c49412Fr.A01(Integer.valueOf(c22520Amy.A07), 0, C29077Dmm.A00);
                c49412Fr.A01(Integer.valueOf(c22520Amy.A06), 0, C29078Dmn.A00);
                Float fValueOf3 = Float.valueOf(c22520Amy.A00);
                C29079Dmo c29079Dmo = C29079Dmo.A00;
                Float fValueOf4 = Float.valueOf(0.0f);
                c49412Fr.A01(fValueOf3, fValueOf4, c29079Dmo);
                c49412Fr.A01(Float.valueOf(c22520Amy.A05), fValueOf4, C29070Dmf.A00);
                return C0Es.A00;
            case 3:
                view = (View) obj;
                C24750yX.A0G(view, 0);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                C24750yX.A0K(layoutParams, AbstractC93724aA.A00(96));
                int iA00 = ((C46R) layoutParams).A00();
                C4A9 c4a9 = ((C52202Sz) this.A00).A0C;
                iAeX = c4a9.AeX(iA00);
                iAeX2 = c4a9.AeX(iA00);
                view.measure(iAeX, iAeX2);
                return C0Es.A00;
            case 4:
                boolean zA1U = AnonymousClass001.A1U(obj);
                JLE jle = new JLE();
                jle.A00 = zA1U;
                ((C89744Gn) this.A00).A00(jle);
                return C0Es.A00;
            case 5:
                Map mapA0y = AbstractC22355AkG.A0y(obj);
                mapA0y.put("event", "InvalidRecyclerViewState");
                mapA0y.put("message", String.valueOf(((Throwable) this.A00).getMessage()));
                return C0Es.A00;
            case 6:
                view = (View) obj;
                C24750yX.A0G(view, 0);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                C24750yX.A0K(layoutParams2, AbstractC93724aA.A00(96));
                int iA002 = ((C46R) layoutParams2).A00();
                JXF jxf = ((C37521HsG) this.A00).A00;
                if (jxf != null) {
                    JU9 ju9A00 = jxf.A00();
                    J8E j8e = (J8E) AbstractC12100Xa.A0a(ju9A00.A05, iA002);
                    if (j8e != null) {
                        long jA01 = AbstractC41815Jo8.A01(j8e, ju9A00, ju9A00.A02);
                        iAeX = AbstractC49512Gc.A03(jA01);
                        iAeX2 = AbstractC49512Gc.A02(jA01);
                        view.measure(iAeX, iAeX2);
                    }
                }
                return C0Es.A00;
            case 7:
                J8E j8e2 = (J8E) obj;
                C37560Hst c37560Hst = (C37560Hst) this.A00;
                C45251ym c45251ym = c37560Hst.A01;
                if (c45251ym == null) {
                    throw AnonymousClass001.A0P(C18M.A00(146));
                }
                View view2 = c45251ym.A00;
                if (view2 == null) {
                    throw AnonymousClass001.A0P(C18M.A00(305));
                }
                view2.setTranslationY(0.0f);
                if (j8e2 != null) {
                    C37560Hst.A00(AbstractC93734aB.A0B(c45251ym), view2, j8e2, c37560Hst);
                    if (C37560Hst.A03(view2, c37560Hst)) {
                        c45251ym.A0B(c45251ym.getWidth());
                        c45251ym.A0A();
                    }
                }
                return C0Es.A00;
            case 8:
            case 10:
            case 30:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 9:
                C40983JaD c40983JaD = (C40983JaD) this.A00;
                c40983JaD.A04();
                return new C58606TZe(c40983JaD, 4);
            case 11:
                function0 = ((C25081BqA) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 12:
            case 15:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                BTB btb = (BTB) this.A00;
                if (btb != null) {
                    obj2 = btb.A01;
                    onClickListener = (View.OnClickListener) obj2;
                    if (onClickListener != null) {
                        AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                    }
                }
                return C0Es.A00;
            case 13:
            case 14:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                BTP btp = (BTP) this.A00;
                if (btp != null) {
                    obj2 = btp.A00;
                    onClickListener = (View.OnClickListener) obj2;
                    if (onClickListener != null) {
                    }
                }
                return C0Es.A00;
            case 16:
                C25211BsO c25211BsO = (C25211BsO) this.A00;
                C33331bj c33331bj = C25211BsO.A03;
                C27211Cqg c27211Cqg = c25211BsO.A01.A00;
                C27740D2b c27740D2b = (C27740D2b) AbstractC272018e.A05(82909);
                C0M4 c0m4 = c27740D2b.A00.A00;
                InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) c0m4.get();
                C1DO c1do = C1DO.A0A;
                if (C18N.A0A(c1do, interfaceC90164Io, 36604550270557422L) <= 0 || !C18N.A1V(c1do, (InterfaceC90164Io) c0m4.get(), 36323075293925222L)) {
                    Context context2 = c27211Cqg.A00;
                    HXU.A00(context2);
                    qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                    if (qPLInstance != null) {
                        qPLInstance.markerStart(857808852);
                    }
                    if (C18N.A0A(c1do, (InterfaceC90164Io) c0m4.get(), 36604550270557422L) <= 0) {
                        CdsOpenScreenCallerDismissCallback cdsOpenScreenCallerDismissCallback = c27211Cqg.A02.A00;
                        C24750yX.A0G(cdsOpenScreenCallerDismissCallback, 1);
                        LG4 lg4A00 = L7U.A00(LG4.A0Y, LG4.A0a, LG4.A0b, EnumC44982LFw.A08, cdsOpenScreenCallerDismissCallback, EnumC39955Ixc.A02, C0RG.A0C, false, false, false);
                        Map mapA0y2 = AbstractC93754aD.A0y("entrypoint", AbstractC165597oP.A00(48), C18N.A17(AbstractC93724aA.A00(12), null));
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.putAll(mapA0y2);
                        BitSet bitSetA1D = AbstractC93734aB.A1D(0);
                        long jA00 = C27740D2b.A00(c27740D2b);
                        if (bitSetA1D.nextClearBit(0) < 0) {
                            throw AbstractC165607oQ.A0z();
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34576Gbn.A00);
                        }
                        new C48944Ndo(true, "com.bloks.www.fxcal.settings.FXAccountsCenterHomeScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 857801770, jA00, true).A01(context2, lg4A00, AbstractC40364JBh.A00(context2, null, true));
                    } else {
                        GPN.A01(context2, AbstractC44889LAi.A00(context2, c27211Cqg.A01), "APP_SETTINGS", null);
                    }
                } else {
                    AtomicBoolean atomicBoolean = c27211Cqg.A02.A01;
                    if (!atomicBoolean.get()) {
                        atomicBoolean.set(true);
                        Context context22 = c27211Cqg.A00;
                        HXU.A00(context22);
                        qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                        if (qPLInstance != null) {
                        }
                        if (C18N.A0A(c1do, (InterfaceC90164Io) c0m4.get(), 36604550270557422L) <= 0) {
                        }
                    }
                }
                return C0Es.A00;
            case 17:
                function0 = ((C25111Bqe) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 18:
            case 46:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 19:
            case 23:
                AbstractC167517se.A02(((C196459No) this.A00).A02, AbstractC22360AkL.A0j(obj));
                return C0Es.A00;
            case 20:
                C196459No c196459No = (C196459No) this.A00;
                C21049A0a c21049A0a = (C21049A0a) AbstractC272018e.A05(69491);
                ThreadKey threadKey2 = c196459No.A01;
                C21049A0a.A00(EnumC198489Zf.A0A, c21049A0a, Long.valueOf(threadKey2.A02), threadKey2.toString());
                return C0Es.A00;
            case 21:
            case 22:
                c170877yM = (C170877yM) obj;
                i = 0;
                C24750yX.A0G(c170877yM, 0);
                c137236bs = ((C196459No) this.A00).A02;
                removeAttachmentEvent = c170877yM.A01();
                C24750yX.A0G(c137236bs, i);
                AbstractC167517se.A02(c137236bs, removeAttachmentEvent);
                return C0Es.A00;
            case 24:
                Iterator it = AbstractC22355AkG.A0x(obj).iterator();
                while (it.hasNext()) {
                    AbstractC167517se.A02(((C1512972b) this.A00).A05, (ComposerEvent) it.next());
                }
                return C0Es.A00;
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            default:
                c170877yM = (C170877yM) obj;
                i = 0;
                C24750yX.A0G(c170877yM, 0);
                c137236bs = (C137236bs) this.A00;
                removeAttachmentEvent = c170877yM.A01();
                C24750yX.A0G(c137236bs, i);
                AbstractC167517se.A02(c137236bs, removeAttachmentEvent);
                return C0Es.A00;
            case 31:
                A02((Uri) obj);
                return C0Es.A00;
            case 32:
                Uri uri = (Uri) obj;
                C24750yX.A0G(uri, 0);
                c137236bs = ((C1512972b) this.A00).A05;
                removeAttachmentEvent = new RemoveAttachmentEvent(uri);
                AbstractC167517se.A02(c137236bs, removeAttachmentEvent);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return this.A00;
            case 34:
                c30501OcA0f = (C30501Oc) obj;
                C24750yX.A0G(c30501OcA0f, 0);
                c144296oa = C30511Od.A00;
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                C142626ll c142626ll = (C142626ll) this.A00;
                c30501OcA0f.A00(new C144066oD(c142626ll.A0n, c142626ll.A0q));
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c30501OcA0f = (C30501Oc) obj;
                C24750yX.A0G(c30501OcA0f, 0);
                c30511Od = C30511Od.A00;
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(c30511Od);
                C142626ll c142626ll2 = (C142626ll) this.A00;
                fbUserSession = c142626ll2.A0n;
                c30501OcA0f.A00(new C144176oO(fbUserSession));
                c30501OcA0f.A00(c30511Od);
                context = c142626ll2.A0k;
                threadKey = c142626ll2.A0q;
                c30501OcA0f.A00(new C144186oP(context, fbUserSession, threadKey));
                c30501OcA0f.A00(new C144196oQ(fbUserSession));
                c30501OcA0f.A00(c30511Od);
                c144296oa = new C144306ob(fbUserSession, threadKey);
                c30501OcA0f.A00(c144296oa);
                return C0Es.A00;
            case 36:
                c30501OcA0f = (C30501Oc) obj;
                C24750yX.A0G(c30501OcA0f, 0);
                C30511Od c30511Od2 = C30511Od.A00;
                c30501OcA0f.A00(c30511Od2);
                c30501OcA0f.A00(c30511Od2);
                C142626ll c142626ll3 = (C142626ll) this.A00;
                FbUserSession fbUserSession2 = c142626ll3.A0n;
                c30501OcA0f.A00(new C144226oT(fbUserSession2));
                c30501OcA0f.A00(new C144236oU(fbUserSession2));
                c30501OcA0f.A00(c30511Od2);
                ThreadKey threadKey3 = c142626ll3.A0q;
                c30501OcA0f.A00(new C144246oV(threadKey3));
                c30501OcA0f.A00(c30511Od2);
                c30501OcA0f.A00(c30511Od2);
                c30501OcA0f.A00(new C6VZ(fbUserSession2));
                c30501OcA0f.A00(c30511Od2);
                c30501OcA0f.A00(new C144256oW(fbUserSession2, threadKey3));
                c30501OcA0f.A00(new C144266oX(fbUserSession2));
                c30501OcA0f.A00(new C144276oY(fbUserSession2));
                c30501OcA0f.A00(c30511Od2);
                c30501OcA0f.A00(new C144286oZ(fbUserSession2, threadKey3));
                c30501OcA0f.A00(new C135086Ve(fbUserSession2));
                c144296oa = new C144296oa(fbUserSession2, threadKey3);
                c30501OcA0f.A00(c144296oa);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A03((C30501Oc) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c30501OcA0f = AbstractC22356AkH.A0f(obj);
                C30511Od c30511Od3 = C30511Od.A00;
                AbstractC22360AkL.A1L(c30501OcA0f, c30511Od3);
                AbstractC22360AkL.A1L(c30501OcA0f, c30511Od3);
                c144296oa = new C143966o3(((C28410DZv) this.A00).A0J);
                c30501OcA0f.A00(c144296oa);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A04((C30501Oc) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A05((C30501Oc) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A01(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c30501OcA0f = (C30501Oc) obj;
                C24750yX.A0G(c30501OcA0f, 0);
                c30511Od = C30511Od.A00;
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(c30511Od);
                C142616lk c142616lk = (C142616lk) this.A00;
                fbUserSession = c142616lk.A0r;
                context = c142616lk.A0o;
                threadKey = c142616lk.A0u;
                c30501OcA0f.A00(new C144186oP(context, fbUserSession, threadKey));
                c30501OcA0f.A00(new C144196oQ(fbUserSession));
                c30501OcA0f.A00(c30511Od);
                c144296oa = new C144306ob(fbUserSession, threadKey);
                c30501OcA0f.A00(c144296oa);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c30501OcA0f = (C30501Oc) obj;
                C24750yX.A0G(c30501OcA0f, 0);
                C30511Od c30511Od4 = C30511Od.A00;
                c30501OcA0f.A00(c30511Od4);
                c30501OcA0f.A00(c30511Od4);
                C142616lk c142616lk2 = (C142616lk) this.A00;
                ThreadKey threadKey4 = c142616lk2.A0u;
                c30501OcA0f.A00(new C144246oV(threadKey4));
                FbUserSession fbUserSession3 = c142616lk2.A0r;
                c30501OcA0f.A00(new C144286oZ(fbUserSession3, threadKey4));
                c30501OcA0f.A00(new C144256oW(fbUserSession3, threadKey4));
                c30501OcA0f.A00(new C144266oX(fbUserSession3));
                c30501OcA0f.A00(new C144276oY(fbUserSession3));
                c30501OcA0f.A00(c30511Od4);
                c30501OcA0f.A00(new C87Q(fbUserSession3, threadKey4));
                c30501OcA0f.A00(c30511Od4);
                c30501OcA0f.A00(new C135086Ve(fbUserSession3));
                c144296oa = new C144296oa(fbUserSession3, threadKey4);
                c30501OcA0f.A00(c144296oa);
                return C0Es.A00;
            case 44:
                c30501OcA0f = (C30501Oc) obj;
                C24750yX.A0G(c30501OcA0f, 0);
                c144296oa = C30511Od.A00;
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                C142616lk c142616lk3 = (C142616lk) this.A00;
                FbUserSession fbUserSession4 = c142616lk3.A0r;
                ThreadKey threadKey5 = c142616lk3.A0u;
                c30501OcA0f.A00(new C144066oD(fbUserSession4, threadKey5));
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(new C87R(threadKey5));
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                c30501OcA0f.A00(c144296oa);
                return C0Es.A00;
            case 45:
                ((C171297z7) this.A00).A03.set(AnonymousClass001.A1U(obj) ? new Date().getTime() : 0L);
                return C0Es.A00;
            case 47:
                function0 = ((C9M8) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function0 = ((C9KD) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 49:
                function0 = ((C24456Bg5) this.A00).A02.A01;
                function0.invoke();
                return C0Es.A00;
        }
    }
}
