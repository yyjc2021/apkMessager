package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.format.DateUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.AddToGalleryItemEvent;
import com.facebook.xapp.messaging.composer.gallery.event.HdSelectionChangedEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ShowAlbumsEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryAddToAlbumLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryDidSendLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryLoadingLoggingEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Amf */
/* loaded from: classes6.dex */
public final class C22501Amf extends AbstractC63432tz {
    public static final CallerContext A0j = CallerContext.A0B("MultipickerGalleryPluginComponent");
    public static final InterfaceC89594Fw A0k;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C0X0 A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;
    public C89744Gn A07;
    public C52052Sj A08;
    public C52052Sj A09;
    public C52052Sj A0A;
    public C52052Sj A0B;
    public C52052Sj A0C;
    public C52052Sj A0D;
    public C52052Sj A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C57162hE A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C22423AlN A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C22423AlN A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C22423AlN A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142446lT A0K;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142466lV A0L;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142496lY A0M;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30108E8u A0N;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30111E8x A0O;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C146356sR A0P;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB8 A0Q;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB8 A0R;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142506lZ A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public E99 A0T;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0U;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function0 A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0a;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0b;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0c;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0d;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0e;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0f;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0g;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0h;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0i;

    static {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.0f);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        A0k = new C2S0(decelerateInterpolator, 600);
    }

    public C22501Amf() {
        super("MultipickerGalleryPluginComponent");
        this.A00 = -1;
        this.A01 = -16777216;
        this.A02 = -10131348;
    }

    public static final C26T A05(C41681s6 c41681s6, int i, int i2, @Prop FbUserSession fbUserSession, @Prop C142506lZ c142506lZ, @Prop(resType = EnumC680238d.COLOR) int i3, @Prop C57162hE c57162hE, @Prop String str, @Prop C142496lY c142496lY, @Prop EB8 eb8, @Prop MigColorScheme migColorScheme, @Prop boolean z, @Prop(optional = true) boolean z2, @Prop(optional = true) boolean z3, @Prop(optional = true) int i4, @Prop(optional = true, resType = EnumC680238d.COLOR) int i5, @Prop(optional = true) AbstractC89334Eq abstractC89334Eq, @Prop(optional = true) boolean z4, @Prop(optional = true) Function0 function0, @Prop(optional = true) InterfaceC44603KzN interfaceC44603KzN, @Prop(optional = true) boolean z5, @Prop(optional = true) Function1 function1, @Prop(optional = true) boolean z6, @Prop(optional = true) boolean z7, @Prop(optional = true) boolean z8, @Prop(optional = true) boolean z9, @Prop(optional = true) boolean z10, C22423AlN c22423AlN, C22423AlN c22423AlN2, C22423AlN c22423AlN3, boolean z11, EB8 eb82, boolean z12) {
        C22516Amu c22516AmuA2N;
        AbstractC22360AkL.A1O(fbUserSession, c142506lZ);
        C24750yX.A0G(c57162hE, 6);
        AbstractC22362AkN.A1U(str, c142496lY, eb8);
        C24750yX.A0G(migColorScheme, 10);
        C24750yX.A0G(function0, 18);
        C24750yX.A0G(c22423AlN, 27);
        C24750yX.A0G(c22423AlN2, 28);
        C24750yX.A0G(c22423AlN3, 29);
        boolean zA1X = C18N.A1X(C1CO.A0B(eb82, 31), 36323023757332236L);
        C25432BwW c25432BwW = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass271 anonymousClass271A0S = null;
        if (z4) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0L();
            anonymousClass271A0S = AbstractC22352AkD.A0S(new C24921Bna(null, function0, i4), anonymousClass273A01);
        }
        c26uA01.A2P(anonymousClass271A0S);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A15(i4);
        anonymousClass273A012.A0q(100.0f);
        anonymousClass273A012.A0b(100.0f);
        C89744Gn c89744GnA0E = c41681s6.A0E(C22501Amf.class, "MultipickerGalleryPluginComponent", -507667891);
        C89744Gn c89744GnA0D = c41681s6.A0D(C22501Amf.class, "MultipickerGalleryPluginComponent", -715145519);
        C59F c59f = new C59F();
        int size = View.MeasureSpec.getSize(i) / AbstractC22356AkH.A01(c41681s6, AbstractC165617oR.A08(c41681s6, 2132344937));
        if (size <= 0) {
            size = 3;
        }
        c59f.A01 = size;
        C59H c59hACS = c59f.ACS();
        C89744Gn c89744GnA0D2 = c41681s6.A0D(C22501Amf.class, "MultipickerGalleryPluginComponent", -1182407184);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 100.0f, 0);
        Integer num = C0RG.A00;
        C29X c29xA0b = AbstractC22362AkN.A0b(C61692qy.A01(C61692qy.A01(C61672qw.A00(c29xA00, num, 100.0f, 0), num, AbstractC165607oQ.A0f(i4), 2), C0RG.A08, "COMPOSER_GALLERY", 2), z11 ? EnumC49692Gu.A05 : EnumC49692Gu.A06, C0RG.A0j, 0);
        C89744Gn c89744GnA0G = c41681s6.A0G(C22501Amf.class, "MultipickerGalleryPluginComponent", AbstractC93744aC.A1a(false), 1758195938);
        C59H c59h = C22515Amt.A0H;
        C22515Amt c22515Amt = new C22515Amt(abstractC89334Eq, fbUserSession, c89744GnA0E, c89744GnA0D2, c89744GnA0D, c89744GnA0G, c29xA0b, c59hACS, c142496lY, eb82, c142506lZ, Integer.valueOf(i3), z3, z5, z2, z10);
        AbstractC138016dJ.A01(c22515Amt, str);
        anonymousClass273A012.A2P(c22515Amt);
        if (z7) {
            c22516AmuA2N = null;
        } else {
            C22517Amv c22517Amv = new C22517Amv(c41681s6, new C22516Amu());
            C22516Amu c22516Amu = c22517Amv.A01;
            c22516Amu.A01 = fbUserSession;
            BitSet bitSet = c22517Amv.A02;
            bitSet.set(0);
            c22517Amv.A1m(c57162hE);
            c22516Amu.A03 = c41681s6.A0E(C22501Amf.class, "MultipickerGalleryPluginComponent", 1561354075);
            c22516Amu.A04 = c41681s6.A0E(C22501Amf.class, "MultipickerGalleryPluginComponent", 2111929177);
            c22516Amu.A02 = c41681s6.A0E(C22501Amf.class, "MultipickerGalleryPluginComponent", 2036691503);
            c22516Amu.A05 = c41681s6.A0E(C22501Amf.class, "MultipickerGalleryPluginComponent", -547606121);
            c22516Amu.A0C = z12;
            bitSet.set(2);
            c22516Amu.A0E = z;
            bitSet.set(8);
            c22516Amu.A0B = c142506lZ;
            bitSet.set(1);
            c22516Amu.A09 = c22423AlN;
            bitSet.set(4);
            c22516Amu.A08 = c22423AlN2;
            bitSet.set(3);
            c22516Amu.A0A = c22423AlN3;
            bitSet.set(5);
            c22517Amv.A0R();
            c22516Amu.A00 = i3;
            bitSet.set(9);
            c22516Amu.A07 = migColorScheme;
            bitSet.set(6);
            c22516Amu.A0D = zA1X;
            bitSet.set(7);
            if (zA1X) {
                c22517Amv.A15(i4);
                c22517Amv.A23(AnonymousClass277.BOTTOM, 0);
            } else {
                c22517Amv.A23(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f190014);
            }
            c22516AmuA2N = c22517Amv.A2N();
        }
        anonymousClass273A012.A2P(c22516AmuA2N);
        if (z11) {
            C25432BwW c25432BwW2 = new C25432BwW();
            C24037BYk c24037BYk = new C24037BYk(c25432BwW2, c41681s6, 0, 0);
            c24037BYk.A03 = new String[]{"albumSelectedEventHandler", "fbUserSession", "migColorScheme"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            c24037BYk.A02 = bitSetA1D;
            c24037BYk.A01 = c25432BwW2;
            c24037BYk.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25432BwW2.A01 = fbUserSession;
            bitSetA1D.set(1);
            C89744Gn c89744GnA0E2 = c41681s6.A0E(C22501Amf.class, "MultipickerGalleryPluginComponent", -490284405);
            C25432BwW c25432BwW3 = c24037BYk.A01;
            c25432BwW3.A05 = c89744GnA0E2;
            c24037BYk.A02.set(0);
            c25432BwW3.A08 = eb8;
            c24037BYk.A15(i4);
            c24037BYk.A0b(100.0f);
            c24037BYk.A29("ALBUM_LIST_COMPONENT_KEY");
            c24037BYk.A0q(100.0f);
            c24037BYk.A0R();
            C89744Gn c89744GnA0D3 = c41681s6.A0D(C22501Amf.class, "MultipickerGalleryPluginComponent", 1443438312);
            C25432BwW c25432BwW4 = c24037BYk.A01;
            c25432BwW4.A06 = c89744GnA0D3;
            c24037BYk.A2C("ALBUM_LIST_TRANSITION_KEY");
            c25432BwW4.A07 = migColorScheme;
            BitSet bitSet2 = c24037BYk.A02;
            bitSet2.set(2);
            AbstractC88894Cm.A03(bitSet2, c24037BYk.A03);
            c24037BYk.A0D();
            c25432BwW = c24037BYk.A01;
        }
        AbstractC22355AkG.A1D(c26uA01, c25432BwW, anonymousClass273A012);
        return c26uA01.A00;
    }

    public static C89744Gn A06(C41681s6 c41681s6) {
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null) {
            return null;
        }
        return ((C22501Amf) c1gb).A07;
    }

    public static C24051BYy A07(C41681s6 c41681s6) {
        C22501Amf c22501Amf = new C22501Amf();
        C24051BYy c24051BYy = new C24051BYy(c22501Amf, c41681s6, 0, 0);
        c24051BYy.A03 = new String[]{"albumCursorParams", "albumSelectionProxy", "buttonContainerHandle", "collapseDelegate", "defaultCursorParams", "eligibilityDecider", "fbUserSession", "galleryComponentKey", "galleryService", "galleryServiceUpdateProxy", "migColorScheme", "photoSelectionChangedProxy", "showViewOnceToggle", "tintColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(14);
        c24051BYy.A02 = bitSetA1D;
        c24051BYy.A01 = c22501Amf;
        c24051BYy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24051BYy;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(C41681s6 c41681s6, InterfaceC30111E8x interfaceC30111E8x, C146356sR c146356sR, C142506lZ c142506lZ, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        String strA00;
        String str;
        String str2;
        ImmutableList immutableListA0d = C18N.A0d(c142506lZ.A03());
        Integer numA0t = AbstractC22354AkF.A0t(z4 ? 1 : 0);
        if (c146356sR != null) {
            z5 = c146356sR.getText().length() > 0;
        }
        if (immutableListA0d.isEmpty()) {
            return;
        }
        if (function1 != null) {
            AbstractC165617oR.A1Z(function1, z3);
        }
        c142506lZ.A04();
        interfaceC30111E8x.AGj();
        C89744Gn c89744GnA06 = A06(c41681s6);
        if (c89744GnA06 != null) {
            if (immutableListA0d.size() > 1) {
                strA00 = AbstractC36434HSp.A00(123);
            } else if (immutableListA0d.isEmpty()) {
                strA00 = XplatRemoteAsset.UNKNOWN;
            } else {
                GalleryMediaItem galleryMediaItem = (GalleryMediaItem) AbstractC12100Xa.A0V(immutableListA0d);
                if (galleryMediaItem == null || (str2 = galleryMediaItem.A09) == null) {
                    GalleryMediaItem galleryMediaItem2 = (GalleryMediaItem) AbstractC12100Xa.A0V(immutableListA0d);
                    if (galleryMediaItem2 == null || (str = galleryMediaItem2.A09) == null) {
                        strA00 = "photo";
                    } else {
                        strA00 = "gif";
                        if (!AbstractC22354AkF.A1a(str, "gif")) {
                        }
                    }
                } else {
                    strA00 = "video";
                    if (!AbstractC22354AkF.A1a(str2, "video")) {
                    }
                }
            }
            GalleryDidSendLoggingEvent galleryDidSendLoggingEvent = new GalleryDidSendLoggingEvent();
            galleryDidSendLoggingEvent.A01 = z3;
            galleryDidSendLoggingEvent.A00 = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C170877yM.A00(c89744GnA06, galleryDidSendLoggingEvent);
            C24750yX.A0G(numA0t, 4);
            AnonymousClass776 anonymousClass776 = new AnonymousClass776();
            anonymousClass776.A02 = "SendGalleryItemsEvent";
            anonymousClass776.A00 = immutableListA0d;
            anonymousClass776.A04 = z3;
            anonymousClass776.A01 = numA0t;
            anonymousClass776.A03 = z;
            anonymousClass776.A06 = z2;
            anonymousClass776.A05 = z5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C170877yM.A00(c89744GnA06, anonymousClass776);
        }
    }

    public static void A09(C41681s6 c41681s6, boolean z) {
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(Boolean.valueOf(z)), "updateState:MultipickerGalleryPluginComponent.onUpdateAlbumListVisibilityState");
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C25583Byx c25583Byx = (C25583Byx) C1GB.A01(c41681s6).A00();
        FbUserSession fbUserSession = this.A06;
        C142506lZ c142506lZ = this.A0S;
        int i3 = this.A03;
        C57162hE c57162hE = this.A0F;
        String str = this.A0U;
        C142496lY c142496lY = this.A0M;
        EB8 eb8 = this.A0Q;
        MigColorScheme migColorScheme = this.A0G;
        boolean z = this.A0h;
        boolean z2 = this.A0Z;
        boolean z3 = this.A0Y;
        int i4 = this.A00;
        int i5 = this.A01;
        AbstractC89334Eq abstractC89334Eq = this.A05;
        boolean z4 = this.A0f;
        Function0 function0 = this.A0V;
        boolean z5 = this.A0a;
        Function1 function1 = this.A0W;
        boolean z6 = this.A0e;
        boolean z7 = this.A0X;
        boolean z8 = this.A0c;
        boolean z9 = this.A0i;
        boolean z10 = this.A0b;
        String strA0O = c41681s6.A0O();
        C22512Amq c22512Amq = new C22512Amq(this.A0I, strA0O);
        C22423AlN c125535vX = (C22423AlN) c41681s6.A0N(c22512Amq, strA0O, 0);
        if (c125535vX == null) {
            c125535vX = this.A0I;
            if (c125535vX == null) {
                c125535vX = new C125535vX(new Function1[0]);
            }
            c41681s6.A0U(c22512Amq, c125535vX, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        C22513Amr c22513Amr = new C22513Amr(this.A0H, strA0O2);
        C22423AlN c125575vc = (C22423AlN) c41681s6.A0N(c22513Amr, strA0O2, 1);
        if (c125575vc == null) {
            c125575vc = this.A0H;
            if (c125575vc == null) {
                c125575vc = new C125575vc(C5va.A00);
            }
            c41681s6.A0U(c22513Amr, c125575vc, strA0O2, 1);
        }
        String strA0O3 = c41681s6.A0O();
        C22514Ams c22514Ams = new C22514Ams(this.A0J, strA0O3);
        C22423AlN c125585vd = (C22423AlN) c41681s6.A0N(c22514Ams, strA0O3, 2);
        if (c125585vd == null) {
            c125585vd = this.A0J;
            if (c125585vd == null) {
                c125585vd = new C125585vd((Function1[]) Arrays.copyOf(new Function1[0], 0));
            }
            c41681s6.A0U(c22514Ams, c125585vd, strA0O3, 2);
        }
        return A05(c41681s6, i, i2, fbUserSession, c142506lZ, i3, c57162hE, str, c142496lY, eb8, migColorScheme, z, z2, z3, i4, i5, abstractC89334Eq, z4, function0, null, z5, function1, z6, z7, z8, z9, z10, c125535vX, c125575vc, c125585vd, c25583Byx.A04, c25583Byx.A00, c25583Byx.A03);
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "ALBUM_LIST_TRANSITION_KEY");
        c51932RwA0L.A02 = A0k;
        Context contextA00 = C41681s6.A00(c41681s6);
        c51932RwA0L.A01(AbstractC1732086v.A00(contextA00));
        c51932RwA0L.A02(AbstractC1732086v.A00(contextA00));
        return c51932RwA0L;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        C22531AnA c22531AnA;
        C89744Gn c89744GnA06;
        int size;
        C89744Gn c89744GnA062;
        ComposerEvent composerEventA00;
        switch (c89744Gn.A01) {
            case -1182407184:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                GalleryMediaItem galleryMediaItem = ((C27068CoL) obj).A00;
                C22501Amf c22501Amf = (C22501Amf) c4aq;
                FbUserSession fbUserSession = c22501Amf.A06;
                MigColorScheme migColorScheme = c22501Amf.A0G;
                int i = c22501Amf.A03;
                boolean z = c22501Amf.A0g;
                boolean z2 = c22501Amf.A0d;
                AbstractC93764aE.A13(c41681s6, fbUserSession, migColorScheme);
                C24750yX.A0G(galleryMediaItem, 8);
                Integer numAul = galleryMediaItem.Aul();
                if (numAul != C0RG.A0C) {
                    if (numAul != C0RG.A01) {
                        CallerContext callerContext = A0j;
                        Integer numValueOf = Integer.valueOf(C01882._name_removed__res_0x7f19001e);
                        EEO eeo = new EEO();
                        eeo.A00 = callerContext;
                        eeo.A01 = galleryMediaItem;
                        eeo.A02 = numValueOf;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        long j = galleryMediaItem.A04;
                        String elapsedTime = j != 0 ? DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j)) : null;
                        C22531AnA c22531AnA2 = new C22531AnA();
                        c22531AnA2.A03 = fbUserSession;
                        c22531AnA2.A01 = i;
                        c22531AnA2.A02 = -1;
                        c22531AnA2.A00 = C01882._name_removed__res_0x7f19001e;
                        c22531AnA2.A04 = eeo;
                        c22531AnA2.A05 = galleryMediaItem;
                        c22531AnA2.A06 = elapsedTime;
                        c22531AnA = c22531AnA2;
                        break;
                    } else {
                        C24092BaD c24092BaD = new C24092BaD();
                        c24092BaD.A00 = fbUserSession;
                        c22531AnA = c24092BaD;
                        break;
                    }
                } else {
                    C24445Bfu c24445Bfu = new C24445Bfu();
                    c24445Bfu.A00 = fbUserSession;
                    c24445Bfu.A01 = migColorScheme;
                    c24445Bfu.A03 = z;
                    c24445Bfu.A02 = z2;
                    c22531AnA = c24445Bfu;
                    break;
                }
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -715145519:
                C1289465r c1289465r = (C1289465r) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                Integer num = c1289465r.A00;
                Throwable th = c1289465r.A01;
                C25583Byx c25583Byx = (C25583Byx) C1GB.A01(c41681s62).A00();
                C142506lZ c142506lZ = ((C22501Amf) c4aq2).A0S;
                AtomicBoolean atomicBoolean = c25583Byx.A01;
                boolean zA0Q = C24750yX.A0Q(0, c41681s62, c142506lZ);
                C18O.A1N(num, 3, atomicBoolean);
                Integer num2 = C0RG.A00;
                if (num != num2) {
                    Integer num3 = C0RG.A01;
                    boolean zA1W = C18O.A1W(num, num3);
                    if (zA1W != atomicBoolean.getAndSet(zA1W) && (c89744GnA06 = A06(c41681s62)) != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue != 0 && iIntValue != zA0Q) {
                            if (iIntValue == 2) {
                                num2 = num3;
                            } else {
                                if (iIntValue != 3) {
                                    throw C18N.A16();
                                }
                                num2 = C0RG.A0C;
                            }
                        }
                        if (num2 == num3) {
                            synchronized (c142506lZ) {
                                size = c142506lZ.A01.size();
                            }
                        } else {
                            size = -1;
                        }
                        C24750yX.A0G(num2, zA0Q ? 1 : 0);
                        GalleryLoadingLoggingEvent galleryLoadingLoggingEvent = new GalleryLoadingLoggingEvent();
                        galleryLoadingLoggingEvent.A01 = num2;
                        galleryLoadingLoggingEvent.A02 = th;
                        galleryLoadingLoggingEvent.A00 = size;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C170877yM.A00(c89744GnA06, galleryLoadingLoggingEvent);
                        return null;
                    }
                }
                return null;
            case -547606121:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                View view = ((C4b5) obj).A00;
                C22501Amf c22501Amf2 = (C22501Amf) c4aq3;
                C25583Byx c25583Byx2 = (C25583Byx) C1GB.A01(c41681s63).A00();
                FbUserSession fbUserSession2 = c22501Amf2.A06;
                C0X0 c0x0 = c22501Amf2.A04;
                E99 e99 = c22501Amf2.A0T;
                boolean z3 = c25583Byx2.A03;
                C24750yX.A0I(c41681s63, fbUserSession2);
                C24750yX.A0G(view, 4);
                boolean z4 = !z3;
                if (c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(z4), 3), "updateState:MultipickerGalleryPluginComponent.onViewOncePrototypeSelectionStateChanged");
                }
                D4C.A00.A00(C41681s6.A00(c41681s63), view, c0x0, fbUserSession2, e99, z4);
                return null;
            case -507667891:
                C27202CqX c27202CqX = (C27202CqX) obj;
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                GalleryMediaItem galleryMediaItem2 = c27202CqX.A01;
                int i2 = c27202CqX.A00;
                C22501Amf c22501Amf3 = (C22501Amf) c4aq4;
                C25583Byx c25583Byx3 = (C25583Byx) C1GB.A01(c41681s64).A00();
                FbUserSession fbUserSession3 = c22501Amf3.A06;
                C142506lZ c142506lZ2 = c22501Amf3.A0S;
                C142466lV c142466lV = c22501Amf3.A0L;
                InterfaceC30111E8x interfaceC30111E8x = c22501Amf3.A0O;
                InterfaceC30108E8u interfaceC30108E8u = c22501Amf3.A0N;
                MigColorScheme migColorScheme2 = c22501Amf3.A0G;
                boolean z5 = c22501Amf3.A0g;
                boolean z6 = c25583Byx3.A02;
                boolean z7 = c25583Byx3.A03;
                boolean zA0V = C24750yX.A0V(c41681s64, fbUserSession3);
                AbstractC22363AkO.A1V(c142506lZ2, c142466lV, interfaceC30111E8x, interfaceC30108E8u, migColorScheme2);
                C24750yX.A0G(galleryMediaItem2, 10);
                Integer numAul2 = galleryMediaItem2.Aul();
                if (numAul2 == C0RG.A0C) {
                    c89744GnA062 = A06(c41681s64);
                    if (c89744GnA062 != null) {
                        composerEventA00 = new ActivateCameraEvent(z5);
                        C170877yM.A00(c89744GnA062, composerEventA00);
                        return null;
                    }
                    return null;
                }
                if (numAul2 == C0RG.A01) {
                    c89744GnA062 = A06(c41681s64);
                    if (c89744GnA062 != null) {
                        composerEventA00 = AbstractC26581Cg6.A00(CKZ.A07, null);
                        C170877yM.A00(c89744GnA062, composerEventA00);
                        return null;
                    }
                    return null;
                }
                C03b c03bA01 = AnonymousClass016.A01(new C187248rS(fbUserSession3, zA0V ? 1 : 0));
                if (galleryMediaItem2.A0B || c142506lZ2.A03().size() < 20 || AnonymousClass001.A01(c03bA01.getValue()) <= 0 || c142506lZ2.A03().size() < AnonymousClass001.A01(c03bA01.getValue())) {
                    interfaceC30108E8u.AEt(C41681s6.A00(c41681s64), fbUserSession3, new DYU(c41681s64, c142466lV, interfaceC30111E8x, galleryMediaItem2, c142506lZ2, i2, z6, z7), galleryMediaItem2);
                    return null;
                }
                int iA01 = AnonymousClass001.A01(c03bA01.getValue());
                AbstractC272018e.A05(68401);
                Context contextA00 = C41681s6.A00(c41681s64);
                C23061AwO c23061AwO = new C23061AwO(contextA00, migColorScheme2);
                c23061AwO.A0M(2132034636);
                c23061AwO.A0J(C18O.A0f(contextA00, Integer.valueOf(iA01), 2132034635));
                c23061AwO.A09(null);
                c23061AwO.A0K(false);
                c23061AwO.A03();
                return null;
            case -490284405:
                C1GF c1gf5 = c89744Gn.A00;
                C4AQ c4aq5 = c1gf5.A01;
                C41681s6 c41681s65 = c1gf5.A00;
                GDY gdy = ((CoH) obj).A00;
                C22501Amf c22501Amf4 = (C22501Amf) c4aq5;
                C142446lT c142446lT = c22501Amf4.A0K;
                EB8 eb8 = c22501Amf4.A0R;
                C24750yX.A0G(c41681s65, 0);
                C18Q.A0W(c142446lT, eb8, gdy);
                c142446lT.A00.A00(new CoH(), new Object[]{gdy});
                ImmutableList immutableList = gdy.A02;
                if (!immutableList.isEmpty()) {
                    C28444Dap c28444Dap = new C28444Dap(AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AbstractC10760Rg.A0Z(Build.VERSION.SDK_INT >= 29 ? C18M.A00(164) : "parent", " in ("), ")", immutableList, null, -1));
                    C28445Daq c28445Daq = new C28445Daq();
                    c28445Daq.A01 = eb8;
                    c28445Daq.A00 = c28444Dap;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    eb8 = c28445Daq;
                }
                if (c41681s65.A02 != null) {
                    c41681s65.A0S(AbstractC165627oS.A0W(eb8, 1), "updateState:MultipickerGalleryPluginComponent.onUpdateCursorParams");
                }
                A09(c41681s65, false);
                return null;
            case 1443438312:
                C1GF c1gf6 = c89744Gn.A00;
                C4AQ c4aq6 = c1gf6.A01;
                C41681s6 c41681s66 = c1gf6.A00;
                GDY gdy2 = ((CoI) obj).A00;
                C22501Amf c22501Amf5 = (C22501Amf) c4aq6;
                FbUserSession fbUserSession4 = c22501Amf5.A06;
                MigColorScheme migColorScheme3 = c22501Amf5.A0G;
                AbstractC93764aE.A13(c41681s66, fbUserSession4, migColorScheme3);
                if (!C18N.A1X(AbstractC93734aB.A0o(gdy2, 5), 72340920145746073L)) {
                    Resources resourcesA09 = AbstractC165607oQ.A09(c41681s66);
                    int dimensionPixelSize = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
                    int dimensionPixelSize2 = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                    C31965EwV c31965EwV = new C31965EwV();
                    c31965EwV.A02 = fbUserSession4;
                    c31965EwV.A04 = gdy2;
                    c31965EwV.A03 = migColorScheme3;
                    c31965EwV.A00 = dimensionPixelSize;
                    c31965EwV.A01 = dimensionPixelSize2;
                    c22531AnA = c31965EwV;
                    break;
                } else {
                    C31960EwQ c31960EwQ = new C31960EwQ();
                    c31960EwQ.A00 = fbUserSession4;
                    c31960EwQ.A02 = gdy2;
                    c31960EwQ.A01 = migColorScheme3;
                    c22531AnA = c31960EwQ;
                    break;
                }
            case 1561354075:
                C1GF c1gf7 = c89744Gn.A00;
                C4AQ c4aq7 = c1gf7.A01;
                C41681s6 c41681s67 = c1gf7.A00;
                C22501Amf c22501Amf6 = (C22501Amf) c4aq7;
                C25583Byx c25583Byx4 = (C25583Byx) C1GB.A01(c41681s67).A00();
                C142506lZ c142506lZ3 = c22501Amf6.A0S;
                C142466lV c142466lV2 = c22501Amf6.A0L;
                InterfaceC30111E8x interfaceC30111E8x2 = c22501Amf6.A0O;
                boolean z8 = c25583Byx4.A02;
                boolean z9 = c25583Byx4.A03;
                C24750yX.A0G(c41681s67, 0);
                AbstractC93764aE.A0j(1, c142506lZ3, c142466lV2, interfaceC30111E8x2);
                Collection collectionA03 = c142506lZ3.A03();
                if (collectionA03.size() == 1) {
                    GalleryMediaItem galleryMediaItem3 = (GalleryMediaItem) collectionA03.iterator().next();
                    C89744Gn c89744GnA063 = A06(c41681s67);
                    if (c89744GnA063 != null) {
                        C170877yM.A00(c89744GnA063, AbstractC22363AkO.A0b(galleryMediaItem3, null, z8, z9));
                    }
                    interfaceC30111E8x2.AGj();
                    c142506lZ3.A04();
                    return null;
                }
                return null;
            case 1758195938:
                C41681s6 c41681s68 = c89744Gn.A00.A00;
                boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
                C24750yX.A0G(c41681s68, 0);
                C89744Gn c89744GnA064 = A06(c41681s68);
                if (c89744GnA064 != null) {
                    C170877yM.A00(c89744GnA064, new ActivateCameraEvent(zA1b));
                    return null;
                }
                return null;
            case 2036691503:
                C1GF c1gf8 = c89744Gn.A00;
                C4AQ c4aq8 = c1gf8.A01;
                C41681s6 c41681s69 = c1gf8.A00;
                C142506lZ c142506lZ4 = ((C22501Amf) c4aq8).A0S;
                C24750yX.A0I(c41681s69, c142506lZ4);
                ImmutableList immutableListA0d = C18N.A0d(c142506lZ4.A03());
                if (immutableListA0d.size() >= 2) {
                    c142506lZ4.A04();
                    C89744Gn c89744GnA065 = A06(c41681s69);
                    if (c89744GnA065 != null) {
                        C170877yM.A00(c89744GnA065, GalleryAddToAlbumLoggingEvent.A00);
                        AddToGalleryItemEvent addToGalleryItemEvent = new AddToGalleryItemEvent();
                        addToGalleryItemEvent.A01 = "AddToGalleryItemEvent";
                        addToGalleryItemEvent.A00 = immutableListA0d;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C170877yM.A00(c89744GnA065, addToGalleryItemEvent);
                        return null;
                    }
                }
                return null;
            case 2111929177:
                C1GF c1gf9 = c89744Gn.A00;
                C4AQ c4aq9 = c1gf9.A01;
                C41681s6 c41681s610 = c1gf9.A00;
                C22501Amf c22501Amf7 = (C22501Amf) c4aq9;
                C25583Byx c25583Byx5 = (C25583Byx) C1GB.A01(c41681s610).A00();
                C142506lZ c142506lZ5 = c22501Amf7.A0S;
                InterfaceC30111E8x interfaceC30111E8x3 = c22501Amf7.A0O;
                Function1 function1 = c22501Amf7.A0W;
                boolean z10 = c22501Amf7.A0c;
                boolean z11 = c22501Amf7.A0i;
                C146356sR c146356sR = c22501Amf7.A0P;
                boolean z12 = c25583Byx5.A02;
                boolean z13 = c25583Byx5.A03;
                AbstractC93764aE.A13(c41681s610, c142506lZ5, interfaceC30111E8x3);
                A08(c41681s610, interfaceC30111E8x3, c146356sR, c142506lZ5, function1, z10, z11, z12, z13);
                return null;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22531AnA;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25583Byx();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c6  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        boolean z;
        C52052Sj eventTrigger;
        C52052Sj eventTrigger2;
        switch (c52052Sj.A02) {
            case -2126671081:
                C41681s6 c41681s6 = c52052Sj.A00;
                C22501Amf c22501Amf = (C22501Amf) c52052Sj.A01;
                C142506lZ c142506lZ = c22501Amf.A0S;
                InterfaceC30111E8x interfaceC30111E8x = c22501Amf.A0O;
                Function1 function1 = c22501Amf.A0W;
                boolean z2 = c22501Amf.A0c;
                boolean z3 = c22501Amf.A0i;
                C146356sR c146356sR = c22501Amf.A0P;
                boolean z4 = ((C25583Byx) C1GB.A01(c41681s6).A00()).A02;
                boolean z5 = ((C25583Byx) C1GB.A01(c41681s6).A00()).A03;
                AbstractC93764aE.A13(c41681s6, c142506lZ, interfaceC30111E8x);
                A08(c41681s6, interfaceC30111E8x, c146356sR, c142506lZ, function1, z2, z3, z4, z5);
                return null;
            case -92595102:
                C41681s6 c41681s62 = c52052Sj.A00;
                boolean z6 = ((C27067CoK) obj).A00;
                if (AbstractC22356AkH.A0M(c41681s62) != null) {
                    c41681s62.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(z6), 2), "updateState:MultipickerGalleryPluginComponent.onHdMediaSelectionStateChanged");
                }
                C89744Gn c89744GnA06 = A06(c41681s62);
                if (c89744GnA06 != null) {
                    HdSelectionChangedEvent hdSelectionChangedEvent = new HdSelectionChangedEvent();
                    hdSelectionChangedEvent.A00 = z6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C170877yM.A00(c89744GnA06, hdSelectionChangedEvent);
                    return null;
                }
                return null;
            case 80407307:
                C41681s6 c41681s63 = c52052Sj.A00;
                boolean z7 = ((C25583Byx) C1GB.A01(c41681s63).A00()).A04;
                boolean z8 = false;
                C24750yX.A0G(c41681s63, 0);
                if (z7) {
                    A09(c41681s63, false);
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 1096807743:
                C41681s6 c41681s64 = c52052Sj.A00;
                C22501Amf c22501Amf2 = (C22501Amf) c52052Sj.A01;
                C142506lZ c142506lZ2 = c22501Amf2.A0S;
                MigColorScheme migColorScheme = c22501Amf2.A0G;
                boolean zA1a = AbstractC22361AkM.A1a(c41681s64, c142506lZ2, migColorScheme);
                AbstractC272018e.A05(68401);
                Context contextA00 = C41681s6.A00(c41681s64);
                C23061AwO c23061AwO = new C23061AwO(contextA00, migColorScheme);
                c23061AwO.A0M(2132034937);
                AbstractC22354AkF.A11(contextA00, c23061AwO, 2132034936);
                DDF.A04(c23061AwO, c142506lZ2, 141, 2132034935);
                c23061AwO.A08(null);
                c23061AwO.A0K(zA1a);
                c23061AwO.A03();
                return null;
            case 1229656774:
                C41681s6 c41681s65 = c52052Sj.A00;
                boolean z9 = ((C25583Byx) C1GB.A01(c41681s65).A00()).A04;
                C24750yX.A0G(c41681s65, 0);
                if (!z9) {
                    C89744Gn c89744GnA062 = A06(c41681s65);
                    if (c89744GnA062 != null) {
                        C170877yM.A00(c89744GnA062, ShowAlbumsEvent.A00);
                    }
                    A09(c41681s65, true);
                    return null;
                }
                return null;
            case 1261848766:
                C22501Amf c22501Amf3 = (C22501Amf) c52052Sj.A01;
                C142506lZ c142506lZ3 = c22501Amf3.A0S;
                C142466lV c142466lV = c22501Amf3.A0L;
                boolean z10 = c22501Amf3.A0e;
                C18P.A1I(c142506lZ3, c142466lV);
                int size = c142506lZ3.A03().size();
                Collection collectionA03 = c142506lZ3.A03();
                if (collectionA03.isEmpty()) {
                    z = false;
                    C41681s6 c41681s66 = c142466lV.A00;
                    eventTrigger = C1GB.getEventTrigger(c41681s66, 2042417689, c142466lV.A01);
                    if (eventTrigger != null) {
                    }
                    eventTrigger2 = C1GB.getEventTrigger(c41681s66, -1203683575, c142466lV.A02);
                    if (eventTrigger2 != null) {
                    }
                } else {
                    Iterator it = collectionA03.iterator();
                    while (it.hasNext()) {
                        String str = ((GalleryMediaItem) it.next()).A09;
                        C24750yX.A0C(str);
                        if ((AbstractC18130li.A0V(str, "video", false) && !z10) || AbstractC18130li.A0V(str, "gif", false)) {
                            z = true;
                            Collection collectionA032 = c142506lZ3.A03();
                            if (!collectionA032.isEmpty()) {
                                Iterator it2 = collectionA032.iterator();
                                while (it2.hasNext()) {
                                    String str2 = ((GalleryMediaItem) it2.next()).A09;
                                    C24750yX.A0C(str2);
                                    if (AbstractC18130li.A0V(str2, "video", false) || AbstractC18130li.A0V(str2, "gif", false)) {
                                    }
                                }
                            }
                            C41681s6 c41681s662 = c142466lV.A00;
                            eventTrigger = C1GB.getEventTrigger(c41681s662, 2042417689, c142466lV.A01);
                            if (eventTrigger != null) {
                                C27197CqS c27197CqS = new C27197CqS();
                                c27197CqS.A00 = size;
                                c27197CqS.A01 = z;
                                AbstractC165617oR.A1N(eventTrigger, c27197CqS);
                            }
                            eventTrigger2 = C1GB.getEventTrigger(c41681s662, -1203683575, c142466lV.A02);
                            if (eventTrigger2 != null) {
                                C27197CqS c27197CqS2 = new C27197CqS();
                                c27197CqS2.A00 = size;
                                AbstractC165617oR.A1N(eventTrigger2, c27197CqS2);
                                return null;
                            }
                        }
                    }
                    z = false;
                    C41681s6 c41681s6622 = c142466lV.A00;
                    eventTrigger = C1GB.getEventTrigger(c41681s6622, 2042417689, c142466lV.A01);
                    if (eventTrigger != null) {
                    }
                    eventTrigger2 = C1GB.getEventTrigger(c41681s6622, -1203683575, c142466lV.A02);
                    if (eventTrigger2 != null) {
                    }
                }
                return null;
            case 1788872286:
                C41681s6 c41681s67 = c52052Sj.A00;
                boolean z11 = ((C27069CoM) obj).A00;
                if (AbstractC22356AkH.A0M(c41681s67) != null) {
                    c41681s67.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(z11), 3), "updateState:MultipickerGalleryPluginComponent.onViewOncePrototypeSelectionStateChanged");
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0C, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0A, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A08, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0E, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A09, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0D, this, c44501xT);
        C52052Sj c52052Sj = this.A0B;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25583Byx c25583Byx = (C25583Byx) abstractC64162vT;
        EB8 eb8 = this.A0R;
        Function1 function1 = this.A0W;
        C24750yX.A0G(eb8, 2);
        Boolean boolValueOf = function1 != null ? Boolean.valueOf(AbstractC131636Hp.A01()) : false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        c25583Byx.A00 = eb8;
        c25583Byx.A02 = boolValueOf.booleanValue();
        c25583Byx.A03 = false;
        c25583Byx.A01 = atomicBoolean;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[41];
        boolean zA1X = C18O.A1X(new Object[]{this.A0Q, this.A0K, Integer.valueOf(this.A00), this.A0F, this.A0O, this.A0R, Boolean.valueOf(this.A0X), Boolean.valueOf(this.A0Y), Boolean.valueOf(this.A0Z), this.A0N, Boolean.valueOf(this.A0a), Boolean.valueOf(this.A0b), Boolean.valueOf(this.A0c), this.A06, this.A04, this.A0U, this.A0S, this.A0M, Boolean.valueOf(this.A0d), this.A0W, Boolean.valueOf(this.A0e), Boolean.valueOf(this.A0f), this.A0H, this.A0I, this.A0J, this.A0G, this.A0V}, objArr);
        System.arraycopy(new Object[]{this.A0L, Integer.valueOf(this.A01), null, this.A05, Integer.valueOf(this.A02), AbstractC22354AkF.A0r(), Boolean.valueOf(this.A0g), Boolean.valueOf(this.A0h), this.A0P, Integer.valueOf(zA1X ? 1 : 0), Integer.valueOf(this.A03), Boolean.valueOf(this.A0i), Boolean.valueOf(zA1X), this.A0T}, zA1X ? 1 : 0, objArr, 27, 14);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
