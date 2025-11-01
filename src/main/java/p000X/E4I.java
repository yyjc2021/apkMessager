package p000X;

import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.format.DateUtils;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E4I extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1586$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4I(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        super(2);
        this.f1586$t = i;
        this.A03 = obj;
        this.A01 = obj2;
        this.A05 = obj3;
        this.A06 = z;
        this.A02 = obj4;
        this.A04 = obj5;
        this.A00 = obj6;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x041a  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int iMeasureText;
        int iB7K;
        C62O c62o;
        boolean z;
        String str;
        String strA0k;
        boolean z2;
        switch (this.f1586$t) {
            case 0:
                C22795Arn c22795Arn = (C22795Arn) obj2;
                boolean zA0Q = C24750yX.A0Q(0, (C120955my) obj, c22795Arn);
                boolean zA1P = AnonymousClass001.A1P(AbstractC165627oS.A08((C2JG) this.A03), Integer.parseInt(c22795Arn.A06));
                C0CN c0cn = (C0CN) this.A01;
                int i = c0cn.element;
                String str2 = c22795Arn.A09;
                boolean z3 = this.A06;
                CallerContext callerContext = BsJ.A0N;
                if (!z3 || str2 == null || str2.length() == 0) {
                    iMeasureText = 0;
                } else {
                    iMeasureText = (int) new TextPaint().measureText(str2);
                    if (iMeasureText > 250) {
                        iMeasureText = 250;
                    }
                }
                int i2 = i + iMeasureText;
                c0cn.element = i2;
                C0CN c0cn2 = (C0CN) this.A02;
                int i3 = c0cn2.element;
                int i4 = ((C0CN) this.A04).element;
                BsJ bsJ = (BsJ) this.A05;
                boolean z4 = bsJ.A0G;
                MigColorScheme migColorScheme = bsJ.A07;
                int[] iArrA00 = AbstractC26251CaM.A00(migColorScheme, i3, i2, i4, z4, z3);
                c0cn2.element = c0cn.element;
                C27377Ctq c27377CtqA00 = AbstractC26504Ced.A00(C29T.A03);
                int iB7K2 = migColorScheme.B7K();
                int iBCk = migColorScheme.BCk();
                if (!z3) {
                    iB7K = zA1P ? migColorScheme.B7K() : migColorScheme.BCk();
                } else if (iArrA00.length == zA0Q) {
                    iB7K = iArrA00[0];
                }
                if (z3) {
                    if (iArrA00.length == zA0Q) {
                        c62o = AbstractC22353AkE.A0T();
                        c62o.setColor(iArrA00[0]);
                    } else {
                        c62o = new C62O(GradientDrawable.Orientation.LEFT_RIGHT, iArrA00);
                    }
                    c62o.setCornerRadius(AbstractC165637oT.A05(r1, 10.0d));
                } else {
                    c62o = null;
                }
                return new Bs7((FbUserSession) this.A00, null, c62o, c22795Arn, c27377CtqA00, migColorScheme, null, null, iB7K, iB7K2, iBCk, 50, 2608);
            case 1:
                C120955my c120955my = (C120955my) obj;
                MusicData musicData = (MusicData) obj2;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my, musicData);
                C29Y c29y = C29X.A02;
                C25114Bqh c25114Bqh = (C25114Bqh) this.A05;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C273418w c273418w = (C273418w) this.A03;
                C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, new C22428AlS(11, fbUserSession, musicData, c273418w, c25114Bqh));
                C2JG c2jg = (C2JG) this.A00;
                C2JG c2jg2 = (C2JG) this.A02;
                Object obj3 = this.A04;
                boolean z5 = this.A06;
                C41681s6 c41681s6 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
                Object objA0D = C273418w.A0D(c273418w);
                MusicData musicData2 = (MusicData) c2jg.A00();
                if (musicData2 != null) {
                    z = musicData.A01 == musicData2.A01;
                }
                C29T c29t = C29T.A0C;
                String str3 = musicData.A0C;
                boolean z6 = musicData.A0E;
                int i5 = AbstractC49822Hj.A03(c29t).textSizeSp;
                MigColorScheme migColorScheme2 = c25114Bqh.A06;
                SpannableStringBuilder spannableStringBuilderA00 = AbstractC127215z2.A00(migColorScheme2, null, str3, i5, z6, z5);
                if (z5) {
                    String elapsedTime = DateUtils.formatElapsedTime(AbstractC93734aB.A07(musicData.A00));
                    C24750yX.A0F(elapsedTime);
                    if (AbstractC18140lj.A0d(elapsedTime, ConstantsKt.CAMERA_ID_FRONT, false)) {
                        C24750yX.A0F(elapsedTime);
                        elapsedTime = AbstractC93734aB.A18(elapsedTime, zA0Q2 ? 1 : 0);
                    }
                    str = musicData.A0B;
                    strA0k = AbstractC10760Rg.A0k(str, " \u2022 ", elapsedTime);
                } else {
                    strA0k = musicData.A0B;
                    str = strA0k;
                }
                String strA0t = AbstractC22356AkH.A0t(c2h4A0V, str3, str, 2132028879);
                C109795Cw c109795CwA01 = AbstractC157497a8.A01(C0C4.A04(musicData.A09), AbstractC53282Ze.A0A, EnumC53302Zg.ROUND_RECT, migColorScheme2, strA0t, 0);
                String str4 = musicData.A0A;
                if (z) {
                    z2 = AbstractC165627oS.A1Y(c2jg2) ? false : true;
                }
                int i6 = (int) c25114Bqh.A00;
                String strA09 = AbstractC480029j.A09(c2h4A0V, strA0t, z ? 2132028885 : 2132028870);
                C29123DnW c29123DnW = new C29123DnW(obj3, c2jg, c2jg2, musicData, c25114Bqh, objA0D, z);
                C24750yX.A0G(str4, zA0Q2 ? 1 : 0);
                C24750yX.A0G(migColorScheme2, 2);
                C109435Bm c109435Bm = new C109435Bm();
                c109435Bm.A03 = str4;
                c109435Bm.A01 = migColorScheme2;
                c109435Bm.A05 = z;
                c109435Bm.A06 = z2;
                c109435Bm.A00 = i6;
                c109435Bm.A02 = strA09;
                c109435Bm.A04 = c29123DnW;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C22472AmC c22472AmCA09 = C22472AmC.A09(objA0D, c25114Bqh, musicData, 31);
                C27650CzL c27650CzL = new C27650CzL();
                c27650CzL.A06(spannableStringBuilderA00);
                c27650CzL.A05(strA0k);
                c27650CzL.A01(c109795CwA01);
                c27650CzL.A0A = strA0t;
                c27650CzL.A02(c109435Bm);
                c27650CzL.A03(migColorScheme2);
                c27650CzL.A05 = new DRA(c22472AmCA09, 14);
                InterfaceC163557ke interfaceC163557keA00 = c27650CzL.A00();
                C24750yX.A0C(interfaceC163557keA00);
                AbstractC22359AkK.A1L(c2h4A0V, interfaceC163557keA00, c58hA0X);
                long j = musicData.A01;
                Long lValueOf = Long.valueOf(j);
                MusicData musicData3 = (MusicData) c2jg.A00();
                if (lValueOf.equals(musicData3 != null ? Long.valueOf(musicData3.A01) : null)) {
                    c2h4A0V.A00(new C9OB(PlayerOrigin.A0m, NotesMusicGrootComponent$Companion.A01(fbUserSession, String.valueOf(j), str4), new CFV(0, c2jg, musicData, c2jg2), zA0Q2, zA0Q2));
                }
                return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Y);
            default:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
                    interfaceC10960Sg.DB8();
                } else {
                    UCC uccA02 = TNd.A02(TUN.A02, AbstractC57772Suu.A00, new C43233KbK(((Function2) this.A02).invoke(interfaceC10960Sg, 0), 0));
                    Object obj4 = this.A05;
                    boolean zA0Q3 = C24750yX.A0Q(0, uccA02, obj4);
                    UCC uccA00 = AbstractC57395SmZ.A00(uccA02, new C36872Heh(obj4, 40));
                    Function2 function2 = (Function2) this.A03;
                    Object obj5 = this.A00;
                    Object obj6 = this.A04;
                    boolean z7 = this.A06;
                    Function3 function3 = (Function3) this.A01;
                    InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    long j2 = c11000Sk.A03;
                    int i7 = (int) (j2 ^ (j2 >>> 32));
                    UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                    UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
                    Function0 function0 = C58513TKi.A00;
                    if (c11000Sk.A06 == null) {
                        AbstractC57372SmC.A00();
                        throw C0RU.createAndThrow();
                    }
                    interfaceC10960Sg.DCi();
                    if (c11000Sk.A0W) {
                        interfaceC10960Sg.ALC(function0);
                    } else {
                        interfaceC10960Sg.DK3();
                    }
                    Function2 function22 = C58513TKi.A02;
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA00, function22);
                    Function2 function23 = C58513TKi.A04;
                    TNb.A02(interfaceC10960Sg, ue0A09, function23);
                    Function2 function24 = C58513TKi.A01;
                    if (c11000Sk.A0W || !C24750yX.areEqual(C11000Sk.A0G(c11000Sk), Integer.valueOf(i7))) {
                        Object objValueOf = Integer.valueOf(i7);
                        C11000Sk.A0n(c11000Sk, objValueOf);
                        interfaceC10960Sg.A8r(objValueOf, function24);
                    }
                    Function2 function25 = C58513TKi.A03;
                    TNb.A02(interfaceC10960Sg, uccA01, function25);
                    Object obj7 = D1L.A00;
                    if (function2 != null) {
                        interfaceC10960Sg.DCf(-1962975293);
                        String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019374);
                        String strA002 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019375);
                        String strA003 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019376);
                        InterfaceC60084U7b interfaceC60084U7b = C58514TKj.A00;
                        HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement();
                        horizontalAlignElement.A00 = interfaceC60084U7b;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        boolean zAEg = interfaceC10960Sg.AEg(obj4) | interfaceC10960Sg.AEg(obj5) | interfaceC10960Sg.AEi(obj6);
                        Object objA0G = C11000Sk.A0G(c11000Sk);
                        if (zAEg || objA0G == C10950Sf.A00) {
                            objA0G = new HU8(25, obj5, obj6, obj4);
                            C11000Sk.A0n(c11000Sk, objA0G);
                        }
                        UCC uccA002 = AbstractC57350Slq.A00(horizontalAlignElement, null, (Function0) objA0G, zA0Q3);
                        boolean zAEh = interfaceC10960Sg.AEh(z7) | interfaceC10960Sg.AEg(obj4) | interfaceC10960Sg.AEg(strA002) | interfaceC10960Sg.AEg(obj5) | interfaceC10960Sg.AEg(strA003) | interfaceC10960Sg.AEi(obj6) | interfaceC10960Sg.AEg(strA00);
                        Object objA0G2 = C11000Sk.A0G(c11000Sk);
                        if (zAEh || objA0G2 == C10950Sf.A00) {
                            objA0G2 = new OP9(obj6, obj4, obj5, strA00, strA002, strA003, zA0Q3 ? 1 : 0, z7);
                            C11000Sk.A0n(c11000Sk, objA0G2);
                        }
                        UCC uccA003 = AbstractC58484TIv.A00(uccA002, (Function1) objA0G2, zA0Q3);
                        InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A0C, false);
                        long j3 = c11000Sk.A03;
                        int i8 = (int) (j3 ^ (j3 >>> 32));
                        UE0 ue0A092 = C11000Sk.A09(c11000Sk);
                        UCC uccA012 = TNd.A01(interfaceC10960Sg, uccA003);
                        interfaceC10960Sg.DCi();
                        if (c11000Sk.A0W) {
                            interfaceC10960Sg.ALC(function0);
                        } else {
                            interfaceC10960Sg.DK3();
                        }
                        TNb.A02(interfaceC10960Sg, interfaceC60140UAgA01, function22);
                        TNb.A02(interfaceC10960Sg, ue0A092, function23);
                        if (c11000Sk.A0W || !C24750yX.areEqual(C11000Sk.A0G(c11000Sk), Integer.valueOf(i8))) {
                            Object objValueOf2 = Integer.valueOf(i8);
                            C11000Sk.A0n(c11000Sk, objValueOf2);
                            interfaceC10960Sg.A8r(objValueOf2, function24);
                        }
                        TNb.A02(interfaceC10960Sg, uccA012, function25);
                        function2.invoke(interfaceC10960Sg, 0);
                        interfaceC10960Sg.ARP();
                    } else {
                        interfaceC10960Sg.DCf(-1960758266);
                    }
                    interfaceC10960Sg.ARQ();
                    function3.invoke(obj7, interfaceC10960Sg, 6);
                    interfaceC10960Sg.ARP();
                }
                return C0Es.A00;
        }
    }
}
