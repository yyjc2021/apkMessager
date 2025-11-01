package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutStart;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public LifecycleOwner A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AnonymousClass714 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6BA A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC30163EAx A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70O A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C70q A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C72C A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AnonymousClass722 A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C70x A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70K A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC164877mu A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB6 A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C137236bs A0I;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1508870h A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C72A A0K;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1509470n A0L;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70F A0M;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70C A0N;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70M A0O;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1509170k A0P;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AnonymousClass716 A0Q;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70N A0R;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70B A0S;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass705 A0T;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C146356sR A0U;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C147186tn A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C72B A0W;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0X;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0Y;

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
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0c;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0d;

    public C9Q4() {
        super("AiBotComposerComponent");
    }

    public static C89744Gn A05(C41681s6 c41681s6) {
        return c41681s6.A0E(C9Q4.class, "AiBotComposerComponent", -493126859);
    }

    public static final C196479Nq A06(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC22548AnS interfaceC22548AnS, C4H5 c4h5, EnumC134246Ry enumC134246Ry, Integer num, Integer num2, int i, boolean z) {
        if (!z) {
            return null;
        }
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0c);
        int iCsH2 = interfaceC22548AnS.CsH(C0RG.A0e);
        Integer num3 = C0RG.A0Q;
        return new C196479Nq(c45761zk.A0A(enumC34131dQ, interfaceC22548AnS.CsH(num3)), null, c4h5, enumC134246Ry, num, num2, i, iCsH, iCsH2, interfaceC22548AnS.CsH(num3), interfaceC22548AnS.CsH(C0RG.A0H), true);
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw[] c51932RwArr;
        AnonymousClass722 anonymousClass722 = this.A0D;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, "TEXT_INPUT_TRANSITION_KEY", "MIC_BUTTON_TRANSITION_KEY");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA01.A03(anonymousClass488);
        c51932RwA01.A01(0.0f);
        c51932RwA01.A02(0.0f);
        c51932RwA01.A02 = new C2S0(new C43511vg(), 200);
        EnumC51922Rv enumC51922Rv2 = EnumC51922Rv.LOCAL;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv2, "thread_composer_component_transition");
        AnonymousClass488 anonymousClass4882 = C2IU.A07;
        AnonymousClass488 anonymousClass4883 = C2IU.A06;
        c51932RwA00.A06(anonymousClass4882, anonymousClass4883);
        c51932RwA00.A02 = new C2S0(new C43511vg(), 250);
        if (anonymousClass722 != null) {
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv2, "MIC_BUTTON_TRANSITION_KEY");
            c51932RwA002.A03(C2IU.A03);
            c51932RwA002.A01(0.0f);
            c51932RwA002.A02 = new C2S0(new AccelerateDecelerateInterpolator(), MapboxConstants.ANIMATION_DURATION_SHORT);
            C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv2, "VOICE_BUTTON_TRANSITION_KEY");
            c51932RwA003.A06(anonymousClass4882, anonymousClass4883);
            c51932RwA003.A02 = new C2S0(new AccelerateDecelerateInterpolator(), 250);
            C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "TEXT_INPUT_TRANSITION_KEY", "MIC_BUTTON_TRANSITION_KEY");
            c51932RwA012.A03(anonymousClass488);
            c51932RwA012.A01(0.0f);
            c51932RwA012.A02 = new C2S0(new C43511vg(), 200);
            c51932RwArr = new C51932Rw[]{c51932RwA003, c51932RwA002, c51932RwA012, c51932RwA00};
        } else {
            c51932RwArr = new C51932Rw[]{c51932RwA01, c51932RwA00};
        }
        return new C123295rH(c51932RwArr);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -493126859:
                C4AQ c4aq = c89744Gn.A00.A01;
                ComposerEvent composerEvent = ((C170877yM) obj).A00;
                C137236bs c137236bs = ((C9Q4) c4aq).A0I;
                C18P.A1I(c137236bs, composerEvent);
                AbstractC167517se.A02(c137236bs, composerEvent);
                break;
            case -288773448:
                EB6 eb6 = ((C9Q4) c89744Gn.A00.A01).A0H;
                C24750yX.A0G(eb6, 1);
                eb6.CLk(false);
                eb6.C5r(false, 0);
                break;
            case 1333727837:
                C9Q4 c9q4 = (C9Q4) c89744Gn.A00.A01;
                EB6 eb62 = c9q4.A0H;
                C70B c70b = c9q4.A0S;
                C24750yX.A0H(eb62, 1, c70b);
                eb62.CLk(true);
                eb62.C5r(true, c70b.A00);
                break;
            case 1719579098:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                View view = c112665Pu.A01;
                MotionEvent motionEvent = c112665Pu.A00;
                C9Q4 c9q42 = (C9Q4) c4aq2;
                C9QC c9qc = (C9QC) AbstractC165617oR.A0K(c41681s6);
                String strA0O = c41681s6.A0O();
                FbUserSession fbUserSession = c9q42.A01;
                C137236bs c137236bs2 = c9q42.A0I;
                C201409h7 c201409h7 = new C201409h7();
                c201409h7.A02 = strA0O;
                c201409h7.A00 = fbUserSession;
                c201409h7.A01 = c137236bs2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C168807us c168807us = (C168807us) c41681s6.A0N(c201409h7, strA0O, 6);
                if (c168807us == null) {
                    FbUserSession fbUserSession2 = c9q42.A01;
                    C137236bs c137236bs3 = c9q42.A0I;
                    C24750yX.A0I(fbUserSession2, c137236bs3);
                    c168807us = new C168807us(fbUserSession2, c137236bs3);
                    c41681s6.A0U(c201409h7, c168807us, strA0O, 6);
                }
                InterfaceC164877mu interfaceC164877mu = c9q42.A0G;
                EnumC168787uq enumC168787uq = c9qc.A00;
                C24750yX.A0J(view, motionEvent);
                C24750yX.A0G(enumC168787uq, 6);
                EnumC168787uq enumC168787uqA00 = c168807us.A00(motionEvent, view, enumC168787uq);
                if (enumC168787uqA00 != null && enumC168787uqA00 != enumC168787uq && c41681s6.A02 != null) {
                    c41681s6.A0S(new C52122Sr(new Object[]{interfaceC164877mu, enumC168787uqA00}, 0), "updateState:AiBotComposerComponent.updateAudioLongPressHoverState");
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x09fd  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0d04  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0d7f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0de4 A[PHI: r6
      0x0de4: PHI (r6v26 boolean) = (r6v21 boolean), (r6v27 boolean) binds: [B:159:0x087d, B:157:0x087a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0ec7  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0ed1  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0f13 A[PHI: r83
      0x0f13: PHI (r83v2 boolean) = (r83v1 boolean), (r83v4 boolean) binds: [B:337:0x0f09, B:339:0x0f11] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0f3d A[PHI: r60
      0x0f3d: PHI (r60v4 boolean) = (r60v2 boolean), (r60v5 boolean) binds: [B:334:0x0ed3, B:332:0x0ecf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0f40  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04bf  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        Integer num;
        boolean z;
        C9Q9 c9q9A2N;
        C9OX c9ox;
        C24901BnG c24901BnG;
        C1GB c1gbA0X;
        C9N3 c9n3;
        AnonymousClass271 anonymousClass271;
        C196409Nj c196409Nj;
        float f;
        boolean z2;
        C1GB c24883Bmy;
        AnonymousClass271 anonymousClass2712;
        C196029Lx c196029Lx;
        boolean z3;
        Integer num2;
        Integer num3;
        C1GB c24949Bo2;
        AnonymousClass271 anonymousClass2713;
        C9O3 c9o3;
        ActionModeCallbackC168917v4 actionModeCallbackC168917v4A00;
        int i;
        int iA00;
        String str;
        String strA00;
        C195679Ko c195679Ko;
        C24306Bdf c24306BdfA01;
        C26T c26t;
        C9OJ c9oj;
        BTH bth;
        C186398pv c186398pv;
        List list;
        List listA01;
        C9QC c9qc = (C9QC) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C6BA c6ba = this.A07;
        C137236bs c137236bs = this.A0I;
        C70O c70o = this.A0A;
        C70K c70k = this.A0F;
        C70N c70n = this.A0R;
        C147186tn c147186tn = this.A0V;
        C1508870h c1508870h = this.A0J;
        C70F c70f = this.A0M;
        C70M c70m = this.A0O;
        C1509170k c1509170k = this.A0P;
        C1509470n c1509470n = this.A0L;
        C70B c70b = this.A0S;
        AnonymousClass705 anonymousClass705 = this.A0T;
        C70C c70c = this.A0N;
        C146356sR c146356sR = this.A0U;
        C52052Sj c52052Sj = this.A02;
        C52052Sj c52052Sj2 = this.A03;
        C52052Sj c52052Sj3 = this.A04;
        ThreadKey threadKey = this.A05;
        Capabilities capabilities = this.A09;
        List list2 = this.A0Y;
        boolean z4 = this.A0c;
        C70q c70q = this.A0B;
        InterfaceC30163EAx interfaceC30163EAx = this.A08;
        C72A c72a = this.A0K;
        AnonymousClass716 anonymousClass716 = this.A0Q;
        C70x c70x = this.A0E;
        AnonymousClass714 anonymousClass714 = this.A06;
        C72B c72b = this.A0W;
        C72C c72c = this.A0C;
        AnonymousClass722 anonymousClass722 = this.A0D;
        boolean z5 = this.A0d;
        boolean z6 = this.A0Z;
        boolean z7 = this.A0a;
        boolean z8 = this.A0b;
        Integer num4 = this.A0X;
        LifecycleOwner lifecycleOwner = this.A00;
        String strA0O = c41681s6.A0O();
        C147186tn c147186tn2 = this.A0V;
        C201359gw c201359gw = new C201359gw();
        c201359gw.A01 = strA0O;
        c201359gw.A00 = c147186tn2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawable = (Drawable) c41681s6.A0N(c201359gw, strA0O, 0);
        Drawable drawable2 = drawable;
        if (drawable == null) {
            C147186tn c147186tn3 = this.A0V;
            C24750yX.A0G(c147186tn3, 1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            float[] fArr = new float[8];
            int i2 = 0;
            do {
                long jA08 = AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190009);
                C24750yX.A0C(c41681s6.A0E);
                fArr[i2] = C2H6.A00(r1, jA08);
                i2++;
            } while (i2 < 8);
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setColor(ColorStateList.valueOf(c147186tn3.A03.CsH(C0RG.A0Y)));
            c41681s6.A0U(c201359gw, gradientDrawable, strA0O, 0);
            drawable2 = gradientDrawable;
        }
        String strA0O2 = c41681s6.A0O();
        C147186tn c147186tn4 = this.A0V;
        C201339gu c201339gu = new C201339gu();
        c201339gu.A01 = strA0O2;
        c201339gu.A00 = c147186tn4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawable3 = (Drawable) c41681s6.A0N(c201339gu, strA0O2, 1);
        Drawable drawable4 = drawable3;
        if (drawable3 == null) {
            C147186tn c147186tn5 = this.A0V;
            int i3 = 0;
            C24750yX.A0G(c147186tn5, 0);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            float[] fArr2 = new float[8];
            do {
                fArr2[i3] = 100.0f;
                i3++;
            } while (i3 < 8);
            gradientDrawable2.setCornerRadii(fArr2);
            gradientDrawable2.setColor(ColorStateList.valueOf(c147186tn5.A03.CsH(C0RG.A0Y)));
            c41681s6.A0U(c201339gu, gradientDrawable2, strA0O2, 1);
            drawable4 = gradientDrawable2;
        }
        String strA0O3 = c41681s6.A0O();
        FbUserSession fbUserSession2 = this.A01;
        C137236bs c137236bs2 = this.A0I;
        C9h8 c9h8 = new C9h8();
        c9h8.A02 = strA0O3;
        c9h8.A00 = fbUserSession2;
        c9h8.A01 = c137236bs2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4H5 c4h5 = (C4H5) c41681s6.A0N(c9h8, strA0O3, 3);
        C4H5 aja = c4h5;
        if (c4h5 == null) {
            C137236bs c137236bs3 = this.A0I;
            C24750yX.A0G(c137236bs3, 1);
            aja = new AJA(c137236bs3);
            c41681s6.A0U(c9h8, aja, strA0O3, 3);
        }
        String strA0O4 = c41681s6.A0O();
        C137236bs c137236bs4 = this.A0I;
        C201329gt c201329gt = new C201329gt();
        c201329gt.A01 = strA0O4;
        c201329gt.A00 = c137236bs4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) c41681s6.A0N(c201329gt, strA0O4, 5);
        InterfaceC12750aj c62952t3 = interfaceC12750aj;
        if (interfaceC12750aj == null) {
            C137236bs c137236bs5 = this.A0I;
            C24750yX.A0G(c137236bs5, 0);
            c62952t3 = new C62952t3(c137236bs5, 7);
            c41681s6.A0U(c201329gt, c62952t3, strA0O4, 5);
        }
        String strA0O5 = c41681s6.A0O();
        C137236bs c137236bs6 = this.A0I;
        C201349gv c201349gv = new C201349gv();
        c201349gv.A01 = strA0O5;
        c201349gv.A00 = c137236bs6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC12750aj interfaceC12750aj2 = (InterfaceC12750aj) c41681s6.A0N(c201349gv, strA0O5, 4);
        InterfaceC12750aj c62952t32 = interfaceC12750aj2;
        if (interfaceC12750aj2 == null) {
            C137236bs c137236bs7 = this.A0I;
            C24750yX.A0G(c137236bs7, 0);
            c62952t32 = new C62952t3(c137236bs7, 8);
            c41681s6.A0U(c201349gv, c62952t32, strA0O5, 4);
        }
        EnumC168787uq enumC168787uq = c9qc.A00;
        int i4 = 0;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1L(c6ba, 2, c137236bs);
        C24750yX.A0G(c70o, 4);
        C18O.A1O(c70k, 5, c70n);
        int i5 = 7;
        C24750yX.A0G(c147186tn, 7);
        AbstractC165637oT.A1O(c1508870h, c70f);
        AbstractC93764aE.A15(c70m, c1509170k, c1509470n);
        C24750yX.A0G(c70b, 13);
        C24750yX.A0G(anonymousClass705, 14);
        AbstractC93764aE.A0l(15, c70c, c146356sR, c52052Sj);
        C24750yX.A0G(c52052Sj3, 19);
        C24750yX.A0G(threadKey, 20);
        C24750yX.A0G(capabilities, 21);
        C24750yX.A0G(list2, 22);
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(enumC168787uq, 45);
        C273418w c273418wA0M = AbstractC165607oQ.A0M();
        C273418w c273418wA00 = C273318u.A00(67371);
        C273418w c273418wA002 = C273318u.A00(68485);
        C273418w c273418wA003 = C273518x.A00(67762);
        C273418w c273418wA004 = C273518x.A00(68056);
        C273418w c273418wA005 = C273518x.A00(69541);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65996);
        C273418w c273418wA006 = C273518x.A00(67782);
        C25W.A01(null, new ComposerOnCreateLayoutStart(C18O.A03(threadKey)));
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        C24750yX.A0C(interfaceC22548AnS);
        C5NW c5nw = (C5NW) interfaceC22548AnS;
        C142566lf c142566lf = c70n.A01;
        if (c142566lf != null && (anonymousClass722 == null || c70n.A00 != 5)) {
            C195339Jg c195339JgA06 = C9Q5.A06(c41681s6);
            c195339JgA06.A2Q(fbUserSession);
            c195339JgA06.A01.A02 = A05(c41681s6);
            c195339JgA06.A2P(c70n.A00);
            c195339JgA06.A2R(c5nw);
            c195339JgA06.A2T(c147186tn);
            c195339JgA06.A2S(c142566lf);
            C9Q5 c9q5A2N = c195339JgA06.A2N();
            C24750yX.A0C(c9q5A2N);
            return c9q5A2N;
        }
        int i6 = c147186tn.A00;
        int iCsH = c5nw.CsH(C0RG.A0R);
        C0M4 c0m4 = c273418wA003.A00;
        C34781ei c34781ei = (C34781ei) c0m4.get();
        String strA0g = C18O.A0g(threadKey);
        int iCsH2 = ((c34781ei.A1T(strA0g) && C18N.A1X(AbstractC165617oR.A0Q(c273418wA006), 72341950940192769L)) || (num = c147186tn.A04) == null) ? c5nw.CsH(C0RG.A0u) : num.intValue();
        boolean z9 = c70f.A06;
        if (!z9) {
            z = c70k.A05;
        }
        C142566lf c142566lf2 = c70o.A00;
        C87V c87v = c1509170k.A00;
        C7JN c7jn = c1509470n.A00;
        boolean z10 = anonymousClass705.A03;
        boolean z11 = z10 || c70k.A05 || (c70x != null && (c70x.A01.isEmpty() ^ true));
        boolean z12 = c70k.A05;
        C137926d9 c137926d9 = new C137926d9(false);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C7v1 c7v1 = null;
        if (anonymousClass714 != null && anonymousClass714.A01) {
            C29Y c29y = C29X.A02;
            C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), C0RG.A00, AbstractC168877uz.A00(C41681s6.A00(c41681s6)), 2);
            C22382Aki c22382Aki = new C22382Aki(c137236bs, 11);
            int i7 = i6;
            if (z) {
                i7 = iCsH;
            }
            arrayListA0t.add(new C24950Bo3(fbUserSession, c29xA01, c22382Aki, i7));
        }
        if (!arrayListA0t.isEmpty()) {
            Integer num5 = c147186tn.A04;
            c7v1 = new C7v1(arrayListA0t, new C22382Aki(c137236bs, 12), num5 != null ? num5.intValue() : interfaceC22548AnS.CsH(C0RG.A0u), c147186tn.A01, !anonymousClass705.A05);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(iCsH2);
        boolean z13 = c70m.A02;
        C197039Pw c197039Pw = null;
        if (z13 && c142566lf2 == null) {
            C9JI c9jiA05 = C197039Pw.A05(c41681s6);
            C89744Gn c89744GnA05 = A05(c41681s6);
            C197039Pw c197039Pw2 = c9jiA05.A01;
            c197039Pw2.A04 = c89744GnA05;
            c197039Pw2.A05 = c70m;
            c9jiA05.A02.set(0);
            c9jiA05.A01.A02 = c5nw.CsH(C0RG.A0c);
            c9jiA05.A01.A01 = c5nw.CsH(C0RG.A0e);
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(c273418wA0M);
            C34781ei c34781ei2 = (C34781ei) c0m4.get();
            C18O.A1L(interfaceC22548AnS, 2, c45761zkA0D);
            C24750yX.A0G(c34781ei2, 5);
            GGV ggvA01 = AbstractC30428EMr.A00().A01();
            c9jiA05.A01.A03 = new BTS(AbstractC93734aB.A1E(new C196479Nq[]{ggvA01 != null ? A06(EnumC34131dQ.A5k, c45761zkA0D, interfaceC22548AnS, aja, EnumC134246Ry.A04, 2132023731, 0, 2132023732, c34781ei2.A1O(threadKey, capabilities, AbstractC93754aD.A1Y(C273518x.A00(67656)), false)) : null, ggvA01 != null ? A06(EnumC34131dQ.A4Y, c45761zkA0D, interfaceC22548AnS, aja, EnumC134246Ry.A05, 2132023735, 0, 2132023736, c34781ei2.A1N(threadKey, capabilities)) : null}), 1);
            AbstractC88894Cm.A05(c9jiA05.A02, c9jiA05.A03, 1);
            c9jiA05.A0D();
            c197039Pw = c9jiA05.A01;
        }
        c26uA01.A2P(c197039Pw);
        if (c142566lf2 != null) {
            C9JW c9jwA05 = C9Q9.A05(c41681s6);
            C9Q9 c9q9 = c9jwA05.A01;
            c9q9.A00 = fbUserSession;
            BitSet bitSet = c9jwA05.A02;
            bitSet.set(2);
            c9q9.A03 = c5nw.A00;
            bitSet.set(1);
            c9q9.A05 = c147186tn.A04;
            if (!c70b.A03) {
                boolean z14 = z9 ? false : true;
                c9q9.A06 = z14;
                bitSet.set(3);
                c9q9.A04 = c142566lf2;
                bitSet.set(0);
                C89744Gn c89744GnA052 = A05(c41681s6);
                C9Q9 c9q92 = c9jwA05.A01;
                c9q92.A01 = c89744GnA052;
                c9q92.A02 = threadKey;
                c9q9A2N = c9jwA05.A2N();
            }
        } else {
            c9q9A2N = null;
        }
        c26uA01.A2P(c9q9A2N);
        if (anonymousClass716 == null || (c186398pv = anonymousClass716.A00) == null || (list = (List) c186398pv.A00) == null || list.isEmpty() || ((((C9HX) AbstractC12100Xa.A0U(list)).A04 != C9YZ.A07 && c70b.A03 && anonymousClass722 == null) || ((c72c != null && c72c.A01) || (anonymousClass722 != null && (!anonymousClass722.A03 || anonymousClass722.A05))))) {
            c9ox = null;
        } else {
            if (c72b == null || !c72b.A00) {
                listA01 = list;
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object) new C9HX(null, null, C9YZ.A04, null, C18N.A0t(c41681s6.A0C, 2132018738), null, null, null, null, null, -1, 0L));
                builder.addAll(list);
                listA01 = C1C4.A01(builder);
            }
            C24750yX.A0C(interfaceC22548AnS);
            boolean z15 = !C18N.A1X(C1CO.A09(c0m4), 36321052367340632L);
            if (C18N.A1X(C1CO.A09(c0m4), 36321052367275095L)) {
                c0m4.get();
                C9YD c9yd = !C34781ei.A0J() ? C9YD.A04 : C9YD.A02;
                C0M4 c0m42 = c273418wA004.A00;
                Integer numA02 = ((C168837uv) c0m42.get()).A02(fbUserSession, threadKey, list);
                C168837uv c168837uv = (C168837uv) c0m42.get();
                Context contextA00 = C41681s6.A00(c41681s6);
                if (c72b != null) {
                    boolean z16 = c72b.A00;
                    if (anonymousClass722 != null) {
                        boolean z17 = true;
                        if (anonymousClass722.A01 == null) {
                            z17 = false;
                            Integer num6 = anonymousClass722 == null ? null : anonymousClass722.A01;
                            C194919Hg c194919HgA01 = c168837uv.A01(contextA00, fbUserSession, threadKey, c147186tn, num6, list, z16, z17);
                            C139736gO c139736gO = (C139736gO) C273418w.A0D(((C205509oy) AbstractC272018e.A05(66301)).A00);
                            String str2 = anonymousClass716.A01;
                            boolean zA1Q = ((C34781ei) c0m4.get()).A1Q(threadKey, true);
                            boolean z18 = false;
                            if (anonymousClass722 != null) {
                                z18 = true;
                                boolean z19 = anonymousClass722.A04 ? false : true;
                                c9ox = new C9OX(fbUserSession, c9yd, c194919HgA01, interfaceC22548AnS, interfaceC30163EAx, null, c139736gO, null, numA02, str2, listA01, new C29973E3o(c137236bs, 7), z15, false, false, z18, zA1Q, z18, z19);
                            }
                        }
                    }
                }
            }
        }
        c26uA01.A2P(c9ox);
        if (c70q == null || (bth = c70q.A00) == null) {
            c24901BnG = null;
        } else {
            C24750yX.A0G(interfaceC22548AnS, 2);
            c24901BnG = new C24901BnG();
            c24901BnG.A00 = bth;
            c24901BnG.A01 = interfaceC22548AnS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c26uA01.A2P(c24901BnG);
        if (c87v != null && !z13 && c142566lf2 == null) {
            C147916v2 c147916v2 = (C147916v2) C273418w.A0D(c273418wA02);
            boolean zA01 = AbstractC148016vC.A01(fbUserSession, threadKey);
            boolean zA1S = AnonymousClass001.A1S(anonymousClass722);
            C9OP c9op = new C9OP(lifecycleOwner, fbUserSession, c6ba, c5nw.A00, aja, c87v, c147916v2.A00(threadKey), null, null, null, null, i6, zA01);
            c1gbA0X = c9op;
            if (zA1S) {
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                c26uA012.A15(c5nw.CsH(C0RG.A0u));
                c1gbA0X = AbstractC165607oQ.A0X(c26uA012, c9op);
            }
        } else if (c1509170k.A04) {
            MigColorScheme migColorScheme = c5nw.A00;
            c273418wA002.get();
            boolean zA012 = C31481Sx.A01();
            C24750yX.A0G(migColorScheme, 3);
            C196309Mz c196309Mz = new C196309Mz();
            c196309Mz.A00 = fbUserSession;
            c196309Mz.A02 = aja;
            c196309Mz.A01 = migColorScheme;
            c196309Mz.A03 = zA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0X = c196309Mz;
        } else {
            c1gbA0X = null;
        }
        c26uA01.A2P(c1gbA0X);
        if (c7jn == null || !z10) {
            c9n3 = null;
        } else {
            MigColorScheme migColorScheme2 = c5nw.A00;
            boolean zA1T = AnonymousClass001.A1T(c87v);
            int iAp2 = migColorScheme2.Ap2();
            boolean z20 = migColorScheme2 instanceof DarkColorScheme;
            Context context = c41681s6.A0C;
            int i8 = C01903.background;
            if (z20) {
                i8 = C01903.background_dark;
            }
            Drawable drawable5 = context.getDrawable(i8);
            int iB7S = migColorScheme2.B7S();
            Typeface typefaceA00 = AbstractC49822Hj.A04(C29T.A03).A00(context);
            int iB7S2 = migColorScheme2.B7S();
            C29T c29t = C29T.A02;
            Typeface typefaceA002 = AbstractC49822Hj.A04(c29t).A00(context);
            long jA05 = C18O.A05(EnumC45451zD.A07);
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            long jA052 = C18O.A05(enumC45451zD);
            int iBCT = migColorScheme2.BCT();
            long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
            Typeface typefaceA003 = AbstractC49822Hj.A04(c29t).A00(context);
            C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
            AbstractC165607oQ.A1M(c195349JhA05);
            c195349JhA05.A2P(migColorScheme2);
            C29Y c29y2 = C29X.A02;
            AbstractC49322Fi.A00(c195349JhA05, C61692qy.A01(null, C0RG.A00, C28u.FLEX_END, 1));
            c195349JhA05.A17(2132035599);
            c195349JhA05.A0L();
            c195349JhA05.A01.A04 = false;
            AbstractC165617oR.A1E(c195349JhA05, enumC45451zD);
            c195349JhA05.A01.A00 = C9YR.A04;
            C196989Pr c196989PrA2N = c195349JhA05.A2N();
            C24750yX.A0C(c196989PrA2N);
            int iBHB = migColorScheme2.BHB();
            int iB7P = migColorScheme2.B7P();
            long jA04 = AbstractC165617oR.A04();
            long jA053 = C18O.A05(enumC45451zD);
            C18O.A1Q(typefaceA00, 6, typefaceA002);
            C9HI c9hi = new C9HI();
            c9hi.A0K = zA1T;
            c9hi.A01 = iAp2;
            c9hi.A0I = drawable5;
            c9hi.A06 = iB7S;
            c9hi.A0E = Float.floatToRawIntBits(AbstractC165607oQ.A03(r3)) | 9221683186994511872L;
            c9hi.A0H = typefaceA00;
            c9hi.A03 = iB7S2;
            c9hi.A0C = Float.floatToRawIntBits(AbstractC165607oQ.A03(c29t)) | 9221683186994511872L;
            c9hi.A0G = typefaceA002;
            c9hi.A09 = jA05;
            c9hi.A0A = jA052;
            c9hi.A02 = iBCT;
            c9hi.A07 = jA0A;
            c9hi.A0F = typefaceA003;
            c9hi.A0J = c196989PrA2N;
            c9hi.A04 = iBHB;
            c9hi.A05 = iB7P;
            c9hi.A0D = jA04;
            c9hi.A08 = jA053;
            c9hi.A0B = jA04;
            c9hi.A00 = 70.0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9n3 = new C9N3();
            c9n3.A00 = fbUserSession;
            c9n3.A01 = c7jn;
            c9n3.A03 = c9hi;
            c9n3.A02 = aja;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c26uA01.A2P(c9n3);
        if (z12 && c70k.A06) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0G();
            C196079Mc c196079Mc = new C196079Mc();
            c196079Mc.A00 = enumC168787uq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A01.A2P(c196079Mc);
            AbstractC165617oR.A1C(anonymousClass273A01, EnumC45451zD.A05);
            anonymousClass271 = anonymousClass273A01.A00;
        } else {
            anonymousClass271 = null;
        }
        c26uA01.A2P(anonymousClass271);
        if (c72b == null || !c72b.A00) {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0Z(0.0f);
            anonymousClass273A012.A1o(C28u.STRETCH);
            anonymousClass273A012.A2R(C28u.FLEX_END);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
            AbstractC93744aC.A1D(anonymousClass273A012, enumC45451zD2);
            AbstractC165617oR.A1C(anonymousClass273A012, enumC45451zD2);
            anonymousClass273A012.A1G(C01882._name_removed__res_0x7f190043);
            if (z12) {
                C0M4 c0m43 = c273418wA0M.A00;
                int iA01 = ((C45761zk) c0m43.get()).A01();
                boolean zA1W = C18O.A1W(enumC168787uq, EnumC168787uq.A02);
                int iCsH3 = c5nw.CsH(C0RG.A0V);
                int iA012 = ((C45761zk) c0m43.get()).A01();
                int i9 = i6;
                if (z) {
                    i9 = iCsH;
                }
                C89744Gn c89744GnA053 = A05(c41681s6);
                C29Y c29y3 = C29X.A02;
                C29X c29xA0L = AbstractC165637oT.A0L(C61672qw.A00(C61692qy.A01(null, C0RG.A00, AbstractC168877uz.A00(C41681s6.A00(c41681s6)), 2), C0RG.A0C, 0.0f, 1), AbstractC165607oQ.A0r(0, C18O.A05(EnumC45451zD.A07)), 0, AbstractC480029j.A00(new C479229a(c41681s6)));
                c196409Nj = new C196409Nj();
                c196409Nj.A07 = c70k;
                c196409Nj.A01 = i6;
                c196409Nj.A04 = i9;
                c196409Nj.A08 = zA1W;
                c196409Nj.A02 = iCsH3;
                c196409Nj.A00 = iA01;
                c196409Nj.A03 = iA012;
                c196409Nj.A05 = c89744GnA053;
                c196409Nj.A06 = c29xA0L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c196409Nj = null;
            }
            anonymousClass273A012.A2P(c196409Nj);
            if (z12) {
                f = 100.0f;
                z2 = false;
                c24883Bmy = null;
            } else {
                ActionModeCallbackC168917v4 actionModeCallbackC168917v4A002 = null;
                AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A013.A0Y(1.0f);
                anonymousClass273A013.A0Z(1.0f);
                anonymousClass273A013.A2C("thread_composer_component_transition");
                C89744Gn c89744GnA054 = A05(c41681s6);
                if (c72a != null) {
                    actionModeCallbackC168917v4A002 = c72a.A00(true, true);
                    actionModeCallbackC168917v4A00 = c72a.A00(false, true);
                } else {
                    actionModeCallbackC168917v4A00 = null;
                }
                int i10 = C01882._name_removed__res_0x7f19001b;
                if (c72c != null) {
                    boolean z21 = true;
                    if (!c72c.A01) {
                        z21 = false;
                        Boolean boolValueOf = c72c == null ? null : Boolean.valueOf(c72c.A06);
                        z2 = false;
                        if (C18O.A1Y(boolValueOf, true)) {
                            strA00 = "";
                        } else {
                            if (!threadKey.A14() || z21) {
                                if (anonymousClass722 == null || (str = anonymousClass722.A02) == null) {
                                    i = 2132029673;
                                    if (z21) {
                                    }
                                    iA00 = ((C168927v5) C273418w.A0D(c273418wA00)).A00(fbUserSession, threadKey, i, z21);
                                } else if (!z21) {
                                    strA00 = StringLocaleUtil.A00(c41681s6.A0P(2132029667), str);
                                }
                                i = 2132029668;
                                iA00 = ((C168927v5) C273418w.A0D(c273418wA00)).A00(fbUserSession, threadKey, i, z21);
                            } else {
                                iA00 = 2132029666;
                            }
                            strA00 = c41681s6.A0P(iA00);
                        }
                        if (c1508870h.A00.isEmpty() && list2.isEmpty()) {
                            c195679Ko = null;
                        } else {
                            C29Y c29y4 = C29X.A02;
                            C18O.A1L(c29y4, 2, interfaceC22548AnS);
                            c195679Ko = new C195679Ko();
                            c195679Ko.A00 = fbUserSession;
                            c195679Ko.A01 = c29y4;
                            c195679Ko.A02 = interfaceC22548AnS;
                            c195679Ko.A03 = c137236bs;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        int i11 = C01882._name_removed__res_0x7f190002;
                        if (c70x != null) {
                            LinkedHashMap linkedHashMap = c70x.A01;
                            if (!linkedHashMap.isEmpty()) {
                                Collection collectionValues = linkedHashMap.values();
                                C24750yX.A0C(collectionValues);
                                List listA0m = AbstractC12100Xa.A0m(collectionValues);
                                C27837D8x c27837D8x = C27837D8x.A00;
                                Object obj = c62952t3.get();
                                C24750yX.A0C(obj);
                                Object obj2 = c62952t32.get();
                                C24750yX.A0C(obj2);
                                c24306BdfA01 = c27837D8x.A01(listA0m, (Function1) obj, (Function1) obj2);
                            } else {
                                c24306BdfA01 = null;
                            }
                            boolean zA00 = ((C146316sN) C273418w.A0D(c273418wA005)).A00(fbUserSession, threadKey);
                            int i12 = C01882._name_removed__res_0x7f19001b;
                            if (anonymousClass722 != null) {
                                i12 = C01882._name_removed__res_0x7f190014;
                            }
                            int i13 = C01882._name_removed__res_0x7f190008;
                            int i14 = C01882._name_removed__res_0x7f190019;
                            C29Y c29y5 = C29X.A02;
                            anonymousClass273A013.A2P(new C168937v6(actionModeCallbackC168917v4A002, actionModeCallbackC168917v4A00, fbUserSession, c195679Ko, c7v1, c24306BdfA01, false ? 1 : 0, c41681s6, c89744GnA054, AbstractC165627oS.A0X(c41681s6, null, EnumC51922Rv.LOCAL, "TEXT_INPUT_TRANSITION_KEY"), interfaceC30163EAx, c137236bs, anonymousClass705, c146356sR, c147186tn, false ? 1 : 0, false ? 1 : 0, strA00, false ? 1 : 0, false ? 1 : 0, i4, C01882._name_removed__res_0x7f190009, i10, i13, i12, i10, false ? 1 : 0, i14, false ? 1 : 0, false ? 1 : 0, i11, 1017151488, i5, zA00, false ? 1 : 0, false ? 1 : 0));
                            if (c72c == null || !c72c.A06) {
                                f = 100.0f;
                                anonymousClass273A013.A1Q(drawable2);
                                c24883Bmy = anonymousClass273A013.A00;
                            } else {
                                f = 100.0f;
                                C29X c29xA00 = C61672qw.A00(C61672qw.A00(null, C0RG.A00, 100.0f, 0), C0RG.A01, 100.0f, 0);
                                anonymousClass273A013.A1Q(drawable4);
                                c24883Bmy = new C24883Bmy(anonymousClass273A013.A00, c29xA00);
                            }
                        }
                    }
                }
            }
            anonymousClass273A012.A2P(c24883Bmy);
            if (z12) {
                AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A014.A0G();
                anonymousClass273A014.A0W(1.0f);
                C9JZ c9jzA05 = C8tN.A05(c41681s6);
                c9jzA05.A01.A00 = fbUserSession;
                c9jzA05.A02.set(1);
                c9jzA05.A0q(f);
                c9jzA05.A1G(C01882._name_removed__res_0x7f190015);
                C8tN c8tN = c9jzA05.A01;
                c8tN.A02 = c52052Sj;
                c8tN.A03 = c52052Sj2;
                c8tN.A04 = c52052Sj3;
                c9jzA05.A01.A01 = A05(c41681s6);
                c9jzA05.A29("AudioWaveformComposer");
                C8tN c8tN2 = c9jzA05.A01;
                c8tN2.A05 = c5nw;
                BitSet bitSet2 = c9jzA05.A02;
                bitSet2.set(2);
                c8tN2.A06 = c147186tn;
                bitSet2.set(0);
                boolean z22 = c70k.A06;
                if (!z22) {
                    boolean z23 = c137926d9.A02(threadKey);
                    C8tN c8tN3 = c9jzA05.A01;
                    c8tN3.A07 = z23;
                    c8tN3.A08 = z22;
                    anonymousClass273A014.A2P(c9jzA05.A2N());
                    if (z22 || !c137926d9.A02(threadKey)) {
                        c9o3 = null;
                    } else {
                        C89744Gn c89744GnA055 = A05(c41681s6);
                        c9o3 = new C9O3();
                        c9o3.A00 = C01882._name_removed__res_0x7f190015;
                        c9o3.A02 = c147186tn;
                        c9o3.A01 = c89744GnA055;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    anonymousClass273A014.A2P(c9o3);
                    anonymousClass2712 = anonymousClass273A014.A00;
                }
            } else {
                anonymousClass2712 = null;
            }
            anonymousClass273A012.A2P(anonymousClass2712);
            if (c72c != null && c72c.A01 && c72c.A07) {
                boolean z24 = c72c.A02;
                if (c72c.A05) {
                    boolean z25 = c72c.A06 ? false : true;
                    if (anonymousClass722 != null) {
                        boolean z26 = anonymousClass722.A07;
                        C29Y c29y6 = C29X.A02;
                        C29X c29xA002 = C61672qw.A00(AbstractC165627oS.A0X(c41681s6, C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(z26 ? 8.0d : 16.0d)), EnumC51922Rv.LOCAL, "MIC_BUTTON_TRANSITION_KEY"), C0RG.A0C, 0.0f, 1);
                        C24750yX.A0G(interfaceC22548AnS, 4);
                        c196029Lx = new C196029Lx();
                        c196029Lx.A00 = fbUserSession;
                        c196029Lx.A04 = c137236bs;
                        c196029Lx.A01 = c29xA002;
                        c196029Lx.A02 = interfaceC22548AnS;
                        c196029Lx.A06 = !z24;
                        c196029Lx.A05 = z25;
                        c196029Lx.A03 = interfaceC30163EAx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            } else {
                c196029Lx = null;
            }
            anonymousClass273A012.A2P(c196029Lx);
            AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A015.A0E();
            if (c70k.A06) {
                AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                AbstractC93744aC.A1D(anonymousClass273A016, EnumC45451zD.A07);
                c24949Bo2 = anonymousClass273A016.A00;
            } else if (z11) {
                int i15 = c147186tn.A02;
                if (c72c != null) {
                    boolean z27 = c72c.A01;
                    int iCsH4 = (anonymousClass722 == null || (num2 = anonymousClass722.A00) == null) ? interfaceC22548AnS.CsH(C0RG.A0L) : num2.intValue();
                    C29Y c29y7 = C29X.A02;
                    C29X c29xA012 = C61692qy.A01(AbstractC165627oS.A0X(c41681s6, C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, AbstractC165627oS.A0B()), C0RG.A06, 0, AbstractC480029j.A04(new C479229a(c41681s6))), EnumC51922Rv.LOCAL, "SEND_BUTTON_TRANSITION_KEY"), C0RG.A08, AbstractC76793hO.A00(91), 2);
                    boolean z28 = false;
                    if (c70x != null && (!c70x.A01.isEmpty())) {
                        z28 = true;
                    }
                    C89744Gn c89744GnA056 = A05(c41681s6);
                    if (!z27 || anonymousClass722 == null) {
                        z3 = false;
                        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
                        AbstractC165607oQ.A1O(c41681s6);
                        EnumC78663l7 enumC78663l7 = EnumC78663l7.A1B;
                        Integer num7 = C0RG.A0C;
                        Integer num8 = C0RG.A00;
                        c24949Bo2 = new C24949Bo2(C80T.A00(C86N.A00(enumC78663l7, num7, num8), scaleType, fbUserSession, c41681s6, c89744GnA056, C80U.A00(C61672qw.A00(C61682qx.A00(null, num8, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190009)), C0RG.A0Y, 1.0f, 1), C0RG.A1G, AbstractC480029j.A04(new C479229a(c41681s6))), interfaceC30163EAx, -1, i15, 1536, z12, z11, true, z28, false, false, z8, z3), c29xA012, Integer.valueOf(iCsH4), C01882._name_removed__res_0x7f190002);
                    } else {
                        z3 = true;
                        if (!anonymousClass722.A06) {
                        }
                        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
                        AbstractC165607oQ.A1O(c41681s6);
                        EnumC78663l7 enumC78663l72 = EnumC78663l7.A1B;
                        Integer num72 = C0RG.A0C;
                        Integer num82 = C0RG.A00;
                        c24949Bo2 = new C24949Bo2(C80T.A00(C86N.A00(enumC78663l72, num72, num82), scaleType2, fbUserSession, c41681s6, c89744GnA056, C80U.A00(C61672qw.A00(C61682qx.A00(null, num82, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190009)), C0RG.A0Y, 1.0f, 1), C0RG.A1G, AbstractC480029j.A04(new C479229a(c41681s6))), interfaceC30163EAx, -1, i15, 1536, z12, z11, true, z28, false, false, z8, z3), c29xA012, Integer.valueOf(iCsH4), C01882._name_removed__res_0x7f190002);
                    }
                }
            } else if (c72c != null && c72c.A01 && c72c.A07) {
                if (anonymousClass722 != null && anonymousClass722.A07) {
                    z2 = true;
                }
                C29Y c29y8 = C29X.A02;
                C29X c29xA003 = C61672qw.A00(C61682qx.A00(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), C0RG.A00, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190009)), C0RG.A0Y, 1.0f, 1);
                if (z2) {
                    C29X c29xA004 = C61682qx.A00(AbstractC165627oS.A0X(c41681s6, C61682qx.A00(null, C0RG.A09, 0, AbstractC165627oS.A0B()), EnumC51922Rv.LOCAL, "END_CALL_BUTTON_TRANSITION_KEY"), C0RG.A06, 0, AbstractC480029j.A04(new C479229a(c41681s6)));
                    int iCsH5 = c5nw.CsH(C0RG.A0l);
                    ImageView.ScaleType scaleType3 = ImageView.ScaleType.CENTER;
                    C29V c29v = C29V.A0G;
                    MigColorScheme migColorScheme3 = c5nw.A00;
                    C29T c29t2 = C29T.A0C;
                    C24750yX.A0G(migColorScheme3, 11);
                    C9MQ c9mq = new C9MQ();
                    c9mq.A02 = fbUserSession;
                    c9mq.A09 = c137236bs;
                    c9mq.A03 = c29xA003;
                    c9mq.A07 = c5nw;
                    c9mq.A08 = interfaceC30163EAx;
                    c9mq.A0A = z2;
                    c9mq.A00 = iCsH5;
                    c9mq.A01 = scaleType3;
                    c9mq.A04 = c29v;
                    c9mq.A05 = c29t2;
                    c9mq.A06 = migColorScheme3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c24949Bo2 = new C24949Bo2(c9mq, c29xA004, Integer.valueOf(c5nw.CsH(C0RG.A0V)), C01882._name_removed__res_0x7f190002);
                } else {
                    C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, C61682qx.A00(null, C0RG.A09, 0, AbstractC165617oR.A06()), EnumC51922Rv.LOCAL, "END_CALL_BUTTON_TRANSITION_KEY");
                    int iCsH6 = c5nw.CsH(C0RG.A0l);
                    ImageView.ScaleType scaleType4 = ImageView.ScaleType.CENTER;
                    C29V c29v2 = C29V.A0G;
                    MigColorScheme migColorScheme4 = c5nw.A00;
                    C29T c29t3 = C29T.A0C;
                    C24750yX.A0G(migColorScheme4, 11);
                    C9MQ c9mq2 = new C9MQ();
                    c9mq2.A02 = fbUserSession;
                    c9mq2.A09 = c137236bs;
                    c9mq2.A03 = c29xA0X;
                    c9mq2.A07 = c5nw;
                    c9mq2.A08 = interfaceC30163EAx;
                    c9mq2.A0A = false;
                    c9mq2.A00 = iCsH6;
                    c9mq2.A01 = scaleType4;
                    c9mq2.A04 = c29v2;
                    c9mq2.A05 = c29t3;
                    c9mq2.A06 = migColorScheme4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c24949Bo2 = c9mq2;
                }
            } else if (z5) {
                C29Y c29y9 = C29X.A02;
                C29X c29xA005 = C61672qw.A00(null, C0RG.A0C, 0.0f, 1);
                long jA054 = C18O.A05(EnumC45451zD.A07);
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
                long jA055 = C18O.A05(enumC45451zD3);
                C29X c29xA006 = C61682qx.A00(c29xA005, C0RG.A07, 0, AbstractC480029j.A00(new C479229a(c41681s6)));
                Integer num9 = C0RG.A1G;
                C29X c29xA007 = C80U.A00(C61682qx.A00(C61682qx.A00(c29xA006, num9, 0, jA054), C0RG.A02, 0, jA055), num9, C18O.A05(enumC45451zD3));
                C9N6 c9n6 = new C9N6();
                c9n6.A01 = fbUserSession;
                c9n6.A02 = c29xA007;
                c9n6.A00 = i6;
                c9n6.A03 = aja;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24949Bo2 = c9n6;
            } else if (anonymousClass722 == null || anonymousClass722.A07) {
                C40501pk c40501pk = (C40501pk) C273418w.A0D(c273418wA006);
                c0m4.get();
                boolean z29 = anonymousClass722 != null;
                if ((!z7 && c40501pk.A0A(fbUserSession, strA0g)) || z29 || z4) {
                    if (anonymousClass722 != null) {
                        z2 = true;
                    }
                    C29Y c29y10 = C29X.A02;
                    c24949Bo2 = new C24949Bo2(new C25113Bqg(ImageView.ScaleType.CENTER, fbUserSession, C61672qw.A00(C61682qx.A00(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), C0RG.A00, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190009)), C0RG.A0Y, 1.0f, 1), C29T.A0C, c5nw.A00, new C22398Aky(11, c137236bs, interfaceC30163EAx), new C22398Aky(12, c137236bs, interfaceC30163EAx), c5nw.CsH(C0RG.A0l), false, z2, false), C61682qx.A00(AbstractC165627oS.A0X(c41681s6, C61682qx.A00(null, C0RG.A09, 0, AbstractC165627oS.A0B()), EnumC51922Rv.LOCAL, "VOICE_BUTTON_TRANSITION_KEY"), C0RG.A06, 0, AbstractC480029j.A04(new C479229a(c41681s6))), Integer.valueOf((anonymousClass722 == null || (num3 = anonymousClass722.A00) == null) ? c5nw.CsH(C0RG.A0L) : num3.intValue()), C01882._name_removed__res_0x7f190002);
                } else {
                    C168957v8 c168957v8 = C168957v8.A00;
                    Emoji emoji = c70c.A01;
                    Drawable drawable6 = c70c.A00;
                    C24750yX.A0C(drawable6);
                    c24949Bo2 = c168957v8.A02(drawable6, c41681s6, A05(c41681s6), emoji, null, i6, false, C18N.A1X(interfaceC90164IoA0B, 36319493290933604L), false, true);
                }
            } else {
                c24949Bo2 = null;
            }
            anonymousClass273A015.A2P(c24949Bo2);
            anonymousClass273A015.A0Z(0.0f);
            anonymousClass273A012.A2P(anonymousClass273A015.A00);
            anonymousClass2713 = anonymousClass273A012.A00;
        } else {
            anonymousClass2713 = null;
        }
        c26uA01.A2P(anonymousClass2713);
        if (z6 || !z9) {
            c26t = null;
        } else {
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A15(iCsH2);
            c26uA013.A19(num4 != null ? num4.intValue() : c70b.A00);
            c26uA013.A0T();
            c26t = c26uA013.A00;
        }
        c26uA01.A2P(c26t);
        if (c1508870h.A01) {
            int iCsH7 = c5nw.CsH(C0RG.A0c);
            ImmutableList immutableList = c1508870h.A00;
            C24750yX.A0C(immutableList);
            C29Y c29y11 = C29X.A02;
            int iCsH8 = c5nw.CsH(C0RG.A06);
            Integer num10 = C0RG.A00;
            c9oj = new C9OJ(fbUserSession, AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num10, AbstractC165607oQ.A0f(iCsH8), 2)), C0RG.A0C, 0, AbstractC165617oR.A07(c70b.A00)), num10, new AW9(c41681s6, (C9Q4) c41681s6.A02, 0)), C0RG.A01, new AW9(c41681s6, (C9Q4) c41681s6.A02, 1)), c137236bs, immutableList, iCsH7);
        } else {
            c9oj = null;
        }
        c26uA01.A2P(c9oj);
        c26uA01.A1i(c70k.A06 ? c41681s6.A0E(C9Q4.class, "AiBotComposerComponent", 1719579098) : null);
        C26T c26t2 = c26uA01.A00;
        C25W.A01(null, new ComposerOnCreateLayoutEnd(C18O.A03(threadKey)));
        return c26t2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QC();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QC) abstractC64162vT).A00 = EnumC168787uq.A04;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[41];
        System.arraycopy(new Object[]{this.A0A, this.A0B, this.A0C, this.A0E, this.A02, this.A0F, this.A0G, this.A0H, this.A09, this.A0V, this.A0W, this.A0I, this.A0R, Boolean.valueOf(this.A0Z), Boolean.valueOf(this.A0a), this.A0J, this.A0K, Boolean.valueOf(this.A0b), this.A0L, this.A01, this.A0M, this.A0X, this.A0N, this.A06, Boolean.valueOf(this.A0c), false, this.A0Y}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{this.A00, this.A08, this.A0O, this.A0P, this.A0Q, Boolean.valueOf(this.A0d), this.A0S, this.A0U, this.A0T, this.A05, this.A0D, this.A03, this.A04, this.A07}, 0, objArr, 27, 14);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
