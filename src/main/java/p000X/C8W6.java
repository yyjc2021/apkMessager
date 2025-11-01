package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.BitSet;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8W6 */
/* loaded from: classes5.dex */
public final class C8W6 extends AbstractC63432tz {
    public static final CallerContext A0K = CallerContext.A0C("PhotoComponentSpec", "messenger_thread_photo");
    public static final C8W1 A0L = C8W1.CLEARED;
    public static final AnonymousClass277 A0M = AnonymousClass277.RIGHT;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W8 A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C127185yz A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C78303kQ A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2CD A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImageAttachmentData A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC201269gn A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W2 A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W1 A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C177488Vh A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22076AfC A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AnonymousClass277 A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    public C8W6() {
        super("PhotoComponent");
        this.A0H = true;
        this.A0I = false;
        this.A0G = A0M;
        this.A0C = A0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(FbUserSession fbUserSession, C78303kQ c78303kQ, C187058r7 c187058r7, C187058r7 c187058r72, C187058r7 c187058r73, ImageAttachmentData imageAttachmentData, C178388a4 c178388a4, InterfaceC21995Ads interfaceC21995Ads, C8W2 c8w2, C8W1 c8w1, C8XZ c8xz, C181488gO c181488gO, ExecutorService executorService) {
        boolean z;
        c187058r7.A00 = c8w1;
        InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) C273518x.A00(131091).A00.get();
        if (c8w2 == null || c8w1 == C8W1.GRANTED || c8w1 == C8W1.PREVIEW) {
            z = true;
        } else {
            z = false;
            if (!c178388a4.A04(c181488gO)) {
            }
        }
        Bitmap.Config config = null;
        Bitmap.Config config2 = null;
        C24750yX.A0G(interfaceC90164Io, 0);
        if ((AbstractC53952aj.A00() && ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36313939898277840L)) || (AbstractC53952aj.A00 && ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36313939899719639L))) {
            config2 = Bitmap.Config.RGB_565;
        }
        if ((AbstractC53952aj.A00() && ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36313939898671058L)) || (AbstractC53952aj.A00 && ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36313939899785176L))) {
            config = Bitmap.Config.RGB_565;
        }
        ListenableFuture listenableFutureB5T = interfaceC21995Ads.B5T(fbUserSession, imageAttachmentData, new C177838Xe(config, config2, A0K, c78303kQ != null ? c78303kQ : null, z));
        c187058r72.A00 = listenableFutureB5T;
        C1E6.A0E(c8xz, listenableFutureB5T, executorService);
        c187058r73.A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        C4EB c4eb = ((C8XP) C1GB.A01(c41681s6).A00()).A04;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1933296085) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C27632Cyy c27632Cyy = (C27632Cyy) obj;
        C41681s6 c41681s6 = c89744Gn.A00.A00;
        C0U5 c0u5 = c27632Cyy.A01;
        View view = c27632Cyy.A00;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(c0u5, view, accessibilityNodeInfoCompat);
        c0u5.A0Z(view, accessibilityNodeInfoCompat);
        C0QJ c0qj = C0QJ.A04;
        AbstractC165627oS.A1D(accessibilityNodeInfoCompat, c41681s6.A0C.getString(2132017777));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:299:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x07ce  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C53E c53e;
        C2GF c2gf;
        C2GF c2gf2;
        C26u c26u;
        String str;
        C1289965x c1289965x;
        MediaResource mediaResource;
        MediaResource mediaResource2;
        MediaResource mediaResource3;
        int i;
        int i2;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C8XP c8xp = (C8XP) anonymousClass260A0I.A00();
        C181488gO c181488gO = this.A0E;
        ThreadKey threadKey = this.A09;
        ImageAttachmentData imageAttachmentData = this.A07;
        InterfaceC187048r6 interfaceC187048r6 = this.A08;
        FbUserSession fbUserSession = this.A02;
        float fFloatValue = this.A00;
        C127185yz c127185yz = this.A04;
        boolean z = this.A0H;
        C8W1 c8w1 = this.A0C;
        C8W2 c8w2 = this.A0B;
        C8W8 c8w8 = this.A03;
        C2CD c2cd = this.A06;
        boolean z2 = this.A0J;
        AbstractC201269gn abstractC201269gn = this.A0A;
        boolean z3 = this.A0I;
        Drawable drawable = this.A01;
        InterfaceC22076AfC interfaceC22076AfC = this.A0F;
        C177488Vh c177488Vh = this.A0D;
        C78303kQ c78303kQ = this.A05;
        AnonymousClass277 anonymousClass277 = this.A0G;
        ThreadKey threadKey2 = c8xp.A08;
        ImageAttachmentData imageAttachmentData2 = c8xp.A07;
        boolean z4 = c8xp.A0I;
        MigColorScheme migColorScheme = c8xp.A0E;
        C8W1 c8w12 = c8xp.A09;
        ListenableFuture listenableFuture = c8xp.A0G;
        C8XZ c8xz = c8xp.A0C;
        ListenableFuture listenableFuture2 = c8xp.A0F;
        C177798Xa c177798Xa = c8xp.A0B;
        C177808Xb c177808Xb = c8xp.A0D;
        C53G c53gA0E = c8xp.A05;
        InterfaceC162197iL interfaceC162197iL = c8xp.A06;
        C177818Xc c177818Xc = c8xp.A0A;
        Drawable drawable2 = c8xp.A02;
        Drawable drawable3 = c8xp.A03;
        Drawable drawable4 = c8xp.A01;
        int dimensionPixelOffset = c8xp.A00;
        Map map = c8xp.A0H;
        boolean z5 = c8xp.A0L;
        C24750yX.A0G(c181488gO, 1);
        C24750yX.A0G(imageAttachmentData, 3);
        C24750yX.A0G(interfaceC187048r6, 4);
        C24750yX.A0G(fbUserSession, 5);
        C24750yX.A0G(anonymousClass277, 20);
        C24750yX.A0G(listenableFuture, 26);
        C24750yX.A0G(c8xz, 27);
        C24750yX.A0G(c177798Xa, 29);
        C24750yX.A0G(c177818Xc, 33);
        C273418w c273418wA00 = C273318u.A00(67158);
        C273418w c273418wA002 = C273318u.A00(67156);
        C273418w c273418wA003 = C273518x.A00(16437);
        C273418w c273418wA004 = C273318u.A00(67157);
        C273418w c273418wA005 = C273318u.A00(66635);
        C273418w c273418wA006 = C273318u.A00(68328);
        C273418w c273418wA007 = C273518x.A00(131091);
        C1c5 c1c5 = (C1c5) C272118f.A01(66025);
        C273418w c273418wA008 = C273518x.A00(16758);
        C178388a4 c178388a4 = (C178388a4) C1C7.A02(null, fbUserSession, 68317);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        Message message = c181488gO.A03;
        boolean zA01 = c82q.A01(message);
        boolean zA04 = c178388a4.A04(c181488gO);
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        C24750yX.A0C(migColorSchemeB0P);
        if (fFloatValue == 0.0f) {
            C138536eE c138536eE = (C138536eE) c273418wA006.A00.get();
            MediaResource mediaResource4 = imageAttachmentData.A09;
            if (mediaResource4 == null || mediaResource4.A0R != C5VO.A03 || (i = mediaResource4.A00) <= 0 || (i2 = mediaResource4.A04) <= 0) {
                int i3 = imageAttachmentData.A02;
                float f = i3 == 0 ? 1.0f : imageAttachmentData.A03 / i3;
                if (mediaResource4 != null && C0RE.A00(mediaResource4.A0H) % 180 == 90 && imageAttachmentData.A04 == 0 && C18N.A1X(AbstractC93744aC.A0L(c138536eE.A00), 2342158113047979467L)) {
                    f = 1.0f / f;
                }
                C8VT c8vt = imageAttachmentData.A07;
                if (c8vt == C8VT.GIF || c8vt == C8VT.WEBP || (mediaResource4 != null && mediaResource4.A0R == C5VO.A03)) {
                    fFloatValue = f;
                } else {
                    C0M4 c0m4 = c138536eE.A00.A00;
                    if (((int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).AxI(36596578810793414L)) != 0 && C18N.A08((InterfaceC90164Io) c0m4.get(), 36596578810858951L) != 0) {
                        fFloatValue = Integer.valueOf(C18N.A08((InterfaceC90164Io) c0m4.get(), 36596578810858951L)).floatValue() / C18N.A08((InterfaceC90164Io) c0m4.get(), 36596578810793414L);
                        if (f <= fFloatValue) {
                            float f2 = 1.0f / fFloatValue;
                            fFloatValue = f2;
                            if (f >= f2) {
                            }
                        }
                    }
                }
            } else {
                fFloatValue = i2 / i;
            }
        }
        c8xz.A02 = c41681s6;
        c8xz.A05 = zA04;
        c8xz.A00 = c8w8;
        c8xz.A01 = c2cd;
        c8xz.A04 = zA01;
        c8xz.A03 = abstractC201269gn;
        c177798Xa.A00 = c41681s6;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (!threadKey.equals(threadKey2)) {
            C187058r7 c187058r7A00 = C187058r7.A00(threadKey2);
            C187058r7 c187058r7A002 = C187058r7.A00(imageAttachmentData2);
            C187058r7 c187058r7A003 = C187058r7.A00(c8w12);
            C187058r7 c187058r7 = new C187058r7();
            c187058r7.A00 = Boolean.valueOf(z4);
            C187058r7 c187058r7A004 = C187058r7.A00(migColorScheme);
            C187058r7 c187058r7A005 = C187058r7.A00(listenableFuture);
            C187058r7 c187058r7A006 = C187058r7.A00(listenableFuture2);
            C187058r7 c187058r7A007 = C187058r7.A00(interfaceC162197iL);
            C187058r7 c187058r7A008 = C187058r7.A00(c53gA0E);
            C187058r7 c187058r7A009 = C187058r7.A00(drawable2);
            C187058r7 c187058r7A0010 = C187058r7.A00(drawable4);
            C187058r7 c187058r7A0011 = C187058r7.A00(map);
            AbstractC177828Xd.A00(C41681s6.A00(c41681s6), fbUserSession, c78303kQ, c187058r7A00, c187058r7A002, c187058r7A003, c187058r7, c187058r7A004, c187058r7A005, c187058r7A006, c187058r7A007, c187058r7A008, c187058r7A009, c187058r7A0010, c187058r7A0011, imageAttachmentData, threadKey, c178388a4, (InterfaceC21995Ads) C273418w.A0D(c273418wA005), c8w2, c8w1, (C8XR) C273418w.A0D(c273418wA002), c177798Xa, c8xz, c177808Xb, (C8XS) C273418w.A0D(c273418wA004), (C8XQ) C273418w.A0D(c273418wA00), c181488gO, migColorSchemeB0P, (C2A6) C273418w.A0D(c273418wA008), (ExecutorService) C273418w.A0D(c273418wA003), zA01, z2);
            Object obj = c187058r7A00.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj}, -2147483639);
            }
            Object obj2 = c187058r7A002.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj2}, -2147483642);
            }
            C8W1 c8w13 = (C8W1) c187058r7A003.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{c8w13}, -2147483641);
            }
            Boolean bool = (Boolean) c187058r7.A00;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(zBooleanValue), -2147483643);
            }
            Object obj3 = c187058r7A004.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj3}, -2147483644);
            }
            Object obj4 = c187058r7A005.A00;
            if (obj4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj4}, Process.WAIT_RESULT_RUNNING);
            }
            Object obj5 = c187058r7A006.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj5}, Process.WAIT_RESULT_STOPPED);
            }
            interfaceC162197iL = (InterfaceC162197iL) c187058r7A007.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{interfaceC162197iL}, -2147483645);
            }
            c53gA0E = (C53G) c187058r7A008.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{c53gA0E}, Integer.MIN_VALUE);
            }
            Object obj6 = c187058r7A009.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj6}, -2147483637);
            }
            Object obj7 = c187058r7A0010.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj7}, -2147483638);
            }
            Object obj8 = c187058r7A0011.A00;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{obj8}, -2147483640);
            }
        } else if (imageAttachmentData.equals(imageAttachmentData2) || (mediaResource3 = imageAttachmentData.A09) == null || mediaResource3.A0R != C5VO.A03) {
            if ((imageAttachmentData.equals(imageAttachmentData2) || ((mediaResource = imageAttachmentData.A09) != null && imageAttachmentData2 != null && (mediaResource2 = imageAttachmentData2.A09) != null && C24750yX.areEqual(mediaResource.A0G, mediaResource2.A0G))) && migColorSchemeB0P.equals(migColorScheme) && zA01 == z4) {
                if (c8w1 != c8w12) {
                    if (c8w1 == C8W1.GRANTED || c8w1 == C8W1.PREVIEW || c8w1 == C8W1.REVEALED) {
                        C187058r7 c187058r7A0012 = C187058r7.A00(c8w12);
                        C187058r7 c187058r7A0013 = C187058r7.A00(listenableFuture);
                        C187058r7 c187058r7A0014 = C187058r7.A00(interfaceC162197iL);
                        A05(fbUserSession, c78303kQ, c187058r7A0012, c187058r7A0013, c187058r7A0014, imageAttachmentData, c178388a4, (InterfaceC21995Ads) C273418w.A0D(c273418wA005), c8w2, c8w1, c8xz, c181488gO, (ExecutorService) C273418w.A0D(c273418wA003));
                        C8W1 c8w14 = (C8W1) c187058r7A0012.A00;
                        if (c41681s6.A02 != null) {
                            AbstractC165617oR.A1M(c41681s6, new Object[]{c8w14}, -2147483641);
                        }
                        Object obj9 = c187058r7A0013.A00;
                        if (obj9 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (c41681s6.A02 != null) {
                            AbstractC165617oR.A1M(c41681s6, new Object[]{obj9}, Process.WAIT_RESULT_RUNNING);
                        }
                        interfaceC162197iL = (InterfaceC162197iL) c187058r7A0014.A00;
                        if (c41681s6.A02 != null) {
                            AbstractC165617oR.A1M(c41681s6, new Object[]{interfaceC162197iL}, -2147483645);
                        }
                    } else if (c41681s6.A02 != null) {
                        AbstractC165617oR.A1M(c41681s6, new Object[]{c8w1}, -2147483641);
                    }
                }
            }
        } else if (!C24750yX.areEqual(imageAttachmentData.A05, imageAttachmentData2 != null ? imageAttachmentData2.A05 : null)) {
        }
        MediaResource mediaResource5 = imageAttachmentData.A09;
        boolean z6 = mediaResource5 != null && mediaResource5.A0R == C5VO.A03;
        c1c5.A00();
        if (c53gA0E == null) {
            c53gA0E = AbstractC165607oQ.A0E();
        }
        C53V c53vA01 = AbstractC1282962h.A01(c127185yz, false);
        JZA jzaA00 = AbstractC1282962h.A00(c127185yz);
        C0M4 c0m42 = c273418wA007.A00;
        if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m42.get())).Ac4(36310632789312554L)) {
            c53gA0E.A0C = drawable3;
        }
        c53gA0E.A01(InterfaceC84623wX.A01);
        ((HTF) c53gA0E).A05 = c53vA01;
        ((HTF) c53gA0E).A04 = jzaA00;
        C53F c53f = new C53F(c53gA0E);
        if (drawable == null || c181488gO.A0a || !C18N.A1X((InterfaceC88924Cq) c0m42.get(), 36310632781513682L)) {
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2T(A0K);
            c53eA06.A2S(interfaceC162197iL);
            c53eA06.A00.A07 = false;
            c53eA06.A2R(c53f);
            c53eA06.A2O(fFloatValue);
            c53eA06.A2Q(new AnonymousClass547(c177818Xc));
            c53e = c53eA06;
        } else {
            C195269Iz c195269IzA05 = C196939Pm.A05(c41681s6);
            C196939Pm c196939Pm = c195269IzA05.A01;
            c196939Pm.A02 = fbUserSession;
            BitSet bitSet = c195269IzA05.A02;
            bitSet.set(1);
            c196939Pm.A03 = A0K;
            bitSet.set(0);
            c196939Pm.A00 = fFloatValue;
            c196939Pm.A06 = interfaceC162197iL;
            c196939Pm.A05 = c53f;
            c196939Pm.A01 = drawable;
            c196939Pm.A08 = true;
            c196939Pm.A07 = interfaceC22076AfC;
            c195269IzA05.A0q(100.0f);
            c196939Pm.A04 = new AnonymousClass547(c177818Xc);
            c53e = c195269IzA05;
        }
        if (z) {
            Context context = c41681s6.A0C;
            int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190013);
            C138536eE c138536eE2 = (C138536eE) c273418wA006.A00.get();
            if (c138536eE2.A01() == 0 || c138536eE2.A00() == 0) {
                c53e.A1I(C01882._name_removed__res_0x7f190025);
            } else {
                float f3 = dimensionPixelOffset2;
                int iIntValue = Float.valueOf((((C138536eE) r14.get()).A01() / 100.0f) * f3).intValue();
                dimensionPixelOffset2 = Float.valueOf(f3 * (((C138536eE) r14.get()).A00() / 100.0f)).intValue();
                dimensionPixelOffset += context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014);
                c53e.A1D(iIntValue);
                c53e.A1H(dimensionPixelOffset);
            }
            c53e.A1C(dimensionPixelOffset2);
            c53e.A1F(dimensionPixelOffset);
            if (zA04) {
                c53e.A0g(48.0f);
            }
        }
        if (z6) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            if (mediaResource5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c26uA01.A2O(c53e);
            C9J0 c9j0A05 = C196859Pe.A05(c41681s6);
            C196859Pe c196859Pe = c9j0A05.A01;
            c196859Pe.A01 = mediaResource5;
            BitSet bitSet2 = c9j0A05.A02;
            bitSet2.set(0);
            c196859Pe.A00 = fFloatValue > 2.0f ? 0 : 1;
            bitSet2.set(1);
            c9j0A05.A0R();
            c9j0A05.A1v(AnonymousClass277.ALL, 0.0f);
            c26uA01.A2O(c9j0A05);
            c26u = c26uA01;
        } else {
            if (c177488Vh != null) {
                c177488Vh.A00 = null;
            }
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m42.get())).Ac4(36310632789312554L);
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A2O(c53e);
            if (zAc4) {
                C96F c96f = new C96F(c41681s6, new C96E());
                c96f.A01.A00 = mediaResource5 != null ? mediaResource5.A0G : null;
                c96f.A02.set(0);
                c96f.A25(C2GD.ABSOLUTE);
                c96f.A1v(AnonymousClass277.ALL, 0.0f);
                c26uA012.A2O(c96f);
                if (imageAttachmentData.A0F) {
                    C2GG c2ggA05 = C2GF.A05(c41681s6);
                    c2ggA05.A0R();
                    c2ggA05.A2P(-1275068417);
                    c2ggA05.A23(anonymousClass277, 2132344832);
                    c2ggA05.A1N(2132344832);
                    AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A4G, c45761zk);
                    c2ggA05.A0D();
                    c2gf2 = c2ggA05.A00;
                } else {
                    c2gf2 = null;
                }
                c26uA012.A2P(c2gf2);
                c26u = c26uA012;
            } else {
                if (imageAttachmentData.A0F) {
                    C2GG c2ggA052 = C2GF.A05(c41681s6);
                    c2ggA052.A25(C2GD.ABSOLUTE);
                    c2ggA052.A2P(-1275068417);
                    c2ggA052.A23(anonymousClass277, 2132344832);
                    c2ggA052.A21(AnonymousClass277.TOP, 2132344832);
                    c2ggA052.A2S(c45761zk.A05(EnumC34131dQ.A4G, EnumC45771zl.SIZE_32));
                    c2ggA052.A0D();
                    c2gf = c2ggA052.A00;
                } else {
                    c2gf = null;
                }
                c26uA012.A2P(c2gf);
                c26u = c26uA012;
            }
        }
        if (z3) {
            if (c177488Vh != null) {
                c177488Vh.A00 = new AE5(c41681s6, c177818Xc);
            }
            if (z5) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2R(C01892.msgr_ic_play_media);
                anonymousClass273A01.A2P(c49312FhA05.A2N());
                anonymousClass273A01.A1t(AnonymousClass277.ALL, 8.0f);
                C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62o, -16777216);
                c62o.setCornerRadius(64.0f);
                c62o.setAlpha(153);
                anonymousClass273A01.A1Q(c62o);
                anonymousClass273A01.A0R();
                anonymousClass273A01.A0G();
                AbstractC165607oQ.A1K(c26u, anonymousClass273A01);
                c26u.A2V();
            }
        } else if (c177488Vh != null) {
            c177488Vh.A00 = null;
        }
        c26u.A1h(c41681s6.A06(C1GE.A03, C8W6.class, "PhotoComponent", null, -1933296085));
        C8Xl c8Xl = (C8Xl) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_photo_PhotoWrapperDecorationInterfaceSpec", "All", new Object[]{fbUserSession, c41681s6.A0C, c181488gO, c8w1, c8w2, imageAttachmentData, Integer.valueOf(interfaceC187048r6.BJE()), c127185yz});
        C4GG it = message.A10.iterator();
        C24750yX.A0C(it);
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = ((Attachment) it.next()).A0D;
            if (str != null) {
                break;
            }
        }
        c26u.A2L(str);
        c26u.A2H(true);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c26u, new C29X(null, new C50192Ix(C0RG.A00, new C186818qf(str, imageAttachmentData, 0))));
        C1GB c1gbA2N = c26u.A00;
        C177908Xm c177908Xm = c8Xl.A00;
        int[] iArr = c177908Xm.A01;
        if (iArr == null) {
            int i4 = c177908Xm.A00;
            if (i4 == -1) {
                i4 = C177908Xm.A00(c177908Xm) ? 1 : 0;
                c177908Xm.A00 = i4;
            }
            iArr = new int[i4];
            if (C177908Xm.A00(c177908Xm)) {
                iArr[0] = 3;
            }
            c177908Xm.A01 = iArr;
        }
        for (int i5 : iArr) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c177908Xm.A06;
            c1ye.A05("messaging.threadview.message.decorations.photo.PhotoWrapperDecorationInterfaceSpec", "wrapComponent");
            if (i5 == 3) {
                try {
                    if (C177908Xm.A00(c177908Xm)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.threadview.photowrapperdecoration.cornersoverlay.CornersOverlayDecoration", "wrapComponent");
                        try {
                            try {
                                FbUserSession fbUserSession2 = c177908Xm.A04;
                                int i6 = c177908Xm.A03;
                                C127185yz c127185yz2 = c177908Xm.A05;
                                C24750yX.A0G(fbUserSession2, 0);
                                C24750yX.A0G(c1gbA2N, 2);
                                C65w c65wA05 = C1289865v.A05(c41681s6);
                                c65wA05.A2Q(fbUserSession2);
                                c65wA05.A2R(c1gbA2N);
                                c65wA05.A2P(i6);
                                if (c127185yz2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                float[] fArr = c127185yz2.A07;
                                if (fArr == null) {
                                    c1289965x = new C1289965x();
                                } else {
                                    int i7 = (int) fArr[0];
                                    int i8 = (int) fArr[2];
                                    int i9 = (int) fArr[4];
                                    int i10 = (int) fArr[6];
                                    c1289965x = new C1289965x();
                                    c1289965x.A03(i7);
                                    c1289965x.A04(i8);
                                    c1289965x.A02(i9);
                                    c1289965x.A01(i10);
                                }
                                C1290065y c1290065y = new C1290065y(c1289965x);
                                C1289865v c1289865v = c65wA05.A01;
                                c1289865v.A05 = c1290065y;
                                c1289865v.A07 = true;
                                c1gbA2N = c65wA05.A2N();
                                long j = c1ye.A00;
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
                    } else {
                        continue;
                    }
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            }
            c1ye.A00();
        }
        return c1gbA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C8XP();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C8XP c8xp = (C8XP) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        C1287464t c1287464t2 = new C1287464t();
        C1287464t c1287464t3 = new C1287464t();
        C1287464t c1287464t4 = new C1287464t();
        C1287464t c1287464t5 = new C1287464t();
        C1287464t c1287464t6 = new C1287464t();
        C1287464t c1287464t7 = new C1287464t();
        C1287464t c1287464t8 = new C1287464t();
        C1287464t c1287464t9 = new C1287464t();
        C1287464t c1287464t10 = new C1287464t();
        C1287464t c1287464t11 = new C1287464t();
        C1287464t c1287464t12 = new C1287464t();
        C1287464t c1287464t13 = new C1287464t();
        C1287464t c1287464t14 = new C1287464t();
        C1287464t c1287464t15 = new C1287464t();
        C1287464t c1287464t16 = new C1287464t();
        C1287464t c1287464t17 = new C1287464t();
        C1287464t c1287464t18 = new C1287464t();
        C1287464t c1287464t19 = new C1287464t();
        C1287464t c1287464t20 = new C1287464t();
        ThreadKey threadKey = this.A09;
        C181488gO c181488gO = this.A0E;
        ImageAttachmentData imageAttachmentData = this.A07;
        InterfaceC187048r6 interfaceC187048r6 = this.A08;
        FbUserSession fbUserSession = this.A02;
        C8W1 c8w1 = this.A0C;
        C8W2 c8w2 = this.A0B;
        C8W8 c8w8 = this.A03;
        C2CD c2cd = this.A06;
        boolean z = this.A0J;
        AbstractC201269gn abstractC201269gn = this.A0A;
        boolean z2 = this.A0I;
        C78303kQ c78303kQ = this.A05;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c181488gO, 23);
        C24750yX.A0G(imageAttachmentData, 24);
        C24750yX.A0G(interfaceC187048r6, 25);
        C24750yX.A0G(fbUserSession, 26);
        C8XQ c8xq = (C8XQ) AbstractC272018e.A05(67158);
        C8XR c8xr = (C8XR) AbstractC272018e.A05(67156);
        C8XS c8xs = (C8XS) AbstractC272018e.A05(67157);
        InterfaceC21995Ads interfaceC21995Ads = (InterfaceC21995Ads) AbstractC272018e.A05(66635);
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        C138196db c138196db = (C138196db) AbstractC272018e.A05(67404);
        C138206dc c138206dc = (C138206dc) AbstractC272018e.A05(67610);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C28251Dj c28251Dj = (C28251Dj) C28231Dh.A01(context, 16473);
        C2A6 c2a6 = (C2A6) C272118f.A01(16758);
        C178388a4 c178388a4 = (C178388a4) C1C7.A02(null, fbUserSession, 68317);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        C8XX c8xx = new C8XX((C8XV) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_imagerequest_ImageRequestTransformerInterfaceSpec", "All", new Object[]{imageAttachmentData, c181488gO}));
        C187628sF c187628sF = new C187628sF(c28251Dj, 11);
        C1Dq c1Dq = new C1Dq(c28251Dj);
        c1Dq.A05(c187628sF, "com.facebook.orca.media.progress.MEDIA_LOAD_COMPLETE");
        c1Dq.A04((Handler) C272118f.A01(65617));
        C28301Dr c28301DrA02 = c1Dq.A02();
        c1287464t20.A00 = c28301DrA02;
        c28301DrA02.Cm1();
        boolean zA01 = c82q.A01(c181488gO.A03);
        c1287464t18.A00 = Boolean.valueOf(z);
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        C24750yX.A0C(migColorSchemeB0P);
        c1287464t19.A00 = Boolean.valueOf(z2);
        c1287464t7.A00 = new C8XZ(c8w8, c2cd, c41681s6, c138196db, abstractC201269gn, c8xx, c138206dc, C8XY.A00, c178388a4.A04(c181488gO), zA01);
        C177798Xa c177798Xa = new C177798Xa();
        c177798Xa.A00 = c41681s6;
        c1287464t9.A00 = c177798Xa;
        C177808Xb c177808Xb = new C177808Xb();
        c177808Xb.A00 = c41681s6;
        c1287464t10.A00 = c177808Xb;
        c1287464t11.A00 = new C177818Xc(c28251Dj, c8w2, z2);
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A0J = !z2;
        c1287464t12.A00 = c53gA00;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC177828Xd.A00(context, fbUserSession, c78303kQ, c1287464t, c1287464t2, c1287464t3, c1287464t4, c1287464t5, c1287464t6, c1287464t8, c1287464t13, c1287464t12, c1287464t14, c1287464t16, c1287464t17, imageAttachmentData, threadKey, c178388a4, interfaceC21995Ads, c8w2, c8w1, c8xr, (C177798Xa) c1287464t9.A00, (C8XZ) c1287464t7.A00, (C177808Xb) c1287464t10.A00, c8xs, c8xq, c181488gO, migColorSchemeB0P, c2a6, (ExecutorService) C272118f.A01(16437), zA01, z);
        c1287464t15.A00 = AbstractC177898Xk.A00(context, c113465Tw, interfaceC187048r6.B7U());
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a) * 2;
        c8xp.A08 = (ThreadKey) c1287464t.A00;
        c8xp.A07 = (ImageAttachmentData) c1287464t2.A00;
        c8xp.A09 = (C8W1) c1287464t3.A00;
        c8xp.A0I = ((Boolean) c1287464t4.A00).booleanValue();
        c8xp.A0E = (MigColorScheme) c1287464t5.A00;
        c8xp.A0G = (ListenableFuture) c1287464t6.A00;
        c8xp.A0C = (C8XZ) c1287464t7.A00;
        c8xp.A0F = (ListenableFuture) c1287464t8.A00;
        c8xp.A0B = (C177798Xa) c1287464t9.A00;
        c8xp.A0D = (C177808Xb) c1287464t10.A00;
        c8xp.A0A = (C177818Xc) c1287464t11.A00;
        c8xp.A05 = (C53G) c1287464t12.A00;
        c8xp.A06 = (InterfaceC162197iL) c1287464t13.A00;
        c8xp.A02 = (Drawable) c1287464t14.A00;
        c8xp.A03 = (Drawable) c1287464t15.A00;
        c8xp.A01 = (Drawable) c1287464t16.A00;
        c8xp.A0H = (Map) c1287464t17.A00;
        c8xp.A00 = dimensionPixelSize;
        c8xp.A0J = ((Boolean) c1287464t18.A00).booleanValue();
        c8xp.A0L = ((Boolean) c1287464t19.A00).booleanValue();
        c8xp.A04 = (C4EB) c1287464t20.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), this.A02, this.A0G, Float.valueOf(this.A00), this.A07, this.A0C, this.A0B, this.A0E, this.A0D, this.A0F, this.A0A, this.A05, this.A01, this.A04, Boolean.valueOf(this.A0J), this.A06, this.A03, this.A08, this.A09};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
