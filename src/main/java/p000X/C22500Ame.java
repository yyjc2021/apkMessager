package p000X;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Handler;
import android.text.Layout;
import android.util.TypedValue;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.google.android.gms.common.GoogleApiAvailability;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ame */
/* loaded from: classes6.dex */
public final class C22500Ame extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f955$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22500Ame(int i, int i2, Object obj, Object obj2) {
        super(0);
        this.f955$t = i2;
        this.A00 = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    public static Object A00(C22500Ame c22500Ame) {
        Layout layoutA00;
        BtY btY = (BtY) c22500Ame.A02;
        C479229a c479229a = (C479229a) c22500Ame.A01;
        String str = btY.A04;
        float f = btY.A00;
        Typeface typeface = btY.A03;
        int i = c22500Ame.A00;
        int height = 0;
        if (str.length() == 0) {
            layoutA00 = null;
        } else {
            float fA02 = AbstractC22356AkH.A02(c479229a, AbstractC165637oT.A0A(f));
            float f2 = AbstractC22358AkJ.A0J(c479229a.AgU()).density;
            C50122Iq c50122Iq = new C50122Iq();
            c50122Iq.A0G(str);
            c50122Iq.A08(1);
            c50122Iq.A0I(true);
            c50122Iq.A01(f2);
            c50122Iq.A0H(false);
            c50122Iq.A03(0.0f);
            c50122Iq.A0A((int) fA02);
            c50122Iq.A0D(typeface);
            c50122Iq.A09(i);
            layoutA00 = c50122Iq.A00();
            if (layoutA00 != null) {
                height = layoutA00.getHeight();
            }
        }
        return C18O.A0y(layoutA00, height);
    }

    private final void A01() {
        C23011AvP c23011AvP = (C23011AvP) this.A02;
        int i = this.A00;
        CFo cFo = new CFo();
        cFo.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23011AvP.A00(cFo, c23011AvP);
    }

    private final void A02() {
        C23011AvP c23011AvP = (C23011AvP) this.A02;
        int i = this.A00;
        CFp cFp = new CFp();
        cFp.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23011AvP.A00(cFp, c23011AvP);
    }

    private final void A03() {
        C23011AvP c23011AvP = (C23011AvP) this.A02;
        int i = this.A00;
        CFq cFq = new CFq();
        cFq.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23011AvP.A00(cFq, c23011AvP);
    }

