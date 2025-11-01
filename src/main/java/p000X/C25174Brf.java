package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25174Brf extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;
    public C0WF A06;

    public static final void A05(C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C120855mo c120855mo, C25174Brf c25174Brf, MusicStickerPickerUiState musicStickerPickerUiState, C27547CxE c27547CxE, float f, boolean z) {
        float fA07;
        MusicData musicData = musicStickerPickerUiState.A04;
        Iterator it = AbstractC22359AkK.A13(new Long[]{musicData.A02, musicData.A03, musicData.A04}).iterator();
        while (true) {
            if (!it.hasNext()) {
                fA07 = f;
                break;
            } else {
                fA07 = AnonymousClass001.A07(it.next()) * c27547CxE.A04;
                if (AbstractC165607oQ.A01(f, fA07) < 30.0f) {
                    break;
                }
            }
        }
        RecyclerView recyclerViewA00 = c120855mo.A00();
        if (recyclerViewA00 != null) {
            c27547CxE.A00(new E4L(recyclerViewA00, c2jg3, c2jg, c2jg2, c120855mo, c25174Brf, c27547CxE, recyclerViewA00.computeHorizontalScrollRange(), recyclerViewA00.computeHorizontalScrollExtent(), z), fA07, z);
        }
    }

    public static final void A06(C2JG c2jg, C2JG c2jg2, C25174Brf c25174Brf, long j) {
        Number number = (Number) c2jg.A00();
        if (number == null || j != number.longValue()) {
            Long lValueOf = Long.valueOf(j);
            c2jg.A03(lValueOf);
            c2jg2.A01();
            c25174Brf.A04.invoke(lValueOf);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29355DrI.A00);
        Object objA00 = c2jgA00.A00();
        C2JG c2jgA002 = C2JB.A00(c479229a, C29356DrJ.A00);
        Object objA002 = c2jgA002.A00();
        C2JG c2jgA003 = C2JB.A00(c479229a, C29357DrK.A00);
        Object objA003 = c2jgA003.A00();
        C2JG c2jgA004 = C2JB.A00(c479229a, C29359DrM.A00);
        Boolean bool = (Boolean) c2jgA004.A00();
        boolean zBooleanValue = bool.booleanValue();
        MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) AbstractC51082Nu.A00(c479229a, this.A06);
        CL0 cl0 = musicStickerPickerUiState != null ? musicStickerPickerUiState.A03 : null;
        C2JG c2jgA005 = C2JB.A00(c479229a, new C22387Akn(musicStickerPickerUiState, 20));
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29360DrN.A00);
        C2JG c2jgA006 = C2JB.A00(c479229a, new C22387Akn(musicStickerPickerUiState, 19));
        Boolean bool2 = (Boolean) c2jgA006.A00();
        C2JI.A00(c479229a, new C29129Dnc(c1075453gA00, c2jgA004, c2jgA00, c2jgA002, c2jgA003, this, musicStickerPickerUiState, bool2.booleanValue(), zBooleanValue), new Object[]{objA00, objA002, objA003, bool, bool2});
        boolean z = musicStickerPickerUiState != null ? musicStickerPickerUiState.A05 : false;
        if (AbstractC165627oS.A1Y(c2jgA006) != z) {
            AbstractC22355AkG.A1P(c2jgA006, z);
        }
        if (musicStickerPickerUiState == null || cl0 == null || !musicStickerPickerUiState.A05) {
            return C2H5.A00(c479229a.A06);
        }
        Number number = (Number) c2jgA005.A00();
        long j = musicStickerPickerUiState.A01;
        if (number == null || number.longValue() != j) {
            A06(c2jgA005, c2jgA004, this, j);
        }
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        List list = (List) C2J4.A00(c479229a, C29358DrL.A00, new Object[0]);
        Long lValueOf = Long.valueOf(j);
        MusicData musicData = musicStickerPickerUiState.A04;
        Long lValueOf2 = Long.valueOf(musicData.A00);
        long j2 = musicStickerPickerUiState.A00;
        C27547CxE c27547CxE = (C27547CxE) C2J4.A00(c479229a, C29691Dwk.A01(c479229a, musicStickerPickerUiState, 49), new Object[]{lValueOf, lValueOf2, Long.valueOf(j2)});
        DUH duh = (DUH) C2J4.A00(c479229a, new C22498Amc(0, musicStickerPickerUiState, c2jgA00, c120855moA00, this, c2jgA002, c2jgA004, c2jgA003, c2jgA005, c27547CxE), new Object[]{c27547CxE});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(0), 2), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(C61672qw.A00(c29xA00, num2, 100.0f, 0), num2, 2, false);
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u2 = C28u.STRETCH;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C29959E3a c29959E3a = new C29959E3a(this, 8);
        C24750yX.A0G(fbUserSession, 1);
        C24251Bcm c24251Bcm = new C24251Bcm();
        c24251Bcm.A00 = fbUserSession;
        c24251Bcm.A01 = cl0;
        c24251Bcm.A02 = c29959E3a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24251Bcm);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        MigColorScheme migColorScheme = this.A01;
        EnumC44601xd enumC44601xd = EnumC44601xd.A0B;
        C29V c29v = C29V.A09;
        C18O.A1N(c27547CxE, 2, duh);
        C24750yX.A0G(migColorScheme, 7);
        C25105BqY c25105BqY = new C25105BqY();
        c25105BqY.A01 = fbUserSession;
        c25105BqY.A06 = c27547CxE;
        c25105BqY.A05 = musicData;
        c25105BqY.A00 = j2;
        c25105BqY.A07 = duh;
        c25105BqY.A09 = zA1Y;
        c25105BqY.A04 = migColorScheme;
        c25105BqY.A02 = enumC44601xd;
        c25105BqY.A03 = c29v;
        c25105BqY.A08 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Integer num3 = C0RG.A0C;
        C29X c29xA0S = AbstractC93754aD.A0S(num3, 0.0f, 1);
        C41681s6 c41681s6AgU = c2h4A0V.AgU();
        c2h4A0V.A00(C2H5.A0F(c41681s6AgU, AbstractC22360AkL.A0O(c25105BqY, c41681s6AgU), c29xA0S));
        long jA0A = AbstractC93754aD.A0A((Number) c2jgA005.A00());
        boolean zA1Y2 = AbstractC165627oS.A1Y(c2jgA00);
        boolean zA1Y3 = AbstractC165627oS.A1Y(c2jgA002);
        boolean zA1Y4 = AbstractC165627oS.A1Y(c2jgA004);
        MigColorScheme migColorScheme2 = this.A01;
        AbstractC22363AkO.A0u(1, musicData, duh, c120855moA00, list);
        C24750yX.A0G(migColorScheme2, 12);
        C24838BmF c24838BmF = new C24838BmF();
        c24838BmF.A04 = musicData;
        c24838BmF.A00 = j2;
        c24838BmF.A01 = jA0A;
        c24838BmF.A05 = duh;
        c24838BmF.A02 = c120855moA00;
        c24838BmF.A06 = list;
        c24838BmF.A09 = zA1Y2;
        c24838BmF.A0A = zA1Y3;
        c24838BmF.A07 = false;
        c24838BmF.A08 = false;
        c24838BmF.A0B = zA1Y4;
        c24838BmF.A03 = migColorScheme2;
        c24838BmF.A0C = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29X c29xA0S2 = AbstractC93754aD.A0S(num3, 0.0f, 1);
        C41681s6 c41681s6AgU2 = c2h4A0V.AgU();
        c2h4A0V.A00(C2H5.A0F(c41681s6AgU2, AbstractC22360AkL.A0O(c24838BmF, c41681s6AgU2), c29xA0S2));
        return C2H5.A0K(c41681s6, c2h4A0V, c29xA0R, c28u2, c28u, enumC49622Gn);
    }
}
