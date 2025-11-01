package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.BaseBundle;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.activity.NetworkVerificationEnterOtcActivity;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.stickers.model.Sticker;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E49 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1578$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E49(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(2);
        this.f1578$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:377:0x02a7 A[PHI: r1
      0x02a7: PHI (r1v112 X.0Sg) = (r1v111 X.0Sg), (r1v113 X.0Sg) binds: [B:375:0x0283, B:365:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x08f7  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int iBCk;
        C62O c62o;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        User userA04;
        UserKey userKey;
        User userA042;
        boolean zA1P;
        C1GB c64792wc;
        C1GB c2h1;
        String strA02;
        C24298BdX c24298BdX;
        C25225Bsc c25225Bsc;
        InterfaceC10960Sg interfaceC10960Sg;
        switch (this.f1578$t) {
            case 0:
                String str = (String) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, str);
                ((C28538DcS) this.A01).A04 = str;
                AbstractC22352AkD.A1R(this.A02);
                if (zA1a) {
                    C25503Bxf.A07((C41681s6) this.A00, (C57162hE) this.A03, str);
                }
                return C0Es.A00;
            case 1:
                C45251ym c45251ym = (C45251ym) obj2;
                C24750yX.A0G(c45251ym, 1);
                C52202Sz c52202Sz = (C52202Sz) this.A03;
                boolean z = c52202Sz.A0O;
                Function0 function0 = (Function0) this.A00;
                List list = (List) this.A01;
                InterfaceC118555i8 interfaceC118555i8 = c52202Sz.A0D;
                InterfaceC88834Ce interfaceC88834Ce = c52202Sz.A0A;
                AbstractC36968HgI abstractC36968HgI = c52202Sz.A0B;
                C873844v c873844v = (C873844v) this.A02;
                C2TZ.A03(interfaceC88834Ce, abstractC36968HgI, interfaceC118555i8, c873844v, c45251ym, list, function0, z);
                return new C2K7(new C22368AkU(8, list, c45251ym, c52202Sz, c873844v));
            case 2:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
                    interfaceC10960Sg.DB8();
                } else {
                    AbstractC58457THa.A00(interfaceC10960Sg, AbstractC58498TJr.A00.A02(this.A01), AbstractC58461THe.A00(interfaceC10960Sg, new C22608AoS(5, this.A02, this.A03, this.A00), -136643237), 56);
                }
                return C0Es.A00;
            case 3:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) != 2 || !interfaceC10960Sg.BEM()) {
                    Object obj3 = this.A00;
                    boolean zAEi = interfaceC10960Sg.AEi(obj3);
                    Object obj4 = this.A02;
                    boolean zAEi2 = zAEi | interfaceC10960Sg.AEi(obj4);
                    Object obj5 = this.A03;
                    boolean zAEi3 = zAEi2 | interfaceC10960Sg.AEi(obj5);
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zAEi3 || objA0G == C10950Sf.A00) {
                        objA0G = new L8D(23, obj3, obj4, obj5);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    AbstractC58498TJr.A00(interfaceC10960Sg, null, (Function0) objA0G, (Function2) this.A01, 0, 2);
                }
                return C0Es.A00;
            case 4:
                C23940BRr c23940BRr = (C23940BRr) obj2;
                boolean zA0V = C24750yX.A0V(obj, c23940BRr);
                int iA03 = AbstractC22356AkH.A03(this.A01);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C25194Brz c25194Brz = (C25194Brz) this.A03;
                MigColorScheme migColorScheme = c25194Brz.A08;
                long j = c23940BRr.A00;
                Uri uri = c23940BRr.A01;
                String str2 = c23940BRr.A0A;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = c23940BRr.A04;
                String str4 = c23940BRr.A07;
                boolean z2 = c23940BRr.A0D;
                boolean z3 = c25194Brz.A06.A06;
                Integer num = c23940BRr.A03;
                if (!z3 || num == null || num.intValue() < 100) {
                    num = null;
                }
                String str5 = c23940BRr.A09;
                CNF cnf = CNF.SUGGESTED;
                C2ON c2on = c25194Brz.A00;
                String str6 = c23940BRr.A0C;
                CZN czn = c25194Brz.A05;
                EnumC25989CMj enumC25989CMj = c23940BRr.A02;
                String str7 = ((BSV) ((BTS) this.A02).A01).A05;
                C24750yX.A0G(fbUserSession, zA0V ? 1 : 0);
                AbstractC22357AkI.A1R(migColorScheme, 2, czn);
                C24750yX.A0G(str7, 18);
                C25225Bsc c25225Bsc2 = new C25225Bsc();
                c25225Bsc2.A07 = fbUserSession;
                c25225Bsc2.A0A = migColorScheme;
                c25225Bsc2.A00 = iA03;
                c25225Bsc2.A02 = j;
                c25225Bsc2.A03 = uri;
                c25225Bsc2.A0H = str2;
                c25225Bsc2.A0C = str3;
                c25225Bsc2.A0D = str4;
                c25225Bsc2.A0I = z2;
                c25225Bsc2.A0B = num;
                c25225Bsc2.A0E = str5;
                c25225Bsc2.A01 = 2;
                c25225Bsc2.A06 = cnf;
                c25225Bsc2.A05 = c2on;
                c25225Bsc2.A0G = str6;
                c25225Bsc2.A09 = czn;
                c25225Bsc2.A04 = enumC25989CMj;
                c25225Bsc2.A0F = str7;
                c25225Bsc2.A08 = AbstractC165607oQ.A0M();
                c25225Bsc = c25225Bsc2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25225Bsc;
            case 5:
                C23940BRr c23940BRr2 = (C23940BRr) obj2;
                C18O.A1K(obj, 0, c23940BRr2);
                int iA032 = AbstractC22356AkH.A03(this.A01);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C25194Brz c25194Brz2 = (C25194Brz) this.A03;
                MigColorScheme migColorScheme2 = c25194Brz2.A08;
                long j2 = c23940BRr2.A00;
                Uri uri2 = c23940BRr2.A01;
                String str8 = c23940BRr2.A07;
                String str9 = c23940BRr2.A04;
                String str10 = c23940BRr2.A05;
                boolean z4 = c23940BRr2.A0E;
                boolean z5 = c23940BRr2.A0D;
                boolean z6 = c25194Brz2.A06.A06;
                Integer num2 = c23940BRr2.A03;
                if (!z6 || num2 == null || num2.intValue() < 100) {
                    num2 = null;
                }
                return new C25227Bse(uri2, c23940BRr2.A02, c25194Brz2.A00, CNF.JTBD, fbUserSession2, c25194Brz2.A05, migColorScheme2, num2, str8, str9, str10, c23940BRr2.A09, c23940BRr2.A0C, c23940BRr2.A0B, ((BSV) ((BTS) this.A02).A01).A05, iA032, 2, j2, z4, z5, false, false);
            case 6:
                C23940BRr c23940BRr3 = (C23940BRr) obj2;
                boolean zA0V2 = C24750yX.A0V(obj, c23940BRr3);
                int iA033 = AbstractC22356AkH.A03(this.A01);
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                C25194Brz c25194Brz3 = (C25194Brz) this.A03;
                MigColorScheme migColorScheme3 = c25194Brz3.A08;
                long j3 = c23940BRr3.A00;
                Uri uri3 = c23940BRr3.A01;
                String str11 = c23940BRr3.A0A;
                if (str11 == null) {
                    str11 = "";
                }
                String str12 = c23940BRr3.A04;
                String str13 = c23940BRr3.A07;
                String str14 = c23940BRr3.A09;
                CNF cnf2 = CNF.JTBD;
                C2ON c2on2 = c25194Brz3.A00;
                String str15 = c23940BRr3.A0C;
                CZN czn2 = c25194Brz3.A05;
                String str16 = c23940BRr3.A08;
                String str17 = ((BSV) ((BTS) this.A02).A01).A05;
                C24750yX.A0G(fbUserSession3, zA0V2 ? 1 : 0);
                C24750yX.A0G(migColorScheme3, 2);
                AbstractC22357AkI.A1R(czn2, 14, str17);
                C25200BsC c25200BsC = new C25200BsC();
                c25200BsC.A06 = fbUserSession3;
                c25200BsC.A08 = migColorScheme3;
                c25200BsC.A00 = iA033;
                c25200BsC.A02 = j3;
                c25200BsC.A03 = uri3;
                c25200BsC.A0F = str11;
                c25200BsC.A09 = str12;
                c25200BsC.A0B = str13;
                c25200BsC.A0C = str14;
                c25200BsC.A01 = 2;
                c25200BsC.A05 = cnf2;
                c25200BsC.A04 = c2on2;
                c25200BsC.A0E = str15;
                c25200BsC.A07 = czn2;
                c25200BsC.A0A = str16;
                c25200BsC.A0D = str17;
                c25225Bsc = c25200BsC;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25225Bsc;
            case 7:
                C22795Arn c22795Arn = (C22795Arn) obj2;
                boolean zA0Q = C24750yX.A0Q(0, (C120955my) obj, c22795Arn);
                C0CN c0cn = (C0CN) this.A00;
                int i = c0cn.element;
                String str18 = c22795Arn.A09;
                int[] iArr = Bs6.A0D;
                int iMeasureText = (int) new TextPaint().measureText(str18);
                if (iMeasureText > 150) {
                    iMeasureText = MapboxConstants.ANIMATION_DURATION_SHORT;
                }
                int i2 = i + iMeasureText;
                c0cn.element = i2;
                Bs6 bs6 = (Bs6) this.A03;
                C0CN c0cn2 = (C0CN) this.A01;
                int[] iArrA05 = Bs6.A05(c0cn2.element, i2, ((C0CN) this.A02).element, bs6.A0B);
                c0cn2.element = c0cn.element;
                FbUserSession fbUserSession4 = bs6.A01;
                MigColorScheme migColorScheme4 = bs6.A04;
                C27377Ctq c27377CtqA00 = AbstractC26504Ced.A00(C29T.A03);
                int iB7K = migColorScheme4.B7K();
                int iBCk2 = migColorScheme4.BCk();
                if (iArrA05.length == zA0Q) {
                    iBCk = iArrA05[0];
                    c62o = AbstractC22353AkE.A0T();
                    c62o.setColor(iArrA05[0]);
                } else {
                    iBCk = bs6.A04.BCk();
                    c62o = new C62O(GradientDrawable.Orientation.LEFT_RIGHT, iArrA05);
                }
                c62o.setCornerRadius(AbstractC165637oT.A05(r1, 10.0d));
                return new Bs7(fbUserSession4, null, c62o, c22795Arn, c27377CtqA00, migColorScheme4, null, null, iBCk, iB7K, iBCk2, 50, 2608);
            case 8:
                FbRelativeLayout fbRelativeLayout = (FbRelativeLayout) obj2;
                C24750yX.A0G(fbRelativeLayout, 1);
                C196679Om c196679Om = (C196679Om) this.A03;
                float f = c196679Om.A02;
                InterfaceC30098E8k interfaceC30098E8k = c196679Om.A04;
                C209609xw c209609xw = (C209609xw) AbstractC165617oR.A0o(this.A00);
                C181788h1 c181788h1 = (C181788h1) AbstractC165617oR.A0o(this.A01);
                C2DT c2dt = (C2DT) AbstractC165617oR.A0o(this.A02);
                AvatarAudioMessagePose avatarAudioMessagePose = c196679Om.A03;
                AbstractC22363AkO.A0u(3, interfaceC30098E8k, c209609xw, c181788h1, c2dt);
                D8X d8x = new D8X();
                d8x.A06 = fbRelativeLayout;
                d8x.A00 = f;
                d8x.A07 = interfaceC30098E8k;
                d8x.A01 = c209609xw;
                d8x.A0A = true;
                d8x.A08 = AnonymousClass001.A0t();
                C29067Dmc c29067Dmc = new C29067Dmc(d8x, 4);
                CR7 cr7 = new CR7();
                cr7.A00 = c29067Dmc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                d8x.A02 = cr7;
                boolean zA1S = AnonymousClass001.A1S(avatarAudioMessagePose);
                AvatarAudioMessagePose avatarAudioMessagePose2 = c209609xw.A00;
                C27380Ctw c27380Ctw = new C27380Ctw();
                c27380Ctw.A05 = cr7;
                c27380Ctw.A01 = fbRelativeLayout;
                c27380Ctw.A0F = zA1S;
                c27380Ctw.A06 = c181788h1;
                c27380Ctw.A04 = c2dt;
                c27380Ctw.A08 = new Object();
                c27380Ctw.A09 = C18N.A10();
                c27380Ctw.A07 = avatarAudioMessagePose2;
                c27380Ctw.A0A = new AtomicBoolean(false);
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.2f, 1.0f, 1.2f, 1, 0.5f, 1, 1.0f);
                c27380Ctw.A03 = scaleAnimation;
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.2f, 1.0f, 1.2f, 1.0f, 1, 0.5f, 1, 1.0f);
                c27380Ctw.A02 = scaleAnimation2;
                scaleAnimation.setDuration(450L);
                scaleAnimation.setFillAfter(true);
                scaleAnimation.setInterpolator(new InterpolatorC27934DFh());
                scaleAnimation2.setDuration(450L);
                scaleAnimation2.setFillAfter(true);
                scaleAnimation2.setInterpolator(new InterpolatorC27934DFh());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                d8x.A04 = c27380Ctw;
                C28482DbY c28482DbY = new C28482DbY();
                c28482DbY.A00 = c27380Ctw;
                c28482DbY.A01 = C17700kr.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                d8x.A05 = c28482DbY;
                d8x.A03 = new DLU(d8x);
                int length = CLE.values().length;
                for (int i3 = 0; i3 < length; i3++) {
                    CLE cle = CLE.values()[i3];
                    Map map = d8x.A04.A09;
                    View viewFindViewById = d8x.A06.findViewById(cle.viewId);
                    C24750yX.A0K(viewFindViewById, ECE.A00(0));
                    ImageView imageView5 = (ImageView) viewFindViewById;
                    C24750yX.A0G(imageView5, 1);
                    CSM csm = new CSM();
                    csm.A00 = imageView5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(cle, csm);
                    C27380Ctw c27380Ctw2 = d8x.A04;
                    if (c27380Ctw2.A0F) {
                        CSM csm2 = (CSM) c27380Ctw2.A09.get(cle);
                        if (csm2 != null && (imageView4 = csm2.A00) != null) {
                            imageView4.setPivotX(d8x.A00 / 2.0f);
                        }
                        CSM csm3 = (CSM) d8x.A04.A09.get(cle);
                        if (csm3 != null && (imageView3 = csm3.A00) != null) {
                            imageView3.setPivotY(d8x.A00);
                        }
                        CSM csm4 = (CSM) d8x.A04.A09.get(cle);
                        if (csm4 != null && (imageView2 = csm4.A00) != null) {
                            imageView2.setScaleX(0.83f);
                        }
                        CSM csm5 = (CSM) d8x.A04.A09.get(cle);
                        if (csm5 != null && (imageView = csm5.A00) != null) {
                            imageView.setScaleY(0.83f);
                        }
                    }
                }
                if (avatarAudioMessagePose != null) {
                    D8X.A02(d8x, avatarAudioMessagePose, true);
                } else {
                    C209609xw c209609xw2 = d8x.A01;
                    DLU dlu = d8x.A03;
                    C24750yX.A0G(dlu, 0);
                    c209609xw2.A05.add(dlu);
                    D8X.A02(d8x, null, false);
                }
                d8x.A07.CwR(d8x.A05);
                D8X.A01(d8x);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C2K7(new C22475AmF(d8x, 4));
            case 9:
                String str19 = (String) obj;
                C24750yX.A0G(str19, 0);
                AbstractC22352AkD.A1R(this.A02);
                C26847CkX c26847CkX = (C26847CkX) this.A03;
                Object obj6 = this.A01;
                Context context = (Context) this.A00;
                C24750yX.A0G(obj6, 0);
                boolean zA1Z = AbstractC22357AkI.A1Z(context);
                if (!c26847CkX.A00) {
                    c26847CkX.A00 = zA1Z;
                    String queryParameter = AbstractC93734aB.A0F(str19).getQueryParameter("code");
                    c26847CkX.A00 = false;
                    if (queryParameter != null) {
                        c26847CkX.A00 = zA1Z;
                        C06I c06iA0q = AbstractC22359AkK.A0q();
                        Intent intentA0E = C18N.A0E(context, NetworkVerificationEnterOtcActivity.class);
                        intentA0E.putExtra("one_time_code", queryParameter);
                        AbstractC22354AkF.A10(context, intentA0E, c06iA0q);
                    }
                }
                return C0Es.A00;
            case 10:
                C0BU c0bu = (C0BU) obj2;
                boolean zA0V3 = C24750yX.A0V(obj, c0bu);
                C673933t c673933t = (C673933t) c0bu.A01;
                boolean zA1b = AbstractC165607oQ.A1b(c673933t.A00.A08);
                C24821Bly c24821Bly = (C24821Bly) this.A03;
                FbUserSession fbUserSession5 = c24821Bly.A01;
                int i4 = c0bu.A00;
                MigColorScheme migColorScheme5 = c24821Bly.A07;
                InterfaceC30066E7d interfaceC30066E7d = c24821Bly.A06;
                Function3 function3 = (Function3) this.A00;
                Function2 function2 = (Function2) this.A02;
                Function2 function22 = (Function2) this.A01;
                C18O.A1M(fbUserSession5, zA0V3 ? 1 : 0, migColorScheme5);
                AbstractC22362AkN.A1U(interfaceC30066E7d, function3, function2);
                C24750yX.A0G(function22, 10);
                C25117Bqk c25117Bqk = new C25117Bqk();
                c25117Bqk.A01 = fbUserSession5;
                c25117Bqk.A03 = c673933t;
                c25117Bqk.A00 = i4;
                c25117Bqk.A05 = migColorScheme5;
                c25117Bqk.A0A = zA1b;
                c25117Bqk.A04 = interfaceC30066E7d;
                c25117Bqk.A08 = function3;
                c25117Bqk.A07 = function2;
                c25117Bqk.A06 = function22;
                c25117Bqk.A09 = zA0V3;
                c25117Bqk.A02 = c673933t.A00;
                c25225Bsc = c25117Bqk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25225Bsc;
            case 11:
                ThreadKey threadKey = (ThreadKey) obj2;
                C24750yX.A0G(threadKey, 1);
                C0M4 c0m4 = ((C273418w) this.A02).A00;
                C81433qH c81433qH = (C81433qH) c0m4.get();
                C2QR c2qr = (C2QR) this.A03;
                c81433qH.A0J(null, null);
                ((C81433qH) c0m4.get()).A08();
                ((B55) this.A00).A1X();
                C2QR.A0A(c2qr, threadKey, (C56512ft) this.A01);
                return C0Es.A00;
            case 12:
            case 13:
            default:
                ThreadKey threadKey2 = (ThreadKey) obj2;
                C24750yX.A0G(threadKey2, 1);
                C0M4 c0m42 = (C0M4) this.A02;
                C81433qH c81433qH2 = (C81433qH) c0m42.get();
                C2QR c2qr2 = (C2QR) this.A03;
                c81433qH2.A0J(null, null);
                ((C81433qH) c0m42.get()).A08();
                ((B55) this.A00).A1X();
                C2QR.A09(c2qr2, threadKey2, (C78453ki) this.A01);
                return C0Es.A00;
            case 14:
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) obj2;
                C24750yX.A0I(obj, highlightsFeedContent);
                List list2 = ((BRW) this.A02).A00;
                int iIndexOf = list2.indexOf(highlightsFeedContent);
                highlightsFeedContent.A00 = iIndexOf;
                if (AbstractC27691D0a.A00(highlightsFeedContent) == CLU.A0J) {
                    C25202BsE c25202BsE = (C25202BsE) this.A03;
                    long j4 = C25202BsE.A0H;
                    C21D c21d = (C21D) AbstractC29061Hl.A06(c25202BsE.A04, 82500);
                    list2.size();
                    ImmutableList immutableList = c21d.A01;
                    if (immutableList == null) {
                        return null;
                    }
                    immutableList.size();
                    return null;
                }
                C25202BsE c25202BsE2 = (C25202BsE) this.A03;
                MigColorScheme migColorScheme6 = c25202BsE2.A0B;
                C22485AmP c22485AmP = c25202BsE2.A06;
                InterfaceC36356HPh interfaceC36356HPh = c25202BsE2.A0C;
                C120855mo c120855mo = (C120855mo) this.A00;
                C22711AqC c22711AqC = (C22711AqC) AbstractC165617oR.A0o(this.A01);
                FbUserSession fbUserSession6 = c25202BsE2.A04;
                C22487AmR c22487AmR = c25202BsE2.A09;
                C23916BQt c23916BQt = c25202BsE2.A0A;
                C0X0 c0x0 = c25202BsE2.A01;
                C24750yX.A0J(migColorScheme6, c22485AmP);
                AbstractC22360AkL.A1P(c22711AqC, fbUserSession6);
                AbstractC165617oR.A1V(c22487AmR, 10, c23916BQt);
                Bs4 bs4 = new Bs4();
                bs4.A07 = highlightsFeedContent;
                bs4.A0A = migColorScheme6;
                bs4.A05 = c22485AmP;
                bs4.A0B = interfaceC36356HPh;
                bs4.A04 = c120855mo;
                bs4.A06 = c22711AqC;
                bs4.A03 = fbUserSession6;
                bs4.A00 = iIndexOf;
                bs4.A01 = iIndexOf;
                bs4.A08 = c22487AmR;
                bs4.A09 = c23916BQt;
                bs4.A02 = c0x0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(highlightsFeedContent.A0O, 3);
                return bs4;
            case 15:
                C0BU c0bu2 = (C0BU) obj2;
                C24750yX.A0G(c0bu2, 1);
                int i5 = c0bu2.A00;
                C48U c48u = (C48U) c0bu2.A01;
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A03;
                C41681s6 c41681s6 = (C41681s6) this.A01;
                MigColorScheme migColorScheme7 = (MigColorScheme) this.A00;
                int iA02 = AbstractC22352AkD.A02(this.A02);
                CHG chg = MigBottomSheetDialogFragment.A00;
                boolean z7 = c48u instanceof C78453ki;
                if (z7) {
                    userA04 = ((C78453ki) c48u).A04();
                    userKey = userA04 != null ? userA04.A0n : null;
                } else if (c48u instanceof C56512ft) {
                    userA04 = ((C56512ft) c48u).A03;
                }
                String strA00 = null;
                if (!z7) {
                    if (c48u instanceof C56512ft) {
                        userA042 = ((C56512ft) c48u).A03;
                    }
                    boolean z8 = false;
                    if (z7) {
                        C78453ki c78453ki = (C78453ki) c48u;
                        if (c78453ki.A0A || c78453ki.A09) {
                            z8 = true;
                        }
                    }
                    zA1P = AnonymousClass001.A1P(i5, iA02 - 1);
                    C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
                    AbstractC22355AkG.A1H(c26uA0X, new C22563Ani(i5, 9, baseMigBottomSheetDialogFragment, c48u));
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A2U();
                    anonymousClass273A01.A0T();
                    if (userKey != null) {
                        c64792wc = C26D.A01(c41681s6, null, 0).A00;
                    } else {
                        FbUserSession fbUserSession7 = baseMigBottomSheetDialogFragment.fbUserSession;
                        C53292Zf c53292Zf = AbstractC53282Ze.A09;
                        C24750yX.A0D(c53292Zf);
                        EnumC53342Zk enumC53342Zk = z8 ? EnumC53342Zk.A03 : EnumC53342Zk.A0G;
                        C29Y c29y = C29X.A02;
                        c64792wc = new C64792wc(fbUserSession7, AbstractC22362AkN.A0L(null, 8.0d, 0), c53292Zf, null, enumC53342Zk, EnumC53342Zk.A0G, EnumC53392Zp.A04, migColorScheme7, userKey, null, 0);
                    }
                    anonymousClass273A01.A2P(c64792wc);
                    if (strA00 != null || AbstractC18130li.A0Q(strA00)) {
                        c2h1 = C26D.A01(c41681s6, null, 0).A00;
                    } else {
                        C29T c29t = C29T.A03;
                        C29V c29v = C29V.A09;
                        C29Y c29y2 = C29X.A02;
                        c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0L(C61672qw.A00(null, C0RG.A01, 1.0f, 1), 8.0d, 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme7, null, strA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
                    }
                    anonymousClass273A01.A2P(c2h1);
                    C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
                    c114035WoA06.A2Q(baseMigBottomSheetDialogFragment.fbUserSession);
                    c114035WoA06.A2L(c41681s6.A0P(2132019381));
                    c114035WoA06.A2T(c41681s6.A0P(2132019382));
                    AbstractC165617oR.A1J(c114035WoA06, EnumC45451zD.A05, AnonymousClass277.ALL);
                    c114035WoA06.A2R(migColorScheme7);
                    AbstractC165617oR.A1L(c114035WoA06, C22660ApM.A00(c48u, baseMigBottomSheetDialogFragment, 13));
                    anonymousClass273A01.A2P(c114035WoA06.A2N());
                    AbstractC165617oR.A1L(anonymousClass273A01, new C22563Ani(i5, 10, baseMigBottomSheetDialogFragment, c48u));
                    AbstractC165607oQ.A1K(c26uA0X, anonymousClass273A01);
                    C26T c26tA0X = null;
                    if (!zA1P) {
                        C26u c26uA0X2 = AbstractC22354AkF.A0X(c41681s6);
                        c26uA0X2.A1t(AnonymousClass277.START, 48.0f);
                        c26uA0X2.A1t(AnonymousClass277.END, 20.0f);
                        C29Y c29y3 = C29X.A02;
                        c26tA0X = AbstractC165607oQ.A0X(c26uA0X2, new C22721AqR(AbstractC165637oT.A0J(null, 0.7d, 0), migColorScheme7, 0));
                    }
                    return AbstractC165607oQ.A0X(c26uA0X, c26tA0X);
                }
                userA042 = ((C78453ki) c48u).A04();
                if (userA042 != null) {
                    Name name = userA042.A0a;
                    strA00 = (name == null || (strA02 = name.A02()) == null || !AbstractC22353AkE.A1Z(strA02)) ? name.A00() : name.A02();
                }
                boolean z82 = false;
                if (z7) {
                }
                zA1P = AnonymousClass001.A1P(i5, iA02 - 1);
                C26u c26uA0X3 = AbstractC22354AkF.A0X(c41681s6);
                AbstractC22355AkG.A1H(c26uA0X3, new C22563Ani(i5, 9, baseMigBottomSheetDialogFragment, c48u));
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A2U();
                anonymousClass273A012.A0T();
                if (userKey != null) {
                }
                anonymousClass273A012.A2P(c64792wc);
                if (strA00 != null) {
                    c2h1 = C26D.A01(c41681s6, null, 0).A00;
                }
                anonymousClass273A012.A2P(c2h1);
                C114035Wo c114035WoA062 = C114025Wn.A06(c41681s6);
                c114035WoA062.A2Q(baseMigBottomSheetDialogFragment.fbUserSession);
                c114035WoA062.A2L(c41681s6.A0P(2132019381));
                c114035WoA062.A2T(c41681s6.A0P(2132019382));
                AbstractC165617oR.A1J(c114035WoA062, EnumC45451zD.A05, AnonymousClass277.ALL);
                c114035WoA062.A2R(migColorScheme7);
                AbstractC165617oR.A1L(c114035WoA062, C22660ApM.A00(c48u, baseMigBottomSheetDialogFragment, 13));
                anonymousClass273A012.A2P(c114035WoA062.A2N());
                AbstractC165617oR.A1L(anonymousClass273A012, new C22563Ani(i5, 10, baseMigBottomSheetDialogFragment, c48u));
                AbstractC165607oQ.A1K(c26uA0X3, anonymousClass273A012);
                C26T c26tA0X2 = null;
                if (!zA1P) {
                }
                return AbstractC165607oQ.A0X(c26uA0X3, c26tA0X2);
            case 16:
                C120955my c120955my = (C120955my) obj;
                SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj2;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my, sharedAlbumViewState);
                int iIndexOf2 = ((List) this.A01).indexOf(sharedAlbumViewState);
                C24548BhZ c24548BhZ = (C24548BhZ) this.A03;
                FbUserSession fbUserSession8 = c24548BhZ.A01;
                MigColorScheme migColorScheme8 = c24548BhZ.A04;
                boolean zContains = ((Set) AbstractC22352AkD.A0n(this.A00)).contains(Long.valueOf(sharedAlbumViewState.A02));
                Object obj7 = this.A02;
                C29Y c29y4 = C29X.A02;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0e(C0RG.A0C, zA0Q2 ? 1 : 0));
                C41681s6 c41681s62 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                return new C25070Bpz(fbUserSession8, AbstractC165617oR.A0J(new C79043ls(zContains ? EnumC34141dR.A0t : EnumC34141dR.A2n, C2JK.SIZE_32, AbstractC165607oQ.A0b(new C22563Ani(iIndexOf2, 12, obj7, sharedAlbumViewState)), null, AbstractC165637oT.A0T(null, C0RG.A0D, "add-to-album-button"), null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, c24548BhZ.A04, AbstractC480029j.A08(c2h4A0V, zContains ? 2132018006 : 2132018008), zA0Q2), c41681s62, c2h4A0V, c29xA0d), C29X.A02, sharedAlbumViewState, migColorScheme8, C29986E4b.A00, iIndexOf2, false);
            case 17:
                InterfaceC50513OWf interfaceC50513OWf = (InterfaceC50513OWf) obj;
                List list3 = (List) obj2;
                C24750yX.A0G(interfaceC50513OWf, 0);
                C24750yX.A0G(list3, 1);
                MGn mGnBAn = interfaceC50513OWf.BAn();
                if (mGnBAn != MGn.A0A || list3.isEmpty()) {
                    String str20 = mGnBAn.ordinal() == 8 ? "Empty product details list" : "Fetch product failed";
                    C104714vO c104714vO = (C104714vO) this.A03;
                    c104714vO.A02.A0M(interfaceC50513OWf, (BRR) this.A02, c104714vO.A05(), str20, null);
                    MGn mGn = MGn.A0E;
                    InterfaceC164807mn interfaceC164807mn = c104714vO.A01;
                    if (mGnBAn == mGn) {
                        interfaceC164807mn.AE6();
                    } else {
                        interfaceC164807mn.ATD("IAB_PRODUCT_FETCH_FAILED");
                    }
                    ((Function1) this.A01).invoke(new C28970Djo(MI9.A0E, ""));
                } else {
                    OYk oYk = (OYk) AbstractC12100Xa.A0U(list3);
                    ((AbstractC22714AqG) this.A03).A00.A07.A00(oYk);
                    AbstractC22352AkD.A1V(this.A00, oYk);
                }
                return C0Es.A00;
            case 18:
                C120955my c120955my2 = (C120955my) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(c120955my2, 0);
                E8Y e8y = (E8Y) AbstractC22352AkD.A0o(AbstractC22352AkD.A0n(this.A00), iA01);
                C24651BjE c24651BjE = (C24651BjE) this.A03;
                Object obj8 = this.A02;
                Object obj9 = this.A01;
                C29Y c29y5 = C29X.A02;
                C24298BdX c24298BdX2 = null;
                C29X c29xA01 = C61692qy.A01(AbstractC22360AkL.A0V(C61682qx.A00(null, C0RG.A02, 0, AbstractC22359AkK.A06()), new C22563Ani(iA01, 19, obj8, e8y)), C0RG.A1G, new C22563Ani(iA01, 20, obj9, e8y), 2);
                C41681s6 c41681s63 = c120955my2.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                if (!(e8y instanceof BW8)) {
                    if (e8y instanceof BW7) {
                        FbUserSession fbUserSession9 = c24651BjE.A02;
                        MigColorScheme migColorScheme9 = c24651BjE.A03;
                        BW7 bw7 = (BW7) e8y;
                        AbstractC22360AkL.A0x(1, 2, fbUserSession9, migColorScheme9, bw7);
                        C24298BdX c24298BdX3 = new C24298BdX();
                        c24298BdX3.A00 = fbUserSession9;
                        c24298BdX3.A01 = migColorScheme9;
                        c24298BdX3.A02 = bw7;
                        c24298BdX = c24298BdX3;
                    }
                    return AbstractC165607oQ.A0Y(c24298BdX2, c41681s63, c2h4A0V2, c29xA01);
                }
                FbUserSession fbUserSession10 = c24651BjE.A02;
                MigColorScheme migColorScheme10 = c24651BjE.A03;
                BW8 bw8 = (BW8) e8y;
                AbstractC22360AkL.A0x(1, 2, fbUserSession10, migColorScheme10, bw8);
                C24299BdY c24299BdY = new C24299BdY();
                c24299BdY.A00 = fbUserSession10;
                c24299BdY.A01 = migColorScheme10;
                c24299BdY.A02 = bw8;
                c24298BdX = c24299BdY;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24298BdX2 = c24298BdX;
                return AbstractC165607oQ.A0Y(c24298BdX2, c41681s63, c2h4A0V2, c29xA01);
            case 19:
                String strA0w = AbstractC22356AkH.A0w(obj2);
                if (AbstractC18130li.A0Q(strA0w)) {
                    C2JG c2jg = (C2JG) this.A00;
                    ImmutableList immutableList2 = ((Bs8) this.A03).A06.A01;
                    C24750yX.A0C(immutableList2);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator<E> it = immutableList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!((EmojiSet) next).A03.A01.isEmpty()) {
                            builder.add(next);
                        }
                    }
                    c2jg.A03(C1C4.A01(builder));
                } else {
                    ((C146636st) this.A02).A00((FbUserSession) this.A01, new ALD(this.A00, 0), AbstractC93744aC.A0r(strA0w), ((Bs8) this.A03).A0B ? AbstractC204819nj.A00 : C18170lm.A00);
                }
                return C0Es.A00;
            case 20:
                String str21 = (String) obj2;
                C24750yX.A0G(str21, 1);
                C169037vG.A0D(((C479229a) this.A01).A06, (C57162hE) this.A00, str21);
                ((C27857DAn) this.A02).A09(str21);
                C4H5 c4h5 = ((C24861Bmc) this.A03).A0C;
                COQ coq = COQ.A09;
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                C24750yX.A0G(immutableMap, 1);
                c4h5.ARf(new StickerLoggingEvent(coq, immutableMap));
                return C0Es.A00;
            case 21:
                C41681s6 c41681s64 = (C41681s6) obj;
                String str22 = (String) obj2;
                C24750yX.A0I(c41681s64, str22);
                CWQ cwq = (CWQ) AbstractC22356AkH.A0m(c41681s64, 82987);
                List list4 = (List) this.A00;
                C2JG c2jg2 = (C2JG) this.A02;
                int length2 = str22.length();
                if (length2 == 0) {
                    str22 = ((BS2) list4.get(AbstractC165627oS.A08(c2jg2))).A06;
                }
                C27556CxS c27556CxSA00 = cwq.A00("stax_gif_search_key");
                if (c27556CxSA00 != null) {
                    c27556CxSA00.A01(str22);
                }
                ((C1075453g) this.A01).A01(AbstractC22353AkE.A0q(AnonymousClass001.A1O(length2)));
                return C0Es.A00;
            case 22:
                BaseBundle baseBundle = (BaseBundle) obj2;
                C24750yX.A0G(baseBundle, 1);
                if (baseBundle.getInt("confirm_user_send_result") == 1) {
                    A2h.A00((FbUserSession) this.A01, (ThreadKey) this.A03, (Sticker) this.A02, (C137236bs) this.A00);
                }
                return C0Es.A00;
            case 23:
                C479229a c479229a = (C479229a) obj;
                long j5 = ((C49502Gb) obj2).A00;
                C24750yX.A0G(c479229a, 0);
                float fMin = Math.min(1.0f, (View.MeasureSpec.getSize(AbstractC49512Gc.A03(j5)) / c479229a.A06.A0E.A01(1.0f)) / 230.0f);
                float f2 = 150.0f * fMin;
                float f3 = fMin * 144.0f;
                float f4 = fMin * 81.0f;
                float f5 = fMin * 80.0f;
                C29Y c29y6 = C29X.A02;
                C29X c29xA0J = AbstractC165637oT.A0J(AbstractC22361AkM.A0Q(C0RG.A00, 0, AbstractC22352AkD.A04(f2 + f5)), f2, 0);
                C195979Ls c195979Ls = (C195979Ls) this.A03;
                C200749fl c200749fl = (C200749fl) this.A02;
                if (!c195979Ls.A05) {
                    c29xA0J = AbstractC22361AkM.A0P(c29xA0J, new C187118rD(c200749fl, 49));
                }
                C9YG c9yg = (C9YG) this.A01;
                MusicData musicData = (MusicData) this.A00;
                C41681s6 c41681s6AgU = c479229a.AgU();
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6AgU);
                C113955Wf c113955Wf = c195979Ls.A03;
                C18O.A1O(c113955Wf, 1, c9yg);
                C25062Bpr c25062Bpr = new C25062Bpr();
                c25062Bpr.A05 = c113955Wf;
                c25062Bpr.A00 = f2;
                c25062Bpr.A03 = f3;
                c25062Bpr.A02 = f4;
                c25062Bpr.A01 = f5;
                c25062Bpr.A06 = c9yg;
                c25062Bpr.A04 = AbstractC22358AkJ.A0H();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(c25062Bpr);
                MigColorScheme migColorScheme11 = c195979Ls.A02;
                C7pV c7pV = c195979Ls.A04;
                C18P.A1J(migColorScheme11, c7pV);
                C9OC c9oc = new C9OC();
                c9oc.A01 = migColorScheme11;
                c9oc.A02 = c113955Wf;
                c9oc.A03 = c7pV;
                c9oc.A00 = f2;
                c9oc.A04 = c9yg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(c9oc);
                if (musicData != null) {
                    FbUserSession fbUserSession11 = c195979Ls.A00;
                    String str23 = ((AbstractC187088rA) c113955Wf).A08;
                    String str24 = musicData.A0A;
                    int i6 = (int) c7pV.A00;
                    C6J1 c6j1A0Z = AbstractC22363AkO.A0Z(str24, str23, AbstractC22361AkM.A1a(fbUserSession11, str23, str24));
                    c6j1A0Z.A09 = i6;
                    c6j1A0Z.A08 = i6 + HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
                    C6J8 c6j8 = new C6J8(fbUserSession11);
                    c6j8.A02 = new VideoPlayerParams(c6j1A0Z);
                    C6J9 c6j9A01 = c6j8.A01();
                    AbstractC1521779z abstractC1521779z = c200749fl.A04;
                    C196219Mq c196219Mq = new C196219Mq();
                    c196219Mq.A00 = c6j9A01;
                    c196219Mq.A01 = abstractC1521779z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V3.A00(c196219Mq);
                }
                return C2H5.A0W(c41681s6AgU, c2h4A0V3, c29xA0J);
            case 24:
                C0BU c0bu3 = (C0BU) obj2;
                boolean zA0Q3 = C24750yX.A0Q(0, obj, c0bu3);
                C25123Bqq c25123Bqq = (C25123Bqq) this.A03;
                E96 e96 = (E96) this.A00;
                C167377sO c167377sO = (C167377sO) this.A01;
                Object obj10 = this.A02;
                Capabilities capabilities = c25123Bqq.A01;
                C186318pn c186318pn = (C186318pn) c0bu3.A01;
                C44101wk c44101wk = c25123Bqq.A00;
                C2YN c2yn = c25123Bqq.A04;
                Object obj11 = c186318pn.A01;
                C1GB c1gbA00 = C2YR.A00(c44101wk, c2yn, obj11, new C188138tl(capabilities, c25123Bqq.A05, null, 100, false, zA0Q3, false));
                C6ER c6er = c25123Bqq.A03;
                int size = c25123Bqq.A07.size();
                int i7 = c0bu3.A00;
                int iAgj = e96.Agj(c6er, size, i7);
                if (c1gbA00 == null) {
                    C18960nH.A0G("HScrollXmaComponent", AnonymousClass001.A0Z(obj11, AbstractC165597oP.A00(359), AnonymousClass001.A0k()));
                    return null;
                }
                C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                c26uA01.A27(AbstractC10760Rg.A0V("hscroll_custom_template_item_", i7));
                c26uA01.A2P(c1gbA00);
                Object obj12 = c186318pn.A00;
                if (obj12 != null) {
                    C29Y c29y7 = C29X.A02;
                    AbstractC22361AkM.A1D(c26uA01, AbstractC22361AkM.A0K(null, 0), C0RG.A1G, new C22428AlS(32, c0bu3, obj12, obj10, c25123Bqq), 2);
                }
                C26T c26t = c26uA01.A00;
                C29Y c29y8 = C29X.A02;
                return new C169417vu(c26t, AbstractC165637oT.A0I(null, 270.0d, 0), c167377sO.A00(iAgj));
            case 25:
                C39457IpL c39457IpL = (C39457IpL) obj2;
                boolean zA0V4 = C24750yX.A0V(obj, c39457IpL);
                C38505INy c38505INy = (C38505INy) this.A03;
                return new IQR((Drawable) this.A02, (C29X) this.A00, (C29X) ((Map) this.A01).get(c39457IpL.A05), c38505INy.A03, c38505INy.A04, c39457IpL, c38505INy.A06, c38505INy.A08, c38505INy.A09, c38505INy.A01, c38505INy.A0B, zA0V4);
            case 26:
                C120955my c120955my3 = (C120955my) obj;
                JSK jsk = (JSK) obj2;
                boolean zA0Q4 = C24750yX.A0Q(0, c120955my3, jsk);
                int i8 = 0;
                if (jsk instanceof C39458IpM) {
                    IO5 io5 = (IO5) this.A03;
                    Iterator<E> it2 = io5.A0E.iterator();
                    while (it2.hasNext() && !C24750yX.areEqual(((JSK) it2.next()).A00, jsk.A00)) {
                    }
                    C39458IpM c39458IpM = (C39458IpM) jsk;
                    Function1 function1 = io5.A0A;
                    C27806D5g c27806D5g = io5.A05;
                    EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
                    C29Y c29y9 = C29X.A02;
                    C24750yX.A0H(c39458IpM, zA0Q4 ? 1 : 0, function1);
                    C18O.A1P(c29y9, 5, c27806D5g);
                    C38543IPk c38543IPk = new C38543IPk();
                    c38543IPk.A03 = c39458IpM;
                    c38543IPk.A05 = function1;
                    c38543IPk.A00 = 2132018499;
                    c38543IPk.A04 = enumC40033Iyx;
                    c38543IPk.A01 = c29y9;
                    c38543IPk.A02 = c27806D5g;
                    c25225Bsc = c38543IPk;
                } else {
                    if (jsk instanceof C39453IpH) {
                        IO5 io52 = (IO5) this.A03;
                        Iterator<E> it3 = io52.A0E.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                i8 = -1;
                            } else if (!C24750yX.areEqual(((C39458IpM) it3.next()).A03, ((C39453IpH) jsk).A01)) {
                                i8++;
                            }
                        }
                        return new C38556IPx(io52.A05, (C39453IpH) jsk, io52.A07, io52.A08, i8);
                    }
                    if (jsk instanceof C39457IpL) {
                        IO5 io53 = (IO5) this.A03;
                        Iterator<E> it4 = io53.A0E.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                i8 = -1;
                            } else if (!C24750yX.areEqual(((C39458IpM) it4.next()).A03, ((C39457IpL) jsk).A08)) {
                                i8++;
                            }
                        }
                        return new IQR((Drawable) this.A02, (C29X) this.A00, (C29X) ((Map) this.A01).get(jsk.A00), null, io53.A05, (C39457IpL) jsk, null, io53.A07, null, i8, false, zA0Q4);
                    }
                    if (!(jsk instanceof C39455IpJ)) {
                        return C2H5.A0Q(c120955my3.A00, AbstractC165637oT.A0J(AbstractC22362AkN.A0E(), 8.0d, 0));
                    }
                    IO5 io54 = (IO5) this.A03;
                    Iterator<E> it5 = io54.A0E.iterator();
                    while (it5.hasNext() && !C24750yX.areEqual(((C39458IpM) it5.next()).A03, ((C39455IpJ) jsk).A05)) {
                    }
                    C39455IpJ c39455IpJ = (C39455IpJ) jsk;
                    Drawable drawable = (Drawable) this.A02;
                    C29X c29x = (C29X) this.A00;
                    C29X c29x2 = (C29X) ((Map) this.A01).get(jsk.A00);
                    Function1 function12 = io54.A09;
                    AbstractC93764aE.A0j(zA0Q4 ? 1 : 0, c39455IpJ, drawable, c29x);
                    C24750yX.A0G(function12, 5);
                    C24569Bhu c24569Bhu = new C24569Bhu();
                    c24569Bhu.A03 = c39455IpJ;
                    c24569Bhu.A00 = drawable;
                    c24569Bhu.A01 = c29x;
                    c24569Bhu.A02 = c29x2;
                    c24569Bhu.A04 = function12;
                    c25225Bsc = c24569Bhu;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25225Bsc;
            case 27:
                String str25 = (String) obj;
                C40352JAv c40352JAv = (C40352JAv) obj2;
                C24750yX.A0G(c40352JAv, 1);
                Function0 function02 = (Function0) this.A02;
                ((MobileConfigUnsafeContext) C1CO.A05(this.A01)).Ac4(function02.invoke() == null ? 72342913011426571L : 72342913011361034L);
                C2OO c2oo = c40352JAv.A02;
                C2OO c2oo2 = C2OO.SUMMARIZE_INBOX_FNF_MESSAGES;
                C41803Jns c41803Jns = (C41803Jns) this.A03;
                if (c2oo == c2oo2) {
                    boolean zA1S2 = AnonymousClass001.A1S(function02.invoke());
                    C62112rg c62112rgA0A = C18O.A0A(c41803Jns.A00, C18M.A00(1693));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A0H("action_type");
                        C62112rg.A07(c62112rgA0A, "view_name", zA1S2 ? 82 : 98);
                        AbstractC22356AkH.A16(C2ON.A0D, c62112rgA0A);
                    }
                } else {
                    C2ON c2on3 = (C2ON) this.A00;
                    String str26 = (String) function02.invoke();
                    String str27 = c40352JAv.A07;
                    long j6 = c40352JAv.A00;
                    long j7 = c40352JAv.A01;
                    C24750yX.A0G(str27, 2);
                    int i9 = str26 != null ? 82 : 98;
                    C23261Azt c23261Azt = new C23261Azt();
                    c23261Azt.A07("local_call_id", str26);
                    C23260Azs c23260Azs = new C23260Azs();
                    c23260Azs.A07("id", str27);
                    c23260Azs.A07("category", str25);
                    AbstractC22358AkJ.A17(c23260Azs, j6);
                    c23260Azs.A06("relative_position", Long.valueOf(j7));
                    String strA002 = ECE.A00(149);
                    c23261Azt.A02(c23260Azs, strA002);
                    C41803Jns.A00(c2on3, null, c23261Azt, c41803Jns, strA002, null, 1, i9, Integer.MIN_VALUE);
                }
                return C0Es.A00;
        }
    }
}