    private final void A04() {
        AbstractC272018e.A05(147666);
        C24723BkO c24723BkO = (C24723BkO) this.A02;
        Context context = c24723BkO.A00;
        FbUserSession fbUserSession = c24723BkO.A02;
        C0X0 c0x0 = c24723BkO.A01;
        InterfaceC88804Cb interfaceC88804Cb = c24723BkO.A03;
        EnumC35341fo enumC35341fo = c24723BkO.A04;
        C18Q.A0J(1, context, fbUserSession, c0x0, interfaceC88804Cb);
        GKG gkg = new GKG();
        gkg.A00 = context;
        gkg.A02 = fbUserSession;
        gkg.A01 = c0x0;
        gkg.A03 = interfaceC88804Cb;
        gkg.A04 = enumC35341fo;
        gkg.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        gkg.A02((C31737Erc) this.A01, this.A00);
        c24723BkO.A07.invoke();
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0239, code lost:
    
        if (r9 != null) goto L212;
     */
    /* JADX WARN: Removed duplicated region for block: B:197:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01cf  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        E7D e7dA05;
        int i2;
        Function2 function2;
        Integer numValueOf;
        Object obj;
        String str;
        C9AM c9am;
        switch (this.f955$t) {
            case 0:
                C1W0 c1w0 = (C1W0) this.A01;
                if (c1w0.A04 == 0) {
                    MessagingConnectionBlackoutLogger.A02((MessagingConnectionBlackoutLogger) this.A02).markerPoint(729356106, this.A00, "open_message_push_notification_received");
                }
                c1w0.A04++;
                return C0Es.A00;
            case 1:
                C1W0 c1w02 = (C1W0) this.A01;
                if (c1w02.A05 == 0) {
                    MessagingConnectionBlackoutLogger.A02((MessagingConnectionBlackoutLogger) this.A02).markerPoint(729356106, this.A00, "secure_message_push_notification_received");
                }
                c1w02.A05++;
                return C0Es.A00;
            case 2:
                throw AnonymousClass001.A0R("l1");
            case 3:
                A04();
                return C0Es.A00;
            case 4:
                L7F l7f = (L7F) this.A02;
                Activity activity = (Activity) this.A01;
                int i3 = this.A00;
                AlertDialog alertDialogA00 = GoogleApiAvailability.A00(activity, null, new MAt(activity, l7f.A06(activity, "d", i3), 9000), i3);
                if (alertDialogA00 != null) {
                    alertDialogA00.show();
                }
                return C0Es.A00;
            case 5:
                C188108ti c188108ti = (C188108ti) this.A02;
                C53F c53f = C188108ti.A0a;
                return new InterfaceC44469KxB(c188108ti.A01, (View.OnClickListener) this.A01, Integer.valueOf(this.A00)) { // from class: X.8u4
                    public final C273418w A00;
                    public final C273418w A01 = C273318u.A00(115022);
                    public final View.OnClickListener A02;
                    public final FbUserSession A03;
                    public final C19p A04;
                    public final Integer A05;

                    public C8u4(Context context, View.OnClickListener onClickListener, Integer num) {
                        this.A02 = onClickListener;
                        this.A05 = num;
                        this.A00 = C27791Ba.A00(context, 115015);
                        C19p c19pA0L = AbstractC165627oS.A0L();
                        this.A04 = c19pA0L;
                        this.A03 = c19pA0L.A02();
                    }

                    @Override // p000X.InterfaceC44469KxB
                    public List B6P() {
                        ArrayList arrayListA1E = AbstractC16250gj.A1E(new C8u8(this.A05), new C8u9(), new C36468HUj(), new C8u7(this.A02), new C8u5(), new C8u6(), (L6U) C273418w.A0D(this.A00));
                        if (C18N.A1X(C1CO.A08(), 2342163464578089354L)) {
                            arrayListA1E.add(C273418w.A0D(this.A01));
                        }
                        return arrayListA1E;
                    }

                    @Override // p000X.InterfaceC44469KxB
                    public boolean BZV() {
                        return true;
                    }
                };
            case 6:
                C22994Av5 c22994Av5 = (C22994Av5) this.A02;
                C22994Av5 c22994Av52 = C22994Av5.$redex_init_class;
                InterfaceC30085E7w interfaceC30085E7w = c22994Av5.A07;
                AnonymousClass571 anonymousClass571A01 = null;
                if (!(interfaceC30085E7w instanceof C22995Av6)) {
                    if (!(interfaceC30085E7w instanceof C152617Bx)) {
                        if (interfaceC30085E7w == null) {
                            return null;
                        }
                        throw C18N.A16();
                    }
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    C152617Bx c152617Bx = (C152617Bx) interfaceC30085E7w;
                    C22995Av6 c22995Av6 = c152617Bx.A02;
                    if (c22995Av6.A0C) {
                        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                        anonymousClass572.A03(C22994Av5.A06(c22994Av5.A00, c22995Av6));
                        anonymousClass572.A02(c22994Av5.A08);
                        anonymousClass572.A01(AbstractC53282Ze.A06);
                        e7dA05 = anonymousClass572.A00();
                    } else {
                        e7dA05 = C22994Av5.A05(c22994Av5, c152617Bx, this.A00);
                    }
                    c1083656wA0c.A03 = e7dA05;
                    String str2 = c22995Av6.A09;
                    MigColorScheme migColorScheme = c22994Av5.A08;
                    C1083956z c1083956zA01 = AbstractC1083856y.A01(str2, migColorScheme.CsG(C29V.A09));
                    if (c1083956zA01 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c1083656wA0c.A03(c1083956zA01);
                    c1083656wA0c.A01();
                    String str3 = c22995Av6.A08;
                    if (str3 != null && str3.length() != 0) {
                        anonymousClass571A01 = AnonymousClass570.A01(str3, migColorScheme.BCT());
                    }
                    c1083656wA0c.A02 = anonymousClass571A01;
                    String str4 = c22995Av6.A06;
                    DRS drsA00 = DRS.A00(c22994Av5, 134);
                    C24750yX.A0G(str4, 1);
                    c1083656wA0c.A02(new C57A(null, drsA00, null, str4, null, "android.widget.Button", 0, false, false));
                    C479229a c479229a = (C479229a) this.A01;
                    int i4 = c152617Bx.A00;
                    if (i4 > 0) {
                        AbstractC22355AkG.A1S(c1083656wA0c, AbstractC157487a7.A00(null, migColorScheme, AbstractC480029j.A08(c479229a, 2132025687), null, AbstractC139756gQ.A00(AbstractC480329m.A00(c479229a), i4)));
                    }
                    return c1083656wA0c.A00();
                }
                C53292Zf c53292Zf = AbstractC53282Ze.A09;
                C22995Av6 c22995Av62 = (C22995Av6) interfaceC30085E7w;
                String str5 = c22995Av62.A08;
                if (str5 != null) {
                    i2 = str5.length() == 0 ? 32 : 22;
                }
                C27650CzL c27650CzL = new C27650CzL();
                AnonymousClass572 anonymousClass5722 = new AnonymousClass572();
                FbUserSession fbUserSession = c22994Av5.A00;
                anonymousClass5722.A03(C22994Av5.A06(fbUserSession, c22995Av62));
                MigColorScheme migColorScheme2 = c22994Av5.A08;
                anonymousClass5722.A02(migColorScheme2);
                anonymousClass5722.A01(c53292Zf);
                AnonymousClass573 anonymousClass573A00 = anonymousClass5722.A00();
                C42271tO c42271tO = c22995Av62.A03;
                long jA0A = AbstractC22357AkI.A0A();
                int i5 = this.A00;
                EnumC41021qm enumC41021qm = C22735Aqi.A08;
                c27650CzL.A01(Ca8.A00(anonymousClass573A00, enumC41021qm, c42271tO, migColorScheme2, i5, jA0A));
                Context contextA09 = AbstractC165617oR.A09(this.A01);
                InterfaceC162287iU interfaceC162287iUA01 = AbstractC1083856y.A01(c22995Av62.A09, migColorScheme2.B7S());
                int i6 = c22995Av62.A01;
                int iB7P = migColorScheme2.B7P();
                int iA00 = EnumC45451zD.A09.A00();
                C24750yX.A0G(fbUserSession, 0);
                Drawable drawableA03 = C45801zo.A03.A03(C18N.A0F(contextA09), contextA09.getDrawable(i6), iB7P);
                if (drawableA03 != null) {
                    float f = i2;
                    if (interfaceC162287iUA01 != null) {
                        interfaceC162287iUA01 = new C5DU(drawableA03, interfaceC162287iUA01, null, f, f, iA00);
                        c27650CzL.A01 = new C5DO(interfaceC162287iUA01);
                        if (str5 != null && str5.length() != 0) {
                            anonymousClass571A01 = AnonymousClass570.A01(str5, migColorScheme2.BCT());
                        }
                        c27650CzL.A03 = anonymousClass571A01;
                        c27650CzL.A02(new C5C9(enumC41021qm, c22995Av62.A02, C109255Au.A00(contextA09, new DSL(c22994Av5, 2), c22995Av62.A07, c22995Av62.A00, migColorScheme2.B7P()), migColorScheme2, i5, AbstractC165627oS.A0D(), Double.doubleToRawLongBits(3.5d)));
                        String str6 = c22995Av62.A06;
                        DRS drsA002 = DRS.A00(c22994Av5, 133);
                        C24750yX.A0G(str6, 1);
                        c27650CzL.A0B.add(new C57A(null, drsA002, null, str6, null, "android.widget.Button", 0, false, false));
                        return c27650CzL.A00();
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 7:
                function2 = ((C23180AyY) this.A02).A05;
                numValueOf = Integer.valueOf(this.A00);
                obj = this.A01;
                function2.invoke(numValueOf, obj);
                return C0Es.A00;
            case 8:
                AbstractC272018e.A05(164156);
                C190448xy c190448xy = (C190448xy) this.A02;
                String strA01 = C8J1.A01(c190448xy);
                int i7 = this.A00;
                C53F c53f2 = C190448xy.A0T;
                return new C176128Kb((Context) this.A01, c190448xy.A0I, strA01, i7);
            case 9:
                ((C24914BnT) this.A02).A00.C5d(this.A00);
                return C0Es.A00;
            case 10:
                return A00(this);
            case 11:
                if (this.A00 < 6) {
                    ((Handler) AbstractC22354AkF.A0w(this.A01)).postDelayed((RunnableC28825DhO) this.A02, TimeUnit.SECONDS.toMillis(3L));
                }
                return AbstractC22352AkD.A0K(new C22443Alj(this.A01, 38));
            case 12:
                C24145Bb4 c24145Bb4 = (C24145Bb4) this.A02;
                C479229a c479229a2 = (C479229a) this.A01;
                int i8 = this.A00;
                C5D8 c5d8 = c24145Bb4.A01;
                float f2 = c5d8.A00;
                Context context = c479229a2.A06.A0C;
                float fApplyDimension = TypedValue.applyDimension(1, f2, C18O.A08(context));
                float[] fArr = new float[8];
                fArr[0] = fApplyDimension;
                AbstractC22360AkL.A1U(fArr, fApplyDimension);
                AbstractC165637oT.A1U(fArr, fApplyDimension);
                ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
                shapeDrawableA0E.setIntrinsicWidth(i8);
                shapeDrawableA0E.setIntrinsicHeight(i8);
                shapeDrawableA0E.getPaint().setColor(c5d8.A01);
                Drawable drawableA032 = C45801zo.A03.A03(C18N.A0F(context), context.getDrawable(c5d8.A03), c5d8.A02);
                int minimumWidth = (i8 - (drawableA032 != null ? drawableA032.getMinimumWidth() : 0)) / 2;
                int minimumHeight = (i8 - (drawableA032 != null ? drawableA032.getMinimumHeight() : 0)) / 2;
                LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(shapeDrawableA0E, drawableA032);
                layerDrawableA0F.setLayerInset(1, minimumWidth, minimumHeight, minimumWidth, minimumHeight);
                return layerDrawableA0F;
            case 13:
                c9am = (C9AM) this.A02;
                C9AM.A02((C92Q) this.A01, c9am, this.A00);
                return C0Es.A00;
            case 14:
                c9am = (C9AM) this.A02;
                c9am.A0B(0, c9am.A0J.size(), C9YI.A05);
                C9AM.A02((C92Q) this.A01, c9am, this.A00);
                return C0Es.A00;
            case 15:
                CharSequence text = ((C37034HhT) this.A02).A00.getText(this.A00, (CharSequence) this.A01);
                C24750yX.A0C(text);
                return text;
            case 16:
                A01();
                return C0Es.A00;
            case 17:
                A02();
                return C0Es.A00;
            case 18:
                A03();
                return C0Es.A00;
            case 19:
                C22531AnA c22531AnA = (C22531AnA) this.A02;
                C479229a c479229a3 = (C479229a) this.A01;
                C24750yX.A0C(c22531AnA.A05.A09);
                int i9 = this.A00;
                C78543ks c78543ks = (C78543ks) C272118f.A01(82004);
                StringBuilder sb = new StringBuilder();
                GalleryMediaItem galleryMediaItem = c22531AnA.A05;
                String str7 = galleryMediaItem.A09;
                C24750yX.A0C(str7);
                if (AbstractC18130li.A0V(str7, "gif", false)) {
                    i = 2132023237;
                } else if (AbstractC18130li.A0V(str7, "image", false)) {
                    i = 2132030453;
                } else {
                    i = 2132025362;
                    if (AbstractC18130li.A0V(str7, "video", false)) {
                        i = 2132035197;
                    }
                }
                String strA0U = c78543ks.A0U(C0RG.A04, galleryMediaItem.A03);
                C24750yX.A0C(strA0U);
                AbstractC49542Gf.A08(AbstractC480029j.A09(c479229a3, strA0U, i), sb, true);
                if (i9 > 0) {
                    AbstractC49542Gf.A08(String.valueOf(i9), sb, true);
                }
                String str8 = c22531AnA.A06;
                if (str8 != null) {
                    AbstractC49542Gf.A08(str8, sb, true);
                }
                String string = sb.toString();
                C24750yX.A0C(string);
                return string;
            case 20:
                GeneratedStickersSearchFragment generatedStickersSearchFragment = (GeneratedStickersSearchFragment) this.A02;
                D3A d3a = (D3A) C273418w.A0D(generatedStickersSearchFragment.A0I);
                FbUserSession fbUserSession2 = generatedStickersSearchFragment.A00;
                if (fbUserSession2 == null) {
                    str = "fbUserSession";
                } else {
                    ThreadKey threadKey = generatedStickersSearchFragment.A03;
                    long j = this.A00;
                    String str9 = generatedStickersSearchFragment.A08;
                    if (str9 == null) {
                        str9 = "";
                    }
                    Sticker sticker = (Sticker) this.A01;
                    C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
                    if (c27615Cyf != null) {
                        String str10 = c27615Cyf.A07;
                        String strA00 = ((C208809w7) C273418w.A0D(generatedStickersSearchFragment.A0G)).A00(sticker);
                        Boolean boolValueOf = Boolean.valueOf(generatedStickersSearchFragment.A0A);
                        Boolean boolValueOf2 = Boolean.valueOf(C174048Ar.A00.A05(sticker));
                        AbstractC93764aE.A0k(0, fbUserSession2, str9, sticker);
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d3a.A00), "msg_ai_sticker_menu_open");
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22363AkO.A1H(c62112rgA0A, str9, j);
                            if (threadKey != null) {
                                C273418w.A0G(d3a.A01);
                                long jA0w = threadKey.A15() ^ true ? threadKey.A0w() : 0L;
                                AbstractC22362AkN.A1H(c62112rgA0A, boolValueOf, str10, jA0w);
                                D3A.A00(c62112rgA0A, threadKey, sticker, sticker.A0D, strA00);
                                c62112rgA0A.A5N("is_animated", boolValueOf2);
                                c62112rgA0A.Beo();
                            }
                        }
                        return C0Es.A00;
                    }
                    str = "viewData";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 21:
                final C94K c94k = (C94K) this.A02;
                final C479229a c479229a4 = (C479229a) this.A01;
                final int i10 = this.A00;
                return new InterfaceC22059Aev() { // from class: X.94N
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000X.InterfaceC22059Aev
                    public void Bna(C41681s6 c41681s6, String str11) {
                        C24750yX.A0G(str11, 1);
                        C94K c94k2 = c94k;
                        InterfaceC22142AgS interfaceC22142AgS = c94k2.A03;
                        String str12 = ((MessageReactionCount) c94k2.A06.get(i10)).A02;
                        C24750yX.A0C(str12);
                        interfaceC22142AgS.CNx(str12);
                    }
                };
            case 22:
                IN9 in9 = (IN9) this.A02;
                in9.A05.invoke(this.A01, Integer.valueOf(this.A00), Integer.valueOf(AnonymousClass001.A05(in9.A02)));
                return C0Es.A00;
            case 23:
                EnumC40032Iyw enumC40032Iyw = ((IR5) this.A02).A00;
                if (enumC40032Iyw != null) {
                    return AbstractC42038JuL.A09((C479229a) this.A01, enumC40032Iyw, null, Integer.valueOf(this.A00));
                }
                return null;
            case 24:
                throw AnonymousClass001.A0R("invoke");
            case 25:
                IR3 ir3 = (IR3) this.A02;
                return AbstractC33121bL.A06(ir3.A00, new C28546Dca((C479229a) this.A01, ir3), Integer.valueOf(this.A00));
            case 26:
                function2 = ((C38491INk) this.A02).A07;
                numValueOf = Integer.valueOf(this.A00);
                obj = ((KPV) ((InterfaceC44196Kse) this.A01)).A01.A01;
                function2.invoke(numValueOf, obj);
                return C0Es.A00;
            default:
                function2 = ((C38491INk) this.A02).A06;
                numValueOf = Integer.valueOf(this.A00);
                obj = ((KPV) ((InterfaceC44196Kse) this.A01)).A01;
                function2.invoke(numValueOf, obj);
                return C0Es.A00;
        }
    }
}
