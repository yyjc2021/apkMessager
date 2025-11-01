package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.xapp.messaging.generatedsticker.bottomsheet.GeneratedStickerBottomSheetDialogFragment;
import com.facebook.xapp.messaging.powerups.avatars.repository.datasource.AvatarPowerUpArtifactoSource;
import com.facebook.xapp.messaging.powerups.avatars.repository.datasource.AvatarPowerUpDownloader;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.sticker.cutout.bottomsheet.CutoutStickerBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Am2 */
/* loaded from: classes6.dex */
public final class C22462Am2 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f933$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22462Am2(Object obj, int i) {
        super(0);
        this.f933$t = i;
        this.A00 = obj;
    }

    public static Object A00() {
        ImmutableList immutableList = D8J.A01;
        C1BN.A0A();
        String strA0v = C18N.A0v(C1CO.A08(), 36873711575498932L);
        if (strA0v != null) {
            try {
                List list = (List) ((C47P) AbstractC272018e.A05(98420)).A0N(new M38(), strA0v);
                if (list != null) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        builder.add((Object) AbstractC26608CgX.A00(C18P.A08(it)));
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    if (immutableListA01 != null) {
                        return immutableListA01;
                    }
                }
            } catch (IOException unused) {
            }
        }
        return D8J.A01;
    }

    public static Object A01(C22462Am2 c22462Am2) throws Resources.NotFoundException {
        D8Y d8y = (D8Y) c22462Am2.A00;
        Drawable drawable = D8Y.A00(d8y).A00.getResources().getDrawable(C01892.msgr_thread_view_particle_trophy, null);
        C24750yX.A0F(drawable);
        Context context = d8y.A00;
        float dimension = context.getResources().getDimension(C01882._name_removed__res_0x7f19013a);
        float dimension2 = context.getResources().getDimension(C01882._name_removed__res_0x7f190139);
        C59124Tic c59124TicA0b = AbstractC22357AkI.A0b(drawable);
        D8Y.A01(c59124TicA0b, d8y, dimension, dimension2);
        c59124TicA0b.A01(new DU4(0.5f, 1.0f));
        return c59124TicA0b;
    }

    public static Object A02(C22462Am2 c22462Am2) throws Resources.NotFoundException {
        D8Y d8y = (D8Y) c22462Am2.A00;
        Drawable drawable = D8Y.A00(d8y).A00.getResources().getDrawable(C01892.msgr_thread_view_particle_heart, null);
        C24750yX.A0F(drawable);
        Context context = d8y.A00;
        float dimension = context.getResources().getDimension(C01882._name_removed__res_0x7f19013a);
        float dimension2 = context.getResources().getDimension(C01882._name_removed__res_0x7f190139);
        C59124Tic c59124TicA0b = AbstractC22357AkI.A0b(drawable);
        D8Y.A01(c59124TicA0b, d8y, dimension, dimension2);
        c59124TicA0b.A01(new DU4(0.5f, 1.0f));
        return c59124TicA0b;
    }

    public static Object A03(C22462Am2 c22462Am2) {
        ImmutableList immutableList = ((C196419Nk) c22462Am2.A00).A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((MessageReactionCount) next).A00 > 0) {
                arrayListA0t.add(next);
            }
        }
        List listA00 = C22559Ane.A00(arrayListA0t, 24);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA00);
        Iterator it2 = listA00.iterator();
        while (it2.hasNext()) {
            String str = ((MessageReactionCount) it2.next()).A02;
            C24750yX.A0C(str);
            arrayListA1R.add(new Reaction(str, C0RG.A00));
        }
        return arrayListA1R;
    }

    public static Object A04(C22462Am2 c22462Am2) {
        InterfaceC17500kW interfaceC17500kWA00;
        CXW cxw = (CXW) c22462Am2.A00;
        C273418w.A0G(cxw.A00);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36320322221064429L)) {
            interfaceC17500kWA00 = ((AvatarPowerUpArtifactoSource) cxw.A04.getValue()).A04;
        } else {
            Object objA0D = C273418w.A0D(cxw.A01);
            interfaceC17500kWA00 = C22440Alf.A00(objA0D, AbstractC81153pm.A00(new C22462Am2(objA0D, 20), C5U8.A00), 42);
        }
        return C22440Alf.A00(cxw, AbstractC07300Ae.A02(new C29057DmO((InterfaceC09350Kg) null, cxw, 19), interfaceC17500kWA00), 41);
    }

    public static Object A05(C22462Am2 c22462Am2) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        D8Y d8y = (D8Y) c22462Am2.A00;
        Iterator it = D8Y.A00(d8y).A00(R.array._name_removed__res_0x7f03003a).iterator();
        while (it.hasNext()) {
            C59124Tic c59124TicA0b = AbstractC22357AkI.A0b(it.next());
            c59124TicA0b.A02 = new C59126Tie(-1.0f);
            c59124TicA0b.A05 = (U8G) D8Y.A00(d8y).A01.getValue();
            c59124TicA0b.A01 = new C59126Tie(C18N.A0F(d8y.A00).getDimension(C01882._name_removed__res_0x7f190042));
            c59124TicA0b.A04 = DU4.A03;
            c59124TicA0b.A03 = new C59125Tid(45.0f, 135.0f);
            c59124TicA0b.A01(new DU4(0.8f, 2.5f));
            builderA0x.add((Object) c59124TicA0b);
        }
        return builderA0x.build();
    }

    public static Object A06(C22462Am2 c22462Am2, int i) {
        switch (i) {
            case 0:
                C86F c86f = (C86F) ((C186848qi) c22462Am2.A00).A07;
                return new C1731086j(c86f.A0B, (Integer) c86f.A0G.getValue());
            case 1:
            default:
                ((ImageView) c22462Am2.A00).setImageDrawable(null);
                return C0Es.A00;
            case 2:
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(50.0f);
                gradientDrawable.setColor(-16777216);
                gradientDrawable.setAlpha(140);
                return gradientDrawable;
        }
    }

    public static C0K4 A07(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22462Am2(obj, i));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        ShapeDrawable shapeDrawableA0G;
        Paint paint;
        InterfaceC22548AnS interfaceC22548AnS;
        Integer num;
        AbstractCollection linkedHashSet;
        Object obj;
        ImmutableList.Builder builderA0x;
        int i = this.f933$t;
        switch (i) {
            case 1:
                List listSingletonList = Collections.singletonList(C186848qi.A02(AnonymousClass709.A0l, C149366xb.A00, new C22462Am2(this.A00, 0)));
                C24750yX.A0C(listSingletonList);
                return listSingletonList;
            case 2:
            case 8:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                return A06(this, i);
            case 3:
                GeneratedStickerBottomSheetDialogFragment generatedStickerBottomSheetDialogFragment = (GeneratedStickerBottomSheetDialogFragment) this.A00;
                generatedStickerBottomSheetDialogFragment.A10();
                CHG chg = MigBottomSheetDialogFragment.A00;
                if (C18N.A1X(C1CO.A08(), 36319566306688444L)) {
                    AbstractC26600CgP.A00(generatedStickerBottomSheetDialogFragment.A00, null, null, true).A1H(generatedStickerBottomSheetDialogFragment.getParentFragmentManager(), "generated_sticker_fragment_tag", true);
                } else {
                    C0X0 parentFragmentManager = generatedStickerBottomSheetDialogFragment.getParentFragmentManager();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putInt(AbstractC165597oP.A00(672), 1);
                    parentFragmentManager.A1P(AbstractC165597oP.A00(671), bundleA0G);
                }
                return C0Es.A00;
            case 4:
                return InterfaceC22548AnS.A00(new C1282762f(), ((C24827Bm4) this.A00).A03, C0RG.A0e);
            case 5:
                return InterfaceC22548AnS.A00(new C1282762f(), ((C24827Bm4) this.A00).A03, C0RG.A0c);
            case 6:
                shapeDrawableA0G = AbstractC22358AkJ.A0G();
                paint = shapeDrawableA0G.getPaint();
                C24750yX.A0C(paint);
                interfaceC22548AnS = ((C25187Brs) this.A00).A03;
                num = C0RG.A0H;
                paint.setColor(interfaceC22548AnS.CsH(num));
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                return shapeDrawableA0G;
            case 7:
                float[] fArr = new float[8];
                int i2 = 0;
                do {
                    fArr[i2] = 32.0f;
                    i2++;
                } while (i2 < 8);
                shapeDrawableA0G = new ShapeDrawable(new RoundRectShape(fArr, null, fArr));
                paint = shapeDrawableA0G.getPaint();
                C24750yX.A0C(paint);
                interfaceC22548AnS = ((C25187Brs) this.A00).A03;
                num = C0RG.A0B;
                paint.setColor(interfaceC22548AnS.CsH(num));
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                return shapeDrawableA0G;
            case 9:
                C28434DaS c28434DaS = (C28434DaS) this.A00;
                C0X0 c0x0BjJ = c28434DaS.A05.BjJ();
                if (c0x0BjJ != null) {
                    ((C27405CuS) C273418w.A0D(c28434DaS.A03)).A00(c28434DaS.A01, c0x0BjJ);
                }
                return C0Es.A00;
            case 10:
                ((Animator) this.A00).cancel();
                return C0Es.A00;
            case 11:
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                C45441zC c45441zC = (C45441zC) this.A00;
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new C22808As2(c45441zC, 22));
                return valueAnimatorOfFloat;
            case 12:
            case 13:
                AbstractC42831uN.A04(null, (C4D0) this.A00);
                return C0Es.A00;
            case 14:
                return new C28456Db4((C2JG) this.A00, 1);
            case 15:
                AbstractC272018e.A05(82653);
                return new AvatarPowerUpArtifactoSource((FbUserSession) this.A00);
            case 16:
                return A04(this);
            case 17:
                AbstractC272018e.A05(82654);
                return new AvatarPowerUpDownloader((FbUserSession) this.A00);
            case 18:
                AbstractC272018e.A05(82652);
                return new C40697JOp(((AvatarPowerUpDownloader) this.A00).A00);
            case 19:
                FBCask fBCask = (FBCask) C272118f.A01(131131);
                M1Y m1y = AbstractC26670Che.A00;
                C24750yX.A0D(m1y);
                File fileA04 = fBCask.A04((FbUserSession) this.A00, m1y);
                boolean zExists = fileA04.exists();
                obj = fileA04;
                if (!zExists) {
                    fileA04.mkdirs();
                    return fileA04;
                }
            case 20:
                CAn cAn = (CAn) ((CUN) this.A00).A03.getValue();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = cAn.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C22570Anp(7, cAn, new CBV(cAn, interfaceExecutorC879147rARm), mailboxFutureImplA04), false);
                return mailboxFutureImplA04;
            case 21:
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                return new CAn(AbstractC22356AkH.A0Z(((CUN) this.A00).A02));
            case 22:
                return C9NI.A05(((C9NI) this.A00).A04);
            case 23:
                return new Db6(((C196279Mw) this.A00).A01);
            case 24:
                ImmutableList immutableList = ((C94K) this.A00).A06;
                linkedHashSet = new LinkedHashSet();
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((MessageReactionCount) it.next()).A02);
                }
                return linkedHashSet;
            case 25:
                C94K c94k = (C94K) this.A00;
                return c94k.A08 ? C18N.A0c() : c94k.A06;
            case 26:
                ImmutableList immutableList2 = ((C196499Ns) this.A00).A02.A01;
                C24750yX.A0C(immutableList2);
                List listA00 = C22559Ane.A00(immutableList2, 23);
                linkedHashSet = AnonymousClass177.A1R(listA00);
                Iterator it2 = listA00.iterator();
                while (it2.hasNext()) {
                    String str = ((MessageReactionCount) it2.next()).A02;
                    C24750yX.A0C(str);
                    linkedHashSet.add(str);
                }
                return linkedHashSet;
            case 27:
                return A03(this);
            case 28:
                C94M c94m = (C94M) this.A00;
                long j = C94M.A0F;
                Object obj2 = c94m.A07;
                obj = obj2;
                return obj2 == null ? "" : obj;
            case 29:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 30:
                return new C2JO(new C22462Am2(this.A00, 29));
            case 31:
                JWL jwl = new JWL();
                ((C1075453g) this.A00).A01(jwl);
                return jwl;
            case 32:
                long j2 = C94M.A0F;
                return false;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C94M c94m2 = (C94M) this.A00;
                long j3 = C94M.A0F;
                return Boolean.valueOf(c94m2.A0A);
            case 34:
                return C24750yX.A07(AbstractC22353AkE.A0t(this.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CutoutStickerBottomSheetDialogFragment cutoutStickerBottomSheetDialogFragment = (CutoutStickerBottomSheetDialogFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                cutoutStickerBottomSheetDialogFragment.A00.invoke();
                cutoutStickerBottomSheetDialogFragment.A10();
                return C0Es.A00;
            case 36:
                C168247tu c168247tu = (C168247tu) this.A00;
                C146676sx c146676sx = c168247tu.A01;
                if (c146676sx != null) {
                    c146676sx.A00(c168247tu.A00, C0RG.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C39101IgZ c39101IgZ = (C39101IgZ) this.A00;
                return new C39103Igb(c39101IgZ.A00, c39101IgZ.A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((View) this.A00).setAlpha(0.0f);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC22359AkK.A0K().A00(((Fragment) this.A00).getContext());
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 44:
                D8Y d8y = (D8Y) this.A00;
                Context context = d8y.A00;
                float dimension = context.getResources().getDimension(C01882._name_removed__res_0x7f190135);
                float dimension2 = context.getResources().getDimension(C01882._name_removed__res_0x7f190134);
                float dimension3 = context.getResources().getDimension(C01882._name_removed__res_0x7f1900a3);
                DU4 du4 = new DU4(context.getResources().getDimension(C01882._name_removed__res_0x7f1900be), context.getResources().getDimension(C01882._name_removed__res_0x7f19000d));
                DU4 du42 = new DU4(dimension, dimension2);
                C59126Tie c59126Tie = new C59126Tie(dimension3);
                DU4 du43 = new DU4(0.3f, 0.75f);
                DU4 du44 = new DU4(-20.0f, 0.0f);
                builderA0x = AbstractC93734aB.A0x();
                Iterator it3 = D8Y.A00(d8y).A00(R.array._name_removed__res_0x7f030035).iterator();
                while (it3.hasNext()) {
                    C59124Tic c59124TicA0b = AbstractC22357AkI.A0b(it3.next());
                    c59124TicA0b.A05 = du4;
                    c59124TicA0b.A09 = true;
                    c59124TicA0b.A01 = c59126Tie;
                    c59124TicA0b.A04 = du44;
                    c59124TicA0b.A06 = du42;
                    c59124TicA0b.A01(du43);
                    c59124TicA0b.A00 = 50L;
                    builderA0x.add((Object) c59124TicA0b);
                }
                return builderA0x.build();
            case 45:
                return A02(this);
            case 46:
                D8Y d8y2 = (D8Y) this.A00;
                Context context2 = d8y2.A00;
                float dimension4 = context2.getResources().getDimension(C01882._name_removed__res_0x7f190135);
                float dimension5 = context2.getResources().getDimension(C01882._name_removed__res_0x7f190134);
                float dimension6 = context2.getResources().getDimension(C01882._name_removed__res_0x7f1900a3);
                DU4 du45 = new DU4(context2.getResources().getDimension(C01882._name_removed__res_0x7f1900be), context2.getResources().getDimension(C01882._name_removed__res_0x7f19000d));
                DU4 du46 = new DU4(dimension4 * 2.0f, dimension5 * 2.0f);
                C59126Tie c59126Tie2 = new C59126Tie(dimension6 * 2.0f);
                DU4 du47 = new DU4(1.0f, 1.3f);
                DU4 du48 = new DU4(-20.0f, 0.0f);
                builderA0x = AbstractC93734aB.A0x();
                Iterator it4 = D8Y.A00(d8y2).A00(R.array._name_removed__res_0x7f030035).iterator();
                while (it4.hasNext()) {
                    C59124Tic c59124TicA0b2 = AbstractC22357AkI.A0b(it4.next());
                    c59124TicA0b2.A05 = du45;
                    c59124TicA0b2.A06 = du46;
                    c59124TicA0b2.A09 = true;
                    c59124TicA0b2.A01 = c59126Tie2;
                    c59124TicA0b2.A04 = du48;
                    c59124TicA0b2.A01(du47);
                    c59124TicA0b2.A00 = 50L;
                    builderA0x.add((Object) c59124TicA0b2);
                }
                return builderA0x.build();
            case 47:
                return A05(this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                D8Y d8y3 = (D8Y) this.A00;
                Context context3 = d8y3.A00;
                DU4 du49 = new DU4(context3.getResources().getDimension(C01882._name_removed__res_0x7f19013c), context3.getResources().getDimension(C01882._name_removed__res_0x7f190092));
                DU4 du410 = new DU4(context3.getResources().getDimension(2132344944), context3.getResources().getDimension(C01882._name_removed__res_0x7f190071));
                DU4 du411 = new DU4(context3.getResources().getDimension(C01882._name_removed__res_0x7f19000f), context3.getResources().getDimension(C01882._name_removed__res_0x7f190025));
                C59125Tid c59125Tid = new C59125Tid(-120.0f, 120.0f);
                DU4 du412 = new DU4(0.23f, 1.0f);
                DU4 du413 = DU4.A03;
                builderA0x = AbstractC93734aB.A0x();
                Iterator it5 = D8Y.A00(d8y3).A00(R.array._name_removed__res_0x7f03003b).iterator();
                while (it5.hasNext()) {
                    C59124Tic c59124TicA0b3 = AbstractC22357AkI.A0b(it5.next());
                    c59124TicA0b3.A05 = du49;
                    c59124TicA0b3.A06 = du410;
                    c59124TicA0b3.A09 = true;
                    c59124TicA0b3.A01 = du411;
                    c59124TicA0b3.A04 = du413;
                    c59124TicA0b3.A03 = c59125Tid;
                    c59124TicA0b3.A01(du412);
                    builderA0x.add((Object) c59124TicA0b3);
                }
                return builderA0x.build();
            case 49:
                return A01(this);
        }
    }
}
