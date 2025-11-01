package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerTag;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.composer.emoji.event.EndEmojiBackPressEvent;
import com.facebook.xapp.messaging.composer.emoji.event.StartEmojiBackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ActivateGalleryEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeCancelComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeStartComposerEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerTagClickEvent;
import com.facebook.xapp.messaging.composer.text.event.ComposerSendKeyEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akt */
/* loaded from: classes6.dex */
public final class C22393Akt extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f873$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22393Akt(int i, Object obj, Object obj2) {
        super(1);
        this.f873$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C49332Fj A00(Object obj, Object obj2, int i) {
        return new C49332Fj(new C22393Akt(i, obj, obj2));
    }

    public static Object A01(Object obj, C22393Akt c22393Akt) {
        String strA00;
        C24750yX.A0G(obj, 0);
        C44101wk c44101wk = (C44101wk) c22393Akt.A00;
        Context contextA00 = C41681s6.A00(c44101wk);
        String str = ((StickerTag) c22393Akt.A01).A02;
        Resources resources = contextA00.getResources();
        Configuration configuration = resources.getConfiguration();
        if (C24750yX.areEqual(Locale.ENGLISH.getLanguage(), configuration.locale.getLanguage())) {
            C24750yX.A0F(str);
            strA00 = D28.A00(contextA00, str);
        } else {
            Locale locale = configuration.locale;
            configuration.locale = Locale.ENGLISH;
            resources.updateConfiguration(configuration, null);
            C24750yX.A0F(str);
            strA00 = D28.A00(contextA00, str);
            configuration.locale = locale;
            resources.updateConfiguration(configuration, null);
            if (!C24750yX.areEqual(configuration.locale, locale)) {
                C18960nH.A0G("StickerTagsUtils", "Failed to switch back to app locale");
            }
        }
        AbstractC90174Ip.A0F(c44101wk, C25617BzV.class, "StickerTagsSectionComponent", new Object[]{strA00}, 1807440369).A00(obj);
        return C0Es.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(Object obj, C22393Akt c22393Akt) {
        C41681s6 c41681s6;
        int i;
        String strA00;
        String str = (String) obj;
        if (str != null) {
            switch (str.hashCode()) {
                case -406040016:
                    if (str.equals(AnonymousClass000.A00(40))) {
                        c41681s6 = (C41681s6) c22393Akt.A01;
                        i = 2132031407;
                        return AbstractC165617oR.A0u(c41681s6, ((InterfaceC12750aj) c22393Akt.A00).get(), i);
                    }
                    break;
                case 175802396:
                    strA00 = "android.permission.READ_MEDIA_IMAGES";
                    if (str.equals(strA00)) {
                        c41681s6 = (C41681s6) c22393Akt.A01;
                        i = 2132031406;
                        return AbstractC165617oR.A0u(c41681s6, ((InterfaceC12750aj) c22393Akt.A00).get(), i);
                    }
                    break;
                case 710297143:
                    strA00 = AbstractC93724aA.A00(1);
                    if (str.equals(strA00)) {
                    }
                    break;
                case 1831139720:
                    if (str.equals("android.permission.RECORD_AUDIO")) {
                        c41681s6 = (C41681s6) c22393Akt.A01;
                        i = 2132026878;
                        return AbstractC165617oR.A0u(c41681s6, ((InterfaceC12750aj) c22393Akt.A00).get(), i);
                    }
                    break;
            }
        }
        C18960nH.A0E("ComposerPermissionsComponentSpec", "Unknown rationale string for permission");
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(C22393Akt c22393Akt) {
        EnumC77263iL enumC77263iL;
        C25223Bsa c25223Bsa = (C25223Bsa) c22393Akt.A01;
        long j = C25223Bsa.A0E;
        C27070CoN c27070CoN = c25223Bsa.A06;
        Sticker sticker = (Sticker) c22393Akt.A00;
        C24750yX.A0G(sticker, 0);
        GeneratedStickersSearchFragment generatedStickersSearchFragment = c27070CoN.A00;
        C0X0 parentFragmentManager = generatedStickersSearchFragment.getParentFragmentManager();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("result_arg_sent_sticker", new OpaqueParcelable(sticker));
        parentFragmentManager.A1P("result_arg_request_key", bundleA0G);
        ThreadKey threadKey = generatedStickersSearchFragment.A03;
        if (threadKey != null) {
            D3A d3a = (D3A) C273418w.A0D(generatedStickersSearchFragment.A0I);
            if (generatedStickersSearchFragment.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            String str = generatedStickersSearchFragment.A08;
            if (str == null) {
                str = "";
            }
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d3a.A00), AbstractC165597oP.A00(24));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("creation_session_id", str);
                c62112rgA0A.A5q(CO5.A03, "send_source");
                c62112rgA0A.A7f("item_id", threadKey.A15() ? ConstantsKt.CAMERA_ID_FRONT : sticker.A0D);
                c62112rgA0A.A7f("item_collection_id", sticker.A0F);
                c62112rgA0A.A5q(EnumC198459Zb.PAIR_AI_GENERATED, "sticker_type");
                C2M9 c2m9 = threadKey.A06;
                if (c2m9 != null) {
                    switch (c2m9.ordinal()) {
                        case 0:
                            enumC77263iL = EnumC77263iL.A0G;
                            break;
                        case 1:
                            enumC77263iL = EnumC77263iL.A0C;
                            break;
                        case 3:
                            enumC77263iL = EnumC77263iL.A0K;
                            break;
                        case 7:
                            enumC77263iL = EnumC77263iL.A0J;
                            break;
                        case 8:
                            enumC77263iL = EnumC77263iL.A0F;
                            break;
                        case 12:
                            enumC77263iL = EnumC77263iL.A03;
                            break;
                        case 13:
                            enumC77263iL = EnumC77263iL.A02;
                            break;
                        case 23:
                            enumC77263iL = EnumC77263iL.A0E;
                            break;
                        default:
                            enumC77263iL = EnumC77263iL.A0L;
                            break;
                    }
                    AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
                    c62112rgA0A.Beo();
                }
            }
        }
        generatedStickersSearchFragment.A0z();
        return C0Es.A00;
    }

