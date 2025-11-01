package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.KKh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42760KKh implements InterfaceC44799L6d {
    public static final C42755KKc A0F;
    public static final C42755KKc A0G;
    public int A00;
    public InterfaceC44489KxW A01;
    public InterfaceC44489KxW A02;
    public EnumC40033Iyx A03;
    public EnumC40033Iyx A04;
    public EnumC40033Iyx A05;
    public EnumC40033Iyx A06;
    public EnumC40024Iyo A07;
    public EnumC40029Iyt A08;
    public EnumC40030Iyu A09;
    public EnumC40030Iyu A0A;
    public C42755KKc A0B;
    public C42755KKc A0C;
    public Integer A0D;
    public static final EnumC40030Iyu A0E = EnumC40030Iyu.A1e;
    public static final Integer A0H = C0RG.A01;

    static {
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A11;
        A0F = new C42755KKc(EnumC40033Iyx.A2Q, enumC40028Iys, null);
        A0G = new C42755KKc(EnumC40033Iyx.A2w, enumC40028Iys, null);
    }

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        boolean zA0U = C24750yX.A0U(context, interfaceC44222Kt4);
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4);
        boolean zBWM = interfaceC44222Kt4.BWM();
        int iAGo = interfaceC44803L6iA00.AGo(EnumC40033Iyx.A3W, zBWM);
        int iAGo2 = interfaceC44803L6iA00.AGo(this.A03, zBWM);
        int iAGo3 = interfaceC44803L6iA00.AGo(this.A05, zBWM);
        int iAGo4 = interfaceC44803L6iA00.AGo(this.A06, zBWM);
        int iAGo5 = interfaceC44803L6iA00.AGo(this.A04, zBWM);
        int iAIg = (int) interfaceC44803L6iA00.AIg(this.A07);
        JZ0 jz0 = new JZ0(zA0U ? 1 : 0, iAIg, iAGo3);
        JZ0 jz02 = new JZ0(zA0U ? 1 : 0, iAIg, iAGo4);
        int iAGo6 = interfaceC44803L6iA00.AGo(EnumC40033Iyx.A2w, zBWM);
        int iDBW = (int) interfaceC44803L6iA00.DBW(EnumC40030Iyu.A1o);
        C42755KKc c42755KKc = this.A0C;
        C42755KKc c42755KKc2 = this.A0B;
        int i = this.A00;
        int iAGo7 = interfaceC44803L6iA00.AGo(EnumC40033Iyx.A3U, zBWM);
        Integer num = C0RG.A01;
        int iDAv = (int) interfaceC44803L6iA00.DAv(this.A08);
        int iDBW2 = (int) interfaceC44803L6iA00.DBW(EnumC40030Iyu.A1n);
        int iDBW3 = (int) interfaceC44803L6iA00.DBW(EnumC40030Iyu.A1f);
        InterfaceC44489KxW interfaceC44489KxW = this.A02;
        int iDBW4 = (int) interfaceC44803L6iA00.DBW(this.A0A);
        InterfaceC44489KxW interfaceC44489KxW2 = this.A01;
        int iDBW5 = (int) interfaceC44803L6iA00.DBW(this.A09);
        Integer num2 = this.A0D;
        Integer numValueOf = Integer.valueOf(iAGo6);
        Integer numValueOf2 = Integer.valueOf(iAGo7);
        C18P.A1I(c42755KKc, c42755KKc2);
        C24750yX.A0G(num, 12);
        C24750yX.A0G(num2, 37);
        JB0 jb0 = new JB0();
        jb0.A0M = c42755KKc;
        jb0.A0K = c42755KKc2;
        jb0.A0A = i;
        jb0.A0V = numValueOf;
        jb0.A01 = iAGo;
        jb0.A0U = numValueOf2;
        jb0.A0N = null;
        jb0.A0D = zA0U ? 1 : 0;
        jb0.A0C = zA0U ? 1 : 0;
        jb0.A0E = zA0U ? 1 : 0;
        jb0.A0W = num;
        jb0.A0Y = num;
        jb0.A0L = null;
        jb0.A06 = zA0U ? 1 : 0;
        jb0.A05 = zA0U ? 1 : 0;
        jb0.A07 = zA0U ? 1 : 0;
        jb0.A08 = zA0U ? 1 : 0;
        jb0.A0F = iDAv;
        jb0.A0H = iDBW2;
        jb0.A0I = iDBW;
        jb0.A04 = iDBW3;
        jb0.A00 = iDBW;
        jb0.A0B = zA0U ? 1 : 0;
        jb0.A09 = iAGo2;
        jb0.A0P = jz0;
        jb0.A0J = iAGo2;
        jb0.A0Q = jz02;
        jb0.A02 = iAGo5;
        jb0.A0O = jz02;
        jb0.A0S = interfaceC44489KxW;
        jb0.A0G = iDBW4;
        jb0.A0X = num;
        jb0.A0R = interfaceC44489KxW2;
        jb0.A03 = iDBW5;
        jb0.A0T = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jb0;
    }
}
