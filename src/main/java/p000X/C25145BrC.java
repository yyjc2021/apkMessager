package p000X;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.Note;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BrC */
/* loaded from: classes6.dex */
public final class C25145BrC extends C1H4 {
    public static final CallerContext A0P = CallerContext.A0B("MusicPickerPlaybackButtonAccessoryLayoutCreator");
    public int A00;
    public long A01;
    public FrameLayout A02;
    public ComponentActivity A03;
    public FbUserSession A04;
    public C1071651o A05;
    public MigColorScheme A06;
    public Note A07;
    public C35791gc A08;
    public C81433qH A09;
    public BS3 A0A;
    public C27046Cnx A0B;
    public EB2 A0C;
    public HU6 A0D;
    public Integer A0E;
    public Function0 A0F;
    public Function0 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    /* JADX WARN: Removed duplicated region for block: B:114:0x02c1  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        int i;
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, Du6.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29528Du5.A00);
        BS3 bs3 = this.A0A;
        boolean z = bs3.A0A;
        boolean z2 = !z;
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C29685Dwe.A01(this, 12));
        Function0 function0A002 = AbstractC76923hg.A00(c479229a, C29685Dwe.A01(this, 11));
        FrameLayout frameLayout = this.A02;
        if (frameLayout != null) {
            C2JI.A00(c479229a, C29679DwY.A00(this, frameLayout, 42), new Object[]{frameLayout});
        }
        HU6 hu6 = this.A0D;
        if (hu6 != null) {
            C2JI.A00(c479229a, C22472AmC.A09(hu6, this, c2jgA00, 38), new Object[]{hu6, this.A05});
        }
        boolean z3 = this.A0L;
        C2JI.A00(c479229a, C29679DwY.A00(this, c1075453gA00, 43), AbstractC93744aC.A1a(z3));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0)), num, 2, true);
        EnumC49692Gu enumC49692Gu = EnumC49692Gu.A04;
        Integer num2 = C0RG.A0j;
        C29X c29xA0b = AbstractC22362AkN.A0b(c29xA0R, enumC49692Gu, num2, 0);
        Integer num3 = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(c29xA0b, num3, false, 2);
        MigColorScheme migColorScheme = this.A06;
        int iBHB = migColorScheme.BHB();
        Integer num4 = C0RG.A00;
        C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA01, num4, iBHB, 2);
        C22663ApP c22663ApPA01 = C22663ApP.A01(this, 5);
        Integer num5 = C0RG.A0N;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(c29xA0Q, num5, c22663ApPA01), num4, C22663ApP.A01(this, 6)), num3, C22663ApP.A01(this, 7)), C29978E3t.A00(c2jgA00, this, 29), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC272018e.A05(68418);
        if (this.A0K && (i = this.A00) > 1 && C18N.A1X(C1CO.A0A(this.A04), 36320077410877438L)) {
            long j = this.A01;
            long j2 = this.A07.A05;
            Function0 function0 = this.A0G;
            Function1 function1 = this.A0H;
            Function1 function12 = this.A0I;
            C24647BjA c24647BjA = new C24647BjA();
            c24647BjA.A00 = i;
            c24647BjA.A01 = j;
            c24647BjA.A02 = j2;
            c24647BjA.A03 = function0;
            c24647BjA.A04 = function1;
            c24647BjA.A05 = function12;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24647BjA);
        }
        if (!z) {
            FbUserSession fbUserSession = this.A04;
            Long l = this.A07.A0G;
            EB2 eb2 = this.A0C;
            C18O.A1N(fbUserSession, 1, eb2);
            C24559Bhk c24559Bhk = new C24559Bhk();
            c24559Bhk.A00 = fbUserSession;
            c24559Bhk.A01 = migColorScheme;
            c24559Bhk.A04 = l;
            c24559Bhk.A02 = bs3;
            c24559Bhk.A03 = eb2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24559Bhk);
        }
        Note note = this.A07;
        if (!AbstractC56632gB.A00(note.A0C) || note.A0O) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            c2heA0p.A0G();
            c2heA0p.A2p(migColorScheme);
            AbstractC165627oS.A1O(c2heA0p, AbstractC480029j.A08(c2h4A0V, 2132026890));
            c2heA0p.A0s(20.0f);
            c2h9A2N = c2heA0p.A2N();
        }
        c2h4A0V.A00(c2h9A2N);
        FbUserSession fbUserSession2 = this.A04;
        boolean z4 = this.A0M;
        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num, 100.0f, 0), num3, false, 2), 4.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EB2 eb22 = this.A0C;
        c2h4A0V2.A00(new C25235Bsm(fbUserSession2, null, null, migColorScheme, note, null, bs3, eb22, this.A0E, function0A00, function0A002, Integer.MAX_VALUE, true, z3, !z2, false));
        if (!z2) {
            User user = bs3.A07;
            Long l2 = note.A0G;
            if (z) {
                C272118f.A01(98436);
            }
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H9 c2h9A2N2 = null;
            C29X c29xA00 = C61682qx.A00(null, num2, 1, AbstractC22352AkD.A05(C27843D9i.A00(C41681s6.A00(c41681s63))));
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2HE c2heA05 = C2H9.A05(c41681s64, 0);
            c2heA05.A0G();
            c2heA05.A2p(migColorScheme);
            c2heA05.A2q(AbstractC22353AkE.A0z(user));
            c2heA05.A2b();
            c2heA05.A2U();
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            c2heA05.A1z(anonymousClass277, 2132344837);
            AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
            if (l2 != null) {
                long jLongValue = l2.longValue();
                C2HE c2heA052 = C2H9.A05(c41681s64, 0);
                c2heA052.A0G();
                c2heA052.A2p(migColorScheme);
                String str = note.A0I;
                C78543ks c78543ksA0O = AbstractC22358AkJ.A0O();
                String strA00 = ECE.A00(110);
                String strA09 = AbstractC480029j.A09(c2h4A0V3, AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A0z, jLongValue), C24750yX.areEqual(str, strA00) ? 2132029192 : 2132029292);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) strA09);
                if (C24750yX.areEqual(str, strA00)) {
                    SpannableString spannableString = new SpannableString("Meta Internal");
                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.append((CharSequence) spannableString);
                }
                SpannableString spannableStringValueOf = SpannableString.valueOf(spannableStringBuilder);
                C24750yX.A0C(spannableStringValueOf);
                AbstractC165627oS.A1O(c2heA052, spannableStringValueOf);
                c2heA052.A1z(anonymousClass277, C01882._name_removed__res_0x7f190008);
                c2h9A2N2 = c2heA052.A2N();
            }
            AbstractC165627oS.A1I(c2h9A2N2, c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        }
        if (z4) {
            String strValueOf = String.valueOf(note.A09);
            C29X c29xA0K = AbstractC22362AkN.A0K(null, 8.0d, 0);
            C41681s6 c41681s65 = c2h4A0V2.A00;
            C29X c29xA0O = AbstractC165637oT.A0O(c29xA0K, num2, C27843D9i.A00(C41681s6.A00(c41681s65)), 1);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
            if (z3) {
                boolean z5 = AbstractC165627oS.A1Y(c2jgA00);
                C22430AlU c22430AlU = new C22430AlU(20, this, z3);
                C25256BtC c25256BtC = new C25256BtC();
                c25256BtC.A01 = migColorScheme;
                c25256BtC.A05 = z5;
                c25256BtC.A04 = z;
                c25256BtC.A00 = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
                c25256BtC.A02 = null;
                c25256BtC.A03 = c22430AlU;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V4.A00(c25256BtC);
                if (!z && z3 && !AbstractC165627oS.A1Y(c2jgA00)) {
                    I15 i15A00 = AbstractC26239CZy.A00(c2h4A0V4.A00);
                    i15A00.A03 = false;
                    C24750yX.A0G(num5, 0);
                    i15A00.A02 = num5;
                    i15A00.A01 = EnumC39926Ix9.A02;
                    i15A00.A0j(C2GD.ABSOLUTE);
                    i15A00.A89(C28u.CENTER);
                    c2h4A0V4.A00(i15A00.A0T(A0P));
                }
                c2h4A0V2.A00(C2H5.A0a(c41681s65, c2h4A0V4, c29xA0O));
                if (z3) {
                    String str2 = note.A0H;
                    long j3 = note.A08;
                    CFV cfv = new CFV(1, fbUserSession2, this, c2jgA00);
                    PlayerOrigin playerOrigin = PlayerOrigin.A0Q;
                    C18O.A1L(fbUserSession2, 1, str2);
                    C24742Bkh c24742Bkh = new C24742Bkh();
                    c24742Bkh.A02 = fbUserSession2;
                    c24742Bkh.A06 = strValueOf;
                    c24742Bkh.A05 = str2;
                    c24742Bkh.A01 = j3;
                    c24742Bkh.A00 = LocationComponentOptions.STALE_STATE_DELAY_MS;
                    c24742Bkh.A03 = playerOrigin;
                    c24742Bkh.A07 = true;
                    c24742Bkh.A04 = cfv;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V2.A00(c24742Bkh);
                }
            }
        }
        c2h4A0V.A00(C2H5.A0C(c41681s62, c2h4A0V2, c29xA0J));
        boolean z6 = this.A0O;
        if (z6 || this.A0J) {
            ComponentActivity componentActivity = this.A03;
            LifecycleCoroutineScope lifecycleCoroutineScopeA0E = componentActivity != null ? AbstractC22355AkG.A0E(componentActivity) : null;
            boolean z7 = this.A0J;
            boolean z8 = this.A0N;
            C27046Cnx c27046Cnx = this.A0B;
            C18O.A1Q(fbUserSession2, 1, eb22);
            C25106BqZ c25106BqZ = new C25106BqZ();
            c25106BqZ.A01 = fbUserSession2;
            c25106BqZ.A02 = migColorScheme;
            c25106BqZ.A03 = note;
            c25106BqZ.A04 = bs3;
            c25106BqZ.A00 = lifecycleCoroutineScopeA0E;
            c25106BqZ.A09 = z6;
            c25106BqZ.A07 = z7;
            c25106BqZ.A08 = z8;
            c25106BqZ.A06 = eb22;
            c25106BqZ.A05 = c27046Cnx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c25106BqZ);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0W);
    }
}
