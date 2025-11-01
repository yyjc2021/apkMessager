package p000X;

import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsb */
/* loaded from: classes6.dex */
public final class C25224Bsb extends C1H4 {
    public long A00;
    public EnumC81693qi A01;
    public EnumC131656Hr A02;
    public FbUserSession A03;
    public MigColorScheme A04;
    public LyricsEntry A05;
    public MusicData A06;
    public C27043Cnu A07;
    public Integer A08;
    public Long A09;
    public List A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function3 A0E;
    public boolean A0F;
    public boolean A0G;

    public static final C26T A05(C1GB c1gb, InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A0C, 0.0f, 1);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return C2H5.A0F(c41681s6AgU, AbstractC22360AkL.A0O(c1gb, c41681s6AgU), c29xA0S);
    }

    public static final void A06(C1075453g c1075453g, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C120855mo c120855mo, C25224Bsb c25224Bsb, C27547CxE c27547CxE, float f, boolean z) {
        Object next;
        Number number;
        MusicData musicData = c25224Bsb.A06;
        List listA13 = AbstractC22359AkK.A13(new Long[]{musicData.A02, musicData.A03, musicData.A04});
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA13.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            float fA07 = AnonymousClass001.A07(it.next()) * c27547CxE.A04;
            float fA01 = AbstractC165607oQ.A01(f, fA07);
            if (fA01 < 30.0f) {
                AbstractC22356AkH.A1V(Float.valueOf(fA07), Float.valueOf(fA01), arrayListA0t);
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float fA00 = C18N.A00(((C03R) next).second);
                do {
                    Object next2 = it2.next();
                    float fA002 = C18N.A00(((C03R) next2).second);
                    if (Float.compare(fA00, fA002) > 0) {
                        next = next2;
                        fA00 = fA002;
                    }
                } while (it2.hasNext());
            }
        }
        C03R c03r = (C03R) next;
        if (c03r != null && (number = (Number) c03r.first) != null) {
            f = number.floatValue();
        }
        A07(c1075453g, c2jg, c2jg2, c2jg3, c120855mo, c25224Bsb, c27547CxE, f, z);
    }

    public static final void A07(C1075453g c1075453g, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C120855mo c120855mo, C25224Bsb c25224Bsb, C27547CxE c27547CxE, float f, boolean z) {
        RecyclerView recyclerViewA00 = c120855mo.A00();
        if (recyclerViewA00 != null) {
            c27547CxE.A00(new E4M(recyclerViewA00, c1075453g, c2jg3, c2jg, c2jg2, c120855mo, c25224Bsb, c27547CxE, recyclerViewA00.computeHorizontalScrollRange(), recyclerViewA00.computeHorizontalScrollExtent(), z), f, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f1  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        long jDoubleToRawLongBits;
        C41681s6 c41681s6;
        C1GB c1gbA0W;
        C26T c26tA0F;
        float fA05;
        C2H4 c2h4A0V;
        Integer num;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A03;
        C81443qI c81443qI = (C81443qI) AbstractC29061Hl.A06(fbUserSession, 83213);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        MusicData musicData = this.A06;
        C27547CxE c27547CxE = (C27547CxE) C2J4.A00(c479229a, C29679DwY.A00(this, c479229a, 39), new Object[]{musicData, Long.valueOf(this.A00)});
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29681Dwa.A01(this, 34));
        C2JG c2jgA00 = C2JB.A00(c479229a, C29681Dwa.A01(this, 33));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29511Dto.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29512Dtp.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29508Dtl.A00);
        C2JG c2jgA005 = C2JB.A00(c479229a, C29509Dtm.A00);
        C2JG c2jgA006 = C2JB.A00(c479229a, C29510Dtn.A00);
        C2JG c2jgA007 = C2JB.A00(c479229a, C29515Dts.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C29516Dtt.A00);
        C2JG c2jgA008 = C2JB.A00(c479229a, C29681Dwa.A01(this, 31));
        C2JG c2jgA009 = C2JB.A00(c479229a, C29681Dwa.A01(this, 32));
        C2JG c2jgA0010 = C2JB.A00(c479229a, C29514Dtr.A00);
        C2JI.A00(c479229a, C29681Dwa.A01(this, 30), AbstractC22352AkD.A1a());
        long jA07 = AnonymousClass001.A07(c2jgA00.A00());
        Boolean bool = (Boolean) c2jgA002.A00();
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = (Boolean) c2jgA006.A00();
        boolean zBooleanValue2 = bool2.booleanValue();
        Boolean bool3 = (Boolean) c2jgA007.A00();
        boolean zBooleanValue3 = bool3.booleanValue();
        Boolean bool4 = (Boolean) c2jgA004.A00();
        boolean zBooleanValue4 = bool4.booleanValue();
        Long lValueOf = Long.valueOf(jA07);
        C2JI.A00(c479229a, new C29125DnY(c1075453gA002, c2jgA007, this, jA07, zBooleanValue, zBooleanValue2, zBooleanValue4, zBooleanValue3), new Object[]{lValueOf, bool, bool2, bool3, bool4});
        C2JI.A00(c479229a, new C29116DnP(c479229a, c2jgA0010, c120855moA00, this, c27547CxE, jA07), new Object[]{lValueOf, musicData});
        List list = (List) C2J4.A00(c479229a, C29513Dtq.A00, new Object[0]);
        DUI dui = (DUI) C2J4.A00(c479229a, new C4MS(1, c2jgA006, c2jgA002, c2jgA003, c2jgA007, this, c2jgA005, c120855moA00, c27547CxE, c2jgA00, c1075453gA00), new Object[0]);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22608AoS(28, c2jgA005, c2jgA003, c2jgA004));
        Function2 function2A022 = AbstractC76923hg.A02(c479229a, new C44006Kp1(0, c2jgA009, this, c27547CxE, c120855moA00, c1075453gA00, c2jgA00, c2jgA007, c2jgA002));
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "snippet_editor_key");
        c51932RwA00.A03(C2IU.A01);
        AbstractC22358AkJ.A14(new C43511vg(), c479229a, c51932RwA00, 350);
        AbstractC22358AkJ.A14(new C43511vg(), c479229a, AbstractC22357AkI.A0L(enumC51922Rv, "bottom_component_key"), 350);
        C29Y c29y = C29X.A02;
        C41681s6 c41681s62 = c479229a.A06;
        EnumC51922Rv enumC51922Rv2 = EnumC51922Rv.LOCAL;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C123305rI(c41681s62, enumC51922Rv2, "snippet_editor_key"));
        C29978E3t c29978E3tA00 = C29978E3t.A00(c81443qI, this, 24);
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA0d, num2, c29978E3tA00);
        C29977E3s c29977E3s = new C29977E3s(c2jgA006, 43);
        Integer num3 = C0RG.A01;
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(c29xA0Y, num3, c29977E3s);
        boolean z2 = this.A0F;
        if (!z2 || !musicData.A0D) {
            jDoubleToRawLongBits = Double.doubleToRawLongBits(375.0d);
        } else if (AbstractC165627oS.A1Y(c2jgA008)) {
            jDoubleToRawLongBits = AbstractC22352AkD.A04((r2.A05() / new HTD(AbstractC480329m.A00(c479229a)).A02()) - (Build.VERSION.SDK_INT >= 35 ? 90.0f : 40.0f));
        } else {
            jDoubleToRawLongBits = Double.doubleToRawLongBits(445.0d);
        }
        Integer num4 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA0Y2, num4, 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MusicData musicData2 = this.A06;
        c2h4A0V2.A00(new C9OB(PlayerOrigin.A0m, NotesMusicGrootComponent$Companion.A01(fbUserSession, String.valueOf(musicData2.A01), musicData2.A0A), null, false, true));
        long jA072 = AnonymousClass001.A07(c2jgA00.A00());
        LyricsEntry lyricsEntry = (LyricsEntry) c2jgA009.A00();
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA008);
        Integer num5 = this.A08;
        if (num5 == num4 || AbstractC22361AkM.A1T()) {
            String strA08 = AbstractC480029j.A08(c2h4A0V2, num5 == num4 ? 2132033229 : 2132033226);
            C28u c28u = C28u.CENTER;
            C29X c29xA0O = AbstractC165637oT.A0O(null, num4, 44.0d, 0);
            c41681s6 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA0W = AbstractC22360AkL.A0W(null, new C29977E3s(this, 41), 2);
            C41681s6 c41681s63 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            C79063lu c79063luA05 = C79053lt.A05(c2h4A0V4.A00);
            c79063luA05.A2R(this.A03);
            AbstractC165617oR.A1I(c79063luA05, EnumC45451zD.A03);
            c79063luA05.A2S(EnumC34141dR.A0I);
            AbstractC165607oQ.A1M(c79063luA05);
            AbstractC22353AkE.A1P(c79063luA05, c2h4A0V4, 2132028854);
            c79063luA05.A2Q();
            c79063luA05.A1Q(AbstractC22352AkD.A06(0));
            MigColorScheme migColorScheme = this.A04;
            c79063luA05.A2Y(migColorScheme);
            AbstractC165627oS.A1H(c79063luA05.A2O(), c41681s63, c2h4A0V4, c2h4A0V3, c29xA0W);
            String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132028851);
            C29T c29t = C29T.A0C;
            C29V c29v = C29V.A09;
            C29W c29w = C29W.A02;
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num6 = C0RG.A0Y;
            c2h4A0V3.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num6, c2gd, 1), num2, 0), num2, c28u, 1), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
            C29X c29xA002 = C61682qx.A00(C61692qy.A01(null, num6, c2gd, 1), C0RG.A15, 1, AbstractC22359AkK.A06());
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
            LyricsEntry lyricsEntry2 = null;
            if (zA1Y) {
                lyricsEntry2 = lyricsEntry;
            }
            AbstractC165627oS.A1H(new C25013Bp4(AbstractC165607oQ.A0b(new C29727DxK(2, jA072, this, c81443qI, lyricsEntry2)), EnumC94054aj.A02, this.A04, strA08, null, true), c41681s63, c2h4A0V5, c2h4A0V3, c29xA002);
            c1gbA0W = C2H5.A0W(c41681s6, c2h4A0V3, c29xA0O);
        } else {
            c41681s6 = c2h4A0V2.A00;
            C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
            c93934aXA05.A2T(this.A04);
            c93934aXA05.A2U(this.A0G ? EnumC34121dP.A06 : EnumC34121dP.A03);
            LyricsEntry lyricsEntry3 = null;
            if (zA1Y) {
                lyricsEntry3 = lyricsEntry;
            }
            int i = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V2, 2132033226);
            dbaA02.A0B(this.A04);
            DBA.A06(dbaA02, c2h4A0V2, 2132033226);
            dbaA02.A01 = new DS6(c81443qI, lyricsEntry3, this, jA072);
            DBA.A04(c93934aXA05, dbaA02);
            c93934aXA05.A2a(false);
            C28260DSg.A01(c93934aXA05, this, 66);
            c93934aXA05.A2Z(false);
            c1gbA0W = c93934aXA05.A2N();
            C24750yX.A0F(c1gbA0W);
        }
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gbA0W, c41681s6);
        if (this.A0G) {
            C29X c29xA0L = AbstractC22362AkN.A0L(AbstractC22361AkM.A0L(null, 1), AbstractC22353AkE.A00(), 0);
            C41681s6 c41681s64 = c2h4A0O.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
            C79063lu c79063luA052 = C79053lt.A05(c2h4A0V6.A00);
            c79063luA052.A2R(this.A03);
            c79063luA052.A2Y(this.A04);
            c79063luA052.A17(2132033225);
            c79063luA052.A2P();
            c79063luA052.A2S(EnumC34141dR.A3f);
            c79063luA052.A2V(EnumC45781zm.A02);
            c79063luA052.A2X(EnumC79033lr.A04);
            AbstractC22356AkH.A1L(c79063luA052, new C29977E3s(this, 39));
            AbstractC165627oS.A1I(c79063luA052.A2O(), c41681s64, c2h4A0V6, c2h4A0O, c29xA0L);
        }
        if (zA1Y) {
            C29X c29xA0W2 = AbstractC22360AkL.A0W(AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0t(num2, C28u.CENTER, 1)), new C29977E3s(this, 38), 2);
            C41681s6 c41681s65 = c2h4A0O.A00;
            AbstractC165627oS.A1I(new C24920BnZ(this.A06.A09, Float.valueOf(0.6f)), c41681s65, AbstractC165627oS.A0V(c41681s65), c2h4A0O, c29xA0W2);
        }
        c2h4A0V2.A00(A05(C2H5.A03(c41681s6, c2h4A0O), c2h4A0V2));
        if (AbstractC165627oS.A1Y(c2jgA008)) {
            if (z2) {
                long jA073 = AnonymousClass001.A07(c2jgA00.A00());
                boolean zA1Y2 = AbstractC165627oS.A1Y(c2jgA003);
                C29X c29xA0V = AbstractC22362AkN.A0V(AbstractC22361AkM.A0L(null, 1), AbstractC165607oQ.A0s(C0RG.A0N, 1, AbstractC22356AkH.A06()), 1, Double.doubleToRawLongBits(220.0d));
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s6);
                List list2 = this.A0A;
                if (!list2.isEmpty()) {
                    MigColorScheme migColorScheme2 = this.A04;
                    LyricsEntry lyricsEntry4 = this.A05;
                    C24750yX.A0G(migColorScheme2, 1);
                    AbstractC22360AkL.A1P(function2A02, function2A022);
                    C25176Brh c25176Brh = new C25176Brh();
                    c25176Brh.A01 = migColorScheme2;
                    c25176Brh.A00 = jA073;
                    c25176Brh.A02 = lyricsEntry4;
                    c25176Brh.A03 = list2;
                    c25176Brh.A06 = zA1Y2;
                    c25176Brh.A05 = function2A02;
                    c25176Brh.A04 = function2A022;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V7.A00(c25176Brh);
                }
                c26tA0F = C2H5.A0F(c41681s6, c2h4A0V7, c29xA0V);
            }
            long jA074 = AnonymousClass001.A07(c2jgA00.A00());
            boolean zA1Y3 = AbstractC165627oS.A1Y(c2jgA006);
            boolean zA1Y4 = AbstractC165627oS.A1Y(c2jgA007);
            boolean zA1Y5 = AbstractC165627oS.A1Y(c2jgA002);
            boolean zA1Y6 = AbstractC165627oS.A1Y(c2jgA004);
            boolean zA1Y7 = AbstractC165627oS.A1Y(c2jgA005);
            if (AbstractC165627oS.A1Y(c2jgA008)) {
            }
            C29X c29xA003 = C61682qx.A00(AbstractC22361AkM.A0L(AbstractC22362AkN.A0a(null, new C123305rI(c41681s6, enumC51922Rv2, "bottom_component_key"), num2, 0), 1), C0RG.A0N, 1, AbstractC22352AkD.A04(fA05 - 220.0f));
            c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            if (this.A0F) {
                C29X c29xA0Y3 = AbstractC165627oS.A0Y(null, num2, new C29977E3s(c81443qI, 40));
                C41681s6 c41681s66 = c2h4A0V.A00;
                C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s66);
                C114035Wo c114035WoA06 = C114025Wn.A06(c2h4A0V8.A00);
                c114035WoA06.A2Q(this.A03);
                c114035WoA06.A0G();
                c114035WoA06.A2L("");
                c114035WoA06.A2R(this.A04);
                c114035WoA06.A01.A01 = DFJ.A01(c2jgA008, c81443qI, this, 37);
                c114035WoA06.A2T(AbstractC480029j.A08(c2h4A0V8, AbstractC165627oS.A1Y(c2jgA008) ? 2132028873 : 2132028850));
                AbstractC165617oR.A1F(c114035WoA06, EnumC45451zD.A06);
                c2h4A0V.A00(A05(AbstractC165607oQ.A0Y(c114035WoA06.A2N(), c41681s66, c2h4A0V8, c29xA0Y3), c2h4A0V));
            }
            FbUserSession fbUserSession2 = this.A03;
            MusicData musicData3 = this.A06;
            long j = this.A00;
            MigColorScheme migColorScheme3 = this.A04;
            num = this.A08;
            EnumC44601xd enumC44601xd = EnumC44601xd.A09;
            C29V c29v2 = C29V.A05;
            AbstractC93764aE.A0j(1, fbUserSession2, c27547CxE, musicData3);
            C18O.A1P(dui, 5, migColorScheme3);
            C25105BqY c25105BqY = new C25105BqY();
            c25105BqY.A01 = fbUserSession2;
            c25105BqY.A06 = c27547CxE;
            c25105BqY.A05 = musicData3;
            c25105BqY.A00 = j;
            c25105BqY.A07 = dui;
            c25105BqY.A09 = zA1Y3;
            c25105BqY.A04 = migColorScheme3;
            c25105BqY.A02 = enumC44601xd;
            c25105BqY.A03 = c29v2;
            c25105BqY.A08 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(A05(c25105BqY, c2h4A0V));
            if (num != num4) {
            }
            AbstractC22363AkO.A0u(1, musicData3, dui, c120855moA00, list);
            C24750yX.A0G(migColorScheme3, 12);
            C24838BmF c24838BmF = new C24838BmF();
            c24838BmF.A04 = musicData3;
            c24838BmF.A00 = j;
            c24838BmF.A01 = jA074;
            c24838BmF.A05 = dui;
            c24838BmF.A02 = c120855moA00;
            c24838BmF.A06 = list;
            c24838BmF.A09 = zA1Y3;
            c24838BmF.A0A = zA1Y5;
            c24838BmF.A07 = zA1Y6;
            c24838BmF.A08 = zA1Y7;
            c24838BmF.A0B = zA1Y4;
            c24838BmF.A03 = migColorScheme3;
            c24838BmF.A0C = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1I(A05(c24838BmF, c2h4A0V), c41681s6, c2h4A0V, c2h4A0V2, c29xA003);
            return C2H5.A0F(c41681s62, c2h4A0V2, c29xA00);
        }
        AbstractC272018e.A05(68418);
        if (num5 == num3) {
            boolean z3 = C18N.A1X(C1CO.A05(fbUserSession), 72340576552883729L);
            MigColorScheme migColorScheme4 = this.A04;
            C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22362AkN.A0G(null, (z2 && musicData.A0D) ? AbstractC22353AkE.A02() : EnumC45451zD.A06.A00() * 2, 0), num3, 2, z3);
            if (z3) {
                c29xA0R = AbstractC22362AkN.A0d(c29xA0R, c2h4A0V2, 2132033228, 0);
            }
            C29X c29xA0W3 = AbstractC22360AkL.A0W(c29xA0R, new C29977E3s(this, 42), 2);
            AbstractC22360AkL.A0x(1, 2, fbUserSession, musicData, migColorScheme4);
            C24750yX.A0G(num5, 5);
            C24558Bhj c24558Bhj = new C24558Bhj();
            c24558Bhj.A00 = fbUserSession;
            c24558Bhj.A03 = musicData;
            c24558Bhj.A02 = migColorScheme4;
            c24558Bhj.A01 = c29xA0W3;
            c24558Bhj.A04 = num5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26tA0F = A05(c24558Bhj, c2h4A0V2);
        }
        long jA0742 = AnonymousClass001.A07(c2jgA00.A00());
        boolean zA1Y32 = AbstractC165627oS.A1Y(c2jgA006);
        boolean zA1Y42 = AbstractC165627oS.A1Y(c2jgA007);
        boolean zA1Y52 = AbstractC165627oS.A1Y(c2jgA002);
        boolean zA1Y62 = AbstractC165627oS.A1Y(c2jgA004);
        boolean zA1Y72 = AbstractC165627oS.A1Y(c2jgA005);
        if (AbstractC165627oS.A1Y(c2jgA008)) {
            fA05 = (r2.A05() / new HTD(AbstractC480329m.A00(c2h4A0V2)).A02()) - (Build.VERSION.SDK_INT >= 35 ? 90.0f : 40.0f);
        } else {
            fA05 = 445.0f;
        }
        C29X c29xA0032 = C61682qx.A00(AbstractC22361AkM.A0L(AbstractC22362AkN.A0a(null, new C123305rI(c41681s6, enumC51922Rv2, "bottom_component_key"), num2, 0), 1), C0RG.A0N, 1, AbstractC22352AkD.A04(fA05 - 220.0f));
        c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0F && this.A06.A0D) {
            C29X c29xA0Y32 = AbstractC165627oS.A0Y(null, num2, new C29977E3s(c81443qI, 40));
            C41681s6 c41681s662 = c2h4A0V.A00;
            C2H4 c2h4A0V82 = AbstractC165627oS.A0V(c41681s662);
            C114035Wo c114035WoA062 = C114025Wn.A06(c2h4A0V82.A00);
            c114035WoA062.A2Q(this.A03);
            c114035WoA062.A0G();
            c114035WoA062.A2L("");
            c114035WoA062.A2R(this.A04);
            c114035WoA062.A01.A01 = DFJ.A01(c2jgA008, c81443qI, this, 37);
            c114035WoA062.A2T(AbstractC480029j.A08(c2h4A0V82, AbstractC165627oS.A1Y(c2jgA008) ? 2132028873 : 2132028850));
            AbstractC165617oR.A1F(c114035WoA062, EnumC45451zD.A06);
            c2h4A0V.A00(A05(AbstractC165607oQ.A0Y(c114035WoA062.A2N(), c41681s662, c2h4A0V82, c29xA0Y32), c2h4A0V));
        }
        FbUserSession fbUserSession22 = this.A03;
        MusicData musicData32 = this.A06;
        long j2 = this.A00;
        MigColorScheme migColorScheme32 = this.A04;
        num = this.A08;
        EnumC44601xd enumC44601xd2 = EnumC44601xd.A09;
        C29V c29v22 = C29V.A05;
        AbstractC93764aE.A0j(1, fbUserSession22, c27547CxE, musicData32);
        C18O.A1P(dui, 5, migColorScheme32);
        C25105BqY c25105BqY2 = new C25105BqY();
        c25105BqY2.A01 = fbUserSession22;
        c25105BqY2.A06 = c27547CxE;
        c25105BqY2.A05 = musicData32;
        c25105BqY2.A00 = j2;
        c25105BqY2.A07 = dui;
        c25105BqY2.A09 = zA1Y32;
        c25105BqY2.A04 = migColorScheme32;
        c25105BqY2.A02 = enumC44601xd2;
        c25105BqY2.A03 = c29v22;
        c25105BqY2.A08 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(A05(c25105BqY2, c2h4A0V));
        if (num != num4) {
            z = AbstractC22361AkM.A1T();
        }
        AbstractC22363AkO.A0u(1, musicData32, dui, c120855moA00, list);
        C24750yX.A0G(migColorScheme32, 12);
        C24838BmF c24838BmF2 = new C24838BmF();
        c24838BmF2.A04 = musicData32;
        c24838BmF2.A00 = j2;
        c24838BmF2.A01 = jA0742;
        c24838BmF2.A05 = dui;
        c24838BmF2.A02 = c120855moA00;
        c24838BmF2.A06 = list;
        c24838BmF2.A09 = zA1Y32;
        c24838BmF2.A0A = zA1Y52;
        c24838BmF2.A07 = zA1Y62;
        c24838BmF2.A08 = zA1Y72;
        c24838BmF2.A0B = zA1Y42;
        c24838BmF2.A03 = migColorScheme32;
        c24838BmF2.A0C = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(A05(c24838BmF2, c2h4A0V), c41681s6, c2h4A0V, c2h4A0V2, c29xA0032);
        return C2H5.A0F(c41681s62, c2h4A0V2, c29xA00);
        c2h4A0V2.A00(c26tA0F);
        long jA07422 = AnonymousClass001.A07(c2jgA00.A00());
        boolean zA1Y322 = AbstractC165627oS.A1Y(c2jgA006);
        boolean zA1Y422 = AbstractC165627oS.A1Y(c2jgA007);
        boolean zA1Y522 = AbstractC165627oS.A1Y(c2jgA002);
        boolean zA1Y622 = AbstractC165627oS.A1Y(c2jgA004);
        boolean zA1Y722 = AbstractC165627oS.A1Y(c2jgA005);
        if (AbstractC165627oS.A1Y(c2jgA008)) {
        }
        C29X c29xA00322 = C61682qx.A00(AbstractC22361AkM.A0L(AbstractC22362AkN.A0a(null, new C123305rI(c41681s6, enumC51922Rv2, "bottom_component_key"), num2, 0), 1), C0RG.A0N, 1, AbstractC22352AkD.A04(fA05 - 220.0f));
        c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0F) {
        }
        FbUserSession fbUserSession222 = this.A03;
        MusicData musicData322 = this.A06;
        long j22 = this.A00;
        MigColorScheme migColorScheme322 = this.A04;
        num = this.A08;
        EnumC44601xd enumC44601xd22 = EnumC44601xd.A09;
        C29V c29v222 = C29V.A05;
        AbstractC93764aE.A0j(1, fbUserSession222, c27547CxE, musicData322);
        C18O.A1P(dui, 5, migColorScheme322);
        C25105BqY c25105BqY22 = new C25105BqY();
        c25105BqY22.A01 = fbUserSession222;
        c25105BqY22.A06 = c27547CxE;
        c25105BqY22.A05 = musicData322;
        c25105BqY22.A00 = j22;
        c25105BqY22.A07 = dui;
        c25105BqY22.A09 = zA1Y322;
        c25105BqY22.A04 = migColorScheme322;
        c25105BqY22.A02 = enumC44601xd22;
        c25105BqY22.A03 = c29v222;
        c25105BqY22.A08 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(A05(c25105BqY22, c2h4A0V));
        if (num != num4) {
        }
        AbstractC22363AkO.A0u(1, musicData322, dui, c120855moA00, list);
        C24750yX.A0G(migColorScheme322, 12);
        C24838BmF c24838BmF22 = new C24838BmF();
        c24838BmF22.A04 = musicData322;
        c24838BmF22.A00 = j22;
        c24838BmF22.A01 = jA07422;
        c24838BmF22.A05 = dui;
        c24838BmF22.A02 = c120855moA00;
        c24838BmF22.A06 = list;
        c24838BmF22.A09 = zA1Y322;
        c24838BmF22.A0A = zA1Y522;
        c24838BmF22.A07 = zA1Y622;
        c24838BmF22.A08 = zA1Y722;
        c24838BmF22.A0B = zA1Y422;
        c24838BmF22.A03 = migColorScheme322;
        c24838BmF22.A0C = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(A05(c24838BmF22, c2h4A0V), c41681s6, c2h4A0V, c2h4A0V2, c29xA00322);
        return C2H5.A0F(c41681s62, c2h4A0V2, c29xA00);
    }
}
