package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import com.meta.metaai.aistudio.immersivethread.view.StackedImageView;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.HVg */
/* loaded from: classes8.dex */
public final class C36488HVg extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2133$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36488HVg(Object obj, int i) {
        super(2);
        this.f2133$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, Object obj2, C36488HVg c36488HVg) {
        C479229a c479229a = (C479229a) obj2;
        long j = ((C49502Gb) obj).A00;
        C24750yX.A0G(c479229a, 0);
        C38577IQt c38577IQt = (C38577IQt) c36488HVg.A00;
        Integer num = C38577IQt.A07;
        KOR kor = c38577IQt.A02;
        int iA00 = AbstractC22359AkK.A00(c479229a, new C29110DnJ(18, j, c38577IQt, c479229a), new Object[]{kor, Integer.valueOf(C49502Gb.A01(j))});
        long j2 = C38577IQt.A05;
        boolean zA1W = AbstractC165627oS.A1W(iA00, AbstractC22356AkH.A02(c479229a, j2));
        Object objA00 = C2J4.A00(c479229a, C43765Kkn.A03(c479229a, 8), new Object[0]);
        C29Y c29y = C29X.A02;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A05, objA00, 2)), C0RG.A0N, 2, true);
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c479229a.A06, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1c;
        C41780JnQ c41780JnQ = c38577IQt.A03;
        AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass277, enumC40033Iyx, c41780JnQ != null ? c41780JnQ.A04 : null);
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A0g;
        c1287564uA0K.A07(anonymousClass277, AbstractC42038JuL.A01(c479229a, enumC40029Iyt));
        c1287564uA0K.A02(8.0f);
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(c29xA0R, num2, c1287664vA01, 1);
        if (!zA1W || !AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0W)) {
            C29X c29xA0V = AbstractC22360AkL.A0V(C61682qx.A00(null, C0RG.A07, 0, C38577IQt.A06), new C43994Kop(3, c479229a, c38577IQt));
            C41681s6 c41681s6AgU = c479229a.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            long j3 = IR2.A0A;
            AbstractC165627oS.A1I(new IR2(AbstractC36438HSt.A0i(null, 0, AbstractC165617oR.A07(iA00)), kor, 0, 0, null, c38577IQt.A04, false, true, false, false), c41681s6, c2h4A0V2, c2h4A0V, c29xA01);
            return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0V);
        }
        C29X c29xA00 = c29xA01.A00(C61682qx.A00(null, C0RG.A15, 0, AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A0h)));
        C29X c29xA002 = C61682qx.A00(null, C0RG.A07, 0, C38577IQt.A06);
        C43994Kop c43994Kop = new C43994Kop(2, c479229a, c38577IQt);
        Integer num3 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA002, num3, c43994Kop);
        C41681s6 c41681s6AgU2 = c479229a.AgU();
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6AgU2);
        C41681s6 c41681s62 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        Integer num4 = C0RG.A0C;
        C29X c29xA003 = C61682qx.A00(null, num4, 0, j2);
        boolean z = c38577IQt.A04;
        String str = c41780JnQ != null ? c41780JnQ.A04 : null;
        long j4 = IR2.A0A;
        c2h4A0V4.A00(new IR2(c29xA003, kor, 0, 0, str, z, false, false, false, false));
        EnumC40033Iyx enumC40033Iyx2 = c38577IQt.A04 ? EnumC40033Iyx.A3R : EnumC40033Iyx.A3Q;
        C41780JnQ c41780JnQ2 = c38577IQt.A03;
        C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC22360AkL.A0U(AbstractC165637oT.A0O(AbstractC165637oT.A0Q(null, num3, AbstractC42038JuL.A03(c2h4A0V4, enumC40033Iyx2, c41780JnQ2 != null ? c41780JnQ2.A04 : null), 2), num4, 52.0d, 0), num4, 1), 8.0d, 0);
        C41681s6 c41681s63 = c2h4A0V4.A00;
        C1287564u c1287564uA0K2 = AbstractC22356AkH.A0K(c41681s63, 0);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        c1287564uA0K2.A07(anonymousClass2772, AbstractC42038JuL.A01(c2h4A0V4, enumC40029Iyt));
        AbstractC42038JuL.A0D(c1287564uA0K2, c2h4A0V4, anonymousClass2772, enumC40033Iyx, c41780JnQ2 != null ? c41780JnQ2.A04 : null);
        C29X c29xA012 = C61692qy.A01(c29xA0P, num2, c1287564uA0K2.A01(), 1);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        String strA08 = AbstractC480029j.A08(c2h4A0V5, 2132026722);
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A2q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A1b;
        C43763Kkl c43763KklA00 = C43763Kkl.A00(c2h4A0V5, c38577IQt, 3);
        Integer numA0n = AbstractC36436HSr.A0n();
        AbstractC165627oS.A1I(new C38563IQe(null, null, enumC40033Iyx3, enumC40033Iyx4, null, null, enumC40028Iys, strA08, num3, num3, num3, numA0n, numA0n, c43763KklA00, true), c41681s63, c2h4A0V5, c2h4A0V4, c29xA012);
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V4, c2h4A0V3, c29xA00);
        return C2H5.A0F(c41681s6AgU2, c2h4A0V3, c29xA0Y);
    }

    public static Object A01(Object obj, Object obj2, C36488HVg c36488HVg) {
        String str = (String) obj2;
        C40352JAv c40352JAv = (C40352JAv) obj;
        C24750yX.A0G(c40352JAv, 1);
        C2OO c2oo = c40352JAv.A02;
        C2OO c2oo2 = C2OO.SUMMARIZE_INBOX_FNF_MESSAGES;
        IR7 ir7 = (IR7) c36488HVg.A00;
        C29X c29x = IR7.A0F;
        C41803Jns c41803Jns = ir7.A04;
        if (c2oo == c2oo2) {
            boolean zA1S = AnonymousClass001.A1S(ir7.A07.invoke());
            C62112rg c62112rgA0A = C18O.A0A(c41803Jns.A00, C18M.A00(481));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A0F("action_type");
                C62112rg.A07(c62112rgA0A, "view_name", zA1S ? 82 : 98);
                c62112rgA0A.A5q(C2ON.A0D, "entry_point");
                c62112rgA0A.A7f("selected_item", AbstractC22351AkC.A00(751));
                c62112rgA0A.Beo();
            }
        } else {
            C2ON c2on = ir7.A00;
            String str2 = (String) ir7.A07.invoke();
            String str3 = c40352JAv.A07;
            long j = c40352JAv.A00;
            long j2 = c40352JAv.A01;
            C24750yX.A0G(str3, 2);
            int i = str2 != null ? 82 : 98;
            C23261Azt c23261Azt = new C23261Azt();
            c23261Azt.A07("local_call_id", str2);
            C23260Azs c23260Azs = new C23260Azs();
            c23260Azs.A07("id", str3);
            c23260Azs.A07("category", str);
            c23260Azs.A06("absolute_position", Long.valueOf(j));
            c23260Azs.A06(C18M.A00(235), Long.valueOf(j2));
            String strA00 = ECE.A00(149);
            c23261Azt.A02(c23260Azs, strA00);
            C41803Jns.A00(c2on, null, c23261Azt, c41803Jns, strA00, null, 0, i, Integer.MIN_VALUE);
        }
        ir7.A0B.invoke(c40352JAv.A0A, c40352JAv.A07, c40352JAv.A05, c2oo);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(Object obj, Object obj2, C36488HVg c36488HVg) {
        QuickPerformanceLogger quickPerformanceLogger;
        C39701ItT c39701ItT;
        int iA01 = AnonymousClass001.A01(obj2);
        String str = (String) obj;
        C24750yX.A0G(str, 1);
        WriteWithAICreationViewModel writeWithAICreationViewModel = ((C38477IMw) c36488HVg.A00).A00;
        C0WC c0wc = writeWithAICreationViewModel.A0A;
        AbstractC40255J6s abstractC40255J6s = AbstractC36435HSq.A1F(c0wc).A01;
        String str2 = (!(abstractC40255J6s instanceof C39701ItT) || (c39701ItT = (C39701ItT) abstractC40255J6s) == null) ? null : c39701ItT.A01;
        if (!writeWithAICreationViewModel.A0E && str2 != null && str2.length() != 0) {
            writeWithAICreationViewModel.A0E = true;
            C41862Jqi c41862Jqi = writeWithAICreationViewModel.A02;
            C1BN.A0A();
            if (C18N.A1X(C1CO.A03(), 72342835700966587L)) {
                c41862Jqi.A03.A01(str2);
            }
        }
        C41862Jqi c41862Jqi2 = writeWithAICreationViewModel.A02;
        Set set = c41862Jqi2.A07;
        Integer numValueOf = Integer.valueOf(iA01);
        if (!set.contains(numValueOf)) {
            set.add(numValueOf);
            C40946JZb c40946JZb = c41862Jqi2.A05.A02;
            C41862Jqi.A00(str.equals(c40946JZb.A02) ? EnumC40063Izd.SUGGESTED_CONTENT : null, EnumC40065Izf.SUGGESTED_PROMPT, c41862Jqi2, C18N.A0l(iA01), "write_suggestion_impression", str, null, c40946JZb.A03);
        }
        if (writeWithAICreationViewModel.A06.A0J) {
            if (iA01 == 0) {
                C42017Jtt c42017Jtt = writeWithAICreationViewModel.A03;
                if (!c42017Jtt.A02.getAndSet(true)) {
                    C42017Jtt.A03(c42017Jtt, "first_chunk_rendered");
                    C42017Jtt.A02(c42017Jtt, "first_chunk_rendered");
                }
            }
            if (!AbstractC36435HSq.A1F(c0wc).A01.A00()) {
            }
        } else {
            C42017Jtt c42017Jtt2 = writeWithAICreationViewModel.A03;
            C42017Jtt.A02(c42017Jtt2, "rendered");
            C42017Jtt.A03(c42017Jtt2, "rendered");
            if (!c42017Jtt2.A03.getAndSet(true) && (quickPerformanceLogger = c42017Jtt2.A00) != null) {
                quickPerformanceLogger.markerEnd(325720704, (short) 2);
            }
            QuickPerformanceLogger quickPerformanceLogger2 = c42017Jtt2.A00;
            if (quickPerformanceLogger2 != null) {
                quickPerformanceLogger2.markerEnd(325713921, (short) 2);
            }
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, Object obj2, C36488HVg c36488HVg) {
        int iA01 = AnonymousClass001.A01(obj2);
        JZ7 jz7 = (JZ7) obj;
        C24750yX.A0G(jz7, 1);
        WriteWithAICreationViewModel writeWithAICreationViewModel = ((C38477IMw) c36488HVg.A00).A00;
        C41862Jqi c41862Jqi = writeWithAICreationViewModel.A02;
        String str = jz7.A01;
        C40946JZb c40946JZb = c41862Jqi.A05.A02;
        C41862Jqi.A00(str.equals(c40946JZb.A02) ? EnumC40063Izd.SUGGESTED_CONTENT : null, EnumC40065Izf.SUGGESTED_PROMPT, c41862Jqi, C18N.A0l(iA01), "write_suggestion_selected", str, null, c40946JZb.A03);
        C42017Jtt c42017Jtt = writeWithAICreationViewModel.A03;
        boolean z = jz7.A02;
        C42017Jtt.A03(c42017Jtt, "suggestion_selected");
        C42017Jtt.A02(c42017Jtt, "suggestion_selected");
        String strValueOf = String.valueOf(iA01);
        C42017Jtt.A05(c42017Jtt, "selected_suggestion_id", strValueOf);
        C42017Jtt.A04(c42017Jtt, "selected_suggestion_id", strValueOf);
        String strValueOf2 = String.valueOf(z);
        C42017Jtt.A05(c42017Jtt, "selected_suggestion_is_prefetched", strValueOf2);
        C42017Jtt.A04(c42017Jtt, "selected_suggestion_is_prefetched", strValueOf2);
        C36564HYr.A00(jz7, writeWithAICreationViewModel, ViewModelKt.getViewModelScope(writeWithAICreationViewModel), 37);
        return C0Es.A00;
    }

    public static Object A04(Object obj, C36488HVg c36488HVg) {
        C1GB c1gbA0Y;
        C479229a c479229a = (C479229a) obj;
        Object objA00 = C2J4.A00(c479229a, C43765Kkn.A03(c479229a, 0), AbstractC22352AkD.A1b(c479229a));
        boolean zA0E = AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0R);
        IRO iro = (IRO) c36488HVg.A00;
        Integer num = IRO.A07;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(!zA0E ? 8.0d : 0.0d);
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, 0, jA0B), 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0K, num2, 100.0f, 0);
        C43987Koe c43987KoeA00 = C43987Koe.A00(c479229a, iro, 45);
        Integer num3 = C0RG.A00;
        String str = null;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA00, num3, c43987KoeA00);
        long jA05 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A0h);
        C41731sB c41731sBA01 = AbstractC480329m.A01(c479229a);
        long j = IRO.A06;
        if (C2H6.A00(c41731sBA01, jA05) >= C2H6.A00(c41731sBA01, j)) {
            jA05 = j;
        }
        if (C2H6.A00(c41731sBA01, jA05) == 0) {
            jA05 = j;
        }
        C43754Kkc c43754KkcA00 = C43754Kkc.A00(c479229a, iro, 47);
        C29X c29x = (C29X) C2J4.A00(c479229a, C43764Kkm.A00(c479229a, c43754KkcA00, iro, 37), new Object[]{Boolean.valueOf(iro.A05), iro.A02});
        C29X c29xA002 = C61672qw.A00(AbstractC36439HSu.A0U(null, C0RG.A05, objA00), num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1c;
        C41780JnQ c41780JnQ = iro.A03;
        if (c41780JnQ != null) {
            str = c41780JnQ.A04;
        }
        AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass277, enumC40033Iyx, str);
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A0g;
        c1287564uA0K.A07(anonymousClass277, AbstractC42038JuL.A01(c479229a, enumC40029Iyt));
        c1287564uA0K.A02(8.0f);
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        Integer num4 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(c29xA002, num4, c1287664vA01, 1);
        C41681s6 c41681s6AgU = c479229a.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(IRO.A06(c2h4A0V2, c29x, iro));
        long j2 = jA05;
        AbstractC165627oS.A1I(IRO.A05(c2h4A0V2, iro, c43754KkcA00, j2, zA0E), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C26T c26tA0F = C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Y);
        C44301x5 c44301x5 = new C44301x5();
        AbstractC22360AkL.A1E(c26tA0F, c41681s6, c44301x5, 0);
        if (c44301x5.A00 < AbstractC22356AkH.A02(c479229a, jA05)) {
            return c26tA0F;
        }
        C29X c29xA003 = c29xA01.A00(C61682qx.A00(null, C0RG.A15, 0, jA05));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V4.A00(IRO.A06(c2h4A0V4, c29x, iro));
        c2h4A0V4.A00(IRO.A05(c2h4A0V4, iro, c43754KkcA00, j2, zA0E));
        if (zA0E) {
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            EnumC40033Iyx enumC40033Iyx2 = iro.A04 ? EnumC40033Iyx.A3L : EnumC40033Iyx.A3K;
            C41780JnQ c41780JnQ2 = iro.A03;
            c1gbA0Y = C2H5.A0q(c2h4A0V4.A00, C61692qy.A01(AbstractC22361AkM.A0M(AbstractC165637oT.A0I(AbstractC22361AkM.A0L(null, 1), 0.0d, 1), AbstractC165607oQ.A0s(num2, 0, AbstractC22357AkI.A0A()), num3, 100.0f, 0), num3, new GradientDrawable(orientation, new int[]{AbstractC42038JuL.A03(c2h4A0V4, enumC40033Iyx2, c41780JnQ2 != null ? c41780JnQ2.A04 : null), 0, 0}), 2));
        } else {
            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A0T;
            C41780JnQ c41780JnQ3 = iro.A03;
            C29X c29xA004 = C61682qx.A00(AbstractC22360AkL.A0U(AbstractC165637oT.A0O(AbstractC165637oT.A0Q(null, num3, AbstractC42038JuL.A03(c2h4A0V4, enumC40033Iyx3, c41780JnQ3 != null ? c41780JnQ3.A04 : null), 2), num2, 52.0d, 0), num2, 1), C0RG.A08, 0, jA0B);
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C1287564u c1287564uA0K2 = AbstractC22356AkH.A0K(c41681s64, 0);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
            c1287564uA0K2.A07(anonymousClass2772, AbstractC42038JuL.A01(c2h4A0V4, enumC40029Iyt));
            AbstractC42038JuL.A0D(c1287564uA0K2, c2h4A0V4, anonymousClass2772, enumC40033Iyx, c41780JnQ3 != null ? c41780JnQ3.A04 : null);
            C29X c29xA012 = C61692qy.A01(c29xA004, num4, c1287564uA0K2.A01(), 1);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            String strA08 = AbstractC480029j.A08(c2h4A0V5, 2132026378);
            EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A2q;
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
            EnumC40033Iyx enumC40033Iyx5 = EnumC40033Iyx.A1b;
            C43762Kkk c43762KkkA01 = C43762Kkk.A01(c43754KkcA00, 49);
            Integer numA0n = AbstractC36436HSr.A0n();
            c1gbA0Y = AbstractC165607oQ.A0Y(new C38563IQe(null, null, enumC40033Iyx4, enumC40033Iyx5, null, null, enumC40028Iys, strA08, num3, num3, num3, numA0n, numA0n, c43762KkkA01, true), c41681s64, c2h4A0V5, c29xA012);
        }
        AbstractC165627oS.A1I(c1gbA0Y, c41681s63, c2h4A0V4, c2h4A0V3, c29xA003);
        return C2H5.A0F(c41681s6AgU, c2h4A0V3, c29xA0Y);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, C36488HVg c36488HVg) throws IllegalStateException {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        C37307Hn3 c37307Hn3 = (C37307Hn3) obj;
        C24750yX.A0G(c37307Hn3, 1);
        C38593IRk c38593IRk = (C38593IRk) c36488HVg.A00;
        c37307Hn3.A08 = C43765Kkn.A03(c38593IRk, 24);
        C41769JnE c41769JnE = c38593IRk.A00;
        Function0 function0 = c38593IRk.A02;
        Function0 function02 = c38593IRk.A01;
        C24750yX.A0G(c41769JnE, 0);
        int iA04 = AbstractC93754aD.A04(function0, function02, 1);
        StackedImageView stackedImageView = c37307Hn3.A06;
        String str = c41769JnE.A01;
        String str2 = c41769JnE.A02;
        C43983Koa c43983KoaA00 = C43983Koa.A00(function0, 45);
        HT6 ht6 = new HT6(function02, 37);
        C37299Hml c37299Hml = stackedImageView.A01;
        c37299Hml.A03 = c43983KoaA00;
        c37299Hml.A04 = ht6;
        c37299Hml.setVisibility(str != null ? 0 : 8);
        NetworkImageView networkImageView = stackedImageView.A02;
        networkImageView.setVisibility(str2 == null ? 8 : 0);
        C40871JVx c40871JVx = c37299Hml.A01;
        if (c40871JVx.A00(str)) {
            Function1 function1 = c37299Hml.A03;
            if (function1 != null) {
                function1.invoke(str);
            }
        } else {
            List list = c37299Hml.A02;
            NetworkImageView networkImageView2 = (NetworkImageView) list.get(0);
            networkImageView2.getDrawable();
            c40871JVx.A00 = C18N.A17(Long.valueOf(AnonymousClass001.A06()), str);
            list.get(1);
            networkImageView2.setAlpha(1.0f);
            networkImageView2.A02 = c37299Hml.A03;
            networkImageView2.A03 = c37299Hml.A04;
            networkImageView2.A02(str);
        }
        networkImageView.A02(str2);
        String str3 = c41769JnE.A03;
        if (str3 != null) {
            z = str3.length() == 0;
        }
        String str4 = c41769JnE.A00;
        if (str4 != null) {
            z2 = str4.length() == 0;
        }
        if (z) {
            z3 = z2;
        }
        if (!c41769JnE.A04 || z3) {
            num = C0RG.A0N;
        } else if (c41769JnE.A07) {
            num = !z ? !z2 ? C0RG.A00 : C0RG.A0C : C0RG.A01;
        } else if (!z) {
        }
        int iIntValue = num.intValue();
        if (iIntValue == 3) {
            C37307Hn3.A04(c37307Hn3);
        } else if (iIntValue == 0) {
            C37307Hn3.A02(c41769JnE, c37307Hn3, false);
            C37307Hn3.A01(c41769JnE, c37307Hn3, false);
        } else if (iIntValue != iA04) {
            C37307Hn3.A01(c41769JnE, c37307Hn3, true);
        } else {
            C37307Hn3.A02(c41769JnE, c37307Hn3, true);
        }
        return new C2K7(C43765Kkn.A03(c37307Hn3, 25));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A06(Object obj, C36488HVg c36488HVg) {
        Integer num;
        Integer num2;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
        C24750yX.A0G(lottieAnimationView, 1);
        C41760Jn5 c41760Jn5 = ((C38589IRf) c36488HVg.A00).A00;
        Integer num3 = c41760Jn5.A03;
        Uri uri = c41760Jn5.A00;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            if (iIntValue != -1) {
                lottieAnimationView.A06(iIntValue);
            }
            lottieAnimationView.A07(-1);
            num = c41760Jn5.A02;
            if (num != null) {
                lottieAnimationView.A08.A0A(num.intValue());
            }
            lottieAnimationView.A05();
            num2 = c41760Jn5.A04;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                lottieAnimationView.A08.A0B(new C127275z8("**"), new C50937OhJ(lottieAnimationView, new K3F(iIntValue2), 0), InterfaceC127285z9.A01);
            }
            lottieAnimationView.A01 = new DH5(lottieAnimationView, 4);
            return new C2K7(C43765Kkn.A03(lottieAnimationView, 26));
        }
        if (uri == null) {
            throw AnonymousClass001.A0T("Neither resource nor uri is set to render MetaAiLottieComponent");
        }
        lottieAnimationView.A09(String.valueOf(uri));
        lottieAnimationView.A07(-1);
        num = c41760Jn5.A02;
        if (num != null) {
        }
        lottieAnimationView.A05();
        num2 = c41760Jn5.A04;
        if (num2 != null) {
        }
        lottieAnimationView.A01 = new DH5(lottieAnimationView, 4);
        return new C2K7(C43765Kkn.A03(lottieAnimationView, 26));
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x01ab, code lost:
    
        if (r1 == null) goto L129;
     */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String str;
        Function0 function0;
        C37463HrA c37463HrAA0J;
        Function0 function0A00;
        switch (this.f2133$t) {
            case 0:
                return A04(obj, this);
            case 1:
                C120955my c120955my = (C120955my) obj;
                C41901JrM c41901JrM = (C41901JrM) obj2;
                boolean zA0Q = C24750yX.A0Q(0, c120955my, c41901JrM);
                IMU imu = (IMU) this.A00;
                return imu.A00.A01(C41681s6.A00(c120955my.A00), c41901JrM.A00, imu.A02, 0, false, false, zA0Q);
            case 2:
                C24750yX.A0G(obj2, 1);
                Function1 function1 = ((IMU) this.A00).A03;
                if (function1 != null) {
                    function1.invoke(obj2);
                }
                return EnumC140496hk.A02;
            case 3:
                AbstractC22352AkD.A1P(obj);
                C40332JAb c40332JAb = (C40332JAb) obj2;
                C24750yX.A0G(c40332JAb, 1);
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(C38576IQs.A05);
                AbstractC41143Jcs.A01(c141626jvA00, "marker");
                AbstractC41143Jcs.A00(c141626jvA00, c40332JAb.A00);
                AbstractC41144Jct.A00((InterfaceC881248q) this.A00, c141626jvA00);
                c141626jvA00.A03();
                return C0Es.A00;
            case 4:
                return A00(obj2, obj, this);
            case 5:
                CharSequence charSequence = (CharSequence) obj;
                C29X c29x = (C29X) obj2;
                C24750yX.A0I(charSequence, c29x);
                return IR3.A05(c29x, (IR3) this.A00, charSequence);
            case 6:
                EnumC39840Ivl enumC39840Ivl = (EnumC39840Ivl) obj;
                C24750yX.A0G(enumC39840Ivl, 0);
                InterfaceC44585Kz5 interfaceC44585Kz5 = ((C39419Ioj) this.A00).A00;
                if (interfaceC44585Kz5 != null) {
                    interfaceC44585Kz5.CGy(enumC39840Ivl);
                }
                return C0Es.A00;
            case 7:
                View view = (View) obj2;
                C24750yX.A0G(view, 1);
                Drawable background = view.getBackground();
                C24750yX.A0K(background, "null cannot be cast to non-null type com.meta.metaai.shared.litho.ui.gradient.LinearGradientComponent.Companion.LinearGradientDrawable");
                C38591IRi c38591IRi = (C38591IRi) this.A00;
                int[] iArr = c38591IRi.A03;
                float[] fArr = c38591IRi.A02;
                PointF pointF = c38591IRi.A01;
                PointF pointF2 = c38591IRi.A00;
                AbstractC93764aE.A0j(0, iArr, pointF, pointF2);
                ((ShapeDrawable) background).setShaderFactory(new C37136Hj7(pointF, pointF2, fArr, iArr));
                function0A00 = C43697Kjf.A00;
                return new C2K7(function0A00);
            case 8:
                return A05(obj2, this);
            case 9:
                return A06(obj2, this);
            case 10:
                C37237Hl4 c37237Hl4 = (C37237Hl4) obj2;
                C24750yX.A0G(c37237Hl4, 1);
                BtU btU = (BtU) this.A00;
                EnumC39841Ivm enumC39841Ivm = btU.A03;
                EnumC39751IuK enumC39751IuK = btU.A02;
                c37237Hl4.A03(enumC39751IuK, enumC39841Ivm, btU.A00, btU.A04);
                if (btU.A05) {
                    C24750yX.A0G(enumC39751IuK, 1);
                    AbstractC22357AkI.A1V(c37237Hl4.A0C);
                    c37237Hl4.A0C = AbstractC42681u7.A02(null, null, new C43320KdN(c37237Hl4, enumC39751IuK, null, 1600L), c37237Hl4.A0A, 3);
                }
                function0A00 = C43763Kkl.A00(c37237Hl4, btU, 7);
                return new C2K7(function0A00);
            case 11:
                return ((C38494INn) this.A00).A08.invoke(obj2);
            case 12:
                C39423Ion c39423Ion = (C39423Ion) this.A00;
                boolean z = C39671Isz.A00(c39423Ion).A07;
                TaskViewModel taskViewModelA0v = AbstractC36437HSs.A0v(c39423Ion);
                if (z) {
                    C43982KoZ c43982KoZA00 = C43982KoZ.A00(c39423Ion, 5);
                    C43703Kjl c43703Kjl = C43703Kjl.A00;
                    TaskViewModel.A06(taskViewModelA0v);
                    AbstractC42681u7.A02(null, null, new C43337Kde(c43982KoZA00, taskViewModelA0v, c43703Kjl, null, 10), taskViewModelA0v.A00, 3);
                } else {
                    taskViewModelA0v.A0C(C43765Kkn.A03(c39423Ion, 47), new E52(c39423Ion, 9));
                }
                return C0Es.A00;
            case 13:
                C39425Iop.A02((C39425Iop) this.A00, null, false);
                return C0Es.A00;
            case 14:
                return A01(obj2, obj, this);
            case 15:
                C24750yX.A0G(obj2, 1);
                IR7 ir7 = (IR7) this.A00;
                C29X c29x2 = IR7.A0F;
                ir7.A0A.invoke(obj, obj2);
                return C0Es.A00;
            case 16:
                str = (String) obj;
                function0 = (Function0) obj2;
                C24750yX.A0G(str, 0);
                c37463HrAA0J = AbstractC40523JHq.A00((Fragment) this.A00).A0J();
                c37463HrAA0J.A05(C0RG.A00, str, function0);
                return C0Es.A00;
            case 17:
                str = (String) obj;
                function0 = (Function0) obj2;
                C24750yX.A0G(str, 0);
                c37463HrAA0J = ((C39658Ism) this.A00).A02;
                break;
            case 18:
                EnumC39840Ivl enumC39840Ivl2 = (EnumC39840Ivl) obj;
                C24750yX.A0G(enumC39840Ivl2, 0);
                C39658Ism c39658Ism = (C39658Ism) this.A00;
                C37463HrA c37463HrA = c39658Ism.A02;
                if (c37463HrA != null) {
                    c37463HrA.A04(enumC39840Ivl2, C39658Ism.A00(c39658Ism), C39658Ism.A01(c39658Ism), null);
                    return C0Es.A00;
                }
                C24750yX.A0O("feedbackViewModel");
                throw C0RU.createAndThrow();
            case 19:
                return A02(obj2, obj, this);
            case 20:
                return A03(obj2, obj, this);
            case 21:
                WriteWithAICreationViewModel writeWithAICreationViewModel = (WriteWithAICreationViewModel) this.A00;
                writeWithAICreationViewModel.A0C(((C40959JZo) writeWithAICreationViewModel.A0D.getValue()).A04, AnonymousClass001.A0K(), null);
                return C0Es.A00;
            case 22:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                C39702ItU c39702ItU = (C39702ItU) this.A00;
                return new C46535MEh(context, c39702ItU.A00, c39702ItU.A01);
            case 23:
                boolean zA1U = AnonymousClass001.A1U(obj2);
                Iterator it = ((RZL) this.A00).A00.iterator();
                while (it.hasNext()) {
                    RZZ rzz = ((C53419QGk) it.next()).A00;
                    boolean z2 = true;
                    if (zA1U == C18O.A1Y(rzz.A00.get(obj), true)) {
                        z2 = false;
                    }
                    rzz.DGB(obj, Boolean.valueOf(z2));
                }
                return C0Es.A00;
            default:
                C24750yX.A0G(obj2, 1);
                for (Function2 function2 : (Function2[]) this.A00) {
                    obj = function2.invoke(obj, obj2);
                }
                return obj;
        }
    }
}
