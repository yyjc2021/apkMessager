package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TbV */
/* loaded from: classes11.dex */
public final class C58718TbV implements UCF {
    public float A00;
    public float A01;
    public EnumC56738STv A02 = EnumC56738STv.A03;
    public final /* synthetic */ C58602TZa A03;

    public C58718TbV(C58602TZa c58602TZa) {
        this.A03 = c58602TZa;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A00;
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60176UCg
    public EnumC56738STv Avp() {
        return this.A02;
    }

    @Override // p000X.InterfaceC60176UCg
    public boolean BZ2() {
        Integer num = this.A03.A0E.A0Y.A07;
        return num == C0RG.A0N || num == C0RG.A01;
    }

    @Override // p000X.UCG
    public /* synthetic */ InterfaceC60141UAh BdY(Map map, Function1 function1, int i, int i2) {
        return BdZ(map, null, function1, i, i2);
    }

    @Override // p000X.UCG
    public InterfaceC60141UAh BdZ(Map map, Function1 function1, Function1 function12, int i, int i2) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C58707TbJ(this, this.A03, map, function1, function12, i, i2);
        }
        AbstractC58463THh.A00(i, i2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.UCF
    public List DDk(Object obj, Function2 function2) {
        C58734Tbl c58734Tbl;
        String str;
        C58602TZa c58602TZa = this.A03;
        c58602TZa.A06();
        C58734Tbl c58734Tbl2 = c58602TZa.A0E;
        Integer num = c58734Tbl2.A0Y.A07;
        Integer num2 = C0RG.A00;
        if (num == num2 || num == C0RG.A0C || num == C0RG.A01 || num == C0RG.A0N) {
            C42121sv c42121sv = c58602TZa.A07;
            Object objA04 = c42121sv.A04(obj);
            Object obj2 = objA04;
            if (objA04 == null) {
                C58734Tbl c58734Tbl3 = (C58734Tbl) c58602TZa.A06.A0A(obj);
                if (c58734Tbl3 != null) {
                    int i = c58602TZa.A02;
                    if (i > 0) {
                        c58602TZa.A02 = i - 1;
                        c58734Tbl = c58734Tbl3;
                    } else {
                        str = "Check failed.";
                    }
                } else {
                    C58734Tbl c58734TblA00 = C58602TZa.A00(c58602TZa, obj);
                    c58734Tbl = c58734TblA00;
                    if (c58734TblA00 == null) {
                        int i2 = c58602TZa.A01;
                        C58734Tbl c58734Tbl4 = new C58734Tbl(true, AbstractC58484TIv.A00.addAndGet(1));
                        C58734Tbl c58734Tbl5 = c58602TZa.A0E;
                        c58734Tbl5.A0L = true;
                        c58734Tbl5.A0Z(c58734Tbl4, i2);
                        c58734Tbl5.A0L = false;
                        c58734Tbl = c58734Tbl4;
                    }
                }
                c42121sv.A0E(obj, c58734Tbl);
                obj2 = c58734Tbl;
            }
            C58734Tbl c58734Tbl6 = (C58734Tbl) obj2;
            C57126Sev c57126Sev = c58734Tbl2.A0Z;
            if (AbstractC12100Xa.A0a(c57126Sev.A00.A07(), c58602TZa.A01) != c58734Tbl6) {
                int iIndexOf = c57126Sev.A00.A07().indexOf(c58734Tbl6);
                int i3 = c58602TZa.A01;
                if (iIndexOf < i3) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Key \"");
                    sbA0k.append(obj);
                    throw AnonymousClass001.A0L(AnonymousClass001.A0e("\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.", sbA0k));
                }
                if (i3 != iIndexOf) {
                    C58602TZa.A02(c58602TZa, iIndexOf, i3);
                }
            }
            c58602TZa.A01++;
            C58602TZa.A03(c58602TZa, c58734Tbl6, obj, function2);
            return (num == num2 || num == C0RG.A0C) ? c58734Tbl6.A0Y.A06.A0Y() : c58734Tbl6.A0H();
        }
        str = "subcompose can only be used inside the measure or layout blocks";
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / this.A00;
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * this.A00;
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFD(long j) {
        return AbstractC58547TNg.A02(this, j);
    }

    @Override // p000X.UAA
    public /* synthetic */ long DFE(float f) {
        return AbstractC58469THq.A01(this, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }
}