    public static Object A04(C22393Akt c22393Akt) {
        C118365ha c118365ha = new C118365ha();
        if (!((C148316vo) C273318u.A05((Context) c22393Akt.A00, 82801)).A00(c118365ha)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile((File) c22393Akt.A01);
        C130776Dg c130776Dg = new C130776Dg();
        c130776Dg.A01(uriFromFile.toString());
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A0G = uriFromFile;
        c5vsA00.A0F = uriFromFile;
        c5vsA00.A09(MediaResourceSendSource.A03);
        c5vsA00.A02();
        c130776Dg.A06 = AbstractC93734aB.A0p(c5vsA00);
        c118365ha.A00 = ImmutableList.m411of((Object) new Photo(c130776Dg));
        return c118365ha;
    }

    private final void A05() {
        C89744Gn c89744Gn;
        C24839BmG c24839BmG = (C24839BmG) this.A01;
        if (!AbstractC879047q.A00(AbstractC22353AkE.A0B(this.A00)) || (c89744Gn = c24839BmG.A05) == null) {
            return;
        }
        C170877yM c170877yM = new C170877yM();
        KeyEvent keyEvent = new KeyEvent(0, 67);
        ComposerSendKeyEvent composerSendKeyEvent = new ComposerSendKeyEvent();
        composerSendKeyEvent.A00 = keyEvent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c170877yM.A02(composerSendKeyEvent);
        c89744Gn.A00(c170877yM);
    }

    private final void A06() {
        C24710BkB c24710BkB = (C24710BkB) this.A01;
        String str = c24710BkB.A06;
        String str2 = c24710BkB.A05;
        C89744Gn c89744Gn = c24710BkB.A02;
        if (c89744Gn != null) {
            C170877yM c170877yM = new C170877yM();
            C24750yX.A0F(str);
            C24750yX.A0F(str2);
            C18P.A1I(str, str2);
            StickerTagClickEvent stickerTagClickEvent = new StickerTagClickEvent();
            stickerTagClickEvent.A00 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c170877yM.A02(stickerTagClickEvent);
            c89744Gn.A00(c170877yM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A07(C206519qr c206519qr) {
        C170877yM c170877yM;
        ComposerEvent composerEvent;
        C170877yM c170877yM2;
        HotLikeSendComposerEvent hotLikeSendComposerEvent;
        C24750yX.A0G(c206519qr, 0);
        C9MB c9mb = (C9MB) this.A01;
        Emoji emoji = c9mb.A04;
        InterfaceC77103i2 interfaceC77103i2 = c9mb.A03;
        Integer num = c206519qr.A00;
        if (num == null) {
            C24750yX.A0O("type");
            throw C0RU.createAndThrow();
        }
        C89744Gn c89744Gn = c9mb.A01;
        if (c89744Gn != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    C170877yM c170877yM3 = new C170877yM();
                    HotLikeSendComposerEvent hotLikeSendComposerEvent2 = new HotLikeSendComposerEvent();
                    hotLikeSendComposerEvent2.A00 = emoji;
                    hotLikeSendComposerEvent = hotLikeSendComposerEvent2;
                    c170877yM2 = c170877yM3;
                } else {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    C170877yM c170877yM4 = new C170877yM();
                    HotLikeCancelComposerEvent hotLikeCancelComposerEvent = new HotLikeCancelComposerEvent();
                    hotLikeCancelComposerEvent.A00 = emoji;
                    hotLikeSendComposerEvent = hotLikeCancelComposerEvent;
                    c170877yM2 = c170877yM4;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerEvent = hotLikeSendComposerEvent;
                c170877yM = c170877yM2;
            } else {
                C170877yM c170877yM5 = new C170877yM();
                Drawable drawableAbQ = interfaceC77103i2.AbQ(emoji);
                HotLikeStartComposerEvent hotLikeStartComposerEvent = new HotLikeStartComposerEvent();
                hotLikeStartComposerEvent.A01 = emoji;
                hotLikeStartComposerEvent.A00 = drawableAbQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerEvent = hotLikeStartComposerEvent;
                c170877yM = c170877yM5;
            }
            c170877yM.A02(composerEvent);
            c89744Gn.A00(c170877yM);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x013c, code lost:
    
        if (r3 != null) goto L190;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2H4 c2h4;
        C41681s6 c41681s6;
        Sticker sticker;
        int i;
        COR cor;
        C2H4 c2h42;
        C41681s6 c41681s62;
        Sticker sticker2;
        int i2;
        COR cor2;
        ComposerEvent composerEvent;
        EBJ ebj;
        C1508770g c1508770g;
        AnonymousClass709 anonymousClass709;
        List listA0C;
        C1508770g c1508770g2;
        AnonymousClass709 anonymousClass7092;
        AnonymousClass706 anonymousClass706;
        int i3;
        C5W3 c5w3;
        InterfaceC22152Agc c1730586e;
        List listA13;
        List list;
        InterfaceC163087js c167737t1;
        int i4;
        Object obj2;
        C71X c71x;
        Fragment fragment;
        C146686sy c146686sy;
        C146676sx c146676sx;
        ComposerEvent activateGalleryEvent;
        C89744Gn c89744Gn;
        C170877yM c170877yM;
        Function2 function2;
        C41681s6 c41681s63;
        String strA00;
        C27484Cvt c27484Cvt;
        switch (this.f873$t) {
            case 0:
                BWS bws = (BWS) this.A00;
                ((C24978BoV) this.A01).A02.Bun(bws.emoji, bws.instructionKeyId);
                return C0Es.A00;
            case 1:
                C2QO c2qo = (C2QO) obj;
                C24750yX.A0G(c2qo, 0);
                C9OJ c9oj = (C9OJ) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                FbUserSession fbUserSession = c9oj.A03;
                int i5 = c9oj.A02;
                int i6 = c9oj.A01;
                int i7 = c9oj.A00;
                Object obj3 = c2qo.A01;
                C24750yX.A0B(obj3);
                return C9OJ.A05(fbUserSession, c479229a, c9oj, (C70T) obj3, i5, i6, i7);
            case 2:
                C24750yX.A0G(obj, 0);
                Bs8 bs8 = (Bs8) this.A01;
                return new C25053Bpi(bs8.A04, ((CGI) ((CQ2) this.A00)).A02, bs8.A07, null, bs8.A00, bs8.A05.CsH(C0RG.A01), bs8.A0C);
            case 3:
                A05();
                return C0Es.A00;
            case 4:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                C24839BmG c24839BmG = (C24839BmG) this.A01;
                int actionMasked = c112665Pu.A00().getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        composerEvent = EndEmojiBackPressEvent.A03;
                    }
                    return false;
                }
                composerEvent = StartEmojiBackPressEvent.A03;
                C89744Gn c89744Gn2 = c24839BmG.A05;
                if (c89744Gn2 != null) {
                    C170877yM.A00(c89744Gn2, composerEvent);
                }
                return false;
            case 5:
            case 7:
                C9MB c9mb = (C9MB) this.A01;
                Emoji emoji = c9mb.A04;
                C89744Gn c89744Gn3 = c9mb.A01;
                if (c89744Gn3 != null) {
                    AbstractC22364AkP.A12(c89744Gn3, emoji);
                }
                return C0Es.A00;
            case 6:
                A07((C206519qr) obj);
                return C0Es.A00;
            case 8:
                Function0 function0 = ((C9MB) this.A01).A06;
                if (function0 != null) {
                    function0.invoke();
                }
                return AnonymousClass001.A0K();
            case 9:
                C25087BqG c25087BqG = (C25087BqG) this.A01;
                Emoji emoji2 = c25087BqG.A05;
                C89744Gn c89744Gn4 = c25087BqG.A02;
                if (c89744Gn4 != null) {
                    AbstractC22364AkP.A12(c89744Gn4, emoji2);
                }
                return C0Es.A00;
            case 10:
                c27484Cvt = (C27484Cvt) obj;
                function2 = ((C25116Bqj) this.A01).A09;
                c41681s63 = ((C479229a) this.A00).A06;
                strA00 = c27484Cvt.A00();
                function2.invoke(c41681s63, strA00);
                return C0Es.A00;
            case 11:
                c27484Cvt = (C27484Cvt) obj;
                function2 = ((C24855BmW) this.A01).A0E;
                c41681s63 = ((C479229a) this.A00).A06;
                strA00 = c27484Cvt.A00();
                function2.invoke(c41681s63, strA00);
                return C0Es.A00;
            case 12:
                C24307Bdg c24307Bdg = (C24307Bdg) this.A01;
                function2 = c24307Bdg.A02;
                c41681s63 = ((C479229a) this.A00).A06;
                strA00 = c24307Bdg.A00.A03;
                function2.invoke(c41681s63, strA00);
                return C0Es.A00;
            case 13:
                C24749Bko c24749Bko = (C24749Bko) this.A01;
                C70F c70f = c24749Bko.A07;
                c89744Gn = c24749Bko.A05;
                if (c89744Gn != null) {
                    c170877yM = new C170877yM();
                    activateGalleryEvent = new ActivateGalleryEvent(AbstractC93734aB.A0z(c70f, 0));
                    c170877yM.A02(activateGalleryEvent);
                    c89744Gn.A00(c170877yM);
                }
                return C0Es.A00;
            case 14:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C24750yX.A0G(c27632Cyy, 0);
                C22553AnY c22553AnY = (C22553AnY) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                View viewA00 = c27632Cyy.A00();
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
                c27632Cyy.A01().A0Z(viewA00, accessibilityNodeInfoCompatA02);
                Emoji emoji3 = c22553AnY.A05;
                AbstractC165627oS.A1D(accessibilityNodeInfoCompatA02, emoji3 == null ? AbstractC480029j.A08(c479229a2, 2132017759) : AbstractC480029j.A09(c479229a2, emoji3.A00(), 2132023593));
                return C0Es.A00;
            case 15:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C24799Blc c24799Blc = (C24799Blc) this.A01;
                C479229a c479229a3 = (C479229a) this.A00;
                View viewA002 = c4b5A0F.A00();
                InterfaceC30138E9y interfaceC30138E9y = c24799Blc.A07;
                InterfaceC30105E8r interfaceC30105E8r = c24799Blc.A05;
                interfaceC30138E9y.Cy4(AbstractC480329m.A00(c479229a3), c24799Blc.A04);
                interfaceC30105E8r.C1D();
                if (c24799Blc.A09) {
                    ((C93834aM) AbstractC22355AkG.A0q(c479229a3, 67082)).A03(viewA002, c24799Blc.A03, AbstractC480029j.A08(c479229a3, 2132031283));
                }
                return C0Es.A00;
            case 16:
                return A02(obj, this);
            case 17:
                C25031BpM c25031BpM = (C25031BpM) this.A01;
                activateGalleryEvent = c25031BpM.A03;
                c89744Gn = c25031BpM.A01;
                if (c89744Gn != null) {
                    C170877yM c170877yM2 = new C170877yM();
                    c170877yM2.A02(ActivateRowSelectorPluginEvent.A03);
                    c89744Gn.A00(c170877yM2);
                    c170877yM = new C170877yM();
                    c170877yM.A02(activateGalleryEvent);
                    c89744Gn.A00(c170877yM);
                }
                return C0Es.A00;
            case 18:
                C25031BpM c25031BpM2 = (C25031BpM) this.A01;
                activateGalleryEvent = c25031BpM2.A04;
                c89744Gn = c25031BpM2.A01;
                break;
            case 19:
                ((C25130Bqx) this.A01).A0B.ARf(((AnonymousClass700) this.A00).A03);
                return C0Es.A00;
            case 20:
                A06();
                return C0Es.A00;
            case 21:
                return A01(obj, this);
            case 22:
                C2QO c2qo2 = (C2QO) obj;
                C24750yX.A0G(c2qo2, 0);
                c2h4 = (C2H4) this.A00;
                c41681s6 = c2h4.A00;
                Object obj4 = c2qo2.A01;
                C24750yX.A0B(obj4);
                sticker = (Sticker) obj4;
                i = c2qo2.A00;
                cor = COR.A0D;
                C25237Bso c25237Bso = (C25237Bso) this.A01;
                return D1D.A00(c25237Bso.A03, c25237Bso.A04, c25237Bso.A05, c25237Bso.A06, c41681s6, c2h4, c25237Bso.A0B, sticker, c25237Bso.A0D, c25237Bso.A0E, c25237Bso.A0F, c25237Bso.A0G, cor, c25237Bso.A0I, i, true);
            case 23:
                C2QO c2qo3 = (C2QO) obj;
                C24750yX.A0G(c2qo3, 0);
                c2h42 = (C2H4) this.A00;
                c41681s62 = c2h42.A00;
                Object obj5 = c2qo3.A01;
                C24750yX.A0B(obj5);
                sticker2 = (Sticker) obj5;
                i2 = c2qo3.A00;
                cor2 = COR.A0D;
                C25237Bso c25237Bso2 = (C25237Bso) this.A01;
                return D1D.A00(c25237Bso2.A03, c25237Bso2.A04, c25237Bso2.A05, c25237Bso2.A06, c41681s62, c2h42, c25237Bso2.A0B, sticker2, c25237Bso2.A0D, c25237Bso2.A0E, c25237Bso2.A0F, c25237Bso2.A0G, cor2, c25237Bso2.A0I, i2, c25237Bso2.A0Z);
            case 24:
                C2QO c2qo4 = (C2QO) obj;
                C24750yX.A0G(c2qo4, 0);
                c2h42 = (C2H4) this.A00;
                c41681s62 = c2h42.A00;
                Object obj6 = c2qo4.A01;
                C24750yX.A0B(obj6);
                sticker2 = (Sticker) obj6;
                i2 = c2qo4.A00;
                cor2 = COR.A0F;
                C25237Bso c25237Bso22 = (C25237Bso) this.A01;
                return D1D.A00(c25237Bso22.A03, c25237Bso22.A04, c25237Bso22.A05, c25237Bso22.A06, c41681s62, c2h42, c25237Bso22.A0B, sticker2, c25237Bso22.A0D, c25237Bso22.A0E, c25237Bso22.A0F, c25237Bso22.A0G, cor2, c25237Bso22.A0I, i2, c25237Bso22.A0Z);
            case 25:
                C2QO c2qo5 = (C2QO) obj;
                C24750yX.A0G(c2qo5, 0);
                c2h4 = (C2H4) this.A00;
                c41681s6 = c2h4.A00;
                Object obj7 = c2qo5.A01;
                C24750yX.A0B(obj7);
                sticker = (Sticker) obj7;
                i = c2qo5.A00;
                cor = COR.A0F;
                C25237Bso c25237Bso3 = (C25237Bso) this.A01;
                return D1D.A00(c25237Bso3.A03, c25237Bso3.A04, c25237Bso3.A05, c25237Bso3.A06, c41681s6, c2h4, c25237Bso3.A0B, sticker, c25237Bso3.A0D, c25237Bso3.A0E, c25237Bso3.A0F, c25237Bso3.A0G, cor, c25237Bso3.A0I, i, true);
            case 26:
                JXZ jxz = (JXZ) AbstractC272018e.A05(115572);
                Integer num = C0RG.A0C;
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) this.A01);
                jxz.A00(EnumC39761IuU.A02, EnumC39821IvS.A05, num, fbUserSessionImpl.A00);
                D8w.A00.A01(AbstractC22354AkF.A03(this.A00), fbUserSessionImpl.A02, "sticker_tray_favourite_tab", "sticker_tray_viewer_button");
                return C0Es.A00;
            case 27:
                ThreadKey threadKey = ((C1509770r) this.A00).A00;
                if (threadKey != null && (c146676sx = ((C71X) this.A01).A07) != null) {
                    c146676sx.A00(threadKey, C0RG.A01);
                }
                return C0Es.A00;
            case 28:
                ThreadKey threadKey2 = ((C1509770r) this.A00).A00;
                if (threadKey2 != null && (fragment = (c71x = (C71X) this.A01).A00) != null && (c146686sy = c71x.A06) != null) {
                    fragment.getParentFragmentManager().A1M(new C34551GbO(0, fragment, AbstractC29061Hl.A02(c71x.A01, 100928), threadKey2, c146686sy), fragment, "music_notes_snippet_editor_result_key");
                    C146686sy.A00(fragment);
                }
                return C0Es.A00;
            case 29:
                return A04(this);
            case 30:
                anonymousClass706 = (AnonymousClass706) obj;
                i3 = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A06;
                c1730586e = C186848qi.A02(AnonymousClass709.A06, C149366xb.A00, new C187438rn(26, this.A00, this.A01));
                anonymousClass706.A02(c5w3, c1730586e, new InterfaceC22152Agc[i3]);
                return C0Es.A00;
            case 31:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                anonymousClass7092 = AnonymousClass709.A06;
                C140626hx c140626hx = (C140626hx) this.A00;
                listA13 = AbstractC16250gj.A1H(C186848qi.A01(EnumC149266xR.A0A, C149366xb.A00, C168287ty.A00), C186848qi.A01(EnumC149266xR.A13, new C167187rr(c140626hx.BIw()), new C187438rn(27, c140626hx, this.A01)));
                c1508770g2.A01(anonymousClass7092, listA13);
                return C0Es.A00;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                C186848qi c186848qi = (C186848qi) this.A01;
                Object objA08 = c186848qi.A00;
                if (objA08 == null) {
                    objA08 = c186848qi.A08();
                }
                Object obj8 = this.A00;
                InterfaceC22255Aib interfaceC22255Aib = (InterfaceC22255Aib) objA08;
                anonymousClass709 = AnonymousClass709.A0q;
                listA0C = AbstractC12100Xa.A0e(interfaceC22255Aib.B24(), AbstractC061004r.A0C(new InterfaceC165467o1[]{interfaceC22255Aib.AcV(), interfaceC22255Aib.AkR(), (InterfaceC165467o1) obj8}));
                c1508770g.A00(anonymousClass709, listA0C);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                anonymousClass7092 = AnonymousClass709.A07;
                C186848qi c186848qi2 = (C186848qi) this.A01;
                Object objA082 = c186848qi2.A00;
                if (objA082 == null) {
                    objA082 = c186848qi2.A08();
                }
                InterfaceC165467o1 interfaceC165467o1 = (InterfaceC165467o1) ((C86Z) objA082).A05.getValue();
                InterfaceC165467o1 interfaceC165467o12 = (InterfaceC165467o1) this.A00;
                Object objA083 = c186848qi2.A00;
                if (objA083 == null) {
                    objA083 = c186848qi2.A08();
                }
                listA13 = AbstractC16250gj.A1H(interfaceC165467o1, interfaceC165467o12, (InterfaceC165467o1) ((C86Z) objA083).A00.getValue());
                c1508770g2.A01(anonymousClass7092, listA13);
                return C0Es.A00;
            case 34:
                list = (List) obj;
                C24750yX.A0G(list, 0);
                C0K4 c0k4 = (C0K4) this.A00;
                AnonymousClass713 anonymousClass713 = (AnonymousClass713) c0k4.getValue();
                C24750yX.A0G(anonymousClass713, 0);
                c167737t1 = new C1512872a(anonymousClass713);
                i4 = 36;
                obj2 = c0k4;
                list.add(C186848qi.A03(c167737t1, new C187248rS(obj2, i4)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                C186848qi c186848qi3 = (C186848qi) this.A01;
                if (c186848qi3.A00 == null) {
                    c186848qi3.A08();
                }
                Object obj9 = this.A00;
                anonymousClass709 = AnonymousClass709.A0G;
                listA0C = AbstractC16250gj.A1F(obj9);
                c1508770g.A00(anonymousClass709, listA0C);
                return C0Es.A00;
            case 36:
                list = (List) obj;
                C24750yX.A0G(list, 0);
                c167737t1 = new C167737t1();
                i4 = 44;
                obj2 = this.A00;
                list.add(C186848qi.A03(c167737t1, new C187248rS(obj2, i4)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                List list2 = (List) obj;
                C24750yX.A0G(list2, 0);
                list2.add(C186848qi.A03(new C166007pD(), new C187438rn(30, this.A00, this.A01)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0G(iterable, 0);
                return AbstractC12100Xa.A0e(iterable, AbstractC16250gj.A1F(C186848qi.A02(AnonymousClass709.A0T, C149366xb.A00, new C187438rn(33, this.A00, this.A01))));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AnonymousClass706 anonymousClass7062 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7062, 0);
                anonymousClass7062.A05(C5W3.A0I, new C22393Akt(38, this.A00, this.A01));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj;
                C24750yX.A0G(interfaceC164647mX, 0);
                ((C168227ts) this.A01).A00(((C140626hx) this.A00).BIw(), interfaceC164647mX);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                anonymousClass7092 = AnonymousClass709.A0R;
                C186848qi c186848qi4 = (C186848qi) this.A01;
                listA13 = AbstractC22359AkK.A13(new InterfaceC165467o1[]{((AMW) c186848qi4.A08()).AcV(), (InterfaceC165467o1) ((AMW) c186848qi4.A08()).A02.getValue(), (InterfaceC165467o1) this.A00, C1508970i.A02});
                c1508770g2.A01(anonymousClass7092, listA13);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                anonymousClass706 = (AnonymousClass706) obj;
                i3 = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0P;
                C86F c86f = (C86F) ((C186848qi) this.A01).A07;
                c1730586e = new C1730586e(c86f.A07, (InterfaceC22181AhA) this.A00, c86f.A0D, c86f.A0I);
                anonymousClass706.A02(c5w3, c1730586e, new InterfaceC22152Agc[i3]);
                return C0Es.A00;
            case 44:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                anonymousClass7092 = AnonymousClass709.A0d;
                C186848qi c186848qi42 = (C186848qi) this.A01;
                listA13 = AbstractC22359AkK.A13(new InterfaceC165467o1[]{((AMW) c186848qi42.A08()).AcV(), (InterfaceC165467o1) ((AMW) c186848qi42.A08()).A02.getValue(), (InterfaceC165467o1) this.A00, C1508970i.A02});
                c1508770g2.A01(anonymousClass7092, listA13);
                return C0Es.A00;
            case 45:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                C186848qi c186848qi5 = (C186848qi) this.A01;
                Object objA084 = c186848qi5.A00;
                if (objA084 == null) {
                    objA084 = c186848qi5.A08();
                }
                Object obj10 = this.A00;
                InterfaceC22255Aib interfaceC22255Aib2 = (InterfaceC22255Aib) objA084;
                anonymousClass709 = AnonymousClass709.A0p;
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(interfaceC22255Aib2.AcV());
                arrayList.add(obj10);
                C0MG.A00(interfaceC22255Aib2.B24().toArray(new InterfaceC165467o1[0]), arrayList);
                arrayList.add(new C7u1(new C168307u0()));
                Object[] array = arrayList.toArray(new InterfaceC165467o1[arrayList.size()]);
                C24750yX.A0G(array, 0);
                listA0C = AbstractC061004r.A0C(array);
                c1508770g.A00(anonymousClass709, listA0C);
                return C0Es.A00;
            case 46:
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0) {
                    C142506lZ c142506lZ = (C142506lZ) this.A00;
                    if (c142506lZ != null) {
                        synchronized (c142506lZ) {
                            if (iIntValue >= c142506lZ.A01.size()) {
                                ebj = null;
                            } else {
                                E e = c142506lZ.A01.get(iIntValue);
                                C24750yX.A0C(e);
                                ebj = (EBJ) e;
                            }
                        }
                    } else {
                        ebj = null;
                    }
                    ((C2JG) this.A01).A03(ebj != null ? new Date(((GalleryMediaItem) ebj).A03) : null);
                }
                return C0Es.A00;
            case 47:
                return A03(this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24827Bm4 c24827Bm4 = (C24827Bm4) this.A01;
                if (c24827Bm4.A09) {
                    if (c24827Bm4.A0B) {
                        c24827Bm4.A06.invoke();
                    } else {
                        C41681s6 c41681s64 = ((C2H4) this.A00).A00;
                        c24827Bm4.A08.invoke(c41681s64, C169037vG.A08(c41681s64, c24827Bm4.A02).toString());
                    }
                }
                return C0Es.A00;
            case 49:
                C24750yX.A0G(obj, 0);
                ((C25187Brs) this.A01).A07.invoke(AbstractC165617oR.A09(this.A00), obj);
                return C0Es.A00;
        }
    }
}
