package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.drawable.GradientDrawable;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.proxygen.LigerSamplePolicy;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25106BqZ extends C1H4 {
    public LifecycleCoroutineScope A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Note A03;
    public BS3 A04;
    public C27046Cnx A05;
    public EB2 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static final void A05(C45441zC c45441zC, C45441zC c45441zC2, C45441zC c45441zC3, C1075453g c1075453g, C1075453g c1075453g2, InterfaceC881248q interfaceC881248q, long j, long j2) {
        AbstractC22361AkM.A1K(c1075453g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(j2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new C22808As2(c45441zC, 16));
        c1075453g.A01(valueAnimatorOfFloat);
        Animator animator = (Animator) AbstractC22352AkD.A0m(c1075453g);
        if (animator != null) {
            C0ID.A00(animator);
        }
        Path path = new Path();
        long jA0F = AbstractC165627oS.A0F();
        path.quadTo(0.0f, AbstractC22358AkJ.A01(interfaceC881248q, jA0F), AbstractC22358AkJ.A01(interfaceC881248q, jA0F), -AbstractC22358AkJ.A01(interfaceC881248q, jA0F));
        AbstractC22361AkM.A1K(c1075453g2);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        valueAnimatorOfFloat2.setRepeatMode(2);
        valueAnimatorOfFloat2.setRepeatCount(-1);
        valueAnimatorOfFloat2.addUpdateListener(new DBK(valueAnimatorOfFloat2, new PathMeasure(path, false), c45441zC2, c45441zC3, new float[2]));
        c1075453g2.A01(valueAnimatorOfFloat2);
        Animator animator2 = (Animator) AbstractC22352AkD.A0m(c1075453g2);
        if (animator2 != null) {
            C0ID.A00(animator2);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29529Du8.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29531DuA.A00);
        Float fValueOf = Float.valueOf(0.0f);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, fValueOf);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29530Du9.A00);
        C45441zC c45441zCA012 = AbstractC120625mK.A01(c479229a, fValueOf);
        C45441zC c45441zCA013 = AbstractC120625mK.A01(c479229a, fValueOf);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C29532DuB.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29685Dwe.A01(this, 14));
        Boolean bool = (Boolean) c2jgA003.A00();
        C2JI.A00(c479229a, new C29127Dna(this, c479229a, c45441zCA012, c1075453gA002, c45441zCA013, c45441zCA01, c1075453gA00, bool.booleanValue()), new Object[]{Boolean.valueOf(this.A08), bool});
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("fade_transition");
        c51932RwA0P.A01(0.0f);
        AbstractC165607oQ.A1R(c51932RwA0P, 500);
        C2S1.A00(c479229a, c51932RwA0P);
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c2gd, 1));
        long jA04 = AbstractC165617oR.A04();
        Integer num2 = C0RG.A0j;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, 1, jA04);
        Integer num3 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num3, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A07) {
            C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(AbstractC22359AkK.A0O(c45441zCA01, AbstractC22359AkK.A0O(c45441zCA013, AbstractC22359AkK.A0O(c45441zCA012, AbstractC165637oT.A0O(C61692qy.A01(null, num, c2gd, 1), num2, AbstractC22358AkJ.A02(c2jgA002), 1), C0RG.A02), C0RG.A03), num3), num3, C28u.FLEX_END, 1), C0RG.A0C, 2, false);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A02;
            BS3 bs3 = this.A04;
            EB2 eb2 = this.A06;
            Note note = this.A03;
            boolean z = this.A08;
            C24750yX.A0G(fbUserSession, 1);
            AbstractC93764aE.A0k(2, migColorScheme, bs3, eb2);
            C24750yX.A0G(note, 5);
            C25028BpJ c25028BpJ = new C25028BpJ();
            c25028BpJ.A00 = fbUserSession;
            c25028BpJ.A01 = migColorScheme;
            c25028BpJ.A03 = bs3;
            c25028BpJ.A04 = eb2;
            c25028BpJ.A02 = note;
            c25028BpJ.A05 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1I(c25028BpJ, c41681s62, c2h4A0V2, c2h4A0V, c29xA0R);
        }
        if (this.A09) {
            boolean zA1T = C18O.A1T((AbstractC22358AkJ.A02(c2jgA00) > 0.0f ? 1 : (AbstractC22358AkJ.A02(c2jgA00) == 0.0f ? 0 : -1)));
            C29747Dxg c29747Dxg = new C29747Dxg(1, c2jgA00, c2jgA002, this, c2h4A0V, c45441zCA01, c1075453gA00, c45441zCA012, c45441zCA013, c1075453gA002, c2jgA003);
            HXQ hxq = new HXQ(1, c1075453gA00, c1075453gA002, c45441zCA01, c45441zCA012, this, c2h4A0V, c2jgA003, c45441zCA013);
            C29X c29xA0M = AbstractC22361AkM.A0M(C61692qy.A01(null, num, c2gd, 1), AbstractC165607oQ.A0s(num2, 1, jA04), num3, 100.0f, 0);
            long jA07 = AbstractC22357AkI.A07();
            Integer num4 = C0RG.A0C;
            C29X c29xA003 = C61682qx.A00(c29xA0M, num4, 0, jA07);
            C41681s6 c41681s63 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            if (zA1T) {
                int iBHB = this.A02.BHB();
                C41681s6 c41681s64 = c2h4A0V3.A00;
                C29X c29xA004 = C61672qw.A00(AbstractC165637oT.A0N(null, new C123305rI(c41681s64, EnumC51922Rv.LOCAL, "fade_transition"), num, c2gd, 1), num3, 100.0f, 0);
                long jA08 = AbstractC22358AkJ.A08();
                C29X c29xA005 = C61682qx.A00(C61682qx.A00(c29xA004, C0RG.A0N, 1, C2H6.A03(jA08, -1)), num2, 1, 9221401712017801216L);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                C29X c29xA006 = C61682qx.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num3, new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, iBHB}), 2), num3, 100.0f, 0), num4, 0, jA08);
                C41681s6 c41681s65 = c2h4A0V4.A00;
                AbstractC22353AkE.A1K(c41681s65, c2h4A0V4, c29xA006);
                AbstractC165627oS.A1I(C2H5.A0Q(c41681s65, AbstractC165647oU.A0Q(C61672qw.A00(AbstractC165637oT.A0Q(null, num3, iBHB, 2), num3, 100.0f, 0), C0RG.A01, num4, 1.0f, 1)), c41681s64, c2h4A0V4, c2h4A0V3, c29xA005);
            }
            MigColorScheme migColorScheme2 = this.A02;
            FbUserSession fbUserSession2 = this.A01;
            LifecycleCoroutineScope lifecycleCoroutineScope = this.A00;
            Note note2 = this.A03;
            BS3 bs32 = this.A04;
            C27046Cnx c27046Cnx = this.A05;
            C24750yX.A0G(migColorScheme2, 1);
            AbstractC22361AkM.A0y(2, fbUserSession2, note2, bs32);
            C24745Bkk c24745Bkk = new C24745Bkk();
            c24745Bkk.A02 = migColorScheme2;
            c24745Bkk.A01 = fbUserSession2;
            c24745Bkk.A00 = lifecycleCoroutineScope;
            c24745Bkk.A03 = note2;
            c24745Bkk.A04 = bs32;
            c24745Bkk.A05 = c27046Cnx;
            c24745Bkk.A07 = c29747Dxg;
            c24745Bkk.A06 = hxq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1I(c24745Bkk, c41681s63, c2h4A0V3, c2h4A0V, c29xA003);
        }
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA002);
    }
}
