package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.4MA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4MA extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f341$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C4MA(Object obj, int i) {
        super(2);
        this.f341$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r9.A0M.length() > 0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0244 A[PHI: r3
      0x0244: PHI (r3v5 java.lang.String) = (r3v2 java.lang.String), (r3v3 java.lang.String), (r3v4 java.lang.String), (r3v6 java.lang.String) binds: [B:114:0x03d9, B:120:0x03f0, B:117:0x03ea, B:68:0x0242] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0320  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int length;
        List list;
        U9Q c2o6;
        U9Q u9q;
        C1GB c1gbA2N;
        final MigColorScheme migColorScheme;
        Function0 function0;
        U9Q c2o62;
        C26T c26tA0H;
        C1GB c1gbA0H;
        String str;
        U9Q c2o63;
        if (this.f341$t == 0) {
            Throwable th = (Throwable) obj2;
            C24750yX.A0G(th, 1);
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("strict_mode_violation_litho", 817899942);
            interfaceC09250JqACl.CxF(th);
            String str2 = ((RunnableC77653jB) this.A00).A00;
            if (str2 == null) {
                C24750yX.A0O("threadName");
                throw C0RU.createAndThrow();
            }
            interfaceC09250JqACl.A8c("thread_name", str2);
            interfaceC09250JqACl.report();
            return C0Es.A00;
        }
        C479229a c479229a = (C479229a) obj;
        C24750yX.A0G(c479229a, 0);
        C81543qS c81543qS = (C81543qS) this.A00;
        C271918d c271918d = new C271918d(68418);
        Note note = c81543qS.A04;
        if ((note != null ? note.A0C : null) == NoteTypeEnum.A02) {
            final GIFMetadata gIFMetadata = note.A0A;
            if (gIFMetadata != null) {
                final FbUserSession fbUserSession = c81543qS.A00;
                migColorScheme = c81543qS.A03;
                c1gbA0H = new C1H4(fbUserSession, migColorScheme, gIFMetadata) { // from class: X.65u
                    public static final CallerContext A03 = CallerContext.A0B("GIFNoteTrayBubbleContentComponent");
                    public final FbUserSession A00;
                    public final MigColorScheme A01;
                    public final GIFMetadata A02;

                    {
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(migColorScheme, 3);
                        this.A00 = fbUserSession;
                        this.A02 = gIFMetadata;
                        this.A01 = migColorScheme;
                    }

                    @Override // p000X.C1H4
                    public C1GB render(C479229a c479229a2) {
                        C24750yX.A0G(c479229a2, 0);
                        Uri uri = this.A02.A02;
                        C2F8 c2f8A01 = C2F8.A01(uri);
                        C2CA c2ca = new C2CA();
                        c2ca.A08 = true;
                        c2ca.A00 = ProcessErrorMonitorANRDetector.START_DELAY_MS;
                        c2f8A01.A04 = new C2C8(c2ca);
                        C2CD c2cdA04 = c2f8A01.A04();
                        C41681s6 c41681s6 = c479229a2.A06;
                        C53E c53eA06 = C53C.A06(c41681s6);
                        c53eA06.A2T(A03);
                        c53eA06.A0a(42.0f);
                        c53eA06.A0p(42.0f);
                        c53eA06.A2S(C5LL.A04(C5LL.A01(uri, null), C53Y.A01(c2cdA04), null));
                        C53G c53gA00 = C53T.A00(C53F.A0P);
                        long jDoubleToRawLongBits = Double.doubleToRawLongBits(12.0d);
                        ((HTF) c53gA00).A05 = C53U.A00(C2H6.A00(AbstractC480329m.A01(c479229a2), jDoubleToRawLongBits));
                        c53gA00.A01(InterfaceC84623wX.A01);
                        c53gA00.A0J = true;
                        c53gA00.A01 = MapboxConstants.ANIMATION_DURATION;
                        c53eA06.A2R(new C53F(c53gA00));
                        c53eA06.A0D();
                        C53C c53c = c53eA06.A00;
                        C24750yX.A0C(c53c);
                        C65w c65wA05 = C1289865v.A05(c41681s6);
                        c65wA05.A2Q(this.A00);
                        c65wA05.A2R(c53c);
                        c65wA05.A2P(this.A01.AeB());
                        C1289865v c1289865v = c65wA05.A01;
                        c1289865v.A07 = true;
                        C1289965x c1289965x = new C1289965x();
                        c1289965x.A00(C2H6.A00(AbstractC480329m.A01(c479229a2), jDoubleToRawLongBits));
                        c1289865v.A05 = new C1290065y(c1289965x);
                        C1289865v c1289865vA2O = c65wA05.A2O();
                        C29Y c29y = C29X.A02;
                        C29X c29x = new C29X(null, new C61682qx(C0RG.A08, 0, Double.doubleToRawLongBits(2.0d)));
                        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
                        c2h4.A00(c1289865vA2O);
                        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
                    }
                };
                str = "";
                return C81543qS.A08(c1gbA0H, c479229a, migColorScheme, c81543qS, str);
            }
            return null;
        }
        String strA02 = c81543qS.A06;
        if (strA02 == null) {
            if (note != null) {
                if (note.A03((InterfaceC17960lN) C272118f.A01(131160))) {
                }
            }
            if (c81543qS.A05 != null) {
            }
            return null;
        }
        if (note != null) {
            NoteTypeEnum noteTypeEnum = note.A0C;
            if (AbstractC56632gB.A00(noteTypeEnum)) {
                if (note.A0H.length() > 0 && note.A0O) {
                    z = true;
                }
                migColorScheme = c81543qS.A03;
                C29Y c29y = C29X.A02;
                long jA05 = AbstractC480029j.A05(c479229a, 2132344837);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(2.0d);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(3.0d);
                C29X c29x = new C29X(new C29X(null, new C61682qx(C0RG.A0G, 0, jA05)), new C61682qx(C0RG.A0A, 0, jDoubleToRawLongBits));
                Integer num = C0RG.A0D;
                C29X c29x2 = new C29X(c29x, new C61682qx(num, 0, jDoubleToRawLongBits2));
                C41681s6 c41681s6AgU = c479229a.AgU();
                C2H4 c2h4 = new C2H4(c41681s6AgU, new ArrayList());
                if (noteTypeEnum == NoteTypeEnum.A04) {
                    String str3 = note.A0M;
                    C29T c29t = C29T.A0B;
                    C41681s6 c41681s6 = c2h4.A00;
                    C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                    c2heA05.A2q(str3);
                    c2heA05.A01.A06 = 0.9f;
                    c2heA05.A2o(c29t);
                    c2heA05.A2g(1);
                    c2heA05.A2p(migColorScheme);
                    c2heA05.A2n(C29V.A09);
                    c2heA05.A2N().measure(c41681s6, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), new C44301x5(), false);
                    if (r0.A01 > c41681s6.A0C.getResources().getDimension(C81543qS.A05(c2h4))) {
                        C29X c29x3 = new C29X(null, new C61682qx(num, 0, jDoubleToRawLongBits));
                        C2H4 c2h42 = new C2H4(c41681s6, new ArrayList());
                        c2h42.A00(C81543qS.A0A(c2h42, migColorScheme, c81543qS, note.A0L, note.A0J, note.A0S, z));
                        function0 = null;
                        c26tA0H = C2H5.A0H(c41681s6, c2h42, c29x3, null, null, null, null, null, false);
                    } else {
                        Integer numA0B = C81543qS.A0B(c81543qS);
                        C41681s6 c41681s62 = c2h4.A00;
                        C2H4 c2h43 = new C2H4(c41681s62, new ArrayList());
                        function0 = null;
                        c2h43.A00(C81543qS.A0A(c2h43, migColorScheme, c81543qS, note.A0L, null, note.A0S, z));
                        String str4 = note.A0J;
                        if (numA0B != null) {
                            int iIntValue = numA0B.intValue();
                            c2o62 = new C2O6(iIntValue, iIntValue);
                        } else {
                            c2o62 = C29V.A0B;
                        }
                        c2h43.A00(C81543qS.A09(c2h43, c2o62, migColorScheme, str4, 1));
                        c26tA0H = C2H5.A0H(c41681s62, c2h43, null, null, null, null, null, null, false);
                    }
                    c2h4.A00(c26tA0H);
                    if (noteTypeEnum.ordinal() == 1) {
                        CharSequence charSequenceA04 = ((C81603qZ) C272118f.A01(100429)).A04(c81543qS.A00, note.A0M, note.A0N, function0, false);
                        Integer numA0B2 = C81543qS.A0B(c81543qS);
                        if (numA0B2 != null) {
                            int iIntValue2 = numA0B2.intValue();
                            c2o63 = new C2O6(iIntValue2, iIntValue2);
                        } else {
                            c2o63 = C29V.A09;
                        }
                        c2h4.A00(C81543qS.A09(c2h4, c2o63, migColorScheme, charSequenceA04, 2));
                    }
                    c1gbA0H = C2H5.A0H(c41681s6AgU, c2h4, c29x2, null, null, null, null, null, true);
                    str = note.A0M;
                }
                return C81543qS.A08(c1gbA0H, c479229a, migColorScheme, c81543qS, str);
            }
        }
        if (strA02 != null) {
            boolean z = strA02.length() == 0;
            boolean z2 = !z;
            c271918d.get();
            z = (note != null ? note.A0C : null) == NoteTypeEnum.A03;
            FbUserSession fbUserSession2 = c81543qS.A00;
            boolean zA05 = C35791gc.A05(fbUserSession2, z);
            C41681s6 c41681s6AgU2 = c479229a.AgU();
            if (zA05) {
                if (note != null) {
                    strA02 = note.A0M;
                    if (strA02 != null && (length = strA02.length()) != 0) {
                        MigColorScheme migColorScheme2 = c81543qS.A03;
                        C41681s6 c41681s6AgU3 = c479229a.AgU();
                        C2HE c2heA052 = C2H9.A05(c41681s6AgU3, 0);
                        c2heA052.A2q(strA02);
                        c2heA052.A01.A06 = 0.9f;
                        C29T c29t2 = C29T.A04;
                        c2heA052.A2o(c29t2);
                        c2heA052.A2g(3);
                        c2heA052.A1E(C81543qS.A05(c479229a));
                        C29W c29w = C29W.A02;
                        c2heA052.A2l(c29w);
                        C28u c28u = C28u.CENTER;
                        c2heA052.A1o(c28u);
                        c2heA052.A2n(!z2 ? C29V.A08 : C29V.A09);
                        c2heA052.A2p(migColorScheme2);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        c2heA052.A2i(truncateAt);
                        C44301x5 c44301x5 = new C44301x5();
                        C2H9 c2h9A2N = c2heA052.A2N();
                        Context context = c41681s6AgU3.A0C;
                        c2h9A2N.measure(c41681s6AgU3, View.MeasureSpec.makeMeasureSpec((int) context.getResources().getDimension(C81543qS.A05(c479229a)), 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5, false);
                        Resources resources = context.getResources();
                        C24750yX.A0C(resources);
                        int iA05 = AbstractC81593qX.A05(resources, c44301x5.A00);
                        if (((NotesAnimatedEmoji) C272118f.A01(68417)).A03(strA02)) {
                            if (note == null || (list = note.A0N) == null) {
                                list = C17700kr.A00;
                            }
                            if (z2) {
                                int i = ((float) iA05) > 16.0f ? 2132344832 : 2132344837;
                                CharSequence charSequenceA042 = ((C81603qZ) C272118f.A01(100429)).A04(fbUserSession2, strA02, list, null, false);
                                Integer numA0B3 = C81543qS.A0B(c81543qS);
                                C2HE c2heA053 = C2H9.A05(c479229a.AgU(), 0);
                                c2heA053.A2q(charSequenceA042);
                                C2H9 c2h9 = c2heA053.A01;
                                c2h9.A06 = 0.9f;
                                C29T c29t3 = C29T.A0B;
                                c2heA053.A2o(c29t3);
                                c2heA053.A2g(3);
                                c2heA053.A1E(C81543qS.A05(c479229a));
                                c2heA053.A0h(14.0f);
                                c2heA053.A2l(c29w);
                                c2heA053.A1o(c28u);
                                if (z2) {
                                    u9q = C29V.A08;
                                } else {
                                    if (numA0B3 != null) {
                                        int iIntValue3 = numA0B3.intValue();
                                        c2o6 = new C2O6(iIntValue3, iIntValue3);
                                    } else {
                                        c2o6 = C29V.A09;
                                    }
                                    u9q = c2o6;
                                }
                                c2heA053.A2n(u9q);
                                c2heA053.A2p(migColorScheme2);
                                c2heA053.A2i(truncateAt);
                                c2heA053.A1z(AnonymousClass277.HORIZONTAL, 2132344837);
                                c2heA053.A1z(AnonymousClass277.VERTICAL, i);
                                c2h9.A0W = true;
                                boolean zBbq = false;
                                if (length <= 6 && !AbstractC18130li.A0V(strA02, " ", false)) {
                                    zBbq = ((InterfaceC77103i2) C272118f.A01(66287)).Bbq(strA02, 3);
                                }
                                if (length != 1) {
                                    boolean z3 = zBbq;
                                    boolean z4 = ((float) iA05) <= 16.0f;
                                    if (z3) {
                                        c29t3 = C29T.A02;
                                    } else if (z4) {
                                        c29t3 = c29t2;
                                    }
                                    c2heA053.A2o(c29t3);
                                    c2heA053.A0g(18.0f);
                                    c2heA053.A2m(EnumC49722Gy.A03);
                                    c1gbA2N = c2heA053.A2N();
                                }
                            }
                        } else {
                            C463322a c463322a = (C463322a) AbstractC29061Hl.A06(fbUserSession2, 68025);
                            C29Y c29y2 = C29X.A02;
                            c1gbA2N = new C123705s5(fbUserSession2, new C29X(null, new C61682qx(C0RG.A0I, 0, Double.doubleToRawLongBits(6.5d))), null, c463322a, null, strA02, 20.0f, 0.01f, true);
                        }
                        return C81543qS.A08(c1gbA2N, c479229a, migColorScheme2, c81543qS, strA02);
                    }
                }
            } else if (z2) {
                if (strA02 != null) {
                    MigColorScheme migColorScheme22 = c81543qS.A03;
                    C41681s6 c41681s6AgU32 = c479229a.AgU();
                    C2HE c2heA0522 = C2H9.A05(c41681s6AgU32, 0);
                    c2heA0522.A2q(strA02);
                    c2heA0522.A01.A06 = 0.9f;
                    C29T c29t22 = C29T.A04;
                    c2heA0522.A2o(c29t22);
                    c2heA0522.A2g(3);
                    c2heA0522.A1E(C81543qS.A05(c479229a));
                    C29W c29w2 = C29W.A02;
                    c2heA0522.A2l(c29w2);
                    C28u c28u2 = C28u.CENTER;
                    c2heA0522.A1o(c28u2);
                    c2heA0522.A2n(!z2 ? C29V.A08 : C29V.A09);
                    c2heA0522.A2p(migColorScheme22);
                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                    c2heA0522.A2i(truncateAt2);
                    C44301x5 c44301x52 = new C44301x5();
                    C2H9 c2h9A2N2 = c2heA0522.A2N();
                    Context context2 = c41681s6AgU32.A0C;
                    c2h9A2N2.measure(c41681s6AgU32, View.MeasureSpec.makeMeasureSpec((int) context2.getResources().getDimension(C81543qS.A05(c479229a)), 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x52, false);
                    Resources resources2 = context2.getResources();
                    C24750yX.A0C(resources2);
                    int iA052 = AbstractC81593qX.A05(resources2, c44301x52.A00);
                    if (((NotesAnimatedEmoji) C272118f.A01(68417)).A03(strA02)) {
                    }
                    return C81543qS.A08(c1gbA2N, c479229a, migColorScheme22, c81543qS, strA02);
                }
            } else if (note != null) {
                Resources resources3 = c41681s6AgU2.A0C.getResources();
                C24750yX.A0C(resources3);
                strA02 = note.A02(resources3);
                if (strA02 == null) {
                    NotePrompt notePrompt = c81543qS.A05;
                    if (notePrompt != null) {
                        strA02 = notePrompt.A08;
                        if (strA02 != null) {
                        }
                    }
                }
            }
        }
        return null;
    }
}
